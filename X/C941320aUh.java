package X;

import Y.ACListenerS23S0300000_22;
import Y.AConsumerS109S0100000_22;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardActionHandler;
import com.ss.android.ugc.aweme.lvideo.EntItemBaseInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntWebcastInfo;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941320aUh extends RecyclerView.Adapter<ViewOnAttachStateChangeListenerC941310aUg> {
    public final HashMap<String, String> a;
    public List<EntItemStruct> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<EntItemStruct> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C941320aUh(HashMap<String, String> logParams) {
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        this.a = logParams;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        ViewOnAttachStateChangeListenerC941310aUg holder = (ViewOnAttachStateChangeListenerC941310aUg) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        holder.j2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        ViewOnAttachStateChangeListenerC941310aUg holder = (ViewOnAttachStateChangeListenerC941310aUg) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.j2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d224e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new ViewOnAttachStateChangeListenerC941310aUg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int size;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        EntItemStruct entItemStruct;
        Drawable background;
        String ticketText;
        String startTimeText;
        String subTitle;
        String title;
        UrlModel cover;
        GradientDrawable gradientDrawable;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewOnAttachStateChangeListenerC941310aUg holder = (ViewOnAttachStateChangeListenerC941310aUg) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        List<EntItemStruct> list = this.b;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        int i2 = size % 2;
        Disposable disposableSubscribe = null;
        if (i2 != 0 ? i2 != 1 || i < size - 1 : i < size - 2) {
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams4.rightMargin = 0;
            }
        } else if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.rightMargin = DimensUtilKt.LIZIZ(16);
        }
        if (i != 0 && i != 1) {
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams3.leftMargin = DimensUtilKt.LIZIZ(10);
            }
        } else if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams2.leftMargin = DimensUtilKt.LIZIZ(16);
        }
        if (size <= 2) {
            layoutParams.width = C913390Zle.LIZIZ(itemView.getContext()) - DimensUtilKt.LIZIZ(32);
        } else {
            layoutParams.width = C913390Zle.LIZIZ(itemView.getContext()) - DimensUtilKt.LIZIZ(38);
        }
        List<EntItemStruct> list2 = this.b;
        if (list2 != null && (entItemStruct = list2.get(i)) != null) {
            holder.f2738m = entItemStruct;
            View view = holder.c;
            if (view != null) {
                background = view.getBackground();
            } else {
                background = null;
            }
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                if (TiktokSkinHelper.isNightMode()) {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"));
                } else {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"));
                }
            }
            holder.l2(entItemStruct);
            holder.k2(entItemStruct);
            if (holder.d != null) {
                EntItemBaseInfo baseInfo = entItemStruct.getBaseInfo();
                if (baseInfo != null) {
                    cover = baseInfo.getCover();
                } else {
                    cover = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.roundAsCircle(false);
                builderNewBuilder.cornersRadius(DimensUtilKt.LIZIZ(8));
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f08436b);
                lightenImageRequestBuilderLoad.into(holder.d);
                lightenImageRequestBuilderLoad.display();
            }
            DuxTextView duxTextView = holder.e;
            if (duxTextView != null) {
                EntItemBaseInfo baseInfo2 = entItemStruct.getBaseInfo();
                if (baseInfo2 != null) {
                    title = baseInfo2.getTitle();
                } else {
                    title = null;
                }
                C934303eE.LIZ(duxTextView, title);
            }
            DuxTextView duxTextView2 = holder.f;
            if (duxTextView2 != null) {
                EntItemBaseInfo baseInfo3 = entItemStruct.getBaseInfo();
                if (baseInfo3 != null) {
                    subTitle = baseInfo3.getSubTitle();
                } else {
                    subTitle = null;
                }
                C934303eE.LIZ(duxTextView2, subTitle);
            }
            DuxTextView duxTextView3 = holder.h;
            if (duxTextView3 != null) {
                EntWebcastInfo webcastSpInfo = entItemStruct.getWebcastSpInfo();
                if (webcastSpInfo != null) {
                    startTimeText = webcastSpInfo.getStartTimeText();
                } else {
                    startTimeText = null;
                }
                C934303eE.LIZ(duxTextView3, startTimeText);
            }
            EntWebcastInfo webcastSpInfo2 = entItemStruct.getWebcastSpInfo();
            if (webcastSpInfo2 != null && webcastSpInfo2.isPaidLive()) {
                DuxTextView duxTextView4 = holder.j;
                if (duxTextView4 != null) {
                    EntWebcastInfo webcastSpInfo3 = entItemStruct.getWebcastSpInfo();
                    if (webcastSpInfo3 != null) {
                        ticketText = webcastSpInfo3.getTicketText();
                    } else {
                        ticketText = null;
                    }
                    C934303eE.LIZ(duxTextView4, ticketText);
                }
            } else {
                DuxTextView duxTextView5 = holder.j;
                if (duxTextView5 != null) {
                    duxTextView5.setVisibility(8);
                }
            }
            View itemView2 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView2, new ACListenerS23S0300000_22(itemView2, holder, entItemStruct, 9));
            Observable observableLJI = LiveDistributeCardActionHandler.LJI();
            if (observableLJI != null) {
                final ALambdaS906S0100000_22 aLambdaS906S0100000_22 = new ALambdaS906S0100000_22(entItemStruct, 625);
                Observable observableFilter = observableLJI.filter(new Predicate(aLambdaS906S0100000_22) { // from class: X.0aUm
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS906S0100000_22, "function");
                        this.a = aLambdaS906S0100000_22;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                });
                if (observableFilter != null) {
                    disposableSubscribe = observableFilter.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(entItemStruct, holder, 117), ReportExperiment.MASK_REPORT), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(holder, 626), ReportExperiment.MASK_REPORT));
                }
            }
            holder.l = disposableSubscribe;
        }
    }
}

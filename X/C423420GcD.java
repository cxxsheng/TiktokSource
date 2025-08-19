package X;

import Y.ACListenerS4S0301000_9;
import Y.ASListenerS4S0100000_9;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireAIIcon;
import com.ss.android.ugc.aweme.property.AICreationGifCover;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.LoadType;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreateEffectHistoryCategory;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationPropCoverShowWidth;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423420GcD extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements IFetcherCallback<C0GWQ> {
    public final InterfaceC420160GSt a;
    public final C0GQU b;
    public final AICreateEffectHistoryCategory c;
    public Function0<Unit> d;
    public Function1<? super LoadType, Unit> e;
    public Function0<Boolean> f;
    public volatile boolean g;
    public final ArrayList<Effect> h;
    public final int i;
    public final int j;
    public final SimpleDateFormat k;
    public final View l;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.h.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addOnScrollListener(new ASListenerS4S0100000_9(this, 0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof C424230GdW) && AICreationGifCover.LIZ()) {
            C424230GdW c424230GdW = (C424230GdW) holder;
            c424230GdW.b.setAttached(false);
            SmartImageView smartImageView = c424230GdW.b;
            Intrinsics.checkNotNullExpressionValue(smartImageView, "<get-coverView>(...)");
            if (AICreationGifCover.LIZ()) {
                smartImageView.setUserVisibleHint(false);
                smartImageView.stopAnimation();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d60, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C424230GdW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new C424250GdY(null, null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, null, 131071));
    }

    @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onFetchSuccess(LoadType type, C0GWQ data) {
        int size;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        int i = C423440GcF.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                int size2 = this.h.size();
                List<Effect> list = data.LIZ;
                if (list != null) {
                    this.h.addAll(list);
                }
                List<Effect> list2 = data.LIZ;
                if (list2 != null) {
                    size = list2.size();
                } else {
                    size = 0;
                }
                notifyItemRangeChanged(size2, size);
                this.g = false;
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        this.h.clear();
        List<Effect> list3 = data.LIZ;
        if (list3 != null) {
            this.h.addAll(list3);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(final RecyclerView.ViewHolder holder, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        List<String> url_list;
        UrlModel urlModel;
        UrlModel urlModel2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C424230GdW) {
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
            List<String> url_list2 = null;
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.width = this.i;
                marginLayoutParams.height = this.j;
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, marginLayoutParams);
            Effect effect = this.h.get(i);
            List<UrlModel> covers = effect.getCovers();
            if (covers != null && (urlModel2 = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers)) != null) {
                url_list = urlModel2.getUrl_list();
            } else {
                url_list = null;
            }
            if (url_list == null) {
                ((C424230GdW) holder).b.setActualImageResource(0);
            } else {
                List<UrlModel> covers2 = effect.getCovers();
                if (covers2 != null && (urlModel = (UrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) covers2)) != null) {
                    url_list2 = urlModel.getUrl_list();
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(url_list2));
                lightenImageRequestBuilderLoad.LIZJ();
                lightenImageRequestBuilderLoad.into(((C424230GdW) holder).b);
                lightenImageRequestBuilderLoad.resize(AICreationPropCoverShowWidth.LIZIZ(), AICreationPropCoverShowWidth.LIZ());
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0GcE
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        C423420GcD c423420GcD = this.LIZIZ;
                        SmartImageView smartImageView = ((C424230GdW) holder).b;
                        Intrinsics.checkNotNullExpressionValue(smartImageView, "<get-coverView>(...)");
                        c423420GcD.getClass();
                        if (AICreationGifCover.LIZ()) {
                            smartImageView.setUserVisibleHint(true);
                            smartImageView.startAnimation();
                        }
                    }
                });
            }
            C424230GdW c424230GdW = (C424230GdW) holder;
            TextView textView = c424230GdW.h;
            if (textView != null) {
                textView.setText("效果");
                String strLIZ = RecordInspireAIIcon.LIZ();
                if (strLIZ != null && strLIZ.length() != 0) {
                    c424230GdW.j2(CollectionsKt__CollectionsJVMKt.listOf(RecordInspireAIIcon.LIZ()), false);
                } else {
                    SmartImageView smartImageView = c424230GdW.i;
                    if (smartImageView != null) {
                        smartImageView.setImageAlpha(Color.alpha(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c424230GdW.itemView.getContext(), R.color.__res_0x7f061742)));
                        TextView textView2 = c424230GdW.h;
                        if (textView2 != null) {
                            ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
                            if (layoutParams2 != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                                marginLayoutParams2.setMarginStart(DuxUnitExtensionKt.dp2px(2));
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams2);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            }
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0840ee);
                        lightenImageRequestBuilderLoad2.with(c424230GdW.i.getContext());
                        lightenImageRequestBuilderLoad2.callerId("InspireRVAdapter");
                        lightenImageRequestBuilderLoad2.into(c424230GdW.i);
                        lightenImageRequestBuilderLoad2.display();
                    }
                }
                textView.setCompoundDrawablePadding((int) C04AB.LIZ(textView.getContext(), 2.0f));
            }
            c424230GdW.d.setText(effect.getName());
            c424230GdW.e.setText(this.k.format(new Date(effect.getCreated_at())));
            SmartImageView smartImageView2 = c424230GdW.b;
            Intrinsics.checkNotNullExpressionValue(smartImageView2, "<get-coverView>(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, new ACListenerS4S0301000_9(smartImageView2, this, effect, i, 1));
            ViewGroup viewGroup = c424230GdW.g;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS4S0301000_9(viewGroup, this, effect, i, 2));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
    public final void onFetchFailed(LoadType type, int i, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Function1<? super LoadType, Unit> function1 = this.e;
        if (function1 != null) {
            function1.invoke(type);
        }
        if (type == LoadType.MORE) {
            this.g = false;
        }
    }

    public C423420GcD(Context context, AICreationComponent aiCreationActionListener, C0GQU mob, AICreateEffectHistoryCategory category) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aiCreationActionListener, "aiCreationActionListener");
        Intrinsics.checkNotNullParameter(mob, "mob");
        Intrinsics.checkNotNullParameter(category, "category");
        this.a = aiCreationActionListener;
        this.b = mob;
        this.c = category;
        this.f = AFLambdaS305S0000000_9.get$arr$(470);
        this.h = new ArrayList<>();
        this.k = new SimpleDateFormat("yyyy年MM月dd日", Locale.getDefault());
        this.l = new View(context);
        int iLJIIIZ = (C706770RhA.LJIIIZ(context) - ((int) C04AB.LIZ(context, 8.0f))) / 2;
        this.i = iLJIIIZ;
        this.j = (int) (((iLJIIIZ / 3.0f) * 4.0f) + C04AB.LIZ(context, 44.0f));
    }
}

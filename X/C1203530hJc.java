package X;

import Y.ACListenerS1S0201000_2;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.card.MaterialCardView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiInputHotZoneExperiment;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.component.ui.event.AiInputButtonShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.input.agent.ActionStrategy;
import defpackage.d2;
import defpackage.e2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203530hJc extends RecyclerView.Adapter<C1203610hJk> {
    public final FragmentActivity a;
    public final Function2<Integer, d2, Unit> b;
    public final List<d2> c;
    public final Lazy d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void updateData(final List<d2> list) {
        if (list != null) {
            final List<d2> list2 = this.c;
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list2, list) { // from class: X.0hJf
                public final List<d2> a;
                public final List<d2> b;

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    return this.a.size();
                }

                {
                    Intrinsics.checkNotNullParameter(list2, "oldList");
                    Intrinsics.checkNotNullParameter(list, "newList");
                    this.a = list2;
                    this.b = list;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i, int i2) {
                    return Intrinsics.areEqual(this.a.get(i).LJ(), this.b.get(i2).LJ());
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i, int i2) {
                    d2 d2Var = this.a.get(i);
                    d2 d2Var2 = this.b.get(i2);
                    if (Intrinsics.areEqual(d2Var.LJ(), d2Var2.LJ()) && Intrinsics.areEqual(d2Var.LIZIZ(), d2Var2.LIZIZ()) && Intrinsics.areEqual(d2Var.LIZJ(), d2Var2.LIZJ()) && Intrinsics.areEqual(d2Var.LIZLLL(), d2Var2.LIZLLL()) && Intrinsics.areEqual(d2Var.LIZ(), d2Var2.LIZ())) {
                        return true;
                    }
                    return false;
                }
            });
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            ((ArrayList) this.c).clear();
            ((ArrayList) this.c).addAll(list);
            diffResultCalculateDiff.dispatchUpdatesTo(this);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2ed3, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1203610hJk(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public C1203530hJc(Function2 function2, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        this.b = function2;
        this.c = new ArrayList();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 459));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String strLIZIZ;
        LinearLayout.LayoutParams layoutParams;
        String enterFrom;
        String str;
        UserModelConfig userModelConfig;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        C1203610hJk holder = (C1203610hJk) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        d2 d2Var = (d2) ((ArrayList) this.c).get(i);
        String aigcModelName = null;
        if (!d2Var.LJFF) {
            AiInputButtonShowEvent aiInputButtonShowEvent = new AiInputButtonShowEvent();
            SearchAiViewModel searchAiViewModel = (SearchAiViewModel) this.d.getValue();
            if (searchAiViewModel != null && (c1202560hI3 = searchAiViewModel.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
                enterFrom = enterMobParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            aiInputButtonShowEvent.LJJIJIIJI(enterFrom);
            if (this.d.getValue() != null) {
                str = "ai_chat";
            } else {
                str = null;
            }
            aiInputButtonShowEvent.LJLJLLL(str);
            aiInputButtonShowEvent.LJLL(d2Var.LIZLLL());
            aiInputButtonShowEvent.LJJIIZ(C897670Z3i.LIZIZ("a1128.b91781.c065299", (SearchAiViewModel) this.d.getValue()));
            e2 e2VarLIZ = ((d2) ((ArrayList) this.c).get(i)).LIZ();
            if (e2VarLIZ != null) {
                Integer numLIZ = e2VarLIZ.LIZ();
                int actionType = ActionStrategy.ActionType.DeepSeek.getActionType();
                if (numLIZ != null && numLIZ.intValue() == actionType) {
                    SearchAiViewModel searchAiViewModel2 = (SearchAiViewModel) this.d.getValue();
                    if (searchAiViewModel2 != null && (userModelConfig = searchAiViewModel2.l) != null) {
                        aigcModelName = userModelConfig.getAigcModelName();
                    }
                    aiInputButtonShowEvent.LJLJLJ(aigcModelName);
                }
            }
            aiInputButtonShowEvent.post();
            d2Var.LJFF = true;
        }
        holder.a.setText(d2Var.LJ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS1S0201000_2(i, this, d2Var, 46));
        if (SearchAiInputHotZoneExperiment.LIZ()) {
            MaterialCardView materialCardView = holder.b;
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            materialCardView.setRadius(eCDensityUtil.getDp(12));
            ViewGroup.LayoutParams layoutParams2 = holder.a.getLayoutParams();
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.bottomMargin = eCDensityUtil.getDp(0);
                layoutParams.gravity = 16;
            }
        }
        if (d2Var.LJI) {
            holder.b.setStrokeWidth(ECDensityUtil.INSTANCE.getDp(1));
            holder.b.setStrokeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0617ed));
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0617de));
        } else {
            holder.b.setStrokeWidth(ECDensityUtil.INSTANCE.getDp(Double.valueOf(0.5d)));
            holder.b.setStrokeColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.__res_0x7f0617e8));
            holder.a.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a, R.color.TextPrimary));
        }
        if (Intrinsics.areEqual(d2Var.LIZLLL(), C1203690hJs.LIZLLL) && i == 0) {
            holder.d.setVisibility(0);
        } else {
            holder.d.setVisibility(8);
        }
        if (C0Z8X.LIZ(this.a)) {
            strLIZIZ = d2Var.LIZJ();
        } else {
            strLIZIZ = d2Var.LIZIZ();
        }
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            ViewExtensionsKt.LJIIJJI(holder.c, true);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZIZ);
            lightenImageRequestBuilderLoad.callerId("BottomAgentAdapter");
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.into(holder.c);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.099V
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BottomAgentAdapter image load failed: ");
                    sb.append(uri);
                    C1200500hEj.LJFF(StringBuilderCache.release(sb), th);
                }
            });
            return;
        }
        ViewExtensionsKt.LJIIJJI(holder.c, false);
    }
}

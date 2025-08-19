package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ui.ec.widget.loading.ECDuxLoadingAnimationView;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Mvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588500Mvt extends BaseViewHolder {
    public static final C587330Mu0 z = new Object() { // from class: X.0Mu0
    };
    public final View p;
    public final ECHybridListEngine q;
    public final ViewGroup r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f1815t;
    public final TextView u;
    public final TextView v;
    public final View w;
    public final View x;
    public int y;

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final boolean needScrollEvent() {
        return false;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onUnbind() {
        super.onUnbind();
        l2();
    }

    public final void l2() {
        if (this.y == 0) {
            View view = (View) this.s.getValue();
            Intrinsics.checkNotNullExpressionValue(view, "<get-loadingView>(...)");
            C589700Mxp.LJFF(view);
            ((ECDuxLoadingAnimationView) this.s.getValue()).stopAnimate();
            return;
        }
        View view2 = (View) this.f1815t.getValue();
        Intrinsics.checkNotNullExpressionValue(view2, "<get-emptyCardView>(...)");
        C589700Mxp.LJFF(view2);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) throws JSONException {
        int iOptInt;
        JSONObject jSONObject;
        BaseViewHolder baseViewHolderFindViewHolderById;
        View view;
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        super.onBind(obj, itemId, eCHybridListItemConfig);
        boolean z2 = obj instanceof JSONObject;
        Object obj2 = null;
        if (z2 && (jSONObject2 = (JSONObject) obj) != null) {
            iOptInt = jSONObject2.optInt("loading_view_type");
        } else {
            iOptInt = 0;
        }
        this.y = iOptInt;
        View view2 = this.p;
        ECHybridListEngine eCHybridListEngine = this.q;
        if (iOptInt != 1 && eCHybridListEngine != null && (baseViewHolderFindViewHolderById = eCHybridListEngine.findViewHolderById("category_tab_section", "category_tab_section")) != null && (view = baseViewHolderFindViewHolderById.itemView) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
            if (view2 != null) {
                int height = view2.getHeight() - view.getBottom();
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                layoutParams.height = height;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.r, layoutParams);
            }
        }
        if (z2 && (jSONObject = (JSONObject) obj) != null) {
            obj2 = jSONObject.get("loading_status");
        }
        if (Intrinsics.areEqual(obj2, (Object) 1)) {
            if (this.y == 0) {
                View view3 = (View) this.s.getValue();
                Intrinsics.checkNotNullExpressionValue(view3, "<get-loadingView>(...)");
                C589700Mxp.LJIILJJIL(view3);
                ((ECDuxLoadingAnimationView) this.s.getValue()).startAnimate();
            } else {
                View view4 = (View) this.f1815t.getValue();
                Intrinsics.checkNotNullExpressionValue(view4, "<get-emptyCardView>(...)");
                C589700Mxp.LJIILJJIL(view4);
            }
            View errorViewLayout = this.x;
            Intrinsics.checkNotNullExpressionValue(errorViewLayout, "errorViewLayout");
            C589700Mxp.LJFF(errorViewLayout);
            return;
        }
        if (Intrinsics.areEqual(obj2, (Object) 2)) {
            l2();
            View errorViewLayout2 = this.x;
            Intrinsics.checkNotNullExpressionValue(errorViewLayout2, "errorViewLayout");
            C589700Mxp.LJIILJJIL(errorViewLayout2);
            View refreshBtn = this.w;
            Intrinsics.checkNotNullExpressionValue(refreshBtn, "refreshBtn");
            C589700Mxp.LJFF(refreshBtn);
            this.u.setText(this.itemView.getContext().getText(R.string.__res_0x7f1182b7));
            this.v.setText(this.itemView.getContext().getText(R.string.__res_0x7f1182b8));
            return;
        }
        if (!Intrinsics.areEqual(obj2, (Object) 3)) {
            return;
        }
        l2();
        View errorViewLayout3 = this.x;
        Intrinsics.checkNotNullExpressionValue(errorViewLayout3, "errorViewLayout");
        C589700Mxp.LJIILJJIL(errorViewLayout3);
        View refreshBtn2 = this.w;
        Intrinsics.checkNotNullExpressionValue(refreshBtn2, "refreshBtn");
        C589700Mxp.LJIILJJIL(refreshBtn2);
        this.u.setText(this.itemView.getContext().getText(R.string.__res_0x7f1182b5));
        this.v.setText(this.itemView.getContext().getText(R.string.__res_0x7f1182b6));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C588500Mvt(View itemView, ECHybridListContainer eCHybridListContainer, ECHybridListEngine eCHybridListEngine, C587320Mtz c587320Mtz) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.p = eCHybridListContainer;
        this.q = eCHybridListEngine;
        this.r = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qf9);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 306));
        this.f1815t = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(itemView, 305));
        this.u = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgt);
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgu);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgs);
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qf8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(c587320Mtz, 900));
    }
}

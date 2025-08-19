package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21148617ij extends AbstractC21160417kd {
    public final C21157217k7 i;
    public TextView j;
    public TextView k;
    public ConstraintLayout l;

    /* renamed from: m, reason: collision with root package name */
    public C17MJ f4436m;

    @Override // X.AbstractC21160417kd
    public final void Kg(long j) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40a1;
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C17NE<?> c17neM8;
        C17MJ c17mj = this.f4436m;
        if (c17mj != null && (c17neM8 = c17mj.m8()) != null) {
            c17neM8.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21148617ij(C21157217k7 rechargeContext) {
        super(rechargeContext);
        Intrinsics.checkNotNullParameter(rechargeContext, "rechargeContext");
        this.i = rechargeContext;
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        RxUtilKt.LIZIZ(this.i.i.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 278), 544)), this.e);
    }

    @Override // X.AbstractC21160417kd
    public final void Jg(InterfaceC21156717k2 dealSet) {
        Object next;
        Intrinsics.checkNotNullParameter(dealSet, "dealSet");
        Iterator<T> it = dealSet.LIZJ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C21156817k3) next).LIZIZ == dealSet.LJIIIIZZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AbstractC21156117jw abstractC21156117jw = (AbstractC21156117jw) next;
        if (abstractC21156117jw != null) {
            Lg(abstractC21156117jw);
        }
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.l = (ConstraintLayout) findViewById(R.id.e___res_0x7f0a2693);
        this.j = (TextView) findViewById(R.id.drp);
        this.k = (TextView) findViewById(R.id.e___res_0x7f0a2696);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lg(final X.AbstractC21156117jw r7) {
        /*
            r6 = this;
            java.lang.String r0 = "deal"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r7 instanceof X.C21165317lQ
            r4 = 0
            if (r0 == 0) goto L12
            androidx.constraintlayout.widget.ConstraintLayout r0 = r6.l
            if (r0 == 0) goto L11
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJJIFFI(r0, r4)
        L11:
            return
        L12:
            com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo r2 = X.C21175917n8.LIZJ(r7)
            r3 = 0
            if (r2 == 0) goto L8e
            com.bytedance.android.live.recharge.platform.business.model.diamond.CouponBarInfo r0 = r2.getCouponBarInfo()
            if (r0 == 0) goto L8e
            java.lang.String r0 = r0.getTitle()
            r5 = 1
            if (r0 == 0) goto L8e
            int r0 = r0.length()
            if (r0 == 0) goto L8e
            com.bytedance.android.live.recharge.platform.business.model.diamond.CouponBarInfo r0 = r2.getCouponBarInfo()
            if (r0 == 0) goto L8e
            java.lang.String r0 = r0.getDesc()
            if (r0 == 0) goto L8e
            int r0 = r0.length()
            if (r0 == 0) goto L8e
            androidx.constraintlayout.widget.ConstraintLayout r0 = r6.l
            if (r0 == 0) goto L45
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJJIFFI(r0, r5)
        L45:
            android.widget.TextView r1 = r6.j
            if (r1 == 0) goto L56
            com.bytedance.android.live.recharge.platform.business.model.diamond.CouponBarInfo r0 = r2.getCouponBarInfo()
            if (r0 == 0) goto Lc3
            java.lang.String r0 = r0.getTitle()
        L53:
            r1.setText(r0)
        L56:
            android.widget.TextView r1 = r6.k
            if (r1 == 0) goto L67
            com.bytedance.android.live.recharge.platform.business.model.diamond.CouponBarInfo r0 = r2.getCouponBarInfo()
            if (r0 == 0) goto Lc1
            java.lang.String r0 = r0.getDesc()
        L64:
            r1.setText(r0)
        L67:
            com.bytedance.android.live.recharge.platform.business.model.diamond.CouponBarInfo r0 = r2.getCouponBarInfo()
            if (r0 == 0) goto Lbf
            java.lang.Integer r0 = r0.getDescStyle()
            if (r0 == 0) goto Lbf
            int r2 = r0.intValue()
        L77:
            android.widget.TextView r1 = r6.k
            if (r1 == 0) goto L8e
            if (r2 == r5) goto Lb7
            r0 = 2
            if (r2 == r0) goto Laf
            r0 = 2131108333(0x7f0621ed, float:1.782927E38)
            int r0 = X.C1621630sBy.LJ(r0)
        L87:
            r1.setTextColor(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L95
        L8e:
            androidx.constraintlayout.widget.ConstraintLayout r0 = r6.l
            if (r0 == 0) goto L95
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJJIFFI(r0, r4)
        L95:
            kotlin.properties.ReadOnlyProperty r2 = X.C21105217bj.LJII
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C21105217bj.LIZ
            r0 = 6
            r0 = r1[r0]
            java.lang.Object r2 = r2.getValue(r3, r0)
            java.lang.String r2 = (java.lang.String) r2
            androidx.constraintlayout.widget.ConstraintLayout r1 = r6.l
            if (r1 == 0) goto Lae
            X.17if r0 = new X.17if
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
        Lae:
            return
        Laf:
            r0 = 2131108332(0x7f0621ec, float:1.7829268E38)
            int r0 = X.C1621630sBy.LJ(r0)
            goto L87
        Lb7:
            r0 = 2131108337(0x7f0621f1, float:1.7829279E38)
            int r0 = X.C1621630sBy.LJ(r0)
            goto L87
        Lbf:
            r2 = 0
            goto L77
        Lc1:
            r0 = r3
            goto L64
        Lc3:
            r0 = r3
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21148617ij.Lg(X.17jw):void");
    }
}

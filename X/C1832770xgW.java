package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832770xgW extends AbstractC1832320xfn<C1832770xgW> {
    public final InterfaceC1276804sN s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f3798t;
    public final Lazy u;

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final View LJJIIJZLJL() {
        Object value = this.u.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0096  */
    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r7 = this;
            super.onCreate()
            boolean r0 = com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting.LIZ()
            java.lang.String r3 = "getValue(...)"
            r6 = 0
            if (r0 == 0) goto L37
            android.view.View r0 = r7.LJIILJJIL()
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            r0 = 44
            int r0 = com.common.utils.UExKt.LIZIZ(r0)
            r1.height = r0
            android.view.View r0 = r7.LJIILJJIL()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
            kotlin.Lazy r0 = r7.f3798t
            java.lang.Object r1 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            android.view.View r1 = (android.view.View) r1
            r0 = 16
            int r0 = com.common.utils.UExKt.LIZIZ(r0)
            r1.setPadding(r0, r6, r6, r6)
        L37:
            kotlin.Lazy r0 = r7.f3798t
            java.lang.Object r2 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            android.view.View r2 = (android.view.View) r2
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 2577(0xa11, float:3.611E-42)
            r1.<init>(r7, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            X.0xfd r0 = r7.LJIILLIIL()
            java.lang.String r5 = r0.LIZLLL()
            X.0xgL r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.0xgL[] r4 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZIZ()
            int r3 = r4.length
            r2 = 0
        L61:
            if (r2 >= r3) goto Lbf
            r1 = r4[r2]
            java.lang.String r0 = r1.LJI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto Lbc
            java.lang.String r0 = r1.LJII()
            if (r0 == 0) goto Lbf
        L75:
            android.view.View r2 = r7.LJIILJJIL()
            r1 = 2131398634(0x7f0a8fea, float:1.841807E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r1)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L87
            r1.setText(r0)
        L87:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.group.api.exp.IMPublicGroupCreateShowRuleExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto Le7
            com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.PublicGroupCreateInfo r0 = X.C1383105Ms.LIZ
            if (r0 == 0) goto Le7
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto Le7
            boolean r0 = X.C1748690vUu.LIZIZ(r0)
            if (r0 != r1) goto Le7
            android.view.View r0 = r7.LJJIIJZLJL()
            r0.setVisibility(r6)
            android.view.View r2 = r7.LJJIIJZLJL()
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 2578(0xa12, float:3.613E-42)
            r1.<init>(r7, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        Lbc:
            int r2 = r2 + 1
            goto L61
        Lbf:
            X.0xgL[] r5 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZIZ()
            int r4 = r5.length
            r3 = 0
        Lc5:
            if (r3 >= r4) goto Ldb
            r2 = r5[r3]
            java.lang.String r1 = r2.LJI()
            java.lang.String r0 = "base"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Le4
            java.lang.String r0 = r2.LJII()
            if (r0 != 0) goto L75
        Ldb:
            X.0xgL r0 = com.ss.android.ugc.aweme.im.group.impl.business.create.CreatePublicGroupPanelSettings.LIZ
            java.lang.String r0 = r0.LJII()
            if (r0 == 0) goto L87
            goto L75
        Le4:
            int r3 = r3 + 1
            goto Lc5
        Le7:
            android.view.View r1 = r7.LJJIIJZLJL()
            r0 = 8
            r1.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1832770xgW.onCreate():void");
    }

    public C1832770xgW(C1832780xgX callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.s = callback;
        this.f3798t = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 310));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 311));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d16a3, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

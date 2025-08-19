package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.ui.LiveRecordChannelDialog;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.LiveRecordChannelPublishModel;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Y6, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16Y6 implements IAVPublishExtension<LiveRecordChannelPublishModel> {
    public LiveRecordChannelDialog a;
    public C20832916Xk b;
    public ExtensionMisc c;
    public IAVPublishExtension.Callback d;
    public int e;

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "LiveRecordChannelPublishExtension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void hide() {
        IAVPublishExtension.DefaultImpls.hide(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreateFinish() {
        IAVPublishExtension.DefaultImpls.onCreateFinish(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onResume() {
        IAVPublishExtension.DefaultImpls.onResume(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void show() {
        IAVPublishExtension.DefaultImpls.show(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final LiveRecordChannelPublishModel provideExtensionData() {
        return new LiveRecordChannelPublishModel(this.e);
    }

    public final void LIZ(int i, boolean z) {
        if (this.e == i && !z) {
            return;
        }
        IAVPublishExtension.Callback callback = this.d;
        if (callback != null) {
            callback.onLiveRecordChannelChange(i);
        }
        this.e = i;
        C20832916Xk c20832916Xk = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C20832916Xk c20832916Xk2 = this.b;
                    if (c20832916Xk2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    } else {
                        c20832916Xk = c20832916Xk2;
                    }
                    c20832916Xk.setSubtitle(R.string.__res_0x7f115328);
                    return;
                }
                return;
            }
            C20832916Xk c20832916Xk3 = this.b;
            if (c20832916Xk3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c20832916Xk = c20832916Xk3;
            }
            c20832916Xk.setSubtitle(R.string.__res_0x7f115335);
            return;
        }
        C20832916Xk c20832916Xk4 = this.b;
        if (c20832916Xk4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
        } else {
            c20832916Xk = c20832916Xk4;
        }
        c20832916Xk.setSubtitle(R.string.__res_0x7f115335);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00de  */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.16Xk] */
    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent r10, com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer r11, android.os.Bundle r12, com.ss.android.ugc.aweme.services.publish.AVPublishContentType r13, com.ss.android.ugc.aweme.services.publish.PublishOutput r14, com.ss.android.ugc.aweme.services.publish.ExtensionMisc r15, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension.Callback r16) {
        /*
            r9 = this;
            java.lang.String r0 = "component"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "uiContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "contentType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "publishOutput"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r6 = "extensionMisc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r6)
            java.lang.String r0 = "callback"
            r1 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r9.c = r15
            int r0 = r15.getLiveRecordPublishChannel()
            r9.e = r0
            r9.d = r1
            android.widget.LinearLayout r5 = r11.getExtensionWidgetContainer()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            X.16Xk r2 = new X.16Xk
            android.content.Context r1 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.<init>(r1)
            r9.b = r2
            int r0 = r9.e
            r7 = 1
            r9.LIZ(r0, r7)
            X.16Xk r2 = r9.b
            r4 = 0
            java.lang.String r8 = "delegate"
            if (r2 != 0) goto L52
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r2 = r4
        L52:
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 3059(0xbf3, float:4.287E-42)
            r1.<init>(r9, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            android.content.Context r1 = r5.getContext()
            r0 = 1112539136(0x42500000, float:52.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r3 = (int) r0
            X.16Xk r2 = r9.b
            if (r2 != 0) goto L6f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r2 = r4
        L6f:
            android.widget.LinearLayout$LayoutParams r1 = new android.widget.LinearLayout$LayoutParams
            r0 = -1
            r1.<init>(r0, r3)
            r5.addView(r2, r1)
            X.16Xk r1 = r9.b
            if (r1 != 0) goto L80
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r1 = r4
        L80:
            r0 = 16
            r1.setGravity(r0)
            X.16Xk r0 = r9.b
            if (r0 != 0) goto L8d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r0 = r4
        L8d:
            r3 = 0
            r0.setOrientation(r3)
            X.16Xk r2 = r9.b
            if (r2 != 0) goto L99
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r2 = r4
        L99:
            com.ss.android.ugc.aweme.services.publish.ExtensionMisc r0 = r9.c
            if (r0 != 0) goto La1
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r4
        La1:
            int r1 = r0.getLiveRecordPublishChannel()
            r0 = 2
            if (r1 == r0) goto Lde
            com.ss.android.ugc.aweme.services.publish.ExtensionMisc r0 = r9.c
            if (r0 != 0) goto Lb0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r4
        Lb0:
            int r0 = r0.getLiveRecordPublishChannel()
            if (r0 == r7) goto Lde
            r0 = 8
        Lb8:
            r2.setVisibility(r0)
            java.lang.Class<X.14Qr> r0 = X.InterfaceC20305814Qr.class
            com.bytedance.android.live.base.IService r1 = X.C937420aOP.LIZIZ(r0)
            X.14Qr r1 = (X.InterfaceC20305814Qr) r1
            android.content.Context r0 = r5.getContext()
            boolean r1 = r1.showRecordPublishChannelDot(r0)
            X.16Xk r0 = r9.b
            if (r0 != 0) goto Ldc
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
        Ld2:
            android.widget.ImageView r0 = r4.b
            if (r1 != 0) goto Ld8
            r3 = 8
        Ld8:
            r0.setVisibility(r3)
            return
        Ldc:
            r4 = r0
            goto Ld2
        Lde:
            r0 = 0
            goto Lb8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16Y6.onCreate(com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent, com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer, android.os.Bundle, com.ss.android.ugc.aweme.services.publish.AVPublishContentType, com.ss.android.ugc.aweme.services.publish.PublishOutput, com.ss.android.ugc.aweme.services.publish.ExtensionMisc, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension$Callback):void");
    }
}

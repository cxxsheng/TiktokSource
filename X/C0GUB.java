package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GUB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GUB extends FlowControlUIEditor {
    public final CreationData a;
    public final ObjectContainer b;
    public final InterfaceC679710Qec c;
    public final boolean d;
    public final DuxButton e;
    public final DuxButton f;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public void setNextBtnText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    public final CreationData getCreationData() {
        return this.a;
    }

    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final InterfaceC679710Qec getFlowControlApi() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIEditorView
    public View getNextView() {
        if (this.d) {
            return this.f;
        }
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIEditor, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.fin.FinancialMangoFlowControlUIEditorView", "com_ss_android_ugc_aweme_tools_infini_financial_FinancialMangoFlowControlUIEditorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0GUB(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r10, com.bytedance.objectcontainer.ObjectContainer r11, X.InterfaceC679710Qec r12, android.content.Context r13) {
        /*
            r9 = this;
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "diContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "flowControlApi"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r2 = 0
            r6 = 0
            r9.<init>(r13, r2, r6)
            r9.a = r10
            r9.b = r11
            r9.c = r12
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r10.getEditReportModel()
            if (r0 == 0) goto La6
            java.lang.String r0 = r0.getContentSource()
        L29:
            r5 = 1
            if (r0 == 0) goto La4
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r10.getEditReportModel()
            if (r0 == 0) goto La2
            java.lang.String r1 = r0.getContentSource()
        L36:
            java.lang.String r0 = "upload"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto La4
            r8 = 0
        L3f:
            r9.d = r8
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r13)
            r0 = 2131565872(0x7f0d1d30, float:1.875727E38)
            android.view.View r7 = r1.inflate(r0, r2)
            r0 = 2131367432(0x7f0a1608, float:1.8354786E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            java.lang.String r1 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r1)
            com.bytedance.dux.button.DuxButton r4 = (com.bytedance.dux.button.DuxButton) r4
            r9.e = r4
            r0 = 2131367434(0x7f0a160a, float:1.835479E38)
            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            r0 = 2131367433(0x7f0a1609, float:1.8354788E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r1)
            com.bytedance.dux.button.DuxButton r2 = (com.bytedance.dux.button.DuxButton) r2
            r9.f = r2
            Y.ACListenerS46S0100000_9 r1 = new Y.ACListenerS46S0100000_9
            r0 = 52
            r1.<init>(r9, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r1)
            r0 = 8
            if (r8 == 0) goto L98
            r2.setVisibility(r6)
            r3.setVisibility(r0)
            r4.setVisibility(r0)
        L8b:
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r1 = -1
            r0 = -2
            r2.<init>(r1, r0)
            r2.gravity = r5
            r9.addView(r7, r2)
            return
        L98:
            r2.setVisibility(r0)
            r3.setVisibility(r6)
            r4.setVisibility(r6)
            goto L8b
        La2:
            r1 = r2
            goto L36
        La4:
            r8 = 1
            goto L3f
        La6:
            r0 = r2
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GUB.<init>(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.bytedance.objectcontainer.ObjectContainer, X.0Qec, android.content.Context):void");
    }
}

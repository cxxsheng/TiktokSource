package com.bytedance.android.live.revlink.link.biz.component;

import X.C0PMQ;
import X.C20895016iv;
import X.C21223317um;
import com.bytedance.android.livesdk.link.model.ILinkMicSignalMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiForegroundComponent$attach$3 extends FunctionReferenceImpl implements Function1<ILinkMicSignalMessage, Unit> {
    public MultiForegroundComponent$attach$3(Object obj) {
        super(1, obj, MultiForegroundComponent.class, "onLinkSignalMsg", "onLinkSignalMsg(Lcom/bytedance/android/livesdk/link/model/ILinkMicSignalMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ILinkMicSignalMessage iLinkMicSignalMessage) {
        invoke2(iLinkMicSignalMessage);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ILinkMicSignalMessage iLinkMicSignalMessage) {
        C20895016iv c20895016ivLIZ;
        String strLIZ;
        String strLIZ2;
        MultiForegroundComponent multiForegroundComponent = (MultiForegroundComponent) this.receiver;
        multiForegroundComponent.getClass();
        if (iLinkMicSignalMessage != null && (c20895016ivLIZ = C0PMQ.LIZ(iLinkMicSignalMessage)) != null) {
            try {
                if (c20895016ivLIZ.LIZLLL() == 100102) {
                    if (c20895016ivLIZ.LIZIZ() != null) {
                        strLIZ2 = c20895016ivLIZ.LIZIZ();
                    } else {
                        strLIZ2 = c20895016ivLIZ.LIZ();
                    }
                    multiForegroundComponent.LIZ(strLIZ2, true);
                    return;
                }
                if (c20895016ivLIZ.LIZLLL() == 100101) {
                    if (c20895016ivLIZ.LIZIZ() != null) {
                        strLIZ = c20895016ivLIZ.LIZIZ();
                    } else {
                        strLIZ = c20895016ivLIZ.LIZ();
                    }
                    multiForegroundComponent.LIZ(strLIZ, false);
                }
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.lin.biz.com3.MultiForegroundComponent", "olinsig1ms", "java/lang/NumberFormatException", ProfileManager.VERSION);
                C21223317um.LIZJ(4, "MultiOtherComponent", e.toString(), null);
            }
        }
    }
}

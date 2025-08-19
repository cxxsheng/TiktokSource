package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C20872616fJ;
import X.C20900316jm;
import com.bytedance.android.livesdk.link.model.ILinkerCloseContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceBizLifeControlComponent$attach$2 extends FunctionReferenceImpl implements Function1<ILinkerMessage, Unit> {
    public DoubleAudienceBizLifeControlComponent$attach$2(Object obj) {
        super(1, obj, DoubleAudienceBizLifeControlComponent.class, "onLinkerMsg", "onLinkerMsg(Lcom/bytedance/android/livesdk/link/model/ILinkerMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ILinkerMessage iLinkerMessage) {
        invoke2(iLinkerMessage);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ILinkerMessage p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        DoubleAudienceBizLifeControlComponent doubleAudienceBizLifeControlComponent = (DoubleAudienceBizLifeControlComponent) this.receiver;
        doubleAudienceBizLifeControlComponent.getClass();
        if (((int) C20872616fJ.LIZIZ(p0)) == 1) {
            int iLIZJ = (int) C20872616fJ.LIZJ(p0);
            if (iLIZJ != 2) {
                if (iLIZJ == 15) {
                    doubleAudienceBizLifeControlComponent.c.LIZ("LINKER_BAN");
                    return;
                }
                return;
            }
            doubleAudienceBizLifeControlComponent.c.LIZ("LINKER_CLOSE");
            ILinkerCloseContent close = p0.getClose();
            if (close == null || close.getSource() != 1) {
                return;
            }
            C20900316jm.LJJJIL(doubleAudienceBizLifeControlComponent).LIZJ = true;
            ILinkerCloseContent close2 = p0.getClose();
            if (close2 != null && close2.getReason() == ILinkerCloseContent.CloseReason.ByInvitee2v2ToLink.getType()) {
                return;
            }
            C20900316jm.LJIILL(doubleAudienceBizLifeControlComponent).LIZLLL = true;
        }
    }
}

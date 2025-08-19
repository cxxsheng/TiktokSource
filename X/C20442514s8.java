package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBConversationCountStatus;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBConversationUnreadResult;
import com.bytedance.im.core.model.csbbox.CSBMessageModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14s8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20442514s8 implements InterfaceC20413314nQ {
    public static final C20442514s8 LIZ = new C20442514s8();

    public final BusinessBoxType[] LIZJ() {
        return new BusinessBoxType[]{new BusinessBoxType(1383, 0)};
    }

    public final long LIZ(CSBConversationModel conv) {
        Intrinsics.checkNotNullParameter(conv, "conv");
        CSBMessageModel cSBMessageModel = conv.LJIIJJI;
        if (cSBMessageModel != null) {
            return cSBMessageModel.LIZLLL;
        }
        return 0L;
    }

    public final CSBConversationUnreadResult LIZIZ(CSBConversationModel conv) {
        CSBConversationUnreadResult cSBConversationUnreadResultLJIIL;
        Intrinsics.checkNotNullParameter(conv, "conv");
        try {
            cSBConversationUnreadResultLJIIL = PlatformAbility.LIZIZ.getShopping().LJIIL(conv);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.csbbox.CSBBoxBridge", "calUnread", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (cSBConversationUnreadResultLJIIL != null) {
            return cSBConversationUnreadResultLJIIL;
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        if (conv.LJIIIIZZ != CSBConversationCountStatus.Discard.getStatus() && conv.LJIIIIZZ != CSBConversationCountStatus.Never.getStatus()) {
            return new CSBConversationUnreadResult(Math.max(0, conv.LIZLLL - conv.LJ), Math.max(0, conv.LJFF - conv.LJI));
        }
        return new CSBConversationUnreadResult(0, 0);
    }
}

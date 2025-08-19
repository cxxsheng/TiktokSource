package X;

import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16qA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20939916qA {
    public final InterfaceC20901816k1 LIZ;

    public C20939916qA(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public static IClientAttachedInfo LIZJ(String str) {
        Object objCreateFailure;
        if (str == null) {
            str = "";
        }
        try {
            objCreateFailure = (IClientAttachedInfo) Json.getGson().fromJson(str, TypesJVMKt.getJavaType(Reflection.typeOf(IClientAttachedInfo.class)));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mo.cli17", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (IClientAttachedInfo) objCreateFailure;
    }

    public static IClientAttachedInfo LIZ(String str, String str2, String str3, String listNum, String inviterRoomStatus, String inviterConnectCnt) {
        Intrinsics.checkNotNullParameter(listNum, "listNum");
        Intrinsics.checkNotNullParameter(inviterRoomStatus, "inviterRoomStatus");
        Intrinsics.checkNotNullParameter(inviterConnectCnt, "inviterConnectCnt");
        IClientAttachedInfo iClientAttachedInfo = (IClientAttachedInfo) ((FlexModel) C21248617yr.LIZLLL(IClientAttachedInfo.class));
        if (str == null) {
            str = "";
        }
        iClientAttachedInfo.setPointTag(str);
        iClientAttachedInfo.setImprId(str3);
        iClientAttachedInfo.setInviteMode(str2);
        iClientAttachedInfo.setListNum(listNum);
        iClientAttachedInfo.setInviterRoomStatus(inviterRoomStatus);
        iClientAttachedInfo.setInviterConnectCnt(inviterConnectCnt);
        return iClientAttachedInfo;
    }

    public static IClientAttachedInfo LIZIZ(C20939916qA c20939916qA, AnonymousClass1743 anonymousClass1743, String str, String str2, String str3, String str4, String str5, int i) {
        InterfaceC20901816k1 interfaceC20901816k1;
        C20900016jj c20900016jjS0;
        C20900016jj c20900016jjS02;
        String inviterConnectCnt = str5;
        String inviterRoomStatus = str4;
        String listNum = str3;
        String str6 = str2;
        String str7 = null;
        if ((i & 4) != 0) {
            str6 = null;
        }
        if ((i & 8) != 0) {
            listNum = "";
        }
        if ((i & 32) != 0) {
            InterfaceC20901816k1 interfaceC20901816k12 = c20939916qA.LIZ;
            if (interfaceC20901816k12 == null || (c20900016jjS02 = interfaceC20901816k12.s0()) == null) {
                inviterRoomStatus = "";
            } else {
                inviterRoomStatus = c20900016jjS02.LJIIZILJ();
            }
        }
        if ((i & 64) != 0 && ((interfaceC20901816k1 = c20939916qA.LIZ) == null || (c20900016jjS0 = interfaceC20901816k1.s0()) == null || (inviterConnectCnt = c20900016jjS0.LIZ()) == null)) {
            inviterConnectCnt = "";
        }
        c20939916qA.getClass();
        Intrinsics.checkNotNullParameter(listNum, "listNum");
        Intrinsics.checkNotNullParameter(inviterRoomStatus, "inviterRoomStatus");
        Intrinsics.checkNotNullParameter(inviterConnectCnt, "inviterConnectCnt");
        if (anonymousClass1743 != null) {
            str7 = anonymousClass1743.LIZ;
        }
        return LIZ(str7, str, str6, listNum, inviterRoomStatus, inviterConnectCnt);
    }
}

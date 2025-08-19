package X;

import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.16rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20948816rb {
    public static final String LIZIZ(ILinkerMessage iLinkerMessage) {
        String battleAttachedInfoStr;
        if (iLinkerMessage != null) {
            ILinkerInviteContent invite = iLinkerMessage.getInvite();
            if (invite == null || (battleAttachedInfoStr = invite.getBattleAttachedInfoStr()) == null) {
                ILinkerReplyContent reply = iLinkerMessage.getReply();
                if (reply != null) {
                    return reply.getBattleAttachedInfoStr();
                }
                return null;
            }
            return battleAttachedInfoStr;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0008  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.livesdk.link.model.IBattleAttachedInfo LIZLLL(com.bytedance.android.livesdk.link.model.ILinkerReplyContent r4) {
        /*
            if (r4 == 0) goto L8
            java.lang.String r2 = r4.getBattleAttachedInfoStr()     // Catch: java.lang.Exception -> L1f
            if (r2 != 0) goto La
        L8:
            java.lang.String r2 = ""
        La:
            com.google.gson.Gson r1 = com.bytedance.revenue.platform.api.serialize.Json.getGson()     // Catch: java.lang.Exception -> L1f
            java.lang.Class<com.bytedance.android.livesdk.link.model.IBattleAttachedInfo> r0 = com.bytedance.android.livesdk.link.model.IBattleAttachedInfo.class
            kotlin.reflect.KType r0 = kotlin.jvm.internal.Reflection.typeOf(r0)     // Catch: java.lang.Exception -> L1f
            java.lang.reflect.Type r0 = kotlin.reflect.TypesJVMKt.getJavaType(r0)     // Catch: java.lang.Exception -> L1f
            java.lang.Object r0 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L1f
            com.bytedance.android.livesdk.link.model.IBattleAttachedInfo r0 = (com.bytedance.android.livesdk.link.model.IBattleAttachedInfo) r0     // Catch: java.lang.Exception -> L1f
            return r0
        L1f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.rev.im.mo.iba"
            java.lang.String r0 = "gbat1att1i"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Class<com.bytedance.android.livesdk.link.model.IBattleAttachedInfo> r0 = com.bytedance.android.livesdk.link.model.IBattleAttachedInfo.class
            X.17yo r0 = X.C21248617yr.LIZLLL(r0)
            com.bytedance.tools.kcp.modelx.runtime.FlexModel r0 = (com.bytedance.tools.kcp.modelx.runtime.FlexModel) r0
            com.bytedance.android.livesdk.link.model.IBattleAttachedInfo r0 = (com.bytedance.android.livesdk.link.model.IBattleAttachedInfo) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20948816rb.LIZLLL(com.bytedance.android.livesdk.link.model.ILinkerReplyContent):com.bytedance.android.livesdk.link.model.IBattleAttachedInfo");
    }

    public static final IBattleAttachedInfo LIZ(ILinkerMessage iLinkerMessage) {
        ILinkerInviteContent invite;
        Object objCreateFailure;
        if (iLinkerMessage != null && (invite = iLinkerMessage.getInvite()) != null) {
            Object obj = null;
            try {
                String battleAttachedInfoStr = invite.getBattleAttachedInfoStr();
                if (battleAttachedInfoStr != null) {
                    objCreateFailure = (IBattleAttachedInfo) Json.getGson().fromJson(battleAttachedInfoStr, TypesJVMKt.getJavaType(Reflection.typeOf(IBattleAttachedInfo.class)));
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mo.iba", "gbat1att1i", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            IBattleAttachedInfo iBattleAttachedInfo = (IBattleAttachedInfo) obj;
            if (iBattleAttachedInfo == null) {
                IBattleAttachedInfo iBattleAttachedInfo2 = (IBattleAttachedInfo) ((FlexModel) C21248617yr.LIZLLL(IBattleAttachedInfo.class));
                if (iBattleAttachedInfo2 != null) {
                    return iBattleAttachedInfo2;
                }
            } else {
                return iBattleAttachedInfo;
            }
        }
        return (IBattleAttachedInfo) ((FlexModel) C21248617yr.LIZLLL(IBattleAttachedInfo.class));
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.livesdk.link.model.IBattleAttachedInfo LIZJ(com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage r5) {
        /*
            r0 = 0
            if (r5 == 0) goto L4
            goto L6
        L4:
            r2 = r0
            goto L20
        L6:
            java.lang.String r3 = r5.getBattleAttachedInfo()     // Catch: java.lang.Throwable -> L24
            if (r3 == 0) goto L4
            com.google.gson.Gson r2 = com.bytedance.revenue.platform.api.serialize.Json.getGson()     // Catch: java.lang.Throwable -> L24
            java.lang.Class<com.bytedance.android.livesdk.link.model.IBattleAttachedInfo> r1 = com.bytedance.android.livesdk.link.model.IBattleAttachedInfo.class
            kotlin.reflect.KType r1 = kotlin.jvm.internal.Reflection.typeOf(r1)     // Catch: java.lang.Throwable -> L24
            java.lang.reflect.Type r1 = kotlin.reflect.TypesJVMKt.getJavaType(r1)     // Catch: java.lang.Throwable -> L24
            java.lang.Object r2 = r2.fromJson(r3, r1)     // Catch: java.lang.Throwable -> L24
            com.bytedance.android.livesdk.link.model.IBattleAttachedInfo r2 = (com.bytedance.android.livesdk.link.model.IBattleAttachedInfo) r2     // Catch: java.lang.Throwable -> L24
        L20:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L24
            goto L37
        L24:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r3 = "1"
            java.lang.String r2 = "c.b.a.l.rev.im.mo.iba"
            java.lang.String r1 = "gbat1att1i"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r2, r1, r4, r3)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r2)
        L37:
            boolean r1 = kotlin.Result.m1872isFailureimpl(r2)
            if (r1 != 0) goto L3e
            r0 = r2
        L3e:
            com.bytedance.android.livesdk.link.model.IBattleAttachedInfo r0 = (com.bytedance.android.livesdk.link.model.IBattleAttachedInfo) r0
            if (r0 != 0) goto L4c
            java.lang.Class<com.bytedance.android.livesdk.link.model.IBattleAttachedInfo> r0 = com.bytedance.android.livesdk.link.model.IBattleAttachedInfo.class
            X.17yo r0 = X.C21248617yr.LIZLLL(r0)
            com.bytedance.tools.kcp.modelx.runtime.FlexModel r0 = (com.bytedance.tools.kcp.modelx.runtime.FlexModel) r0
            com.bytedance.android.livesdk.link.model.IBattleAttachedInfo r0 = (com.bytedance.android.livesdk.link.model.IBattleAttachedInfo) r0
        L4c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20948816rb.LIZJ(com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage):com.bytedance.android.livesdk.link.model.IBattleAttachedInfo");
    }

    public static final void LJFF(C1148680ft9 c1148680ft9, C20881916go c20881916go) {
        String value;
        InterfaceC1162704Zy<String> interfaceC1162704ZyAl1;
        Intrinsics.checkNotNullParameter(c1148680ft9, "<this>");
        C268230AWk c268230AWk = IBattleAttachedInfo.Companion;
        if (c20881916go != null && (interfaceC1162704ZyAl1 = c20881916go.al1()) != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        LJI(c1148680ft9, LJ(c268230AWk, value));
    }

    public static final void LJI(C1148680ft9 c1148680ft9, IBattleAttachedInfo iBattleAttachedInfo) {
        String strategyLogId;
        Intrinsics.checkNotNullParameter(c1148680ft9, "<this>");
        if (iBattleAttachedInfo != null && (strategyLogId = iBattleAttachedInfo.getStrategyLogId()) != null && (!StringsKt__StringsKt.isBlank(strategyLogId))) {
            c1148680ft9.LIZ("request_id", strategyLogId);
        }
    }

    public static final IBattleAttachedInfo LJ(C268230AWk c268230AWk, String str) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(c268230AWk, "<this>");
        Object obj = null;
        if (str == null) {
            objCreateFailure = null;
        } else {
            try {
                objCreateFailure = (IBattleAttachedInfo) Json.getGson().fromJson(str, TypesJVMKt.getJavaType(Reflection.typeOf(IBattleAttachedInfo.class)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mo.iba", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (IBattleAttachedInfo) obj;
    }
}

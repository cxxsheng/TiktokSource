package X;

import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.16q9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20939816q9 {
    public static final IClientAttachedInfo LIZJ(ILinkerMessage iLinkerMessage) {
        ILinkerInviteContent invite;
        IClientAttachedInfo iClientAttachedInfoLIZIZ;
        if (iLinkerMessage == null || (invite = iLinkerMessage.getInvite()) == null || (iClientAttachedInfoLIZIZ = LIZIZ(invite)) == null) {
            return (IClientAttachedInfo) ((FlexModel) C21248617yr.LIZLLL(IClientAttachedInfo.class));
        }
        return iClientAttachedInfoLIZIZ;
    }

    public static final IClientAttachedInfo LIZ(ILinkMicBattleInviteMessage iLinkMicBattleInviteMessage) {
        try {
            String clientAttachedInfoStr = iLinkMicBattleInviteMessage.getClientAttachedInfoStr();
            if (clientAttachedInfoStr == null) {
                clientAttachedInfoStr = "";
            }
            return (IClientAttachedInfo) Json.getGson().fromJson(clientAttachedInfoStr, TypesJVMKt.getJavaType(Reflection.typeOf(IClientAttachedInfo.class)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mo.icl", "gcliatt1i", "java/lang/Exception", ProfileManager.VERSION);
            return (IClientAttachedInfo) ((FlexModel) C21248617yr.LIZLLL(IClientAttachedInfo.class));
        }
    }

    public static final IClientAttachedInfo LIZIZ(ILinkerInviteContent iLinkerInviteContent) {
        try {
            String clientAttachedInfoStr = iLinkerInviteContent.getClientAttachedInfoStr();
            if (clientAttachedInfoStr == null) {
                clientAttachedInfoStr = "";
            }
            return (IClientAttachedInfo) Json.getGson().fromJson(clientAttachedInfoStr, TypesJVMKt.getJavaType(Reflection.typeOf(IClientAttachedInfo.class)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mo.icl", "gcliatt1i", "java/lang/Exception", ProfileManager.VERSION);
            return (IClientAttachedInfo) ((FlexModel) C21248617yr.LIZLLL(IClientAttachedInfo.class));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0008  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.android.livesdk.link.model.IClientAttachedInfo LIZLLL(com.bytedance.android.livesdk.link.model.ILinkerReplyContent r4) {
        /*
            if (r4 == 0) goto L8
            java.lang.String r2 = r4.getClientAttachedInfoStr()     // Catch: java.lang.Exception -> L1f
            if (r2 != 0) goto La
        L8:
            java.lang.String r2 = ""
        La:
            com.google.gson.Gson r1 = com.bytedance.revenue.platform.api.serialize.Json.getGson()     // Catch: java.lang.Exception -> L1f
            java.lang.Class<com.bytedance.android.livesdk.link.model.IClientAttachedInfo> r0 = com.bytedance.android.livesdk.link.model.IClientAttachedInfo.class
            kotlin.reflect.KType r0 = kotlin.jvm.internal.Reflection.typeOf(r0)     // Catch: java.lang.Exception -> L1f
            java.lang.reflect.Type r0 = kotlin.reflect.TypesJVMKt.getJavaType(r0)     // Catch: java.lang.Exception -> L1f
            java.lang.Object r0 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L1f
            com.bytedance.android.livesdk.link.model.IClientAttachedInfo r0 = (com.bytedance.android.livesdk.link.model.IClientAttachedInfo) r0     // Catch: java.lang.Exception -> L1f
            return r0
        L1f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.rev.im.mo.icl"
            java.lang.String r0 = "gcliatt1i"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Class<com.bytedance.android.livesdk.link.model.IClientAttachedInfo> r0 = com.bytedance.android.livesdk.link.model.IClientAttachedInfo.class
            X.17yo r0 = X.C21248617yr.LIZLLL(r0)
            com.bytedance.tools.kcp.modelx.runtime.FlexModel r0 = (com.bytedance.tools.kcp.modelx.runtime.FlexModel) r0
            com.bytedance.android.livesdk.link.model.IClientAttachedInfo r0 = (com.bytedance.android.livesdk.link.model.IClientAttachedInfo) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20939816q9.LIZLLL(com.bytedance.android.livesdk.link.model.ILinkerReplyContent):com.bytedance.android.livesdk.link.model.IClientAttachedInfo");
    }

    public static final void LJ(C1148680ft9 c1148680ft9, IClientAttachedInfo iClientAttachedInfo) {
        Intrinsics.checkNotNullParameter(c1148680ft9, "<this>");
        if (iClientAttachedInfo == null) {
            return;
        }
        String pointTag = iClientAttachedInfo.getPointTag();
        if (pointTag != null && (!StringsKt__StringsKt.isBlank(pointTag))) {
            c1148680ft9.LIZ("source", pointTag);
        }
        String inviteMode = iClientAttachedInfo.getInviteMode();
        if (inviteMode != null && (!StringsKt__StringsKt.isBlank(inviteMode))) {
            c1148680ft9.LIZ("invite_mode", inviteMode);
        }
        String listNum = iClientAttachedInfo.getListNum();
        if (listNum != null && (!StringsKt__StringsKt.isBlank(listNum))) {
            c1148680ft9.LIZ("list_num", listNum);
        }
        String inviterConnectCnt = iClientAttachedInfo.getInviterConnectCnt();
        if (inviterConnectCnt != null && (!StringsKt__StringsKt.isBlank(inviterConnectCnt))) {
            c1148680ft9.LIZ("inviter_connect_cnt", inviterConnectCnt);
        }
        String inviterRoomStatus = iClientAttachedInfo.getInviterRoomStatus();
        if (inviterRoomStatus != null && (!StringsKt__StringsKt.isBlank(inviterRoomStatus))) {
            c1148680ft9.LIZ("inviter_room_status", inviterRoomStatus);
        }
        String imprId = iClientAttachedInfo.getImprId();
        if (imprId != null && (!StringsKt__StringsKt.isBlank(imprId))) {
            c1148680ft9.LIZ("request_id", imprId);
        }
    }
}

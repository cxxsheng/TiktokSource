package com.bytedance.android.live.room.api.follow;

import X.C1931907ak;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.INewProfileUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S1410000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class FollowUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Long l) {
        if (l != null) {
            if (l.longValue() == 2 || l.longValue() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZ(INewProfileUser user, Function1 callback) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[source: ");
        sb.append("ProfileFollowButtonView-profile");
        sb.append("]:: targetUid: ");
        sb.append(user.getBaseProfileInfo().getIdStr());
        sb.append(", room: ");
        sb.append((Object) null);
        ALogger.i("FollowUtil", StringBuilderCache.release(sb));
        if (user.getFollowInfo() != null && user.getFollowInfo().getFollowStatus() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[source: ");
            sb2.append("ProfileFollowButtonView-profile");
            sb2.append("]:: targetUser's followInfo success: ");
            sb2.append(user.getFollowInfo().getFollowStatus());
            ALogger.i("FollowUtil", StringBuilderCache.release(sb2));
            callback.invoke(Integer.valueOf((int) user.getFollowInfo().getFollowStatus()));
            return;
        }
        if (user.getFollowInfo() == null || (user.getFollowInfo() != null && user.getFollowInfo().getFollowStatus() == 0 && user.getFollowInfo().isInvalidFollowStatus())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[source: ");
            sb3.append("ProfileFollowButtonView-profile");
            sb3.append("]:: followInfo error");
            ALogger.i("FollowUtil", StringBuilderCache.release(sb3));
            C1931907ak c1931907ak = new C1931907ak();
            c1931907ak.LIZ = System.currentTimeMillis();
            ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).getFollowStatusFromIMDB(user.getBaseProfileInfo().getIdStr(), user.getBaseProfileInfo().getSecUid(), "ProfileFollowButtonView-profile", new ALambdaS2S1410000_22("ProfileFollowButtonView-profile", (String) c1931907ak, (C1931907ak) user, (INewProfileUser) null, (IRoom) true, (boolean) callback, (Function1<? super Integer, Unit>) 0));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[source: ");
        sb4.append("ProfileFollowButtonView-profile");
        sb4.append("]:: targetUser followInfo else success: 0");
        ALogger.i("FollowUtil", StringBuilderCache.release(sb4));
        callback.invoke(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ae, code lost:
    
        if (r0.isInvalidFollowStatus() != false) goto L25;
     */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(com.bytedance.android.live.base.model.user.IBaseUser r11, java.lang.String r12, com.bytedance.android.livesdkapi.depend.model.live.IRoom r13, boolean r14, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r15) {
        /*
            java.lang.String r0 = "source"
            r7 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "callback"
            r12 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r6 = "[source: "
            r2.append(r6)
            r2.append(r7)
            java.lang.String r0 = "]:: targetUid: "
            r2.append(r0)
            r1 = 0
            r9 = r11
            if (r9 == 0) goto L62
            java.lang.String r0 = r9.getIdString()
        L25:
            r2.append(r0)
            java.lang.String r0 = ", room: "
            r2.append(r0)
            r10 = r13
            if (r10 == 0) goto L38
            int r0 = r10.hashCode()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L38:
            r2.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r3 = "FollowUtil"
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            if (r9 != 0) goto L64
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            r1.append(r7)
            java.lang.String r0 = "]:: targetUser is null"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r12.invoke(r0)
            return
        L62:
            r0 = r1
            goto L25
        L64:
            boolean r0 = r9.isFollowing()
            if (r0 == 0) goto L86
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            r1.append(r7)
            java.lang.String r0 = "]:: targetUser is following"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r12.invoke(r0)
            return
        L86:
            com.bytedance.android.live.api.IFollowInfo r0 = r9.getFollowInfo()
            if (r0 == 0) goto Lb0
            com.bytedance.android.live.api.IFollowInfo r0 = r9.getFollowInfo()
            if (r0 == 0) goto Lec
            com.bytedance.android.live.api.IFollowInfo r0 = r9.getFollowInfo()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r4 = r0.getFollowStatus()
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 != 0) goto Lec
            com.bytedance.android.live.api.IFollowInfo r0 = r9.getFollowInfo()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isInvalidFollowStatus()
            if (r0 == 0) goto Lec
        Lb0:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            r1.append(r7)
            java.lang.String r0 = "]:: followInfo error"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            X.07ak r8 = new X.07ak
            r8.<init>()
            long r0 = java.lang.System.currentTimeMillis()
            r8.LIZ = r0
            java.lang.Class<com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness> r0 = com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness r2 = (com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness) r2
            java.lang.String r1 = r9.getIdString()
            java.lang.String r0 = r9.getSecUid()
            kotlin.jvm.internal.ALambdaS2S1410000_22 r6 = new kotlin.jvm.internal.ALambdaS2S1410000_22
            r13 = 1
            r11 = r14
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r2.getFollowStatusFromIMDB(r1, r0, r7, r6)
            return
        Lec:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            r1.append(r7)
            java.lang.String r0 = "]:: targetUser isn't following"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r12.invoke(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.api.follow.FollowUtil.LIZJ(com.bytedance.android.live.base.model.user.IBaseUser, java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.IRoom, boolean, kotlin.jvm.functions.Function1):void");
    }

    public static void LIZLLL(boolean z, boolean z2, long j, User user, String source, IRoom iRoom, Function1 callback) {
        String idString;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[source: ");
        sb.append(source);
        sb.append("]:: targetUid: ");
        Integer numValueOf = null;
        if (user != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        sb.append(idString);
        sb.append(", room: ");
        if (iRoom != null) {
            numValueOf = Integer.valueOf(iRoom.hashCode());
        }
        sb.append(numValueOf);
        ALogger.i("FollowUtil", StringBuilderCache.release(sb));
        if (user == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[source: ");
            sb2.append(source);
            sb2.append("]:: targetUser is null");
            ALogger.i("FollowUtil", StringBuilderCache.release(sb2));
            callback.invoke(Boolean.FALSE);
            return;
        }
        if (z) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[source: ");
            sb3.append(source);
            sb3.append("]:: targetUser is following");
            ALogger.i("FollowUtil", StringBuilderCache.release(sb3));
            callback.invoke(Boolean.TRUE);
            return;
        }
        if (j == 0 && z2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[source: ");
            sb4.append(source);
            sb4.append("]:: followInfo error");
            ALogger.i("FollowUtil", StringBuilderCache.release(sb4));
            C1931907ak c1931907ak = new C1931907ak();
            c1931907ak.LIZ = System.currentTimeMillis();
            ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).getFollowStatusFromIMDB(user.getIdString(), user.getSecUid(), source, new ALambdaS2S1410000_22(source, (String) c1931907ak, (C1931907ak) user, (IBaseUser) iRoom, (IRoom) true, (boolean) callback, (Function1<? super Boolean, Unit>) 2));
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[source: ");
        sb5.append(source);
        sb5.append("]:: targetUser isn't following");
        ALogger.i("FollowUtil", StringBuilderCache.release(sb5));
        callback.invoke(Boolean.FALSE);
    }
}

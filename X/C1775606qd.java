package X;

import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.livesdk.config.USER_INFO_SECRET_CALLBACK_ASSIGN_REDRESS_ENABLE;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06qd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1775606qd implements IRoomLifecycleObserver {
    public final AbstractC904960ZVj a;
    public final C1775706qe b;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "UserInfoSecretObserver";
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.06qe] */
    public C1775606qd(AbstractC904960ZVj roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
        this.b = new InterfaceC1460480o03() { // from class: X.06qe
            @Override // X.InterfaceC1460480o03
            public final boolean LIZ() {
                RoomAuthStatus roomAuthStatus;
                User user;
                UserAttr userAttr;
                IUserAttr userAttr2 = C1775806qf.LIZ().getCurrentUser().getUserAttr();
                if (userAttr2 != null) {
                    Room roomLJI = this.LIZ.a.LJI();
                    String ownerUserIdString = null;
                    if (roomLJI != null && roomLJI.getOwner() != null) {
                        if (!userAttr2.isAdmin()) {
                            DataCenter dataCenter = this.LIZ.a.LJI;
                            if (dataCenter != null && (user = (User) dataCenter.get("data_user_in_room", (String) null)) != null && (userAttr = user.getUserAttr()) != null && userAttr.isAdmin()) {
                                return false;
                            }
                            String currentUserIdStr = C1775806qf.LIZ().getCurrentUserIdStr();
                            Room roomLJI2 = this.LIZ.a.LJI();
                            if (roomLJI2 != null) {
                                ownerUserIdString = roomLJI2.getOwnerUserIdString();
                            }
                            if (Intrinsics.areEqual(currentUserIdStr, ownerUserIdString)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                }
                Room roomLJI3 = this.LIZ.a.LJI();
                if (roomLJI3 != null && (roomAuthStatus = roomLJI3.getRoomAuthStatus()) != null && !roomAuthStatus.isEnableUserCard()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1460480o03
            public final String LIZIZ(IBaseUser user) {
                Intrinsics.checkNotNullParameter(user, "user");
                String realNickName = user.getRealNickName();
                if (realNickName == null) {
                    return "";
                }
                return getProtectedName(realNickName, user.getIdString());
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
            
                if (kotlin.jvm.internal.Intrinsics.areEqual(r7, X.C1775806qf.LIZ().getCurrentUserIdStr()) == false) goto L28;
             */
            @Override // X.InterfaceC1460480o03
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String getProtectedName(java.lang.String r6, java.lang.String r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "realNickName"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "userId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    boolean r0 = android.text.TextUtils.isEmpty(r6)
                    if (r0 == 0) goto L13
                    java.lang.String r0 = ""
                    return r0
                L13:
                    X.06qd r0 = r5.LIZ
                    X.0ZVj r0 = r0.a
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.LJI()
                    r2 = 0
                    if (r0 == 0) goto L78
                    com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
                    r4 = 1
                    r3 = 0
                    if (r0 == 0) goto L78
                    X.06qd r0 = r5.LIZ
                    X.0ZVj r0 = r0.a
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.LJI()
                    if (r0 == 0) goto L79
                    java.lang.String r0 = r0.getOwnerUserIdString()
                L34:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
                    if (r0 != 0) goto L78
                    com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = X.C1775806qf.LIZ()
                    com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getCurrentUser()
                    com.bytedance.android.live.api.IUserAttr r0 = r0.getUserAttr()
                    if (r0 == 0) goto L7b
                    boolean r0 = r0.isAdmin()
                    if (r0 != 0) goto L78
                    com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = X.C1775806qf.LIZ()
                    java.lang.String r1 = r0.getCurrentUserIdStr()
                    X.06qd r0 = r5.LIZ
                    X.0ZVj r0 = r0.a
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.LJI()
                    if (r0 == 0) goto L64
                    java.lang.String r2 = r0.getOwnerUserIdString()
                L64:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                    if (r0 != 0) goto L78
                    com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = X.C1775806qf.LIZ()
                    java.lang.String r0 = r0.getCurrentUserIdStr()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
                    if (r0 == 0) goto L7b
                L78:
                    return r6
                L79:
                    r0 = r2
                    goto L34
                L7b:
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r1 = r6.substring(r3, r4)
                    java.lang.String r0 = "substring(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    r2.append(r1)
                    r0 = 2131866052(0x7f11b1c4, float:1.9366107E38)
                    java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
                    r2.append(r0)
                    java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1775706qe.getProtectedName(java.lang.String, java.lang.String):java.lang.String");
            }
        };
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room room, EnterExtra enterExtra) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
        if (roomAuthStatus != null && !roomAuthStatus.isEnableUserCard()) {
            C1775706qe userInfoSecretCallback = this.b;
            Intrinsics.checkNotNullParameter(userInfoSecretCallback, "userInfoSecretCallback");
            C1526605rZ.LIZ = userInfoSecretCallback;
        } else if (Intrinsics.areEqual(USER_INFO_SECRET_CALLBACK_ASSIGN_REDRESS_ENABLE.INSTANCE.getValue(), Boolean.TRUE)) {
            C1526605rZ.LIZ = null;
        }
        DataCenter dataCenter = this.a.LJI;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_user_info_callback", this.b);
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual(USER_INFO_SECRET_CALLBACK_ASSIGN_REDRESS_ENABLE.INSTANCE.getValue(), Boolean.TRUE)) {
            return;
        }
        C1526605rZ.LIZ = null;
    }
}

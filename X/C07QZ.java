package X;

import Y.AConsumerS109S0100000_22;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.07QZ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07QZ implements InterfaceC956770atc {
    public final RoomContext LIZ;
    public final boolean LIZIZ;
    public final InterfaceC1162204Zt<Long> LIZJ;
    public final InterfaceC1162204Zt<Long> LIZLLL;
    public final InterfaceC1162204Zt<Integer> LJ;
    public final InterfaceC1162204Zt<Boolean> LJFF;
    public final InterfaceC1702406ep<ViewModel> LJI;

    @Override // X.InterfaceC956770atc
    public final InterfaceC1162204Zt<Long> LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC956770atc
    public final InterfaceC1162204Zt<Integer> LIZLLL() {
        return this.LJ;
    }

    @Override // X.InterfaceC956770atc
    public final boolean LJFF() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC956770atc
    public final InterfaceC1162204Zt<Boolean> LJI() {
        return this.LJFF;
    }

    @Override // X.InterfaceC956770atc
    public final InterfaceC1162204Zt<Long> LJII() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC956770atc
    public final void userInfoAutoAntiDeterioration() {
        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).userInfoAutoAntiDeterioration();
    }

    @Override // X.InterfaceC956770atc
    public final boolean isRecording() {
        return ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).getRecordService().isRecording();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C07QZ(C1627510sLS dataContext) {
        this(0L, null);
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.LIZ = (RoomContext) dataContext;
    }

    @Override // X.InterfaceC956770atc
    public final void LIZJ(FragmentActivity fragmentActivity) {
        ILiveSdkProjectModeService iLiveSdkProjectModeService = (ILiveSdkProjectModeService) ServiceManager.getService(ILiveSdkProjectModeService.class);
        if (iLiveSdkProjectModeService != null) {
            iLiveSdkProjectModeService.showLiveDebugDialog(fragmentActivity);
        }
    }

    @Override // X.InterfaceC956770atc
    public final void LJIIJ(FragmentActivity fragmentActivity) {
        ILiveSdkProjectModeService iLiveSdkProjectModeService = (ILiveSdkProjectModeService) ServiceManager.getService(ILiveSdkProjectModeService.class);
        if (iLiveSdkProjectModeService != null) {
            iLiveSdkProjectModeService.showOrDismissProfileMockPanel(fragmentActivity);
        }
    }

    @Override // X.InterfaceC956770atc
    public final void LIZ(Context context, Throwable th) throws Resources.NotFoundException {
        ExceptionUtils.handleException(context, th, R.string.__res_0x7f11a3b8);
    }

    @Override // X.InterfaceC956770atc
    public final Disposable LJ(DataCenter dataCenter, String userId) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(userId, "userId");
        IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
        if (iRoomService != null) {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(userId);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            return iRoomService.inviteUserForGame(dataCenter, jLongValue);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006d A[PHI: r3
      0x006d: PHI (r3v5 com.bytedance.android.livesdk.chatroom.RoomContext) = (r3v4 com.bytedance.android.livesdk.chatroom.RoomContext), (r3v6 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:29:0x0060, B:31:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007e A[PHI: r4
      0x007e: PHI (r4v7 com.bytedance.android.livesdk.chatroom.RoomContext) = (r4v6 com.bytedance.android.livesdk.chatroom.RoomContext), (r4v8 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:24:0x004e, B:26:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008d A[PHI: r4
      0x008d: PHI (r4v5 com.bytedance.android.livesdk.chatroom.RoomContext) = (r4v4 com.bytedance.android.livesdk.chatroom.RoomContext), (r4v9 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:19:0x003c, B:21:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009c A[PHI: r4
      0x009c: PHI (r4v3 com.bytedance.android.livesdk.chatroom.RoomContext) = (r4v2 com.bytedance.android.livesdk.chatroom.RoomContext), (r4v10 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:14:0x002a, B:16:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ab A[PHI: r4
      0x00ab: PHI (r4v1 com.bytedance.android.livesdk.chatroom.RoomContext) = (r4v0 com.bytedance.android.livesdk.chatroom.RoomContext), (r4v11 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:9:0x0018, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C07QZ(long r6, com.bytedance.ies.sdk.widgets.DataCenter r8) {
        /*
            r5 = this;
            r5.<init>()
            com.bytedance.android.livesdk.chatroom.RoomContext r1 = r5.LIZ
            if (r1 != 0) goto L10
            X.04YG r0 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r1 = X.C04YG.LIZ(r6, r8)
        L10:
            r0 = 0
            if (r1 == 0) goto Lbb
            r1 = 0
        L14:
            r5.LIZIZ = r1
            com.bytedance.android.livesdk.chatroom.RoomContext r4 = r5.LIZ
            if (r4 != 0) goto Lab
            X.04YG r1 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r4 = X.C04YG.LIZ(r6, r8)
            if (r4 != 0) goto Lab
            r1 = r0
        L26:
            r5.LIZJ = r1
            com.bytedance.android.livesdk.chatroom.RoomContext r4 = r5.LIZ
            if (r4 != 0) goto L9c
            X.04YG r1 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r4 = X.C04YG.LIZ(r6, r8)
            if (r4 != 0) goto L9c
            r1 = r0
        L38:
            r5.LIZLLL = r1
            com.bytedance.android.livesdk.chatroom.RoomContext r4 = r5.LIZ
            if (r4 != 0) goto L8d
            X.04YG r1 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r4 = X.C04YG.LIZ(r6, r8)
            if (r4 != 0) goto L8d
            r1 = r0
        L4a:
            r5.LJ = r1
            com.bytedance.android.livesdk.chatroom.RoomContext r4 = r5.LIZ
            if (r4 != 0) goto L7e
            X.04YG r1 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r4 = X.C04YG.LIZ(r6, r8)
            if (r4 != 0) goto L7e
            r1 = r0
        L5c:
            r5.LJFF = r1
            com.bytedance.android.livesdk.chatroom.RoomContext r3 = r5.LIZ
            if (r3 != 0) goto L6d
            X.04YG r1 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r3 = X.C04YG.LIZ(r6, r8)
            if (r3 == 0) goto L7b
        L6d:
            X.0alE r2 = r3.z6
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext.z8
            r0 = 201(0xc9, float:2.82E-43)
            r0 = r1[r0]
            java.lang.Object r0 = r2.LIZ(r3, r0)
            X.06ep r0 = (X.InterfaceC1702406ep) r0
        L7b:
            r5.LJI = r0
            return
        L7e:
            X.0alE r3 = r4.a5
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext.z8
            r1 = 121(0x79, float:1.7E-43)
            r1 = r2[r1]
            java.lang.Object r1 = r3.LIZ(r4, r1)
            X.04Zt r1 = (X.InterfaceC1162204Zt) r1
            goto L5c
        L8d:
            X.0alE r3 = r4.T7
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext.z8
            r1 = 271(0x10f, float:3.8E-43)
            r1 = r2[r1]
            java.lang.Object r1 = r3.LIZ(r4, r1)
            X.04Zt r1 = (X.InterfaceC1162204Zt) r1
            goto L4a
        L9c:
            X.0alE r3 = r4.U7
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext.z8
            r1 = 272(0x110, float:3.81E-43)
            r1 = r2[r1]
            java.lang.Object r1 = r3.LIZ(r4, r1)
            X.04Zt r1 = (X.InterfaceC1162204Zt) r1
            goto L38
        Lab:
            X.0alE r3 = r4.V7
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext.z8
            r1 = 273(0x111, float:3.83E-43)
            r1 = r2[r1]
            java.lang.Object r1 = r3.LIZ(r4, r1)
            X.04Zt r1 = (X.InterfaceC1162204Zt) r1
            goto L26
        Lbb:
            r1 = 1
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07QZ.<init>(long, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }

    @Override // X.InterfaceC956770atc
    public final Disposable LJIIIIZZ(long j, boolean z, C956880atn c956880atn, AConsumerS109S0100000_22 aConsumerS109S0100000_22) {
        IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
        if (iRoomService != null) {
            return iRoomService.silenceAnonymousUser(j, z, c956880atn, aConsumerS109S0100000_22);
        }
        return null;
    }

    @Override // X.InterfaceC956770atc
    public final Dialog getEnsureKickOutDialog(Context context, long j, String anchorId, String userId, String str) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).getEnsureKickOutDialog(context, j, anchorId, userId, str);
    }

    @Override // X.InterfaceC956770atc
    public final Dialog LJIIIZ(FragmentActivity fragmentActivity, IRoom iRoom, IBaseUser user, boolean z, boolean z2, UserProfileEvent userProfileEvent, Bundle bundle) {
        Room room;
        User user2;
        IRoomService iRoomService;
        Intrinsics.checkNotNullParameter(user, "user");
        if (fragmentActivity == null || !(iRoom instanceof Room) || (room = (Room) iRoom) == null || !(user instanceof User) || (user2 = (User) user) == null || (iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class)) == null) {
            return null;
        }
        return iRoomService.getManageDialog(fragmentActivity, room, user2, z, z2, true, userProfileEvent, bundle, false);
    }
}

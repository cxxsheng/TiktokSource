package com.bytedance.android.livesdk.chatroom.backroom;

import X.InterfaceC274460AiX;
import X.InterfaceC276770AmG;
import X.InterfaceC276860AmP;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.backroom.utils.BackSourceConfigs;
import com.bytedance.android.livesdk.config.VS_ROOM_DRAWER_CONFIG;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.depend.live.StackContext;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveBackRoomStackManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(213));
    public static final ArrayList<InterfaceC276860AmP> LIZIZ;
    public static final ArrayList<InterfaceC276770AmG> LIZJ;

    public static Map LJ() {
        return (Map) LIZ.getValue();
    }

    static {
        ArrayList<InterfaceC276860AmP> arrayList = new ArrayList<>();
        LIZIZ = arrayList;
        ArrayList<InterfaceC276770AmG> arrayList2 = new ArrayList<>();
        LIZJ = arrayList2;
        LJFF(new InterfaceC276770AmG() { // from class: X.0AmH
            @Override // X.InterfaceC276770AmG
            public final boolean LIZ(Bundle targetInfo, Bundle bundle, StackContext context) {
                Intrinsics.checkNotNullParameter(targetInfo, "targetInfo");
                Intrinsics.checkNotNullParameter(context, "context");
                if (targetInfo.getLong("live.intent.extra.ITEM_ID") == 0) {
                    return true;
                }
                return false;
            }
        }, arrayList2);
        LJFF(new InterfaceC276770AmG() { // from class: X.0AmF
            @Override // X.InterfaceC276770AmG
            public final boolean LIZ(Bundle targetInfo, Bundle bundle, StackContext context) {
                Intrinsics.checkNotNullParameter(targetInfo, "targetInfo");
                Intrinsics.checkNotNullParameter(context, "context");
                if (bundle != null && bundle.getLong("live.intent.extra.ROOM_ID") == targetInfo.getLong("live.intent.extra.ROOM_ID")) {
                    if (!VS_ROOM_DRAWER_CONFIG.INSTANCE.getValue().getEnableCameraJumpBack()) {
                        return true;
                    }
                    if (bundle != null && bundle.getLong("live.intent.extra.EXTRA_VS_CAMERA_ID") == targetInfo.getLong("live.intent.extra.EXTRA_VS_CAMERA_ID")) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }, arrayList2);
        LJFF(new InterfaceC276770AmG() { // from class: X.0AmJ
            @Override // X.InterfaceC276770AmG
            public final boolean LIZ(Bundle targetInfo, Bundle bundle, StackContext context) {
                String strLIZ;
                Intrinsics.checkNotNullParameter(targetInfo, "targetInfo");
                Intrinsics.checkNotNullParameter(context, "context");
                Lazy lazy = BackSourceConfigs.LIZ;
                if (bundle != null) {
                    strLIZ = C272970Ag8.LIZ(bundle);
                } else {
                    strLIZ = null;
                }
                Lazy lazy2 = BackSourceConfigs.LIZ;
                if (!((List) lazy2.getValue()).contains("jump_source_all") && !CollectionsKt___CollectionsKt.contains((List) lazy2.getValue(), strLIZ)) {
                    return false;
                }
                return true;
            }
        }, arrayList2);
        LJFF(new InterfaceC276770AmG() { // from class: X.0AmE
            /* JADX WARN: Removed duplicated region for block: B:21:0x008b  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x009d A[ADDED_TO_REGION] */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00d8 A[PHI: r3 r4
              0x00d8: PHI (r3v5 java.lang.String) = (r3v2 java.lang.String), (r3v6 java.lang.String) binds: [B:20:0x0089, B:18:0x0083] A[DONT_GENERATE, DONT_INLINE]
              0x00d8: PHI (r4v4 android.os.Bundle) = (r4v2 android.os.Bundle), (r4v5 android.os.Bundle) binds: [B:20:0x0089, B:18:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC276770AmG
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(android.os.Bundle r12, android.os.Bundle r13, com.bytedance.android.livesdkapi.depend.live.StackContext r14) {
                /*
                    r11 = this;
                    java.lang.String r0 = "targetInfo"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.String r1 = "live.intent.extra.ITEM_TYPE"
                    int r0 = r12.getInt(r1)
                    java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
                    r10 = 3
                    java.lang.Object[] r7 = new java.lang.Object[r10]
                    r0 = 16
                    java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
                    r9 = 0
                    r7[r9] = r6
                    r0 = 15
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                    r4 = 1
                    r7[r4] = r5
                    r0 = 14
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                    r2 = 2
                    r7[r2] = r3
                    boolean r8 = X.C279740Ar3.LIZ(r8, r7)
                    r7 = 0
                    if (r13 == 0) goto Le7
                    int r0 = r13.getInt(r1)
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.Object[] r0 = new java.lang.Object[r10]
                    r0[r9] = r6
                    r0[r4] = r5
                    r0[r2] = r3
                    boolean r0 = X.C279740Ar3.LIZ(r1, r0)
                    java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
                L51:
                    android.os.Bundle r3 = com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt.getEnterLiveExtra(r12)
                    java.lang.String r0 = "enter_from_merge"
                    java.lang.String r2 = r12.getString(r0)
                    if (r2 != 0) goto L63
                    if (r3 == 0) goto Le4
                    java.lang.String r2 = r3.getString(r0)
                L63:
                    java.lang.String r6 = "enter_method"
                    java.lang.String r1 = r12.getString(r6)
                    if (r1 != 0) goto L71
                    if (r3 == 0) goto Le2
                    java.lang.String r1 = r3.getString(r6)
                L71:
                    if (r13 == 0) goto Ldf
                    android.os.Bundle r4 = com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt.getEnterLiveExtra(r13)
                    java.lang.String r3 = r13.getString(r0)
                    if (r3 != 0) goto L85
                    if (r4 == 0) goto Le0
                    java.lang.String r3 = r4.getString(r0)
                L83:
                    if (r13 == 0) goto Ld8
                L85:
                    java.lang.String r0 = r13.getString(r6)
                    if (r0 == 0) goto Ld8
                    r7 = r0
                L8c:
                    java.lang.String r0 = "vs_player_detail"
                    boolean r0 = android.text.TextUtils.equals(r3, r0)
                    if (r0 == 0) goto L9d
                    java.lang.String r0 = "vs_relevant_live_panel"
                    boolean r0 = android.text.TextUtils.equals(r7, r0)
                    if (r0 == 0) goto L9d
                L9c:
                    return r9
                L9d:
                    if (r8 == 0) goto Lb6
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                    if (r0 == 0) goto Lb6
                La7:
                    r9 = 1
                    kotlin.Lazy r0 = com.bytedance.android.livesdk.chatroom.backroom.LiveBackRoomStackManager.LIZ
                    int r0 = r14.getActivityHashCode()
                    X.0AiX r0 = com.bytedance.android.livesdk.chatroom.backroom.LiveBackRoomStackManager.LIZJ(r0)
                    r0.clear()
                    return r9
                Lb6:
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                    if (r0 == 0) goto Lc5
                    boolean r0 = r14.isPortrait()
                    if (r0 != 0) goto Lc5
                    goto La7
                Lc5:
                    if (r8 == 0) goto L9c
                    java.lang.String r0 = "live_end"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    if (r0 == 0) goto L9c
                    java.lang.String r0 = "live_cover"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L9c
                    goto La7
                Ld8:
                    if (r4 == 0) goto L8c
                    java.lang.String r7 = r4.getString(r6)
                    goto L8c
                Ldf:
                    r4 = r7
                Le0:
                    r3 = r7
                    goto L83
                Le2:
                    r1 = r7
                    goto L71
                Le4:
                    r2 = r7
                    goto L63
                Le7:
                    r5 = r7
                    goto L51
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C276750AmE.LIZ(android.os.Bundle, android.os.Bundle, com.bytedance.android.livesdkapi.depend.live.StackContext):boolean");
            }
        }, arrayList2);
        LJFF(new InterfaceC276770AmG() { // from class: X.0AmI
            @Override // X.InterfaceC276770AmG
            public final boolean LIZ(Bundle targetInfo, Bundle bundle, StackContext context) {
                boolean z;
                Bundle enterLiveExtra;
                Intrinsics.checkNotNullParameter(targetInfo, "targetInfo");
                Intrinsics.checkNotNullParameter(context, "context");
                if (bundle != null && (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle)) != null) {
                    z = enterLiveExtra.getBoolean("live.intent.extra.VIP_BACK_PRE_ROOM_ENABLE", true);
                } else {
                    z = true;
                }
                return true ^ z;
            }
        }, arrayList2);
        LJFF(new InterfaceC276860AmP() { // from class: X.0AmL
            @Override // X.InterfaceC276860AmP
            public final void LIZ(Bundle targetInfo, Bundle bundle, StackContext context) {
                String strLIZ;
                Bundle bundle2;
                Intrinsics.checkNotNullParameter(targetInfo, "targetInfo");
                Intrinsics.checkNotNullParameter(context, "context");
                Object objClone = null;
                if (bundle != null) {
                    strLIZ = C272970Ag8.LIZ(bundle);
                } else {
                    strLIZ = null;
                }
                if (TextUtils.equals("jump_source_live_challenge", strLIZ)) {
                    Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(targetInfo);
                    if (enterLiveExtra != null) {
                        objClone = enterLiveExtra.clone();
                    }
                    if (!(objClone instanceof Bundle) || (bundle2 = (Bundle) objClone) == null) {
                        bundle2 = new Bundle();
                    }
                    bundle2.putString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE", "live_challenge_live_detail");
                    bundle2.putLong("live.intent.extra.PRE_ROOM_ID", targetInfo.getLong("live.intent.extra.ROOM_ID"));
                    RoomBundleUtilsKt.putEnterLiveExtra(targetInfo, bundle2);
                    return;
                }
                Bundle enterLiveExtra2 = RoomBundleUtilsKt.getEnterLiveExtra(targetInfo);
                if (enterLiveExtra2 == null || !Intrinsics.areEqual("live_challenge_live_detail", enterLiveExtra2.getString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE"))) {
                    return;
                }
                enterLiveExtra2.remove("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE");
                enterLiveExtra2.remove("live.intent.extra.PRE_ROOM_ID");
            }
        }, arrayList);
        LJFF(new InterfaceC276860AmP() { // from class: X.0AmM
            @Override // X.InterfaceC276860AmP
            public final void LIZ(Bundle targetInfo, Bundle bundle, StackContext context) {
                Boolean boolValueOf;
                Bundle bundle2;
                Room room;
                OfficialChannelInfo officialChannelInfo;
                Intrinsics.checkNotNullParameter(targetInfo, "targetInfo");
                Intrinsics.checkNotNullParameter(context, "context");
                if (!C1689906co.LIZ().booleanValue()) {
                    return;
                }
                Bundle bundleBinderData = LiveBundleOptUtils.getBundleBinderData(bundle, "live.intent.extra.ENTER_LIVE_EXTRA");
                Object objClone = null;
                if (bundleBinderData != null) {
                    boolValueOf = Boolean.valueOf(bundleBinderData.getBoolean("live.intent.extra.OPEN_SHOW_LIST_PAGE"));
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(targetInfo);
                    if (enterLiveExtra != null) {
                        objClone = enterLiveExtra.clone();
                    }
                    if (!(objClone instanceof Bundle) || (bundle2 = (Bundle) objClone) == null) {
                        bundle2 = new Bundle();
                    }
                    bundle2.putString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE", "MicRoomShowList");
                    bundle2.putLong("live.intent.extra.PRE_ROOM_ID", targetInfo.getLong("live.intent.extra.ROOM_ID"));
                    IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class);
                    if (iMiddlewareMicRoomService != null && iMiddlewareMicRoomService.isMicRoom(context.getRoom()) && (room = context.getRoom()) != null && (officialChannelInfo = room.officialChannelInfo) != null) {
                        long j = officialChannelInfo.backupRoomId;
                        ALogger.i("MicRoomShowList", "MicRoomJumpShowListTransform-MicRoomShowList");
                        bundle2.putLong("live.intent.extra.PRE_ROOM_ID_BACKUP", j);
                    }
                    RoomBundleUtilsKt.putEnterLiveExtra(targetInfo, bundle2);
                    return;
                }
                Bundle enterLiveExtra2 = RoomBundleUtilsKt.getEnterLiveExtra(targetInfo);
                if (enterLiveExtra2 == null || !Intrinsics.areEqual("MicRoomShowList", enterLiveExtra2.getString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE"))) {
                    return;
                }
                enterLiveExtra2.remove("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE");
                enterLiveExtra2.remove("live.intent.extra.PRE_ROOM_ID");
                enterLiveExtra2.remove("live.intent.extra.PRE_ROOM_ID_BACKUP");
            }
        }, arrayList);
        LJFF(new InterfaceC276860AmP() { // from class: X.0AmN
            @Override // X.InterfaceC276860AmP
            public final void LIZ(Bundle targetInfo, Bundle bundle, StackContext context) {
                Room room;
                OfficialChannelInfo officialChannelInfo;
                User user;
                ImageModel avatarThumb;
                Intrinsics.checkNotNullParameter(targetInfo, "targetInfo");
                Intrinsics.checkNotNullParameter(context, "context");
                IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class);
                if (iMiddlewareMicRoomService != null && iMiddlewareMicRoomService.isMicRoom(context.getRoom()) && (room = context.getRoom()) != null && (officialChannelInfo = room.officialChannelInfo) != null && (user = officialChannelInfo.channelUser) != null && (avatarThumb = user.getAvatarThumb()) != null) {
                    targetInfo.putParcelable("pre_room_user_avatar", avatarThumb);
                }
            }
        }, arrayList);
        LJFF(new InterfaceC276860AmP() { // from class: X.0AmO
            @Override // X.InterfaceC276860AmP
            public final void LIZ(Bundle targetInfo, Bundle bundle, StackContext context) {
                Intrinsics.checkNotNullParameter(targetInfo, "targetInfo");
                Intrinsics.checkNotNullParameter(context, "context");
                targetInfo.remove("ren_qi_bao_sec_buyer_id");
                if (bundle != null) {
                    bundle.remove("ren_qi_bao_sec_buyer_id");
                }
            }
        }, arrayList);
        LJFF(new InterfaceC276860AmP() { // from class: X.0AmK
            @Override // X.InterfaceC276860AmP
            public final void LIZ(Bundle targetInfo, Bundle bundle, StackContext context) {
                Intrinsics.checkNotNullParameter(targetInfo, "targetInfo");
                Intrinsics.checkNotNullParameter(context, "context");
                targetInfo.remove("dou_plus_sec_buyer_id");
                if (bundle != null) {
                    bundle.remove("dou_plus_sec_buyer_id");
                }
            }
        }, arrayList);
    }

    public static InterfaceC274460AiX LIZLLL(Activity activity) {
        int iHashCode;
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        return LIZJ(iHashCode);
    }

    public static void LIZ(Activity activity) {
        Set setEntrySet;
        if (activity != null && (setEntrySet = LJ().entrySet()) != null) {
            Iterator it = setEntrySet.iterator();
            while (it.hasNext()) {
                if (((Number) ((Map.Entry) it.next()).getKey()).intValue() != activity.hashCode()) {
                    it.remove();
                }
            }
        }
    }

    public static void LIZIZ(Activity activity) {
        if (activity != null && activity.isFinishing()) {
            LJ().remove(Integer.valueOf(activity.hashCode()));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroyBackRoomStack for ");
        sb.append(activity);
        sb.append(", remaining cnt: ");
        sb.append(LJ().size());
        ALogger.d("LiveBackRoomStack", StringBuilderCache.release(sb));
    }

    public static InterfaceC274460AiX LIZJ(int i) {
        InterfaceC274460AiX liveBackRoomStack = (InterfaceC274460AiX) LJ().get(Integer.valueOf(i));
        if (liveBackRoomStack == null) {
            liveBackRoomStack = new LiveBackRoomStack(LIZJ, LIZIZ);
        }
        if (LJ().get(Integer.valueOf(i)) == null) {
            LJ().put(Integer.valueOf(i), liveBackRoomStack);
        }
        return liveBackRoomStack;
    }

    public static void LJFF(Object obj, ArrayList arrayList) {
        if (!arrayList.contains(obj)) {
            arrayList.add(obj);
        }
    }
}

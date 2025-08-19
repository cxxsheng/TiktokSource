package com.bytedance.android.livesdk.chatroom;

import X.C1621630sBy;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.user.api.IUserServiceV2;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveRoomPermission {
    public static final LiveRoomPermission LJII;
    public static final LiveRoomPermission LJIIIIZZ;
    public static final LiveRoomPermission LJIIIZ;
    public static final LiveRoomPermission LJIIJ;
    public static final LiveRoomPermission LJIIJJI;
    public static final LiveRoomPermission LJIIL;
    public static final LiveRoomPermission LJIILIIL;
    public static final LiveRoomPermission LJIILJJIL;
    public static final LiveRoomPermission LJIILL;
    public static final LiveRoomPermission LJIILLIIL;
    public static final LiveRoomPermission LJIIZILJ;
    public static final LiveRoomPermission LJIJ;
    public static final LiveRoomPermission LJIJI;
    public static final LiveRoomPermission LJIJJ;
    public static final LiveRoomPermission LJIJJLI;
    public static final LiveRoomPermission LJIL;
    public static final LiveRoomPermission LJJ;
    public static final LiveRoomPermission LJJI;
    public static final LiveRoomPermission LJJIFFI;
    public static final LiveRoomPermission LJJII;
    public static final List<LiveRoomPermission> LJJIII;
    public static final List<LiveRoomPermission> LJJIIJ;
    public final int LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public final int LIZLLL;
    public boolean LJ;
    public String LJFF;
    public long LJI;

    public static final class Companion {
        @JvmStatic
        public static boolean LIZJ() {
            boolean z;
            IMiddlewareUserCenter iMiddlewareUserCenterUser;
            IUserAttr userUserAttr;
            List<Integer> adminPrivileges;
            boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (userUserAttr = iMiddlewareUserCenterUser.getUserUserAttr()) != null && (adminPrivileges = userUserAttr.getAdminPrivileges()) != null && adminPrivileges.contains(Integer.valueOf(LiveRoomPermission.LJJI.LIZ))) {
                z = true;
            } else {
                z = false;
            }
            if (zIsAdmin && z) {
                return true;
            }
            return false;
        }

        public static LiveRoomPermission LIZ(int i) {
            Object next;
            Iterator<T> it = LiveRoomPermission.LJJIII.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((LiveRoomPermission) next).LIZ == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            return (LiveRoomPermission) next;
        }

        public static boolean LIZLLL(List permissions) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (!permissions.contains(LiveRoomPermission.LJIIJ) && !permissions.contains(LiveRoomPermission.LJII) && !permissions.contains(LiveRoomPermission.LJIIIIZZ)) {
                return false;
            }
            return true;
        }

        public static List LIZIZ(int i, List list) {
            if (list == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            List<LiveRoomPermission> list2 = LiveRoomPermission.LJJIII;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                LiveRoomPermission liveRoomPermission = (LiveRoomPermission) obj;
                if (list.contains(Integer.valueOf(liveRoomPermission.LIZ)) && (i < 0 || i == liveRoomPermission.LIZLLL)) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
    }

    static {
        IRoom roomFromStaticRoomContext;
        IRoom roomFromStaticRoomContext2;
        IRoomAuthStatus roomAuthStatus;
        LiveRoomPermission liveRoomPermission = new LiveRoomPermission(5, "禁言", null, 0, 252);
        LJII = liveRoomPermission;
        LiveRoomPermission liveRoomPermission2 = new LiveRoomPermission(6, "拉黑", null, 0, 252);
        LJIIIIZZ = liveRoomPermission2;
        LiveRoomPermission liveRoomPermission3 = new LiveRoomPermission(11, "发弹幕", null, 0, 252);
        LJIIIZ = liveRoomPermission3;
        LiveRoomPermission liveRoomPermission4 = new LiveRoomPermission(4, "设置屏蔽词", null, 0, 252);
        LJIIJ = liveRoomPermission4;
        LiveRoomPermission liveRoomPermission5 = new LiveRoomPermission(7, "操作连线嘉宾", null, 0, 252);
        LJIIJJI = liveRoomPermission5;
        LiveRoomPermission liveRoomPermission6 = new LiveRoomPermission(2, "提词", "直播中能向你发送消息，仅你可见", 1, 232);
        LJIIL = liveRoomPermission6;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118e05);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f118e04);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        LiveRoomPermission liveRoomPermission7 = new LiveRoomPermission(12, strLJJIII, strLJJIII2, 1, 232);
        LiveRoomPermission liveRoomPermission8 = new LiveRoomPermission(9, "心愿单控制", "直播中能帮你创建、修改心愿单内容", 1, 224);
        LJIILIIL = liveRoomPermission8;
        LiveRoomPermission liveRoomPermission9 = new LiveRoomPermission(8, "礼物投票控制", "直播中能帮你创建、结束礼物投票", 1, 224);
        LJIILJJIL = liveRoomPermission9;
        LiveRoomPermission liveRoomPermission10 = new LiveRoomPermission(10, "小插件控制", "直播中能帮你开启、关闭小插件", 1, 224);
        LJIILL = liveRoomPermission10;
        LiveRoomPermission liveRoomPermission11 = new LiveRoomPermission(14, "嘉宾大作战控制", "直播中能帮你开启、修改、结束嘉宾大作战", 3, 224);
        LJIILLIIL = liveRoomPermission11;
        LiveRoomPermission liveRoomPermission12 = new LiveRoomPermission(15, "多人团战控制", "直播中能帮你开启、修改、结束多人团战", 3, 224);
        LJIIZILJ = liveRoomPermission12;
        LiveRoomPermission liveRoomPermission13 = new LiveRoomPermission(16, "跨房玩法控制", "直播中能帮你开启、修改、结束跨房玩法", 3, 224);
        LJIJ = liveRoomPermission13;
        LiveRoomPermission liveRoomPermission14 = new LiveRoomPermission(17, "你点我唱控制", "直播中能帮你开启、结束你点我唱", 3, 224);
        LJIJI = liveRoomPermission14;
        LiveRoomPermission liveRoomPermission15 = new LiveRoomPermission(19, "观众连线玩法控制", "直播中能帮你开启、控制和关闭连线玩法", 2, 224);
        LJIJJ = liveRoomPermission15;
        LiveRoomPermission liveRoomPermission16 = new LiveRoomPermission(20, "设置房间主咖", "直播中能帮你将嘉宾设置为房间主咖", 2, 224);
        LJIJJLI = liveRoomPermission16;
        LiveRoomPermission liveRoomPermission17 = new LiveRoomPermission(21, "设置麦位名称", "直播中能帮你开启、关闭和编辑麦位名称", 2, 224);
        LJIL = liveRoomPermission17;
        LiveRoomPermission liveRoomPermission18 = new LiveRoomPermission(22, "置顶评论", "管理员可对评论进行置顶，帮你控场", 1, 224);
        LJJ = liveRoomPermission18;
        LiveRoomPermission liveRoomPermission19 = new LiveRoomPermission(23, "开始录屏", "管理员录屏", 1, 224);
        LJJI = liveRoomPermission19;
        LiveRoomPermission liveRoomPermission20 = new LiveRoomPermission(13, "发弹幕", "可通过管理员弹幕进行直播控场", 1, 224);
        LJJIFFI = liveRoomPermission20;
        LiveRoomPermission liveRoomPermission21 = new LiveRoomPermission(18, "管理共创直播", "管理员可发起共创直播并邀请、管理嘉宾", 1, 224);
        LJJII = liveRoomPermission21;
        List<LiveRoomPermission> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(liveRoomPermission, liveRoomPermission2, liveRoomPermission3, liveRoomPermission4, liveRoomPermission5, liveRoomPermission21, liveRoomPermission18, liveRoomPermission20, liveRoomPermission6, liveRoomPermission8, liveRoomPermission9, liveRoomPermission7, liveRoomPermission10, liveRoomPermission15, liveRoomPermission16, liveRoomPermission17, liveRoomPermission11, liveRoomPermission14, liveRoomPermission13, liveRoomPermission12, liveRoomPermission19);
        LJJIII = listMutableListOf;
        List<LiveRoomPermission> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listMutableListOf);
        IUserServiceV2 iUserServiceV2 = (IUserServiceV2) ServiceManager.getService(IUserServiceV2.class);
        if (iUserServiceV2 == null || (roomFromStaticRoomContext2 = iUserServiceV2.getRoomFromStaticRoomContext()) == null || (roomAuthStatus = roomFromStaticRoomContext2.getRoomAuthStatus()) == null || 1 != roomAuthStatus.enableAdminPinComment()) {
            mutableList.remove(liveRoomPermission7);
        }
        if (!Intrinsics.areEqual(new SettingKey<Boolean>() { // from class: X.07AW
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue(), Boolean.TRUE)) {
            mutableList.remove(liveRoomPermission20);
        } else {
            mutableList.remove(liveRoomPermission3);
        }
        IUserServiceV2 iUserServiceV22 = (IUserServiceV2) ServiceManager.getService(IUserServiceV2.class);
        if (iUserServiceV22 != null && (roomFromStaticRoomContext = iUserServiceV22.getRoomFromStaticRoomContext()) != null && roomFromStaticRoomContext.isMediaRoom()) {
            mutableList.remove(liveRoomPermission5);
        }
        LJJIIJ = mutableList;
    }

    public LiveRoomPermission(int i, String str, String str2, int i2, int i3) {
        str2 = (i3 & 4) != 0 ? "" : str2;
        i2 = (i3 & 16) != 0 ? 0 : i2;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i2;
        this.LJ = false;
        this.LJFF = null;
        this.LJI = 0L;
    }
}

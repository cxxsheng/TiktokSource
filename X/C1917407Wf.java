package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1917407Wf {
    public static final C1917507Wg LIZ;
    public static final boolean LIZIZ;
    public static final List<Integer> LIZJ;
    public static final List<Integer> LIZLLL;
    public static final C1917607Wh LJ;
    public static final Boolean LJFF;

    static {
        C1917707Wi c1917707Wi = new SettingKey<C1917507Wg>() { // from class: X.07Wi
            {
                new C1917507Wg();
                new C1917507Wg();
            }
        };
        C1917507Wg value = c1917707Wi.getValue();
        LIZ = value;
        LIZIZ = c1917707Wi.getValue().LJII();
        List<Integer> listLIZ = value.LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZJ = listLIZ;
        List<Integer> listLIZLLL = value.LIZLLL();
        if (listLIZLLL == null) {
            listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZLLL = listLIZLLL;
        LJ = C1799406uT.LIZ.getValue();
        LJFF = new SettingKey<Boolean>() { // from class: X.07Wj
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
    }

    public static boolean LIZLLL(User user) {
        IMiddlewareBaseInteractService iMiddlewareBaseInteractService;
        if (user == null || user.isMysteryMan() || (((iMiddlewareBaseInteractService = (IMiddlewareBaseInteractService) ServiceManager.getService(IInteractService.class)) != null && iMiddlewareBaseInteractService.isAnonymousUser(user.getUserId())) || user.isAnonymous)) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(MiddlewareRoomContext roomContext) {
        long jLongValue;
        boolean z;
        InterfaceC1702406ep<Long> interfaceC1702406epMl;
        Long value;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        boolean zBooleanValue = roomContext.isAnchor().getValue().booleanValue();
        boolean zIsEnableAnchorChannel = roomContext.getRoom().getValue().getRoomAuthStatus().isEnableAnchorChannel();
        boolean zIsEnableRoomChannel = roomContext.getRoom().getValue().getRoomAuthStatus().isEnableRoomChannel();
        InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
        if (interfaceC1583400rCJLJ != null && (interfaceC1702406epMl = interfaceC1583400rCJLJ.ml()) != null && (value = interfaceC1702406epMl.getValue()) != null) {
            jLongValue = value.longValue();
        } else {
            jLongValue = 0;
        }
        C1917607Wh c1917607Wh = LJ;
        if (jLongValue >= c1917607Wh.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZIZ = c1917607Wh.LIZIZ();
        List<Integer> listLIZ = c1917607Wh.LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean zLIZJ = LIZJ(listLIZ);
        if (zLIZIZ && zBooleanValue && zIsEnableRoomChannel && zIsEnableAnchorChannel && z && !zLIZJ) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(List list) {
        if ((list.contains(1) && C1673506aA.LJFF().LJIJJLI(ToolbarButton.COMMERCE)) || ((list.contains(2) && C1673506aA.LJFF().LJIJJLI(ToolbarButton.TRANSFORM_WIDGET)) || ((list.contains(3) && C1673506aA.LJFF().LJIJJLI(ToolbarButton.MINI_APP)) || ((list.contains(4) && C1673506aA.LJFF().LJIJJLI(ToolbarButton.WELFARE)) || ((list.contains(5) && C1673506aA.LJFF().LJIJJLI(ToolbarButton.GAME_PROMOTE)) || ((list.contains(6) && C1673506aA.LJFF().LJIJJLI(ToolbarButton.LITTLE_GAME)) || ((list.contains(7) && C1673506aA.LJFF().LJIJJLI(ToolbarButton.GROUP_PURCHASE)) || (list.contains(8) && C1673506aA.LJFF().LJIJJLI(ToolbarButton.TICKET_SALE_ANCHOR))))))))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.bytedance.android.live.base.model.user.IBaseUser r12) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1917407Wf.LIZIZ(com.bytedance.android.live.base.model.user.IBaseUser):boolean");
    }
}

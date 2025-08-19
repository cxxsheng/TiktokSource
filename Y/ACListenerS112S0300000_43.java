package Y;

import X.AnonymousClass1780;
import X.C1486800ogV;
import X.C15979067i;
import X.C1639270seQ;
import X.C177E;
import X.C20901916k2;
import X.C20903816kL;
import X.C20962016tj;
import X.C210184176t;
import X.C210200177j;
import X.C210203177m;
import X.C21073517Ry;
import X.C21155417jp;
import X.C21164117lE;
import X.C21165817lV;
import X.C21165917lW;
import X.C21167817lp;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20941316qO;
import X.InterfaceC20961816th;
import X.InterfaceC21179317ng;
import X.InterfaceC824070WEg;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorPkLaunchDialogNew;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public class ACListenerS112S0300000_43 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void onClick$1(ACListenerS112S0300000_43 aCListenerS112S0300000_43, DialogInterface dialogInterface, int i) {
        MultiAnchorPkLaunchDialogNew.showSwitchPlayModeDialog$lambda$13((MultiAnchorPkLaunchDialogNew) aCListenerS112S0300000_43.l0, (PlayMode) aCListenerS112S0300000_43.l1, (PlayMode) aCListenerS112S0300000_43.l2, dialogInterface, i);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS112S0300000_43 aCListenerS112S0300000_43, DialogInterface dialogInterface, int i) {
        ((Function0) ((Ref.ObjectRef) aCListenerS112S0300000_43.l0).element).invoke();
        ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S((Context) aCListenerS112S0300000_43.l1, ((C21073517Ry) aCListenerS112S0300000_43.l2).LIZ);
    }

    public static final void onClick$2(ACListenerS112S0300000_43 aCListenerS112S0300000_43, DialogInterface dialogInterface, int i) {
        Ref.LongRef longRef = (Ref.LongRef) aCListenerS112S0300000_43.l0;
        C21165817lV c21165817lV = (C21165817lV) aCListenerS112S0300000_43.l1;
        Map map = (Map) aCListenerS112S0300000_43.l2;
        C21155417jp.LJIIJJI(0L, "livesdk_recharge_recharge_safe_remind_popup_isee_click", false);
        long jCurrentTimeMillis = System.currentTimeMillis() - longRef.element;
        longRef.element = jCurrentTimeMillis;
        C21155417jp.LJIIJJI(jCurrentTimeMillis / 1000, "livesdk_recharge_recharge_safe_remind_popup_duration", true);
        c21165817lV.e.LJIIJJI = (String) map.get("two_factory_auth_verify_info");
        C21164117lE.LIZ(c21165817lV.e);
        dialogInterface.dismiss();
    }

    public static final void onClick$8(ACListenerS112S0300000_43 aCListenerS112S0300000_43, DialogInterface dialogInterface, int i) {
        C21165917lW c21165917lW = (C21165917lW) aCListenerS112S0300000_43.l0;
        InterfaceC21179317ng interfaceC21179317ng = (InterfaceC21179317ng) aCListenerS112S0300000_43.l1;
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aCListenerS112S0300000_43.l2;
        C21167817lp c21167817lp = interfaceC21179317ng.getOrder().LIZIZ;
        boolean z = booleanRef.element;
        c21165917lW.getClass();
        C21165917lW.LIZJ(c21167817lp, false, z);
        dialogInterface.dismiss();
        interfaceC21179317ng.Ng(null);
    }

    public static final void onClick$3(ACListenerS112S0300000_43 aCListenerS112S0300000_43, DialogInterface dialog, int i) {
        IRoom room;
        long jLIZJ;
        InterfaceC20941316qO interfaceC20941316qO = (InterfaceC20941316qO) aCListenerS112S0300000_43.l0;
        C177E c177e = (C177E) aCListenerS112S0300000_43.l1;
        IBattleRival iBattleRival = (IBattleRival) aCListenerS112S0300000_43.l2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        if (!interfaceC20941316qO.LJFF().isEmpty()) {
            IBaseUser iBaseUser = interfaceC20941316qO.LJFF().get(0);
            InterfaceC20961816th interfaceC20961816thH2 = c177e.h2();
            if (room != null && interfaceC20961816thH2 != null) {
                int iI2 = c177e.i2();
                C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ != null) {
                    jLIZJ = c20903816kLLJIIIZ.LIZJ();
                } else {
                    jLIZJ = 0;
                }
                interfaceC20961816thH2.LJFF(new C20962016tj(jLIZJ, iBaseUser.getLiveRoomId(), iI2, C1639270seQ.LIZ(iBaseUser), iBaseUser.getSecUid(), "cancel_for_invite", "", 1), null);
            }
        }
        c177e.a.LIZIZ(c177e.l, iBattleRival);
        dialog.dismiss();
    }

    public static final void onClick$4(ACListenerS112S0300000_43 aCListenerS112S0300000_43, DialogInterface dialog, int i) {
        IRoom room;
        long jLIZJ;
        InterfaceC20941316qO interfaceC20941316qO = (InterfaceC20941316qO) aCListenerS112S0300000_43.l0;
        C177E c177e = (C177E) aCListenerS112S0300000_43.l1;
        IBattleRival iBattleRival = (IBattleRival) aCListenerS112S0300000_43.l2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        for (IBaseUser iBaseUser : interfaceC20941316qO.LLILII()) {
            InterfaceC20961816th interfaceC20961816thH2 = c177e.h2();
            if (room != null && interfaceC20961816thH2 != null) {
                int iI2 = c177e.i2();
                C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ != null) {
                    jLIZJ = c20903816kLLJIIIZ.LIZJ();
                } else {
                    jLIZJ = 0;
                }
                interfaceC20961816thH2.LJFF(new C20962016tj(jLIZJ, iBaseUser.getLiveRoomId(), iI2, C1639270seQ.LIZ(iBaseUser), iBaseUser.getSecUid(), "cancel_for_apply", "", 0), null);
            }
        }
        c177e.a.LIZ(c177e.l, iBattleRival);
        dialog.dismiss();
    }

    public static final void onClick$5(ACListenerS112S0300000_43 aCListenerS112S0300000_43, DialogInterface dialog, int i) {
        IRoom room;
        long jLIZJ;
        InterfaceC20941316qO interfaceC20941316qO = (InterfaceC20941316qO) aCListenerS112S0300000_43.l0;
        C210203177m c210203177m = (C210203177m) aCListenerS112S0300000_43.l1;
        IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo = (IRivalsSearchAnchorInfo) aCListenerS112S0300000_43.l2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        if (!interfaceC20941316qO.LJFF().isEmpty()) {
            IBaseUser iBaseUser = interfaceC20941316qO.LJFF().get(0);
            InterfaceC20961816th interfaceC20961816thH2 = c210203177m.h2();
            if (room != null && interfaceC20961816thH2 != null) {
                int iI2 = c210203177m.i2();
                C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ != null) {
                    jLIZJ = c20903816kLLJIIIZ.LIZJ();
                } else {
                    jLIZJ = 0;
                }
                interfaceC20961816thH2.LJFF(new C20962016tj(jLIZJ, iBaseUser.getLiveRoomId(), iI2, C1639270seQ.LIZ(iBaseUser), iBaseUser.getSecUid(), "cancel_for_invite", "", 1), null);
            }
        }
        c210203177m.a.N6(c210203177m.f4394m, iRivalsSearchAnchorInfo);
        dialog.dismiss();
    }

    public static final void onClick$6(ACListenerS112S0300000_43 aCListenerS112S0300000_43, DialogInterface dialog, int i) {
        IRoom room;
        long jLIZJ;
        C210200177j c210200177j = (C210200177j) aCListenerS112S0300000_43.l0;
        IRoom iRoom = (IRoom) aCListenerS112S0300000_43.l1;
        IRivalExtraInfo iRivalExtraInfo = (IRivalExtraInfo) aCListenerS112S0300000_43.l2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        String str = null;
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        for (IBaseUser iBaseUser : c210200177j.e.getLinkUserCenter().LLILII()) {
            if (room != null) {
                InterfaceC20961816th interfaceC20961816thB9 = c210200177j.e.B9();
                C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ != null) {
                    jLIZJ = c20903816kLLJIIIZ.LIZJ();
                } else {
                    jLIZJ = 0;
                }
                interfaceC20961816thB9.LJFF(new C20962016tj(jLIZJ, iBaseUser.getLiveRoomId(), 7, C1639270seQ.LIZ(iBaseUser), iBaseUser.getSecUid(), "cancel_for_apply", "", 0), null);
            }
        }
        AnonymousClass1780 anonymousClass1780 = c210200177j.j;
        int i2 = c210200177j.d;
        int i3 = c210200177j.i;
        C210184176t c210184176t = c210200177j.f;
        if (c210184176t != null) {
            str = c210184176t.LJI;
        }
        anonymousClass1780.Ir(iRoom, i2, iRivalExtraInfo, i3, str);
        dialog.dismiss();
    }

    public static final void onClick$7(ACListenerS112S0300000_43 aCListenerS112S0300000_43, DialogInterface dialog, int i) {
        IRoom room;
        long jLIZJ;
        InterfaceC20941316qO interfaceC20941316qO = (InterfaceC20941316qO) aCListenerS112S0300000_43.l0;
        C210203177m c210203177m = (C210203177m) aCListenerS112S0300000_43.l1;
        IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo = (IRivalsSearchAnchorInfo) aCListenerS112S0300000_43.l2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        for (IBaseUser iBaseUser : interfaceC20941316qO.LLILII()) {
            InterfaceC20961816th interfaceC20961816thH2 = c210203177m.h2();
            if (room != null && interfaceC20961816thH2 != null) {
                int iI2 = c210203177m.i2();
                C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
                if (c20903816kLLJIIIZ != null) {
                    jLIZJ = c20903816kLLJIIIZ.LIZJ();
                } else {
                    jLIZJ = 0;
                }
                interfaceC20961816thH2.LJFF(new C20962016tj(jLIZJ, iBaseUser.getLiveRoomId(), iI2, C1639270seQ.LIZ(iBaseUser), iBaseUser.getSecUid(), "cancel_for_apply", "", 0), null);
            }
        }
        c210203177m.a.K7(c210203177m.f4394m, iRivalsSearchAnchorInfo, c210203177m.v);
        dialog.dismiss();
    }

    public ACListenerS112S0300000_43(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    public ACListenerS112S0300000_43(C210200177j c210200177j, IRoom iRoom, IRivalExtraInfo iRivalExtraInfo, int i, int i2) {
        this.$t = i2;
        this.l0 = c210200177j;
        this.l1 = iRoom;
        this.l2 = iRivalExtraInfo;
    }
}

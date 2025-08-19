package Y;

import X.AbstractC1587520rIx;
import X.C1578100r3l;
import X.C1586890rHw;
import X.C1588470rKU;
import X.C1588480rKV;
import X.C1596190rWw;
import X.C1636530sa0;
import X.C1636540sa1;
import X.C1640310sg6;
import X.C1641450shw;
import X.C1641460shx;
import X.C1641510si2;
import X.C17NQ;
import X.C1GQ6;
import X.C21206317s2;
import X.C21236917wy;
import X.C284160AyB;
import X.C670730QCm;
import X.C926190a6I;
import X.InterfaceC1585630rFu;
import X.InterfaceC1588880rL9;
import X.InterfaceC1628430sMw;
import X.InterfaceC1634610sWu;
import X.InterfaceC1641620siD;
import X.InterfaceC1702406ep;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public class AObjectS199S0200000_32 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$1(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        return ((LiveToolbarWidget) aObjectS199S0200000_32.l0).lambda$onLoad$0((C1GQ6) aObjectS199S0200000_32.l1, (DelegateWidgetLoadTaskScheduler) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$3(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        ((C1636530sa0) aObjectS199S0200000_32.l0).Kg((IMessage) aObjectS199S0200000_32.l1, "receive vaActivityInteractive Message");
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        ((C1636530sa0) aObjectS199S0200000_32.l0).Kg((IMessage) aObjectS199S0200000_32.l1, "receive vsInteractive Message");
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        ((C1636530sa0) aObjectS199S0200000_32.l0).Kg((IMessage) aObjectS199S0200000_32.l1, "receive inRoomBanner Message");
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        ((C1636540sa1) aObjectS199S0200000_32.l0).Kg((IMessage) aObjectS199S0200000_32.l1, "receive vaActivityInteractive Message");
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        ((C1636540sa1) aObjectS199S0200000_32.l0).Kg((IMessage) aObjectS199S0200000_32.l1, "receive vsInteractive Message");
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        ((C1636540sa1) aObjectS199S0200000_32.l0).Kg((IMessage) aObjectS199S0200000_32.l1, "receive inRoomBanner Message");
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        Class cls = (Class) aObjectS199S0200000_32.l0;
        Function0 function0 = (Function0) aObjectS199S0200000_32.l1;
        InterfaceC1634610sWu use = (InterfaceC1634610sWu) obj;
        Intrinsics.checkNotNullParameter(use, "$this$use");
        use.mL0().Ka(cls, function0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        C926190a6I c926190a6I = (C926190a6I) aObjectS199S0200000_32.l0;
        C670730QCm c670730QCm = (C670730QCm) aObjectS199S0200000_32.l1;
        InterfaceC1628430sMw it = (InterfaceC1628430sMw) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZJ(c926190a6I, c670730QCm);
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        C1641450shw c1641450shw = (C1641450shw) aObjectS199S0200000_32.l0;
        C1641460shx c1641460shx = (C1641460shx) aObjectS199S0200000_32.l1;
        C17NQ createKmpAnnieXCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createKmpAnnieXCardOrNull, "$this$createKmpAnnieXCardOrNull");
        createKmpAnnieXCardOrNull.LJ(new AObjectS199S0200000_32(c1641450shw, c1641460shx, 14));
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        C1641510si2 c1641510si2;
        C1641450shw c1641450shw = (C1641450shw) aObjectS199S0200000_32.l0;
        C1641460shx c1641460shx = (C1641460shx) aObjectS199S0200000_32.l1;
        if (c1641450shw.c != null && c1641460shx != null && (c1641510si2 = c1641460shx.LJFF) != null) {
            c1641510si2.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        final TextMessageWidget textMessageWidget = (TextMessageWidget) aObjectS199S0200000_32.l0;
        C1GQ6 c1gq6 = (C1GQ6) aObjectS199S0200000_32.l1;
        textMessageWidget.getClass();
        ((DelegateWidgetLoadTaskScheduler) obj).scheduleP0WidgetLoadTask(c1gq6, new IWidgetVisibilityControl() { // from class: X.0r0l
            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetInVisible() {
                UIUtils.setViewVisibility(textMessageWidget.contentView, 4);
            }

            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetVisible() {
                UIUtils.setViewVisibility(textMessageWidget.contentView, 0);
            }
        });
        return null;
    }

    public static final Object invoke$14(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        C1641450shw c1641450shw = (C1641450shw) aObjectS199S0200000_32.l0;
        final C1641460shx c1641460shx = (C1641460shx) aObjectS199S0200000_32.l1;
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS199S0200000_32(c1641450shw, c1641460shx, 15));
        componentLifecycle.LIZJ(new Function3() { // from class: X.0si1
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                C1641510si2 c1641510si2 = c1641460shx.LJFF;
                if (c1641510si2 != null) {
                    c1641510si2.LIZ();
                }
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        long jLongValue;
        C21206317s2 c21206317s2 = (C21206317s2) aObjectS199S0200000_32.l0;
        Long l = (Long) aObjectS199S0200000_32.l1;
        C1640310sg6 c1640310sg6 = C1640310sg6.LIZ;
        String userId = c21206317s2.LIZJ();
        long jLIZIZ = c21206317s2.LIZIZ();
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObjectLJIIJ = C1640310sg6.LJIIJ(null, null, true);
        Long lValueOf = Long.valueOf(jLIZIZ);
        c1640310sg6.getClass();
        JSONObject jSONObjectLJIIJJI = C1640310sg6.LJIIJJI(lValueOf, null);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C1640310sg6.LJIJI("meta_id", Long.valueOf(jLongValue), jSONObjectLJIIJJI);
        C1640310sg6.LJIILL("ttlive_privilege_ack_entrance_status_all", jSONObjectLJIIJ, null, jSONObjectLJIIJJI);
        return Unit.INSTANCE;
    }

    public static final Object invoke$11(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        long jLongValue;
        C21206317s2 c21206317s2 = (C21206317s2) aObjectS199S0200000_32.l0;
        Long l = (Long) aObjectS199S0200000_32.l1;
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        C1640310sg6 c1640310sg6 = C1640310sg6.LIZ;
        String userId = c21206317s2.LIZJ();
        long jLIZIZ = c21206317s2.LIZIZ();
        String strLIZ = C284160AyB.LIZ(t2);
        if (strLIZ == null) {
            strLIZ = "";
        }
        int iLIZ = C21236917wy.LIZ(t2);
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObjectLJIIJ = C1640310sg6.LJIIJ(Integer.valueOf(iLIZ), strLIZ, false);
        JSONObject jSONObjectLJIILIIL = C1640310sg6.LJIILIIL(null);
        Long lValueOf = Long.valueOf(jLIZIZ);
        c1640310sg6.getClass();
        JSONObject jSONObjectLJIIJJI = C1640310sg6.LJIIJJI(lValueOf, null);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        C1640310sg6.LJIJI("meta_id", Long.valueOf(jLongValue), jSONObjectLJIIJJI);
        C1640310sg6.LJIILL("ttlive_privilege_ack_entrance_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, jSONObjectLJIIJJI);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS199S0200000_32 aObjectS199S0200000_32, Object obj) {
        InterfaceC1585630rFu value;
        InterfaceC1588880rL9 interfaceC1588880rL9LLJI;
        C1588480rKV c1588480rKVLLJJI;
        AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) aObjectS199S0200000_32.l0;
        IImageModel iImageModel = (IImageModel) aObjectS199S0200000_32.l1;
        C1586890rHw c1586890rHw = (C1586890rHw) obj;
        IBaseUser iBaseUserLJJIFFI = abstractC1587520rIx.LJJIFFI();
        abstractC1587520rIx.LJJIIZI();
        c1586890rHw.LIZIZ(C1596190rWw.LJII(iBaseUserLJJIFFI, null, false, abstractC1587520rIx.LJ));
        c1586890rHw.LIZIZ(C1596190rWw.LJFF(" "));
        c1586890rHw.LIZIZ(C1596190rWw.LIZIZ(iImageModel, ITextPieceImage.ScaleType.DEFAULT, Integer.valueOf(R.drawable.__res_0x7f080fa5)));
        int i = C1588470rKU.LIZ;
        int iLJIJI = abstractC1587520rIx.LJIJI();
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epLIZ = C1578100r3l.LIZ(null);
        if (interfaceC1702406epLIZ != null && (value = interfaceC1702406epLIZ.getValue()) != null && (interfaceC1588880rL9LLJI = value.LLJI()) != null) {
            if (C1588470rKU.LJ()) {
                c1588480rKVLLJJI = interfaceC1588880rL9LLJI.LLJJ();
            } else {
                c1588480rKVLLJJI = interfaceC1588880rL9LLJI.LLJJI();
            }
            c1588480rKVLLJJI.getClass();
        }
        c1586890rHw.LIZIZ(C1596190rWw.LJ(iLJIJI, "："));
        return c1586890rHw;
    }

    public AObjectS199S0200000_32(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}

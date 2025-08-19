package X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.EcomInfo;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aq5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954580aq5 implements InterfaceC955240ar9 {
    public final InterfaceC953360ao7 LIZ;
    public final InterfaceC953690aoe LIZIZ;
    public final Fragment LIZJ;
    public final FrameLayout LIZLLL;
    public InterfaceC956240asl LJ;
    public C956230ask LJFF;
    public boolean LJI;
    public boolean LJII;

    @Override // X.InterfaceC955240ar9
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
    }

    @Override // X.InterfaceC955240ar9
    public final void LJII(Object obj) {
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZJ() {
        LIZ();
    }

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.DSLShopComponent.INSTANCE;
    }

    public final void LIZ() {
        C2323751Fqs c2323751Fqs;
        IRoomContextService iRoomContextService;
        InterfaceC1603630riw roomDslService;
        InterfaceC1702406ep<InterfaceC956410at2> interfaceC1702406epIa;
        InterfaceC956410at2 value;
        FrameLayout frameLayout = this.LIZLLL;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        C956230ask c956230ask = this.LJFF;
        if (c956230ask != null && (c2323751Fqs = c956230ask.LIZ) != null && (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) != null && (roomDslService = iRoomContextService.getRoomDslService(null, 0L)) != null && (interfaceC1702406epIa = roomDslService.Ia()) != null && (value = interfaceC1702406epIa.getValue()) != null) {
            value.LIZLLL(c2323751Fqs, this.LJ);
        }
        this.LJFF = null;
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        LIZ();
        LIZLLL(newUser);
    }

    public C954580aq5(InterfaceC953360ao7 hostBehavior) {
        FrameLayout frameLayout;
        View view;
        Intrinsics.checkNotNullParameter(hostBehavior, "hostBehavior");
        this.LIZ = hostBehavior;
        this.LIZIZ = hostBehavior.LIZ();
        this.LIZJ = hostBehavior.LIZLLL();
        Fragment fragmentLIZLLL = hostBehavior.LIZLLL();
        if (fragmentLIZLLL != null && (view = fragmentLIZLLL.getView()) != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r8i);
        } else {
            frameLayout = null;
        }
        this.LIZLLL = frameLayout;
        if (frameLayout != null) {
            UtilityKotlinExtentionsKt.LJIL(frameLayout);
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        InterfaceC956240asl interfaceC956240asl;
        Intrinsics.checkNotNullParameter(user, "user");
        this.LJI = true;
        if (this.LJII && (interfaceC956240asl = this.LJ) != null) {
            interfaceC956240asl.LIZIZ(C2323691Fqm.LIZIZ, true);
        }
        EcomInfo ecomInfo = user.ecomInfo;
        if (ecomInfo != null) {
            this.LIZ.LIZ().pl1(ecomInfo.getEcomType(), "live_personal_button");
        }
        this.LIZ.LIZIZ().bi(TrackArea.BottomOperatingArea, "shop");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0119  */
    /* JADX WARN: Type inference failed for: r0v33, types: [android.view.View] */
    @Override // X.InterfaceC955240ar9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.live.base.model.user.NewProfileUser r20) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C954580aq5.LIZLLL(com.bytedance.android.live.base.model.user.NewProfileUser):void");
    }
}

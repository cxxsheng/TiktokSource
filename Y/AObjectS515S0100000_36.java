package Y;

import X.C1832920xgl;
import X.C1832960xgp;
import X.C1858800yMV;
import X.C1858810yMW;
import X.C1858820yMX;
import X.C1859020yMr;
import X.C1859830yOA;
import X.C1859930yOK;
import X.C1859940yOL;
import X.C1861990yRe;
import X.C1864330yVQ;
import X.C1865790yXm;
import X.C1867460yaT;
import X.C20433614qh;
import X.InterfaceC1237800iCt;
import android.os.Message;
import androidx.viewpager2.widget.ViewPager2;
import com.aweme.im.platform.host.basic.performance.wrapper.TriggerTypeStub;
import com.aweme.im.platform.host.basic.performance.wrapper.WorkTypeStub;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultMessageTabFlavorService;
import com.ss.android.ugc.aweme.im.consult.IMConsultMsgManager;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEnterLimitFragment;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupSettingsMenuResponse;
import com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager;
import com.ss.android.ugc.aweme.im.sdk.csbbox.CSBBoxHelper;
import com.ss.android.ugc.aweme.im.sdk.csbbox.ICSBBoxApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessionheader.multtab.MultiTabIndicatorUI;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.TitleBarUI;
import com.ss.android.ugc.aweme.im.sdk.providedservices.BusinessSessionProxyManager;
import com.ss.android.ugc.aweme.im.service.IMGuideToMayaServiceImpl;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message2.viewpager.IMTopViewIndicator2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AObjectS515S0100000_36 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$7(AObjectS515S0100000_36 aObjectS515S0100000_36) {
        return Integer.valueOf(super/*android.widget.FrameLayout*/.getChildCount());
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    public static final Object invoke$5(AObjectS515S0100000_36 aObjectS515S0100000_36) {
        return PlatformAbility.LIZIZ.getBizSessionLegou().LJIIZILJ((Message) aObjectS515S0100000_36.l0);
    }

    public static final Object invoke$6(AObjectS515S0100000_36 aObjectS515S0100000_36) {
        C1867460yaT c1867460yaT = (C1867460yaT) aObjectS515S0100000_36.l0;
        c1867460yaT.LJJLI();
        c1867460yaT.LJJJJZI();
        return null;
    }

    public static final Object invoke$8(AObjectS515S0100000_36 aObjectS515S0100000_36) {
        return ((C1858820yMX) aObjectS515S0100000_36.l0).a.LJJIIJ();
    }

    public static final Object invoke$9(AObjectS515S0100000_36 aObjectS515S0100000_36) {
        return ((C1859020yMr) aObjectS515S0100000_36.l0).y.LJJIIJ();
    }

    public static final Object invoke$1(AObjectS515S0100000_36 aObjectS515S0100000_36) {
        GroupSettingsMenuResponse value;
        String strLJJLIIJ;
        C1832920xgl c1832920xgl = ((GroupEnterLimitFragment) aObjectS515S0100000_36.l0).l;
        if (c1832920xgl == null || (value = c1832920xgl.b.getValue()) == null || (strLJJLIIJ = value.LJJLIIJ()) == null) {
            return "{}";
        }
        return strLJJLIIJ;
    }

    public static final Object invoke$3(AObjectS515S0100000_36 aObjectS515S0100000_36) {
        IMTopViewIndicator2 mPagerIndicator = ((MultiTabIndicatorUI) aObjectS515S0100000_36.l0).getMPagerIndicator();
        if (mPagerIndicator != null) {
            ViewPager2 viewPager2 = mPagerIndicator.e;
            if (viewPager2 != null) {
                viewPager2.setCurrentItem(0);
            }
            mPagerIndicator.i = 0;
            mPagerIndicator.LIZ(0.0f, 0, 1);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS515S0100000_36 aObjectS515S0100000_36) {
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset ");
        sb.append(((C1832960xgp) aObjectS515S0100000_36.l0).LJ());
        sb.append("'s value to default: ");
        sb.append(((C1832960xgp) aObjectS515S0100000_36.l0).LIZIZ());
        sb.append(" due to menu becomes invisible");
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS515S0100000_36 aObjectS515S0100000_36) {
        C1864330yVQ c1864330yVQ;
        C1864330yVQ c1864330yVQ2 = ((TitleBarUI) aObjectS515S0100000_36.l0).getPopupWindowHelper().e;
        if (c1864330yVQ2 != null && c1864330yVQ2.isShowing() && (c1864330yVQ = ((TitleBarUI) aObjectS515S0100000_36.l0).getPopupWindowHelper().e) != null) {
            c1864330yVQ.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS515S0100000_36 aObjectS515S0100000_36) {
        Class clsLIZJ;
        C1859830yOA c1859830yOA = (C1859830yOA) aObjectS515S0100000_36.l0;
        c1859830yOA.getClass();
        C1859940yOL.LIZ().getClass();
        BusinessBoxType businessBoxType = C1859930yOK.LIZJ;
        C20433614qh.LIZIZ(businessBoxType).U(c1859830yOA);
        ICSBBoxApi iCSBBoxApi = CSBBoxHelper.LIZ;
        if (!IMCSBBoxExp.isEnable()) {
            IMLog2.LJIIJ(IMModuleTag.CSBBox, "clear csb box unread count", null);
            C1865790yXm.LJIJ(0);
            C1861990yRe.LJFF().LJIIIIZZ(0);
        } else {
            C1859940yOL.LIZ().getClass();
            C20433614qh.LIZIZ(businessBoxType).u2();
        }
        DefaultFlavorService.LIZIZ().isImReduction();
        DefaultMessageTabFlavorService.LJIJI().LJIIIIZZ();
        IMConsultMsgManager.LIZIZ();
        C1858810yMW observer = c1859830yOA.p;
        Intrinsics.checkNotNullParameter(observer, "observer");
        IMConsultMsgManager.LIZJ = observer;
        C1858800yMV observer2 = c1859830yOA.q;
        Intrinsics.checkNotNullParameter(observer2, "observer");
        IMConsultMsgManager.LIZLLL = observer2;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getLego().LJ(new InterfaceC1237800iCt() { // from class: X.0vdd
            @Override // X.InterfaceC1237800iCt
            public final void run() {
                IMConsultMsgManager.LIZJ();
            }

            @Override // X.InterfaceC1237800iCt
            public final TriggerTypeStub triggerType() {
                return TriggerTypeStub.TASK_BOOT_FINISH;
            }

            @Override // X.InterfaceC1237800iCt
            public final WorkTypeStub type() {
                return WorkTypeStub.BOOT_FINISH;
            }

            @Override // X.InterfaceC1237800iCt
            public final int targetProcess() {
                PlatformAbility.LIZIZ.getLego().LIZJ();
                return 233832311;
            }
        });
        SessionCacheManager.LIZ.getClass();
        platformAbility.getAwemeNotice().LJII();
        if (platformAbility.getFlowBiz().LIZ() && (clsLIZJ = platformAbility.getBizSession().LIZJ()) != null) {
            BusinessSessionProxyManager.INSTANCE.load(0, clsLIZJ);
        }
        if (ABImGlobalPlaneExp.LJ(-1)) {
            platformAbility.getGlobalPlane().preload();
        }
        IMGuideToMayaServiceImpl.LJFF().LIZJ();
        return null;
    }

    public AObjectS515S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}

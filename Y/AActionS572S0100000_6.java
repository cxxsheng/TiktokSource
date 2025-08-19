package Y;

import X.C0BTM;
import X.C20991116yQ;
import X.C210024170p;
import X.C294190BYg;
import X.C294970BaW;
import X.C316640CMp;
import X.InterfaceC299550Bhu;
import X.InterfaceC912590ZkM;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.liveinteract.linkpanel.vm.AdminInviteAndApplyViewModel;
import com.bytedance.android.live.livelink.guestlink.timer.GuestLinkCountDownManager;
import com.bytedance.android.live.service.ProfileOuterContext;
import com.bytedance.android.live.service.prerequest.PreRequestManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.antiaddiction.view.CountdownTextView;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabGuideManager;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public class AActionS572S0100000_6 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
        }
    }

    public static final void run$8(AActionS572S0100000_6 aActionS572S0100000_6) {
        ((LiveDialog) aActionS572S0100000_6.l0).dismiss();
    }

    public static final void run$1(AActionS572S0100000_6 aActionS572S0100000_6) {
        ((C0BTM) aActionS572S0100000_6.l0).k.clear();
    }

    public static final void run$11(AActionS572S0100000_6 aActionS572S0100000_6) {
        C294970BaW c294970BaW = (C294970BaW) aActionS572S0100000_6.l0;
        c294970BaW.b.removeMessageListener(c294970BaW);
    }

    public static final void run$3(AActionS572S0100000_6 aActionS572S0100000_6) {
        Function0 function0 = (Function0) ((Ref.ObjectRef) aActionS572S0100000_6.l0).element;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void run$6(AActionS572S0100000_6 aActionS572S0100000_6) {
        Function0<Unit> function0 = ((CountdownTextView) aActionS572S0100000_6.l0).f;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void run$9(AActionS572S0100000_6 aActionS572S0100000_6) {
        Function0<Unit> function0 = ((com.ss.android.ugc.aweme.feed.ui.CountdownTextView) aActionS572S0100000_6.l0).f;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void run$5(AActionS572S0100000_6 aActionS572S0100000_6) {
        Disposable disposable = ((C294190BYg) aActionS572S0100000_6.l0).LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        C294190BYg c294190BYg = (C294190BYg) aActionS572S0100000_6.l0;
        c294190BYg.LIZLLL = null;
        c294190BYg.LJ.clear();
    }

    public static final void run$0(AActionS572S0100000_6 aActionS572S0100000_6) {
        ((AdminInviteAndApplyViewModel) aActionS572S0100000_6.l0).e.clear();
        Disposable disposable = ((AdminInviteAndApplyViewModel) aActionS572S0100000_6.l0).c;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        Disposable disposable2 = ((AdminInviteAndApplyViewModel) aActionS572S0100000_6.l0).d;
        if (disposable2 != null && !disposable2.isDisposed()) {
            disposable2.dispose();
        }
    }

    public static final void run$10(AActionS572S0100000_6 aActionS572S0100000_6) {
        C316640CMp c316640CMp = (C316640CMp) aActionS572S0100000_6.l0;
        C20991116yQ c20991116yQ = c316640CMp.p;
        if (c20991116yQ != null) {
            c20991116yQ.LIZLLL(1, c316640CMp.r);
            if (C210024170p.LIZ.getValue().booleanValue()) {
                c316640CMp.p.LIZLLL(7, c316640CMp.r);
            }
        }
    }

    public static final void run$2(AActionS572S0100000_6 aActionS572S0100000_6) {
        ALogger.i("GuestLinkCountDownManager", "onStartTimer onComplete");
        Set<InterfaceC299550Bhu> set = ((GuestLinkCountDownManager) aActionS572S0100000_6.l0).LIZLLL;
        if (set != null) {
            Iterator<InterfaceC299550Bhu> it = set.iterator();
            while (it.hasNext()) {
                it.next().onCountDownEnd();
            }
        }
        ((GuestLinkCountDownManager) aActionS572S0100000_6.l0).release();
    }

    public static final void run$7(AActionS572S0100000_6 aActionS572S0100000_6) {
        LiveInnerTabGuideManager liveInnerTabGuideManager = (LiveInnerTabGuideManager) aActionS572S0100000_6.l0;
        IMessageManager iMessageManager = liveInnerTabGuideManager.n;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(liveInnerTabGuideManager.f6329m);
        }
        IMessageManager iMessageManager2 = liveInnerTabGuideManager.n;
        if (iMessageManager2 != null) {
            iMessageManager2.stopMessage(false);
        }
        IMessageManager iMessageManager3 = liveInnerTabGuideManager.n;
        if (iMessageManager3 != null) {
            iMessageManager3.release();
        }
        liveInnerTabGuideManager.n = null;
        ((LiveInnerTabGuideManager) aActionS572S0100000_6.l0).getClass();
        LiveInnerTabGuideManager.fl1();
        ((LiveInnerTabGuideManager) aActionS572S0100000_6.l0).o.clear();
    }

    public static final void run$4(AActionS572S0100000_6 aActionS572S0100000_6) {
        InterfaceC912590ZkM featureManager;
        ProfileOuterContext profileOuterContext = (ProfileOuterContext) aActionS572S0100000_6.l0;
        PreRequestManager preRequestManager = (PreRequestManager) profileOuterContext.c.getValue();
        preRequestManager.LIZIZ.clear();
        ((LinkedHashMap) preRequestManager.LIZJ).clear();
        ((HashMap) preRequestManager.LIZLLL).clear();
        ((HashMap) preRequestManager.LJ).clear();
        ((ArrayList) preRequestManager.LJI).clear();
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIIJ(preRequestManager.LJFF);
        }
        preRequestManager.LJFF = null;
        profileOuterContext.g = 0;
        profileOuterContext.h = 0;
        ((ProfileOuterContext) aActionS572S0100000_6.l0).d.clear();
    }

    public AActionS572S0100000_6(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}

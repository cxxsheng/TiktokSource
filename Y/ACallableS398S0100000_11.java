package Y;

import X.AbstractC484000Irj;
import X.AbstractRunnableC484800It1;
import X.C0J1U;
import X.C484670Iso;
import X.C485060ItR;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.IAppContextCreator;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.unisus.unicorn.LoadScriptSample;
import com.minigame.merge.miniapp.game.directplay.MiniGameView;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ACallableS398S0100000_11 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        return AppContextManager.LIZJ((IAppContextCreator) aCallableS398S0100000_11.l0);
    }

    public static final Object call$1(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        return AppContextManager.LIZJ((IAppContextCreator) aCallableS398S0100000_11.l0);
    }

    public static final Object call$11(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        C0J1U c0j1u = (C0J1U) aCallableS398S0100000_11.l0;
        c0j1u.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(c0j1u);
        C485060ItR c485060ItR = ((C0J1U) aCallableS398S0100000_11.l0).d;
        if (c485060ItR != null) {
            c485060ItR.LIZ.onPause();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$13(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        C485060ItR c485060ItR = ((C0J1U) aCallableS398S0100000_11.l0).d;
        if (c485060ItR != null) {
            c485060ItR.LIZ.LIZIZ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$14(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        C485060ItR c485060ItR = ((C0J1U) aCallableS398S0100000_11.l0).d;
        if (c485060ItR != null) {
            c485060ItR.LIZ.LIZJ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$2(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("start_type", Integer.valueOf(((AbstractC484000Irj) aCallableS398S0100000_11.l0).mIsActivityRecreate ? 1 : 0));
        return extraBuilder.build();
    }

    public static final Object call$3(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        JSONObject jSONObject = new JSONObject();
        ((TMGRuntime) aCallableS398S0100000_11.l0).getClass();
        return jSONObject.put("file_path", "tmg-core.js");
    }

    public static final Object call$4(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        JSONObject jSONObject = new JSONObject();
        ((TMGRuntime) aCallableS398S0100000_11.l0).getClass();
        return jSONObject.put("file_path", "tmg-core.js");
    }

    public static final Object call$5(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("file_path", ((LoadScriptSample) aCallableS398S0100000_11.l0).path);
        return extraBuilder.build();
    }

    public static final Object call$7(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        MiniGameView miniGameView = ((MiniGameViewService) ((C484670Iso) aCallableS398S0100000_11.l0).getService(MiniGameViewService.class)).getMiniGameView();
        UIUtils.removeParentView(miniGameView);
        miniGameView.setBackgroundColor(0);
        return miniGameView;
    }

    public static final Object call$10(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        InnerInteractAppView innerInteractAppView;
        C0J1U c0j1u = (C0J1U) aCallableS398S0100000_11.l0;
        if (c0j1u.a != null && (innerInteractAppView = c0j1u.c) != null) {
            UIUtils.removeParentView(innerInteractAppView);
        }
        C0J1U c0j1u2 = (C0J1U) aCallableS398S0100000_11.l0;
        c0j1u2.d = null;
        if (c0j1u2.a != null) {
            AppContextManager.finishAppContext(c0j1u2.W3(), 1);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        MpTimeLineReporterService.ExtraBuilder extraBuilder = new MpTimeLineReporterService.ExtraBuilder();
        extraBuilder.kv("task_name", ((AbstractRunnableC484800It1) aCallableS398S0100000_11.l0).a);
        extraBuilder.kv("tag", Integer.valueOf(((AbstractRunnableC484800It1) aCallableS398S0100000_11.l0).b));
        return extraBuilder.build();
    }

    public static final Object call$8(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("InteractGameXProcessActivity", "onActivityResult");
        }
        C485060ItR c485060ItR = ((C0J1U) aCallableS398S0100000_11.l0).d;
        if (c485060ItR != null) {
            c485060ItR.LIZ.getClass();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$9(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("InteractGameXProcessActivity", "onBackPressed");
        }
        C485060ItR c485060ItR = ((C0J1U) aCallableS398S0100000_11.l0).d;
        if (c485060ItR != null) {
            c485060ItR.onBackPressed();
            return Boolean.TRUE;
        }
        return null;
    }

    public static final Object call$12(ACallableS398S0100000_11 aCallableS398S0100000_11) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("InteractGameXProcessActivity", "appcontext:resume", "unique:", ((C0J1U) aCallableS398S0100000_11.l0).W3().getUniqueId());
        }
        C0J1U c0j1u = (C0J1U) aCallableS398S0100000_11.l0;
        if (c0j1u.b != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(c0j1u)) {
            C0J1U c0j1u2 = (C0J1U) aCallableS398S0100000_11.l0;
            UIUtils.setActivityOrientation(c0j1u2, c0j1u2.b);
        }
        C485060ItR c485060ItR = ((C0J1U) aCallableS398S0100000_11.l0).d;
        if (c485060ItR != null) {
            c485060ItR.LIZ.onResume();
            return Unit.INSTANCE;
        }
        return null;
    }

    public ACallableS398S0100000_11(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS398S0100000_11(C0J1U c0j1u, int i, int i2, Intent intent, int i3) {
        this.$t = i3;
        this.l0 = c0j1u;
    }
}

package Y;

import X.C0LMC;
import X.C0LML;
import X.C1349790l7W;
import X.C1351240l9r;
import X.C1740710vI2;
import X.InterfaceC545810LMa;
import android.view.View;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomWatchLaterBtnModule;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.recall.RecallCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.system.SystemState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.WatchLaterInfoStruct;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class AObserverS243S0100000_13 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
        }
    }

    public AObserverS243S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObserverS243S0100000_13 aObserverS243S0100000_13, Object obj) {
        ((C1351240l9r) aObserverS243S0100000_13.l0).l.setEnabled(((Boolean) obj).booleanValue());
    }

    public static final void onChanged$1(AObserverS243S0100000_13 aObserverS243S0100000_13, Object obj) {
        ((C1351240l9r) aObserverS243S0100000_13.l0).l.setEnabled(((Boolean) obj).booleanValue());
    }

    public static final void onChanged$10(AObserverS243S0100000_13 aObserverS243S0100000_13, Object obj) {
        InterfaceC545810LMa interfaceC545810LMa = ((C0LMC) aObserverS243S0100000_13.l0).e;
        ((FeedPlayBaseParam) obj).getId();
        interfaceC545810LMa.LIZJ();
    }

    public static final void onChanged$11(AObserverS243S0100000_13 aObserverS243S0100000_13, Object obj) {
        ((C0LMC) aObserverS243S0100000_13.l0).e.LIZLLL(((FeedPlayBaseParam) obj).getId());
    }

    public static final void onChanged$5(AObserverS243S0100000_13 aObserverS243S0100000_13, Object obj) {
        final String tabName = (String) obj;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        final ITopTabAbility iTopTabAbility = (ITopTabAbility) aObserverS243S0100000_13.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0MEi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (Intrinsics.areEqual("HOME", tabName)) {
                    C1BTA.LIZIZ.LJIILL(Boolean.FALSE, iTopTabAbility.currentShowTab());
                }
            }
        });
    }

    public static final void onChanged$8(AObserverS243S0100000_13 aObserverS243S0100000_13, Object obj) {
        ((C0LMC) aObserverS243S0100000_13.l0).d.LIZIZ(String.valueOf(((FeedPlayBaseParam) obj).getId()));
    }

    public static final void onChanged$2(AObserverS243S0100000_13 aObserverS243S0100000_13, Object obj) {
        C1351240l9r c1351240l9r = (C1351240l9r) aObserverS243S0100000_13.l0;
        if (((Boolean) obj).booleanValue()) {
            int i = C1351240l9r.S;
            View view = c1351240l9r.getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new ARunnableS349S0100000_13(c1351240l9r, 1));
                return;
            }
            return;
        }
        c1351240l9r.u.tryResumePlay();
    }

    public static final void onChanged$4(AObserverS243S0100000_13 aObserverS243S0100000_13, Object obj) {
        String str;
        ((Number) obj).intValue();
        WatchLaterInfoStruct watchLaterInfoStruct = ((C1349790l7W) aObserverS243S0100000_13.l0).videoItemParams.getAweme().watchLaterInfo;
        if (watchLaterInfoStruct == null || (str = watchLaterInfoStruct.buttonText) == null || str.length() == 0) {
            ((C1349790l7W) aObserverS243S0100000_13.l0).getQContext().getUiManager().setVisibility(FeedBottomWatchLaterBtnModule.class, 8);
        }
    }

    public static final void onChanged$6(AObserverS243S0100000_13 aObserverS243S0100000_13, Object obj) {
        Message message;
        Map it = (Map) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SystemState mState = ((RecallCellUI) aObserverS243S0100000_13.l0).getMState();
        if (mState != null && (message = mState.getMessage()) != null && Intrinsics.areEqual(it.get(message.getUuid()), Boolean.TRUE)) {
            ((RecallCellUI) aObserverS243S0100000_13.l0).getTextView().setText(C1740710vI2.LIZJ().getString(R.string.__res_0x7f11472b));
        }
    }

    public static final void onChanged$7(AObserverS243S0100000_13 aObserverS243S0100000_13, Object obj) {
        C0LMC c0lmc = (C0LMC) aObserverS243S0100000_13.l0;
        Boolean bool = (Boolean) obj;
        C0LML c0lml = c0lmc.s;
        if (c0lml != null) {
            c0lml.Db(!bool.booleanValue());
        }
        if (c0lmc.LLLFFI()) {
            c0lmc.r.f9334m.Db(!bool.booleanValue());
        }
    }

    public static final void onChanged$9(AObserverS243S0100000_13 aObserverS243S0100000_13, Object obj) {
        C0LMC c0lmc = (C0LMC) aObserverS243S0100000_13.l0;
        FeedResumeParam feedResumeParam = (FeedResumeParam) obj;
        c0lmc.getClass();
        if (feedResumeParam.LIZJ() != null) {
            feedResumeParam.LIZJ().getAid();
        }
        c0lmc.d.LJ();
        InterfaceC545810LMa interfaceC545810LMa = c0lmc.e;
        if (interfaceC545810LMa != null) {
            interfaceC545810LMa.LIZJ();
        }
    }

    public static final void onChanged$12(AObserverS243S0100000_13 aObserverS243S0100000_13, Object obj) {
        String aid;
        C0LMC c0lmc = (C0LMC) aObserverS243S0100000_13.l0;
        FeedPausePlayParam feedPausePlayParam = (FeedPausePlayParam) obj;
        c0lmc.getClass();
        String id = feedPausePlayParam.getId();
        Aweme currentAweme = c0lmc.getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = "";
        }
        try {
            if (feedPausePlayParam.isPauseCompleted().booleanValue()) {
                c0lmc.d.LIZJ(id, aid);
                InterfaceC545810LMa interfaceC545810LMa = c0lmc.e;
                if (interfaceC545810LMa != null) {
                    interfaceC545810LMa.LIZIZ();
                }
            }
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.pa.det5", "lam3misobs6", "java/lang/NullPointerException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void onChanged$3(AObserverS243S0100000_13 aObserverS243S0100000_13, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C1349790l7W c1349790l7W = (C1349790l7W) aObserverS243S0100000_13.l0;
        c1349790l7W.getClass();
        if (c1349790l7W.b != null) {
            if (zBooleanValue) {
                if (c1349790l7W.hasBind() && c1349790l7W.getView().getVisibility() == 0) {
                    Lazy lazy = BottomActionTracker.LIZ;
                    BottomActionTracker.LIZLLL(c1349790l7W.b, c1349790l7W.videoItemParams.getAweme(), c1349790l7W.videoItemParams.getEventType(), null, null, false, null);
                }
            } else {
                return;
            }
        } else if (!zBooleanValue) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("group_id", ((C1349790l7W) aObserverS243S0100000_13.l0).videoItemParams.getAweme().getGroupIdForMob());
        eventMapBuilderNewBuilder.appendParam("author_id", ((C1349790l7W) aObserverS243S0100000_13.l0).videoItemParams.getAweme().getAuthorUid());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("watch_later_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedWatchLaterBtnPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedWatchLaterBtnPresenter$observeVM$1", "onChanged", "(Z)V", "0");
    }
}

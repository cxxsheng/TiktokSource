package Y;

import X.AbstractC1443570nYm;
import X.AbstractC913000Zl1;
import X.C1579790r6U;
import X.C21607119aU;
import X.C909990ZgA;
import X.C921370ZyW;
import X.C926430a6g;
import X.InterfaceC952900anN;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class AObjectS313S0100000_22 implements Function1 {
    public final int $t;
    public Object l0;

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
            default:
                return null;
        }
    }

    public AObjectS313S0100000_22(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$1(AObjectS313S0100000_22 aObjectS313S0100000_22, Object obj) {
        Function1 function1 = (Function1) aObjectS313S0100000_22.l0;
        Intrinsics.checkNotNull(obj);
        function1.invoke(obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS313S0100000_22 aObjectS313S0100000_22, Object obj) {
        ((InterfaceC952900anN) aObjectS313S0100000_22.l0).onResult(((Boolean) obj).booleanValue());
        return null;
    }

    public static final Object invoke$0(AObjectS313S0100000_22 aObjectS313S0100000_22, Object obj) {
        Function1 function1 = (Function1) aObjectS313S0100000_22.l0;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) obj;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        function1.invoke(C1579790r6U.LIZIZ(abstractC1443570nYm));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS313S0100000_22 aObjectS313S0100000_22, Object obj) {
        IEnterRoomController.EnterListener enterListener;
        Room room = (Room) obj;
        C921370ZyW c921370ZyW = (C921370ZyW) aObjectS313S0100000_22.l0;
        if (!c921370ZyW.y && (room instanceof Room) && (enterListener = c921370ZyW.b) != null) {
            enterListener.onSplitEnterRoom(room);
            return null;
        }
        return null;
    }

    public static final Object invoke$6(AObjectS313S0100000_22 aObjectS313S0100000_22, Object it) {
        C909990ZgA c909990ZgA = (C909990ZgA) aObjectS313S0100000_22.l0;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(c909990ZgA.LIZ.isInstance(it));
    }

    public static final Object invoke$3(AObjectS313S0100000_22 aObjectS313S0100000_22, Object obj) {
        AbstractC913000Zl1 abstractC913000Zl1 = (AbstractC913000Zl1) aObjectS313S0100000_22.l0;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
        ILivePlayerClient iLivePlayerClient = abstractC913000Zl1.H;
        if (iLivePlayerClient != null) {
            IRoomEventHub eventHub = iLivePlayerClient.getEventHub();
            eventHub.getPlaying().observe(lifecycleOwner, new AObserverS239S0100000_6(abstractC913000Zl1, 7));
            eventHub.getPlayComplete().observe(lifecycleOwner, new AObserverS252S0100000_22(abstractC913000Zl1, 0));
            eventHub.getFirstFrame().observe(lifecycleOwner, new AObserverS252S0100000_22(abstractC913000Zl1, 1));
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new AObserverS252S0100000_22(abstractC913000Zl1, 2));
            eventHub.getLiveEnd().observe(lifecycleOwner, new AObserverS252S0100000_22(abstractC913000Zl1, 3));
            eventHub.getSeiUpdate().observe(lifecycleOwner, new AObserverS252S0100000_22(abstractC913000Zl1, 4));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS313S0100000_22 aObjectS313S0100000_22, Object obj) {
        C21607119aU c21607119aU = (C21607119aU) aObjectS313S0100000_22.l0;
        c21607119aU.getClass();
        if (((Boolean) obj).booleanValue()) {
            c21607119aU.L = true;
            int awemePosition = c21607119aU.g.mFeedContext.feedDataContext().getAwemePosition(c21607119aU.h.getAid());
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("group_id", c21607119aU.h.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", c21607119aU.h.getAuthorUid());
            eventMapBuilderNewBuilder.appendParam("familiar_index", awemePosition + 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("like_task_done_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedDiggPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedDiggPresenter", "lambda$handleDiggTaskDone$11", "(Ljava/lang/Boolean;)Lkotlin/Unit;", "0");
            return null;
        }
        return null;
    }

    public static final Object invoke$7(AObjectS313S0100000_22 aObjectS313S0100000_22, Object obj) {
        C926430a6g c926430a6g = (C926430a6g) aObjectS313S0100000_22.l0;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) obj;
        if (c926430a6g.l.getPlayerView() != null) {
            IRoomEventHub eventHub = c926430a6g.l.getPlayerView().getClient().getEventHub();
            eventHub.getVideoSizeChanged().observe(lifecycleOwner, new AObserverS252S0100000_22(c926430a6g, 34));
            eventHub.getFirstFrame().observe(lifecycleOwner, new AObserverS252S0100000_22(c926430a6g, 35));
            eventHub.getPlayComplete().observe(lifecycleOwner, new AObserverS252S0100000_22(c926430a6g, 36));
        }
        return Unit.INSTANCE;
    }
}

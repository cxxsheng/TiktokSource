package Y;

import X.AbstractC1074670dxm;
import X.AbstractC279990ArS;
import X.AbstractC280440AsB;
import X.C0BUO;
import X.C0ZTR;
import X.C277510AnS;
import X.C280410As8;
import X.C280420As9;
import X.C280430AsA;
import X.C280780Asj;
import X.C280910Asw;
import X.InterfaceC280480AsF;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.live.platformplayer.layout.LivePlayerWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelite.LiveLiteFragment;
import com.bytedance.android.livelite.utils.ALogger;
import com.bytedance.android.livelite.view.LiveLiteCoverView;
import com.bytedance.android.livesdk.chatroom.tabliveguide.InnerCardTabliveGuideView;
import com.bytedance.android.livesdk.chatroom.tabliveguide.LiveInnerTabGuideManager;
import com.bytedance.android.livesdk.player.roisr.RoiSrServiceImpl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.PinchGuidePresenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public class AObjectS67S0200000_6 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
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
        }
    }

    public static final void onChanged$8(AObjectS67S0200000_6 aObjectS67S0200000_6, Object obj) {
        ((RoiSrServiceImpl) aObjectS67S0200000_6.l0).onSeiUpdate((String) obj, (WeakReference) aObjectS67S0200000_6.l1);
    }

    public static final void onChanged$0(AObjectS67S0200000_6 aObjectS67S0200000_6, Object obj) {
        ((Ref.LongRef) aObjectS67S0200000_6.l0).element = SystemClock.elapsedRealtime();
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.onStreamNetStallStart();
        }
        ((LivePlayerWidget) aObjectS67S0200000_6.l1).getClass();
    }

    public static final void onChanged$4(AObjectS67S0200000_6 aObjectS67S0200000_6, Object obj) {
        LiveLiteFragment fragment;
        C280780Asj c280780Asj;
        String str = (String) obj;
        if (str != null && (fragment = ((LiveLiteCoverView) aObjectS67S0200000_6.l0).getFragment()) != null && (c280780Asj = fragment.w) != null) {
            c280780Asj.LIZJ((LivePlayerView) aObjectS67S0200000_6.l1, str);
        }
    }

    public static final void onChanged$7(AObjectS67S0200000_6 aObjectS67S0200000_6, Object obj) {
        LiveInnerTabGuideManager manager;
        if (((Boolean) obj).booleanValue() && (manager = ((InnerCardTabliveGuideView) aObjectS67S0200000_6.l0).getManager()) != null) {
            manager.cl1((LifecycleOwner) aObjectS67S0200000_6.l1);
        }
    }

    public static final void onChanged$10(AObjectS67S0200000_6 aObjectS67S0200000_6, Object obj) {
        Pair<Integer, Integer> value = ((IRoomEventHub) aObjectS67S0200000_6.l0).getVideoSizeChanged().getValue();
        C0ZTR c0ztr = (C0ZTR) aObjectS67S0200000_6.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("firstFrame=");
        sb.append(obj);
        c0ztr.LIZJ(StringBuilderCache.release(sb), value);
    }

    public static final void onChanged$2(AObjectS67S0200000_6 aObjectS67S0200000_6, Object obj) {
        C280910Asw c280910Asw;
        Room room = (Room) obj;
        if (room != null) {
            ((LiveLiteFragment) aObjectS67S0200000_6.l0).r = false;
            ((AbstractC279990ArS) aObjectS67S0200000_6.l1).LIZIZ(room);
            InterfaceC280480AsF interfaceC280480AsF = ((LiveLiteFragment) aObjectS67S0200000_6.l0).f6214m;
            if ((interfaceC280480AsF instanceof C280910Asw) && (c280910Asw = (C280910Asw) interfaceC280480AsF) != null) {
                c280910Asw.LJIILL = room;
                c280910Asw.LIZ();
            }
        }
    }

    public static final void onChanged$3(AObjectS67S0200000_6 aObjectS67S0200000_6, Object obj) {
        C280780Asj c280780Asj;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            LiveLiteFragment fragment = ((LiveLiteCoverView) aObjectS67S0200000_6.l0).getFragment();
            if (fragment != null && (c280780Asj = fragment.w) != null) {
                c280780Asj.LIZLLL((LivePlayerView) aObjectS67S0200000_6.l1, bool.booleanValue());
            }
        }
    }

    public static final void onChanged$5(AObjectS67S0200000_6 aObjectS67S0200000_6, Object obj) {
        C280780Asj c280780Asj;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            LiveLiteFragment fragment = ((LiveLiteCoverView) aObjectS67S0200000_6.l0).getFragment();
            if (fragment != null && (c280780Asj = fragment.w) != null) {
                c280780Asj.LIZIZ((LivePlayerView) aObjectS67S0200000_6.l1, bool.booleanValue());
            }
        }
    }

    public static final void onChanged$6(AObjectS67S0200000_6 aObjectS67S0200000_6, Object obj) {
        C280780Asj c280780Asj;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            LiveLiteFragment fragment = ((LiveLiteCoverView) aObjectS67S0200000_6.l0).getFragment();
            if (fragment != null && (c280780Asj = fragment.w) != null) {
                c280780Asj.LIZ((LivePlayerView) aObjectS67S0200000_6.l1, bool.booleanValue());
            }
        }
    }

    public static final void onChanged$9(AObjectS67S0200000_6 aObjectS67S0200000_6, Object obj) {
        Lifecycle.Event event = (Lifecycle.Event) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277510AnS.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ((AbstractC1074670dxm) aObjectS67S0200000_6.l1).removeObserver(aObjectS67S0200000_6);
                return;
            }
            return;
        }
        ((PinchGuidePresenter) aObjectS67S0200000_6.l0).LJJIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$1(AObjectS67S0200000_6 aObjectS67S0200000_6, Object obj) throws Resources.NotFoundException {
        AbstractC280440AsB abstractC280440AsB = (AbstractC280440AsB) obj;
        if (abstractC280440AsB != null) {
            if (abstractC280440AsB instanceof C280410As8) {
                FragmentActivity activity = ((LiveLiteFragment) aObjectS67S0200000_6.l0).getActivity();
                if (activity != null) {
                    C280410As8 c280410As8 = (C280410As8) abstractC280440AsB;
                    String string = c280410As8.LIZIZ;
                    if (string == null) {
                        string = "";
                    }
                    if (string.length() == 0) {
                        string = activity.getResources().getString(R.string.__res_0x7f119fe9);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getInitialRoom, error, code: ");
                    sb.append(c280410As8.LIZ);
                    sb.append(", msg: ");
                    sb.append(c280410As8.LIZIZ);
                    ALogger.LIZ("LiveLiteFragment", StringBuilderCache.release(sb));
                    C0BUO.LIZ(activity, string, 0);
                    ((LiveLiteFragment) aObjectS67S0200000_6.l0).f6215t = 3;
                    activity.finish();
                    return;
                }
                return;
            }
            if (abstractC280440AsB instanceof C280430AsA) {
                FragmentActivity activity2 = ((LiveLiteFragment) aObjectS67S0200000_6.l0).getActivity();
                if (activity2 == null) {
                    return;
                }
                Lazy lazy = ALogger.LIZ;
                ALogger.LIZIZ().e("LiveLiteFragment", "getInitialRoom, fail", ((C280430AsA) abstractC280440AsB).LIZ);
                C0BUO.LIZ(activity2, activity2.getResources().getString(R.string.__res_0x7f119fe9), 0);
                ((LiveLiteFragment) aObjectS67S0200000_6.l0).f6215t = 3;
                activity2.finish();
                return;
            }
            if (abstractC280440AsB instanceof C280420As9) {
                Room room = (Room) ((C280420As9) abstractC280440AsB).LIZ;
                if (room.getStatus() == 4) {
                    ALogger.LIZ("LiveLiteFragment", "getInitialRoom, success but room is finished");
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getInitialRoom, success roomId:");
                    sb2.append(room.getId());
                    sb2.append(" roomOwner:");
                    sb2.append(room.getOwner());
                    ALogger.LIZJ("LiveLiteFragment", StringBuilderCache.release(sb2));
                }
                ((MediatorLiveData) aObjectS67S0200000_6.l1).setValue(room);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS67S0200000_6(Object obj, LiveLiteFragment liveLiteFragment, MediatorLiveData<Room> mediatorLiveData) {
        this.$t = mediatorLiveData;
        this.l0 = obj;
        this.l1 = liveLiteFragment;
    }
}

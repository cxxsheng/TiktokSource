package X;

import Y.AConsumerS173S0000000_2;
import Y.AConsumerS268S0200000_2;
import Y.AObserverS236S0100000_2;
import Y.AObserverS383S0200000_2;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.detail.LiveRoomDurationRetrieveLogger;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.viewmodel.UserRoomActionContext;
import com.bytedance.android.livesdk.config.LIVE_PINCH_CLEAR_SCREEN_ENABLE;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.RoomDataType;
import com.bytedance.android.livesdk.room.state.RoomStateChangeLifecycle;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveFeedParamService;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Hu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1115504Hu extends AbstractC1132304Og<LiveContext> {
    public long b;
    public Disposable c;
    public long d;
    public C1116504Ie e;
    public C04IW f;

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    public final void LJIIZILJ() {
        this.b = System.currentTimeMillis();
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
            this.c = null;
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIZ(C1116204Ib context) {
        C04OM.LIZIZ = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(final C1116204Ib c1116204Ib) {
        this.e = (C1116504Ie) c1116204Ib.LIZIZ("RoomDataConst_live_room_player_context");
        this.f = C04IU.LIZJ(c1116204Ib);
        c1116204Ib.LIZJ(C04L7.class, new C04L7(c1116204Ib) { // from class: X.04IP
            public C1414705Yw a;
            public final C1116204Ib b;
            public final C1121604Kd c;
            public View d;

            @Override // X.InterfaceC1445020nb7
            public final /* synthetic */ void qh1() {
            }

            @Override // X.C04KJ
            public final void checkSwipe() {
                C1414705Yw c1414705Yw = this.a;
                if (c1414705Yw != null) {
                    c1414705Yw.Ig();
                }
            }

            @Override // X.C04L7
            public final void resetRecommendSwipeView() {
                C1414705Yw c1414705Yw;
                if (C277830Any.LJFF() && (c1414705Yw = this.a) != null) {
                    c1414705Yw.zh(false);
                }
            }

            @Override // X.C04KJ
            public final void setUpPositionOffset(float f) {
                C1414705Yw c1414705Yw = this.a;
                if (c1414705Yw != null) {
                    c1414705Yw.f1183m = f;
                }
            }

            {
                this.b = c1116204Ib;
                this.c = C04IU.LJI(c1116204Ib);
            }

            @Override // X.C04KJ
            public final void resetRecommendSwipeState(boolean z) {
                C1414705Yw c1414705Yw = this.a;
                if (c1414705Yw != null) {
                    c1414705Yw.Ah(false, false);
                }
            }

            @Override // X.C04KJ
            public final void showRecommendSwipe(float f, float f2, boolean z, int i, boolean z2, float f3, LiveVerticalViewPager viewPager, String str, String str2) {
                if (!C277830Any.LJFF()) {
                    return;
                }
                if (this.a == null) {
                    C1116204Ib c1116204Ib2 = this.b;
                    if (c1116204Ib2.LJIIJ != null && this.c.LIZJ != null) {
                        if (this.d == null) {
                            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1116204Ib2.LJIIJJI, R.id.o91);
                        }
                        C1414705Yw c1414705Yw = new C1414705Yw();
                        this.a = c1414705Yw;
                        View livePlayContainer = this.d;
                        Intrinsics.checkNotNullParameter(livePlayContainer, "livePlayContainer");
                        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
                        c1414705Yw.b = livePlayContainer;
                        c1414705Yw.a = viewPager;
                        c1414705Yw.z = str;
                        c1414705Yw.A = str2;
                        viewPager.setDampingFactor(0.99f, false);
                        this.c.LIZJ.load(R.id.vmu, (Widget) this.a, false);
                    } else {
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showRecommendSwipe is called scaleFactor = ");
                sb.append(f2);
                sb.append(", positionOffset = ");
                sb.append(f);
                sb.append(", isSlideUp = ");
                sb.append(z);
                sb.append(", diff = ");
                sb.append(f3);
                StringBuilderCache.release(sb);
                this.a.Ch(f, f2, f3, i, z, z2);
                this.a.Bh(true);
            }
        });
    }

    public static void LJIILL(C1116204Ib c1116204Ib) {
        Bundle bundle;
        if (C1125504Lq.LIZ.getValue().booleanValue() && (bundle = c1116204Ib.LIZLLL) != null && bundle.containsKey("live_pull_refresh_finish_flag")) {
            C2359291HGy.LIZLLL().sendLog("livesdk_refresh_finish", new HashMap(), C274780Aj3.class, Room.class);
            bundle.remove("live_pull_refresh_finish_flag");
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJ(C1116204Ib context) {
        Room room;
        ILiveFeedParamService liveFeedParamService = ((IHostAction) ServiceManager.getService(IHostAction.class)).getLiveFeedParamService();
        if (liveFeedParamService != null && (room = context.LJIJ) != null) {
            liveFeedParamService.recordRoomExit(room.getId());
        }
        this.b = 0L;
        this.d = 0L;
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJFF(C1116204Ib c1116204Ib) {
        IRoomEventHub eventHub = this.e.LIZLLL.getEventHub();
        if (Boolean.TRUE.equals(eventHub.getPlaying().getValue())) {
            LJIILL(c1116204Ib);
        }
        eventHub.getPlaying().observe(c1116204Ib.LJII, new AObserverS383S0200000_2(this, c1116204Ib, 0));
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJ(C1116204Ib c1116204Ib) {
        Bundle enterLiveExtra;
        this.d = System.currentTimeMillis();
        LJIILLIIL(this.f, c1116204Ib);
        C277990AoE.LJFF(c1116204Ib.LIZLLL, c1116204Ib.LJIIZILJ);
        Bundle bundle = c1116204Ib.LIZLLL;
        if (bundle != null && (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle)) != null) {
            String string = enterLiveExtra.getString("enter_from_merge", "");
            String string2 = enterLiveExtra.getString("enter_method", "");
            C04IB.LIZJ(c1116204Ib).yo1().setValue(string);
            C04IB.LIZJ(c1116204Ib).zo1().setValue(string2);
            C04IB.LIZJ(c1116204Ib).Io1().LIZLLL(Boolean.valueOf(TextUtils.equals("homepage_tablive", string)));
            RoomContext roomContextLIZJ = C04IB.LIZJ(c1116204Ib);
            ((InterfaceC1702506eq) roomContextLIZJ.Z8.LIZ(roomContextLIZJ, RoomContext.S9[25])).LIZLLL(Boolean.valueOf(C04IB.LJFF(c1116204Ib.LIZLLL)));
        }
    }

    public final void LJIILLIIL(C04IW c04iw, C1116204Ib c1116204Ib) {
        if (C1124204Ld.LIZ.getValue().booleanValue() && this.c == null) {
            long jCurrentTimeMillis = 0;
            if (this.b != 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - this.b;
            }
            C04LM c04lm = C04LM.LIZ;
            int iIntValue = (int) (c04lm.getValue().intValue() - (((System.currentTimeMillis() - this.d) - jCurrentTimeMillis) / 1000));
            if (iIntValue > 0) {
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                long j = iIntValue;
                long jIntValue = c04lm.getValue().intValue();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                observableCompat.getClass();
                Disposable disposableSubscribe = ObservableCompat.LIZ(j, jIntValue, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS268S0200000_2(this, c04iw, 0), new AConsumerS173S0000000_2(0));
                this.c = disposableSubscribe;
                c1116204Ib.LJJI.add(disposableSubscribe);
            }
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        RoomContext roomContextLIZJ = C04IB.LIZJ(c1116204Ib);
        if (c1116204Ib.LIZLLL.getBoolean("enter_from_pinch") && LIVE_PINCH_CLEAR_SCREEN_ENABLE.INSTANCE.getValue().booleanValue()) {
            C06WE.LIZ.LIZIZ(new C15991067u());
            roomContextLIZJ.rm1().setValue(Boolean.TRUE);
        }
        if (c1116204Ib.LIZLLL.getBoolean("live_pinch_log") && LIVE_PINCH_CLEAR_SCREEN_ENABLE.INSTANCE.getValue().booleanValue()) {
            roomContextLIZJ.sm1().setValue(Boolean.TRUE);
        }
        this.f.LIZLLL.LJ.LJJIJIIJIL.observe(c1116204Ib.LJII, new AObserverS236S0100000_2(c1116204Ib, 0));
        this.f.LIZLLL.LJ.getInsertFeedItem().observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 1));
        this.f.LIZLLL.LJ.getRemoveFeedItem().observe(c1116204Ib.LJII, new AObserverS236S0100000_2(this, 2));
    }

    @Override // X.AbstractC1132304Og
    public final void LJII(C1116204Ib context, C04JD c04jd) {
        Room room;
        if (c04jd.LIZIZ == RoomDataType.ALL_ROOM) {
            context.LIZLLL.putBoolean("enter_room_succeed_tag", true);
            Bundle bundle = context.LIZLLL;
            if (bundle != null) {
                bundle.putString("live.intent.extra.USER_ID", context.LJIJ.getOwnerUserIdString());
                context.LJIIZILJ.lambda$put$1("data_current_inner_feed_length", Integer.valueOf(context.LIZLLL.getInt("extra_inner_feed_list_length")));
                context.LJIIZILJ.lambda$put$1("data_inner_feed_room_rev_link_scene", Integer.valueOf(context.LIZLLL.getInt("extra_live_room_rev_link_scene")));
                context.LJIIZILJ.lambda$put$1("data_inner_feed_room_rev_link_pk_state", Integer.valueOf(context.LIZLLL.getInt("extra_live_room_pk_state")));
                context.LJIIZILJ.lambda$put$1("data_inner_feed_room_build_args_timestamp", Long.valueOf(context.LIZLLL.getLong("extra_build_args_timestamp")));
            }
            ILiveFeedParamService liveFeedParamService = ((IHostAction) ServiceManager.getService(IHostAction.class)).getLiveFeedParamService();
            if (liveFeedParamService != null && (room = context.LJIJ) != null) {
                liveFeedParamService.LIZ(room.getId(), context.LJIJ.getOwnerUserIdString());
            }
            UserRoomActionContext.f.getClass();
            UserRoomActionContext userRoomActionContextLIZ = C275970Aky.LIZ();
            if (userRoomActionContextLIZ != null && userRoomActionContextLIZ.Zk1() != null) {
                userRoomActionContextLIZ.Zk1().LIZ(context.LJIJ);
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIIIZZ(C1116204Ib context, RoomStateChangeLifecycle roomStateChangeLifecycle, C1128804Mx c1128804Mx) {
        if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_VISIBLE) {
            LJIILLIIL(this.f, context);
            if (RoomContext.xo1(context.LJIIZILJ) != null && !RoomContext.xo1(context.LJIIZILJ).LJI().getValue().booleanValue()) {
                RxBus.LIZJ().LIZ(new C1128404Mt(false));
            }
        }
        if (roomStateChangeLifecycle == RoomStateChangeLifecycle.LIVE_PAGE_ON_IN_VISIBLE && RoomContext.xo1(context.LJIIZILJ) != null && !RoomContext.xo1(context.LJIIZILJ).LJI().getValue().booleanValue()) {
            RxBus.LIZJ().LIZ(new C1128404Mt(true));
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        RoomSession roomSession;
        if (containerLifecycle == ContainerLifecycle.ON_PAUSE) {
            LJIIZILJ();
            ILiveFeedParamService liveFeedParamService = ((IHostAction) ServiceManager.getService(IHostAction.class)).getLiveFeedParamService();
            if (liveFeedParamService != null) {
                liveFeedParamService.recordRoomPause(context.LIZJ.longValue());
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_RESUME) {
            ILiveFeedParamService liveFeedParamService2 = ((IHostAction) ServiceManager.getService(IHostAction.class)).getLiveFeedParamService();
            if (liveFeedParamService2 != null && (roomSession = this.f.LIZLLL) != null) {
                liveFeedParamService2.recordRoomResume(roomSession.LJIIL);
            }
            LiveRoomDurationRetrieveLogger.LJIIIIZZ(Long.valueOf(this.f.LIZLLL.LJIIL));
        }
        if (containerLifecycle == ContainerLifecycle.ON_PAGE_SCROLL_STATE_CHANGED_CALL_BACK) {
            int iIntValue = ((C1128904My) c1128804Mx).LIZ.intValue();
            if (iIntValue == 1) {
                LJIIZILJ();
                if (C04IU.LJII(context) instanceof InterfaceC1128504Mu) {
                    ((InterfaceC1128504Mu) C04IU.LJII(context)).LJIIZILJ();
                }
            } else if (iIntValue == 0) {
                LJIILLIIL(this.f, context);
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_DRAWER_OPENED && context.LJII.getUserVisibleHint() && this.f.LJI != null) {
            LJIIZILJ();
        }
        if (containerLifecycle == ContainerLifecycle.ON_DRAWER_CLOSE && context.LJII.getUserVisibleHint()) {
            LJIILLIIL(this.f, context);
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

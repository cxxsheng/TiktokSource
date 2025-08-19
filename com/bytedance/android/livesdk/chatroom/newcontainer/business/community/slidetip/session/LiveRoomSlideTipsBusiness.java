package com.bytedance.android.livesdk.chatroom.newcontainer.business.community.slidetip.session;

import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C271670Ae2;
import X.C271890AeO;
import X.C274150Ai2;
import X.C274160Ai3;
import X.C274170Ai4;
import X.C274180Ai5;
import X.C274250AiC;
import X.InterfaceC273310Agg;
import X.InterfaceC274340AiL;
import X.InterfaceC274360AiN;
import Y.ACListenerS7S0300000_6;
import android.app.Activity;
import android.os.Handler;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.community.slidetip.session.LiveRoomSlideTipsBusiness;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.ContainerScrollLifecycle;
import com.bytedance.android.livesdk.slideuptip.SlideUpTipsTriggerSource;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS280S0300000_6;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveRoomSlideTipsBusiness extends C04Q7<LiveContext> {
    public C1161304Zk b;
    public C271890AeO c;
    public C274170Ai4 d = new InterfaceC274340AiL() { // from class: X.0Ai4
        @Override // X.InterfaceC274340AiL
        public final void LIZ(boolean z, SlideUpTipsTriggerSource slideUpTipsTriggerSource) {
            C272780Afp c272780Afp;
            C271670Ae2 c271670Ae2;
            C272780Afp c272780Afp2;
            LiveVerticalViewPager liveVerticalViewPager;
            FrameLayout frameLayout = null;
            if (z) {
                C1161304Zk c1161304Zk = this.LIZ.b;
                if (c1161304Zk != null) {
                    c271670Ae2 = (C271670Ae2) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                } else {
                    c271670Ae2 = null;
                }
                LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness = this.LIZ;
                C1161304Zk c1161304Zk2 = liveRoomSlideTipsBusiness.b;
                C271890AeO c271890AeO = liveRoomSlideTipsBusiness.c;
                if (c271890AeO != null) {
                    c272780Afp2 = c271890AeO.LJIILLIIL;
                } else {
                    c272780Afp2 = null;
                }
                if (c271670Ae2 != null) {
                    liveVerticalViewPager = c271670Ae2.LJ;
                } else {
                    liveVerticalViewPager = null;
                }
                if (c271890AeO != null) {
                    frameLayout = c271890AeO.LJIIIZ;
                }
                C271530Ado.LIZJ(c1161304Zk2, c272780Afp2, liveVerticalViewPager, frameLayout, slideUpTipsTriggerSource);
                if (C274600Ail.LIZIZ() > 0) {
                    this.LIZ.LJIIIZ(C274600Ail.LIZIZ() * 1000);
                    return;
                }
                return;
            }
            LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness2 = this.LIZ;
            C1161304Zk c1161304Zk3 = liveRoomSlideTipsBusiness2.b;
            C271890AeO c271890AeO2 = liveRoomSlideTipsBusiness2.c;
            if (c271890AeO2 != null) {
                c272780Afp = c271890AeO2.LJIILLIIL;
                frameLayout = c271890AeO2.LJIIIZ;
            } else {
                c272780Afp = null;
            }
            C271530Ado.LIZIZ(c1161304Zk3, c272780Afp, frameLayout);
        }
    };
    public final C274150Ai2 e = new InterfaceC274340AiL() { // from class: X.0Ai2
        @Override // X.InterfaceC274340AiL
        public final void LIZ(boolean z, SlideUpTipsTriggerSource slideUpTipsTriggerSource) {
            C272780Afp c272780Afp;
            C271670Ae2 c271670Ae2;
            C272780Afp c272780Afp2;
            LiveVerticalViewPager liveVerticalViewPager;
            FrameLayout frameLayout;
            String str;
            FrameLayout frameLayout2 = null;
            String str2 = null;
            if (z) {
                C1161304Zk c1161304Zk = this.LIZ.b;
                if (c1161304Zk != null) {
                    c271670Ae2 = (C271670Ae2) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                } else {
                    c271670Ae2 = null;
                }
                LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness = this.LIZ;
                C1161304Zk c1161304Zk2 = liveRoomSlideTipsBusiness.b;
                C271890AeO c271890AeO = liveRoomSlideTipsBusiness.c;
                if (c271890AeO != null) {
                    c272780Afp2 = c271890AeO.LJIILLIIL;
                } else {
                    c272780Afp2 = null;
                }
                if (c271670Ae2 != null) {
                    liveVerticalViewPager = c271670Ae2.LJ;
                } else {
                    liveVerticalViewPager = null;
                }
                if (c271890AeO != null) {
                    frameLayout = c271890AeO.LJIIIZ;
                } else {
                    frameLayout = null;
                }
                C271530Ado.LIZJ(c1161304Zk2, c272780Afp2, liveVerticalViewPager, frameLayout, slideUpTipsTriggerSource);
                C1161304Zk c1161304Zk3 = this.LIZ.b;
                if (c1161304Zk3 != null) {
                    str = c1161304Zk3.LJ;
                    str2 = c1161304Zk3.LJFF;
                } else {
                    str = null;
                }
                long jLIZLLL = C274600Ail.LIZLLL(str, str2);
                if (jLIZLLL > 0) {
                    this.LIZ.LJIIIZ(jLIZLLL * 1000);
                    return;
                }
                return;
            }
            LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness2 = this.LIZ;
            C1161304Zk c1161304Zk4 = liveRoomSlideTipsBusiness2.b;
            C271890AeO c271890AeO2 = liveRoomSlideTipsBusiness2.c;
            if (c271890AeO2 != null) {
                c272780Afp = c271890AeO2.LJIILLIIL;
                frameLayout2 = c271890AeO2.LJIIIZ;
            } else {
                c272780Afp = null;
            }
            C271530Ado.LIZIZ(c1161304Zk4, c272780Afp, frameLayout2);
        }
    };
    public C274160Ai3 f = new InterfaceC274340AiL() { // from class: X.0Ai3
        @Override // X.InterfaceC274340AiL
        public final void LIZ(boolean z, SlideUpTipsTriggerSource slideUpTipsTriggerSource) {
            C272780Afp c272780Afp;
            C271670Ae2 c271670Ae2;
            C272780Afp c272780Afp2;
            LiveVerticalViewPager liveVerticalViewPager;
            FrameLayout frameLayout = null;
            if (z) {
                C1161304Zk c1161304Zk = this.LIZ.b;
                if (c1161304Zk != null) {
                    c271670Ae2 = (C271670Ae2) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                } else {
                    c271670Ae2 = null;
                }
                LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness = this.LIZ;
                C1161304Zk c1161304Zk2 = liveRoomSlideTipsBusiness.b;
                C271890AeO c271890AeO = liveRoomSlideTipsBusiness.c;
                if (c271890AeO != null) {
                    c272780Afp2 = c271890AeO.LJIILLIIL;
                } else {
                    c272780Afp2 = null;
                }
                if (c271670Ae2 != null) {
                    liveVerticalViewPager = c271670Ae2.LJ;
                } else {
                    liveVerticalViewPager = null;
                }
                if (c271890AeO != null) {
                    frameLayout = c271890AeO.LJIIIZ;
                }
                C271530Ado.LIZJ(c1161304Zk2, c272780Afp2, liveVerticalViewPager, frameLayout, slideUpTipsTriggerSource);
                if (C274600Ail.LIZIZ() > 0) {
                    this.LIZ.LJIIIZ(C274600Ail.LIZIZ() * 1000);
                    return;
                }
                return;
            }
            LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness2 = this.LIZ;
            C1161304Zk c1161304Zk3 = liveRoomSlideTipsBusiness2.b;
            C271890AeO c271890AeO2 = liveRoomSlideTipsBusiness2.c;
            if (c271890AeO2 != null) {
                c272780Afp = c271890AeO2.LJIILLIIL;
                frameLayout = c271890AeO2.LJIIIZ;
            } else {
                c272780Afp = null;
            }
            C271530Ado.LIZIZ(c1161304Zk3, c272780Afp, frameLayout);
        }
    };
    public final C274180Ai5 g;
    public final C274250AiC h;

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Ai4] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Ai2] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Ai3] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Ai5] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0AiC] */
    public LiveRoomSlideTipsBusiness() {
        new Object(this) { // from class: X.0AiM
        };
        this.g = new InterfaceC273310Agg() { // from class: X.0Ai5
            @Override // X.InterfaceC273310Agg
            public final void LIZ(boolean z) {
                C272780Afp c272780Afp;
                C271670Ae2 c271670Ae2;
                C272780Afp c272780Afp2;
                LiveVerticalViewPager liveVerticalViewPager;
                FrameLayout frameLayout = null;
                if (z) {
                    C1161304Zk c1161304Zk = this.LIZ.b;
                    if (c1161304Zk != null) {
                        c271670Ae2 = (C271670Ae2) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                    } else {
                        c271670Ae2 = null;
                    }
                    LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness = this.LIZ;
                    C1161304Zk c1161304Zk2 = liveRoomSlideTipsBusiness.b;
                    C271890AeO c271890AeO = liveRoomSlideTipsBusiness.c;
                    if (c271890AeO != null) {
                        c272780Afp2 = c271890AeO.LJIILLIIL;
                    } else {
                        c272780Afp2 = null;
                    }
                    if (c271670Ae2 != null) {
                        liveVerticalViewPager = c271670Ae2.LJ;
                    } else {
                        liveVerticalViewPager = null;
                    }
                    if (c271890AeO != null) {
                        frameLayout = c271890AeO.LJIIIZ;
                    }
                    C271530Ado.LIZJ(c1161304Zk2, c272780Afp2, liveVerticalViewPager, frameLayout, SlideUpTipsTriggerSource.SLIDE_UP_V1);
                    return;
                }
                LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness2 = this.LIZ;
                C1161304Zk c1161304Zk3 = liveRoomSlideTipsBusiness2.b;
                C271890AeO c271890AeO2 = liveRoomSlideTipsBusiness2.c;
                if (c271890AeO2 != null) {
                    c272780Afp = c271890AeO2.LJIILLIIL;
                    frameLayout = c271890AeO2.LJIIIZ;
                } else {
                    c272780Afp = null;
                }
                C271530Ado.LIZIZ(c1161304Zk3, c272780Afp, frameLayout);
            }
        };
        this.h = new InterfaceC274360AiN() { // from class: X.0AiC
            @Override // X.InterfaceC274360AiN
            public final void LIZ(int i, boolean z) {
                C272780Afp c272780Afp;
                C271670Ae2 c271670Ae2;
                C272780Afp c272780Afp2;
                FrameLayout frameLayout;
                Handler handler;
                FrameLayout frameLayout2 = null;
                Room room = null;
                if (z) {
                    C1161304Zk c1161304Zk = this.LIZ.b;
                    if (c1161304Zk != null) {
                        c271670Ae2 = (C271670Ae2) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
                    } else {
                        c271670Ae2 = null;
                    }
                    LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness = this.LIZ;
                    C1161304Zk c1161304Zk2 = liveRoomSlideTipsBusiness.b;
                    C271890AeO c271890AeO = liveRoomSlideTipsBusiness.c;
                    if (c271890AeO != null) {
                        c272780Afp2 = c271890AeO.LJIILLIIL;
                        frameLayout = c271890AeO.LJIIIZ;
                    } else {
                        c272780Afp2 = null;
                        frameLayout = null;
                    }
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119304);
                    C1439705dY c1439705dY = c272780Afp2.LIZLLL;
                    if (c1439705dY != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, c1439705dY);
                    }
                    Activity activity = c1161304Zk2.LJIIJJI;
                    if (activity != null) {
                        C1439705dY c1439705dY2 = new C1439705dY(activity);
                        c272780Afp2.LIZLLL = c1439705dY2;
                        c1439705dY2.setTips(strLJJIII);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c272780Afp2.LIZLLL, new ACListenerS7S0300000_6(c1161304Zk2, c272780Afp2, frameLayout, 18));
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams.gravity = 16;
                        frameLayout.addView(c272780Afp2.LIZLLL, layoutParams);
                        C1774606qT.LIZIZ().LIZ();
                        AbstractC272200Aet abstractC272200Aet = c271670Ae2.LIZJ;
                        if (abstractC272200Aet != null) {
                            room = abstractC272200Aet.LJJIIJ().get(c1161304Zk2.LJIILL);
                        }
                        C274370AiO.LIZIZ(room, i);
                    }
                    final LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness2 = this.LIZ;
                    C1161304Zk c1161304Zk3 = liveRoomSlideTipsBusiness2.b;
                    if (c1161304Zk3 != null && (handler = c1161304Zk3.LJIJI) != null) {
                        handler.postDelayed(new Runnable() { // from class: X.0AiB
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C272780Afp c272780Afp3;
                                LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness3 = liveRoomSlideTipsBusiness2;
                                C1161304Zk c1161304Zk4 = liveRoomSlideTipsBusiness3.b;
                                C271890AeO c271890AeO2 = liveRoomSlideTipsBusiness3.c;
                                FrameLayout frameLayout3 = null;
                                if (c271890AeO2 != null) {
                                    c272780Afp3 = c271890AeO2.LJIILLIIL;
                                    frameLayout3 = c271890AeO2.LJIIIZ;
                                } else {
                                    c272780Afp3 = null;
                                }
                                C271530Ado.LIZ(c1161304Zk4, c272780Afp3, frameLayout3);
                            }
                        }, 5000L);
                        return;
                    }
                    return;
                }
                LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness3 = this.LIZ;
                C1161304Zk c1161304Zk4 = liveRoomSlideTipsBusiness3.b;
                C271890AeO c271890AeO2 = liveRoomSlideTipsBusiness3.c;
                if (c271890AeO2 != null) {
                    c272780Afp = c271890AeO2.LJIILLIIL;
                    frameLayout2 = c271890AeO2.LJIIIZ;
                } else {
                    c272780Afp = null;
                }
                C271530Ado.LIZ(c1161304Zk4, c272780Afp, frameLayout2);
            }
        };
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJII(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.c = (C271890AeO) context.LIZIZ("RoomSessionTaskConst_live_room_container_data");
        return null;
    }

    public final void LJIIIZ(long j) {
        Handler handler;
        C1161304Zk c1161304Zk = this.b;
        if (c1161304Zk != null && (handler = c1161304Zk.LJIJI) != null) {
            handler.postDelayed(new Runnable() { // from class: X.0AiA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C272780Afp c272780Afp;
                    LiveRoomSlideTipsBusiness liveRoomSlideTipsBusiness = this.a;
                    C1161304Zk c1161304Zk2 = liveRoomSlideTipsBusiness.b;
                    C271890AeO c271890AeO = liveRoomSlideTipsBusiness.c;
                    FrameLayout frameLayout = null;
                    if (c271890AeO != null) {
                        c272780Afp = c271890AeO.LJIILLIIL;
                        frameLayout = c271890AeO.LJIIIZ;
                    } else {
                        c272780Afp = null;
                    }
                    C271530Ado.LIZIZ(c1161304Zk2, c272780Afp, frameLayout);
                }
            }, j);
        }
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LIZLLL(C1161304Zk context, ContainerScrollLifecycle containerScrollLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerScrollLifecycle != null) {
            C04QA.LJ(containerScrollLifecycle, new ALambdaS280S0300000_6(context, c1128804Mx, this, 7));
            return null;
        }
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        C271670Ae2 c271670Ae2 = (C271670Ae2) context.LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
        if (containerLifecycle != null) {
            C04QA.LIZ(containerLifecycle, AFLambdaS302S0000000_6.get$arr$(226));
            C04QA.LJII(containerLifecycle, new ALambdaS280S0300000_6(c271670Ae2, this, context, 8));
            ALambdaS280S0300000_6 aLambdaS280S0300000_6 = new ALambdaS280S0300000_6(c271670Ae2, this, context, 9);
            if (containerLifecycle == ContainerLifecycle.ON_ROOM_DATA_CHANGED) {
                aLambdaS280S0300000_6.invoke();
            }
            C04QA.LJIIIZ(containerLifecycle, new ALambdaS837S0100000_6(this, 191));
            C04QA.LIZIZ(containerLifecycle, new ALambdaS531S0200000_6(context, this, 44));
            C04QA.LIZLLL(containerLifecycle, new ALambdaS837S0100000_6(c271670Ae2, 192));
            return null;
        }
        return null;
    }
}

package X;

import Y.ARunnableS344S0100000_6;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0AeG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271810AeG implements InterfaceC272480AfL {
    public RunnableC273990Ahm a;
    public boolean b;
    public boolean c;
    public final C1161304Zk d;
    public final C271670Ae2 e;
    public final C271890AeO f;
    public String g;
    public String h = "init";
    public final RunnableC272510AfO i = new Runnable() { // from class: X.0AfO
        public CallbackRunnable _d_p;
        public int a;

        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC275220Ajl interfaceC275220AjlWj1 = ((InterfaceC272500AfN) this.b.d.LIZ(InterfaceC272500AfN.class)).Wj1();
            AbstractC272200Aet abstractC272200Aet = this.b.e.LIZJ;
            if (abstractC272200Aet != null && abstractC272200Aet.LJJIIJ() != null) {
                C271810AeG c271810AeG = this.b;
                if (c271810AeG.d.LJIILL < c271810AeG.e.LIZJ.LJJIIJ().size()) {
                    this.b.e.LIZJ.LJJIIJ().get(this.b.d.LJIILL).getRoomId();
                }
            }
            if (interfaceC275220AjlWj1 == null) {
                int iIntValue = C04WF.LIZ.getValue().intValue();
                int i = this.a;
                if (i < iIntValue) {
                    this.a = i + 1;
                    this.b.d.LJIJI.postDelayed(this, C274500Aib.LIZ.getValue().intValue() / 5);
                    return;
                } else {
                    this.b.e.LJJIJIIJIL = false;
                    return;
                }
            }
            ILivePlatformPlayer iLivePlatformPlayerRoomPlayerContext = interfaceC275220AjlWj1.getRealAction().roomPlayerContext();
            if (iLivePlatformPlayerRoomPlayerContext == null || iLivePlatformPlayerRoomPlayerContext.player() == null) {
                return;
            }
            if (iLivePlatformPlayerRoomPlayerContext.player().isPreloading() != null && iLivePlatformPlayerRoomPlayerContext.player().isPreloading().booleanValue()) {
                return;
            }
            interfaceC275220AjlWj1.getRealAction().preload();
            this.b.e.LJJIJIIJIL = false;
        }
    };

    @Override // X.InterfaceC272480AfL
    public final void Td() {
    }

    @Override // X.InterfaceC272480AfL
    public final void pF() {
        this.a = null;
    }

    @Override // X.InterfaceC272480AfL
    public final void prePrepare(String str) {
    }

    @Override // X.InterfaceC272480AfL
    public final void prePullStream(boolean z, String str) {
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC272480AfL
    public final void updateRoomSession(long j) {
    }

    @Override // X.InterfaceC272480AfL
    public final void updateStartTimeForLog(long j) {
    }

    @Override // X.InterfaceC272480AfL
    public final void kO0() {
        QmiHandler.removeCallbacks2(this.d.LJIJI, this.i);
        this.e.LJJIJIIJIL = false;
    }

    @Override // X.InterfaceC272480AfL
    public final void Vj0() {
        InterfaceC275220Ajl currentFragment = ((InterfaceC272500AfN) this.d.LIZ(InterfaceC272500AfN.class)).getCurrentFragment();
        if (currentFragment != null) {
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LIZ("ttlive_room_exit", "resetViews cause to hide interaction");
            currentFragment.stopRoom("finalCleanUp");
        }
    }

    @Override // X.InterfaceC272480AfL
    public final void iA() {
        LiveVerticalViewPager liveVerticalViewPager;
        if (this.a != null && (liveVerticalViewPager = this.e.LJ) != null) {
            if (this.c) {
                C1131604Nz c1131604Nz = this.d.LJIJ;
                if (c1131604Nz != null) {
                    c1131604Nz.LIZJ = Boolean.FALSE;
                    c1131604Nz.LIZLLL = "7";
                    return;
                }
                return;
            }
            TimonTransmit.android_view_View_post(liveVerticalViewPager, new ARunnableS344S0100000_6(this, 30));
            return;
        }
        C1131604Nz c1131604Nz2 = this.d.LJIJ;
        if (c1131604Nz2 != null && !this.b) {
            c1131604Nz2.LIZJ = Boolean.FALSE;
            c1131604Nz2.LIZLLL = "6";
        }
    }

    @Override // X.InterfaceC272480AfL
    public final void BS0(Long l) {
        if (C284470Ayg.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInteractionLayerShow, roomId: ");
            sb.append(l);
            C284470Ayg.LJI(StringBuilderCache.release(sb));
            C277150Ams c277150Ams = this.e.LJII;
            if (c277150Ams != null) {
                int count = c277150Ams.getCount();
                int i = this.d.LJIILL;
                if (i + 1 < count) {
                    C271670Ae2 c271670Ae2 = this.e;
                    c271670Ae2.LJJI = i + 1;
                    InterfaceC275220Ajl interfaceC275220AjlLJJII = c271670Ae2.LJII.LJJII(i + 1);
                    if (interfaceC275220AjlLJJII != null) {
                        C284470Ayg.LJI("start prefetch room");
                        this.e.LJJI = -1;
                        interfaceC275220AjlLJJII.getRealAction().preFetchRoomInfo(false);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
    @Override // X.InterfaceC272480AfL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void stopRoom(java.lang.String r9) {
        /*
            r8 = this;
            X.04Zk r1 = r8.d
            java.lang.Class<X.0AfN> r0 = X.InterfaceC272500AfN.class
            X.0nb7 r0 = r1.LIZ(r0)
            X.0AfN r0 = (X.InterfaceC272500AfN) r0
            X.0Ajl r4 = r0.getCurrentFragment()
            if (r4 == 0) goto L2b
            java.lang.String r7 = "previewLiveMixScrollPART"
            boolean r0 = android.text.TextUtils.equals(r9, r7)
            java.lang.String r3 = "previewLiveMixScrollFULL"
            java.lang.String r2 = "previewLiveMixScrollCONTINUE"
            if (r0 != 0) goto L2c
            boolean r0 = android.text.TextUtils.equals(r9, r2)
            if (r0 != 0) goto L2c
            boolean r0 = android.text.TextUtils.equals(r9, r3)
            if (r0 != 0) goto L2c
            r4.stopRoom(r9)
        L2b:
            return
        L2c:
            int r1 = r9.hashCode()
            r0 = -786553476(0xffffffffd11e257c, float:-4.2452107E10)
            r6 = 2
            r5 = 1
            if (r1 == r0) goto L6a
            r0 = -611330588(0xffffffffdb8fd5e4, float:-8.0972194E16)
            if (r1 == r0) goto L62
            r0 = -611051704(0xffffffffdb941748, float:-8.3367789E16)
            if (r1 != r0) goto L72
            boolean r0 = r9.equals(r7)
            if (r0 == 0) goto L72
            r0 = 2
        L48:
            java.lang.String r3 = "full"
            java.lang.String r2 = "part"
            if (r0 == 0) goto L82
            java.lang.String r1 = "init"
            if (r0 == r5) goto L74
            if (r0 != r6) goto L2b
            java.lang.String r0 = r8.h
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L2b
            r8.h = r2
            r4.stopRoom(r9)
            return
        L62:
            boolean r0 = r9.equals(r3)
            if (r0 == 0) goto L72
            r0 = 1
            goto L48
        L6a:
            boolean r0 = r9.equals(r2)
            if (r0 == 0) goto L72
            r0 = 0
            goto L48
        L72:
            r0 = -1
            goto L48
        L74:
            java.lang.String r0 = r8.h
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L2b
            r8.h = r3
            r4.stopRoom(r9)
            return
        L82:
            java.lang.String r0 = r8.h
            boolean r0 = android.text.TextUtils.equals(r0, r2)
            if (r0 == 0) goto L2b
            r8.h = r3
            r4.stopRoom(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271810AeG.stopRoom(java.lang.String):void");
    }

    @Override // X.InterfaceC272480AfL
    public final void V4(String str, boolean z) {
        Bundle arguments;
        InterfaceC275220Ajl currentFragment = ((InterfaceC272500AfN) this.d.LIZ(InterfaceC272500AfN.class)).getCurrentFragment();
        if (currentFragment == null) {
            return;
        }
        LiveRoomState curState = currentFragment.getRealAction().getCurState();
        LiveRoomState liveRoomState = LiveRoomState.LIVE_STARTED;
        if (curState == liveRoomState || curState == LiveRoomState.DETACHED) {
            currentFragment.getRealAction().initLogger(currentFragment.getFragment().getArguments());
            Bundle bundle = this.d.LJIILJJIL;
            if (bundle != null) {
                String string = bundle.getString("live.intent.extra.ENTER_LIVE_SOURCE");
                Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
                C271640Adz.LIZ(this.d.LJIILJJIL);
                C271450Adg.LIZ(this.d, this.e, this.f, string, enterLiveExtra);
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                if (filter != null) {
                    filter.put("action_type", str);
                }
                C271630Ady c271630Ady = this.f.LJFF;
                if (c271630Ady != null) {
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c271630Ady.LJI = str;
                }
                if (curState == liveRoomState) {
                    return;
                }
            }
        }
        if (this.c) {
            this.c = false;
            ((InterfaceC272480AfL) this.d.LIZ(InterfaceC272480AfL.class)).iA();
            return;
        }
        if (C273450Agu.LIZ.getValue().booleanValue() && (arguments = currentFragment.getFragment().getArguments()) != null && arguments.getBoolean("enter_from_detail_live")) {
            ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            Bundle enterLiveExtra2 = RoomBundleUtilsKt.getEnterLiveExtra(arguments);
            if (enterLiveExtra2 != null) {
                String string2 = enterLiveExtra2.getString("enter_method");
                if (!TextUtils.isEmpty(string2)) {
                    filter2.put("enter_method", string2);
                }
            }
        }
        if (TextUtils.equals(str, "click")) {
            currentFragment.startRoom();
            return;
        }
        C275340Ajx c275340Ajx = this.e.LJFF;
        if (c275340Ajx == null) {
            return;
        }
        if (C273490Agy.LIZ.getValue().booleanValue() && (currentFragment instanceof C04MS)) {
            C04MS c04ms = (C04MS) currentFragment;
            if (c04ms.U3().getRoomSession() != null) {
                c04ms.U3().getRoomSession().LLIIIILZ = true;
            }
        }
        if (c275340Ajx.LJIJ()) {
            currentFragment.getRealAction().onSelected(true);
        }
        c275340Ajx.LJ(c275340Ajx.d.LJIILL, currentFragment, 0L);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0AfO] */
    public C271810AeG(C271670Ae2 c271670Ae2, C271890AeO c271890AeO, C1161304Zk c1161304Zk) {
        this.d = c1161304Zk;
        this.e = c271670Ae2;
        this.f = c271890AeO;
    }

    @Override // X.InterfaceC272480AfL
    public final void Mj1(long j, Bundle bundle, C272950Ag6 c272950Ag6, String str, String str2) {
        this.c = this.d.LJIILJJIL.getBoolean("live.intent.extra.EXTRA_ROOM_MANUAL_START", false);
        this.a = new RunnableC273990Ahm(this, str2, bundle, c272950Ag6, str, j);
    }
}

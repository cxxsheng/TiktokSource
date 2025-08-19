package X;

import Y.AContinuationS301S0200000_13;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import bolts.Task;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DetailLivePreviewStatus;
import com.ss.android.ugc.aweme.feed.model.PreviewEnterLiveEvent;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0LO1, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LO1 extends C0LOB implements InterfaceC551280Lcx {
    public int b;
    public int c = -1;
    public float d = -1.0f;
    public int e;

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        VerticalViewPager verticalViewPagerLJIL;
        VerticalViewPager verticalViewPagerLJIL2 = LJIILL().kV().LJIL();
        if (verticalViewPagerLJIL2 != null) {
            verticalViewPagerLJIL2.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0LNx
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    VerticalViewPager verticalViewPagerLJIL3;
                    C0LO1 c0lo1 = this.a;
                    c0lo1.e = i;
                    if (i == 0) {
                        c0lo1.LJIILL().R90().setCalculateViewPager(false);
                        this.a.LJIL();
                        if (this.a.LJIILL().R90().isLiveMixAdaptEnable() && (verticalViewPagerLJIL3 = this.a.LJIILL().kV().LJIL()) != null) {
                            verticalViewPagerLJIL3.LJJJJIZL();
                            return;
                        }
                        return;
                    }
                    if (i != 1) {
                        return;
                    }
                    C0LO1 c0lo12 = this.a;
                    c0lo12.c = -1;
                    c0lo12.d = -1.0f;
                    c0lo12.LJIILL().R90().setCalculateViewPager(true);
                }

                /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onPageSelected(int r7) {
                    /*
                        r6 = this;
                        X.0LO1 r4 = r6.a
                        X.0LaC r0 = r4.LJIILL()
                        com.ss.android.ugc.aweme.detail.ultra.component.arch.context.PageStateContextComponent r0 = r0.Iw()
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIJJ()
                        if (r0 == 0) goto L73
                        X.0LaC r0 = r4.LJIILL()
                        com.ss.android.ugc.aweme.detail.ultra.component.arch.context.PageStateContextComponent r0 = r0.Iw()
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIJJ()
                        r5 = 1
                        if (r0 == 0) goto L73
                        boolean r0 = r0.isLive()
                        if (r0 != r5) goto L73
                        X.0LaC r0 = r4.LJIILL()
                        com.ss.android.ugc.aweme.detail.ultra.component.arch.context.PageStateContextComponent r0 = r0.Iw()
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIJJ()
                        r3 = 0
                        if (r0 == 0) goto La6
                        com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.getLiveRoom()
                        if (r0 == 0) goto La6
                        com.bytedance.tools.kcp.modelx.runtime.FlexModel r1 = com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt.getFlexOriginInstance(r0)
                    L3e:
                        boolean r0 = r1 instanceof com.bytedance.android.livesdkapi.depend.model.live.Room
                        if (r0 == 0) goto L45
                        r3 = r1
                        com.bytedance.android.livesdkapi.depend.model.live.Room r3 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r3
                    L45:
                        com.bytedance.android.livesdkapi.service.ILiveService r0 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
                        if (r0 == 0) goto La4
                        if (r3 == 0) goto La4
                        com.bytedance.android.livesdkapi.service.ILiveService r0 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                        boolean r0 = r0.isLiveTalkRoomFloatWindowShowing()
                        if (r0 == 0) goto La4
                        com.bytedance.android.livesdkapi.service.ILiveService r2 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                        long r0 = r3.getRoomId()
                        boolean r0 = r2.isEnteringLinkmicFloatWindowSameRoom(r0)
                        if (r0 != 0) goto La4
                    L6b:
                        boolean r0 = com.ss.android.ugc.aweme.live.XRtcUtils.LIZIZ()
                        if (r0 != 0) goto L89
                        if (r5 != 0) goto L89
                    L73:
                        X.0LO1 r0 = r6.a
                        r0.LJIL()
                        X.0LO1 r1 = r6.a
                        X.0LaC r0 = r1.LJIILL()
                        X.0LNm r0 = r0.R90()
                        int r0 = r0.getCurIndex()
                        r1.b = r0
                        return
                    L89:
                        int r1 = r4.c
                        X.0LaC r0 = r4.LJIILL()
                        com.ss.android.ugc.aweme.detail.ultra.component.arch.context.ViewContextComponent r0 = r0.kV()
                        com.ss.android.ugc.aweme.common.widget.VerticalViewPager r3 = r0.LJIL()
                        if (r3 == 0) goto L73
                        X.0LNh r2 = new X.0LNh
                        r2.<init>()
                        r0 = 300(0x12c, double:1.48E-321)
                        t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
                        goto L73
                    La4:
                        r5 = 0
                        goto L6b
                    La6:
                        r1 = r3
                        goto L3e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C546300LNx.onPageSelected(int):void");
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x0166  */
                /* JADX WARN: Removed duplicated region for block: B:74:0x016d  */
                /* JADX WARN: Removed duplicated region for block: B:77:0x0177 A[PHI: r14
                  0x0177: PHI (r14v3 boolean) = (r14v1 boolean), (r14v1 boolean), (r14v4 boolean), (r14v4 boolean) binds: [B:47:0x00df, B:49:0x00e5, B:64:0x013b, B:66:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onPageScrolled(int r17, float r18, int r19) throws android.content.res.Resources.NotFoundException {
                    /*
                        Method dump skipped, instructions count: 378
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C546300LNx.onPageScrolled(int, float, int):void");
                }
            });
        }
        VerticalViewPager verticalViewPagerLJIL3 = LJIILL().kV().LJIL();
        if (verticalViewPagerLJIL3 != null) {
            verticalViewPagerLJIL3.LJFF(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0LNi
                @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                    boolean z;
                    Aweme aweme;
                    float fMax;
                    float fMax2;
                    C0LO1 c0lo1 = this.a;
                    c0lo1.getClass();
                    if (f != 0.0f && c0lo1.LJIILL().Fu0().LJIJJLI().size() > c0lo1.LJIILL().Iw().LJIJJLI() + 1) {
                        if (c0lo1.LJIILL().Iw().LJIJJLI() == i) {
                            z = true;
                        } else {
                            z = false;
                        }
                        float f2 = f - 0.5f;
                        Aweme awemeLJIJJ = c0lo1.LJIILL().Iw().LJIJJ();
                        if (z) {
                            aweme = c0lo1.LJIILL().Fu0().LJIJJLI().get(c0lo1.LJIILL().Iw().LJIJJLI() + 1);
                        } else {
                            aweme = c0lo1.LJIILL().Fu0().LJIJJLI().get(i);
                        }
                        Aweme aweme2 = aweme;
                        if (awemeLJIJJ != null && aweme2 != null && awemeLJIJJ.getAwemeType() != aweme2.getAwemeType()) {
                            if (!c0lo1.LJIJJ(awemeLJIJJ) && !c0lo1.LJIJJ(aweme2)) {
                                return;
                            }
                            if (c0lo1.LJIJJ(awemeLJIJJ)) {
                                if (z) {
                                    fMax2 = Math.max(f2, 0.0f);
                                } else {
                                    fMax2 = Math.max(0.5f - f, 0.0f);
                                }
                                if (!C21621719cq.LJIILIIL(awemeLJIJJ) || awemeLJIJJ.detailLivePreviewStatus == DetailLivePreviewStatus.LIVE_PREVIEW) {
                                    return;
                                }
                                c0lo1.LJIJJLI(2 * fMax2);
                                return;
                            }
                            if (!c0lo1.LJIJJ(aweme2)) {
                                return;
                            }
                            if (z) {
                                fMax = Math.max(0.5f - f, 0.0f);
                            } else {
                                fMax = Math.max(f2, 0.0f);
                            }
                            if (!C21621719cq.LJIILIIL(aweme2) || awemeLJIJJ.detailLivePreviewStatus == DetailLivePreviewStatus.LIVE_PREVIEW) {
                                return;
                            }
                            c0lo1.LJIJJLI(2 * fMax);
                        }
                    }
                }
            });
        }
        if (Build.VERSION.SDK_INT >= 31 && TTLiveService.getLiveService() != null) {
            ILiveService liveService = TTLiveService.getLiveService();
            Intrinsics.checkNotNull(liveService);
            if (((Boolean) liveService.getLiveSettingValue("live_detail_surfaceview", Boolean.FALSE)).booleanValue() && (verticalViewPagerLJIL = LJIILL().kV().LJIL()) != null) {
                verticalViewPagerLJIL.LJIILJJIL();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6  */
    @Override // X.InterfaceC551280Lcx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onBackPressed() {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            r4 = 0
            if (r0 == 0) goto La6
            X.1Ipx r0 = X.C2399611Ipw.LIZ
            boolean r0 = r0.LIZIZ()
            java.lang.String r3 = "getLiveSettingValue(...)"
            java.lang.String r2 = "live_detail_back_press"
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.live.ILiveOuterService r1 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r1.getLiveSettingValue(r2, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L26:
            if (r0 == 0) goto La6
            X.0LaC r0 = r5.LJIILL()
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.PageStateContextComponent r0 = r0.Iw()
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r1 = r0.LJIL()
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            if (r0 == 0) goto L8d
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            X.0Avj r2 = r0.LLFZ(r1)
            java.lang.String r0 = "getLiveRoomFragmentFromViewHolder(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            boolean r0 = r2 instanceof androidx.fragment.app.Fragment
            if (r0 == 0) goto L8d
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
        L4d:
            if (r2 == 0) goto L8d
            X.0LaC r0 = r5.LJIILL()
            com.ss.android.ugc.aweme.detail.ultra.component.arch.context.PageStateContextComponent r0 = r0.Iw()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJIJJ()
            r1 = 1
            if (r0 == 0) goto L8d
            boolean r0 = r0.isLive()
            if (r0 != r1) goto L8d
            boolean r0 = r2 instanceof X.C04ZY
            if (r0 == 0) goto L8d
            X.04ZY r2 = (X.C04ZY) r2
            boolean r0 = r2.onBackPressed()
            if (r0 == 0) goto L8d
            boolean r0 = X.C927380a8D.LIZJ()
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.live.ILiveOuterService r1 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            if (r1 == 0) goto L8c
            int r0 = r5.hashCode()
            X.0a86 r0 = r1.LLIIIZ(r0)
            if (r0 == 0) goto L8c
            boolean r0 = r0.LJJJJL()
            if (r0 != 0) goto L8d
        L8c:
            r4 = 1
        L8d:
            return r4
        L8e:
            com.ss.android.ugc.aweme.live.ILiveOuterService r0 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            X.0jhD r1 = r0.LLJJJJ()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r1.LIZ(r2, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L26
        La6:
            X.0LaC r0 = r5.LJIILL()
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            androidx.fragment.app.FragmentManager r1 = r0.getSupportFragmentManager()
            java.lang.Class<X.0Avj> r0 = X.InterfaceC282640Avj.class
            java.lang.String r0 = r0.getSimpleName()
            androidx.fragment.app.Fragment r2 = r1.findFragmentByTag(r0)
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LO1.onBackPressed():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL() {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LO1.LJIL():void");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LiveOuterService.LLLLLLIL().LJLZ();
    }

    @Subscribe
    public final void onDetailPreviewEnterLiveEvent(PreviewEnterLiveEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIL();
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LiveOuterService.LLLLLLIL().LJLZ();
        C0BI6.LIZ(LJIILL().getActivity().getIntent());
    }

    public final boolean LJIJJ(Aweme aweme) {
        if (C21621719cq.LJIILIIL(aweme) || aweme.getAwemeType() == 5000 || aweme.getAwemeType() == 8000 || aweme.getAwemeType() == 115) {
            return true;
        }
        C562730LvQ c562730LvQ = C1994307ko.b;
        FragmentActivity activity = LJIILL().getActivity();
        c562730LvQ.getClass();
        if (C562730LvQ.LIZ(activity).isCommerceHybridPage()) {
            return true;
        }
        return false;
    }

    @Subscribe
    public final void onDeleteLivePreviewEvent(C0LNJ event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.equals(C549580LaD.LIZ(LJIILL()), event.LIZIZ) || event.LIZ == null) {
            return;
        }
        if (Intrinsics.areEqual("draw", event.LIZJ)) {
            Task<Void> taskDelay = Task.delay(500L);
            AContinuationS301S0200000_13 aContinuationS301S0200000_13 = new AContinuationS301S0200000_13(event, this, 3);
            Executor executor = Task.UI_THREAD_EXECUTOR;
            taskDelay.continueWith(aContinuationS301S0200000_13, executor);
            Task.delay(700L).continueWith(new AContinuationS301S0200000_13(event, this, 4), executor);
            return;
        }
        if (!Intrinsics.areEqual("boost", event.LIZJ) || event.LIZ == LJIILL().Iw().LJIJJ() || event.LIZ == null) {
            return;
        }
        IFeedDataContext iFeedDataContextFeedDataContext = LJIILL().R90().feedDataContext();
        Aweme aweme = event.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        iFeedDataContextFeedDataContext.LJIIJ(aid, "none");
    }

    public final void LJIJJLI(float f) {
        String eventType = LJIILL().LJJIL().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        int i = 0;
        if (!C912950Zkw.LIZ(eventType) && (LiveOuterService.LLLLLLIL().LJJII(eventType) || Intrinsics.areEqual(eventType, "homepage_square"))) {
            return;
        }
        CleanModeCommand lastCommand = CleanModeServiceImpl.LJJIIJ().getLastCommand(LJIILL().getFragment(), C549580LaD.LIZ(LJIILL()));
        if (lastCommand != null && lastCommand.LIZ && lastCommand.LJII()) {
            return;
        }
        View view = LJIILL().kV().LJJIII().getView();
        if (view != null) {
            view.setAlpha(f);
        }
        View view2 = LJIILL().kV().LJJIII().getView();
        if (view2 != null) {
            if (f <= 0.0f) {
                i = 8;
            }
            view2.setVisibility(i);
        }
    }
}

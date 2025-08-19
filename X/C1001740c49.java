package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.HalfDismissAnimType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.NearbyHalfEntranceDismissSetting;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.animator.HalfToEntranceDismissAnimator;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.locallife.aweme.groupon.struct.AnimationConfig;
import com.bytedance.locallife.aweme.groupon.struct.CloseAnimationConfig;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c49, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001740c49 implements InterfaceC1001950c4U {
    public static final /* synthetic */ int LJII = 0;
    public final NearbyPageType LIZ;
    public final C1001780c4D LIZIZ;
    public final PriorityBlockingQueue<InterfaceC1001900c4P> LIZJ;
    public boolean LIZLLL;
    public FrequencyInfo LJ;
    public final RunnableC1001940c4T LJFF;
    public final TransmitHandler LJI;

    public final void LIZIZ() {
        if (!this.LIZLLL) {
            try {
                LIZLLL();
                this.LIZIZ.LIZ.actualClose();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.dis17.nea158", "act3clo", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.LIZLLL = true;
            QmiHandler.removeCallbacks2(this.LJI, this.LJFF);
        }
    }

    public final void LIZLLL() {
        C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.LIZ);
        if (nearbyHalfDialogMobHelperLIZ != null) {
            HashMap map = new HashMap();
            map.put("page_type", String.valueOf(nearbyHalfDialogMobHelperLIZ.LIZ.getServerCode()));
            map.put("life_homepage_fresh_type", C997300bwz.LIZIZ(nearbyHalfDialogMobHelperLIZ.LIZ));
            NearbyHalfDialogMobHelper.LIZIZ(map);
            NearbyPageType nearbyPageType = nearbyHalfDialogMobHelperLIZ.LIZ;
            if (nearbyPageType == NearbyPageType.TAB_GROUP_BUY) {
                map.put("life_extra_info", C987290bgq.LIZIZ(nearbyPageType));
            }
            C1002310c54.LIZJ("nearby_half_screen_close_animation_done", map);
        }
    }

    public final void LIZJ() {
        String module;
        Pair<Boolean, FrequencyInfo> pairLIZ;
        Integer numValueOf;
        InterfaceC1001900c4P c1001770c4C;
        AnimationConfig animationConfig;
        AnimationConfig animationConfig2;
        this.LIZJ.clear();
        C1001780c4D c1001780c4D = this.LIZIZ;
        InterfaceC983780bbB interfaceC983780bbBLIZ = C981170bWy.LIZ(this.LIZ);
        CloseAnimationConfig closeAnimationConfig = c1001780c4D.LIZJ;
        Integer numValueOf2 = null;
        if (closeAnimationConfig == null || (pairLIZ = closeAnimationConfig.getAnimControlInfo()) == null) {
            CloseAnimationConfig closeAnimationConfig2 = c1001780c4D.LIZJ;
            if (closeAnimationConfig2 != null) {
                module = closeAnimationConfig2.getModule();
            } else {
                module = null;
            }
            pairLIZ = C983790bbC.LIZ(C547560LSt.LJFF(module), interfaceC983780bbBLIZ);
        }
        if (interfaceC983780bbBLIZ != null && pairLIZ.getFirst().booleanValue() && c1001780c4D.LIZIZ != HalfDismissAnimType.NORMAL) {
            this.LJ = pairLIZ.getSecond();
            CloseAnimationConfig closeAnimationConfig3 = this.LIZIZ.LIZJ;
            if (closeAnimationConfig3 != null && (animationConfig2 = closeAnimationConfig3.getAnimationConfig()) != null) {
                numValueOf = Integer.valueOf(animationConfig2.getContainerAnimType());
            } else {
                numValueOf = null;
            }
            if (C547560LSt.LIZIZ(0, numValueOf) > 0) {
                int i = C1001800c4F.LIZ[this.LIZIZ.LIZIZ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            c1001770c4C = null;
                        } else {
                            c1001770c4C = new C1001840c4J(interfaceC983780bbBLIZ, this, this.LIZIZ);
                        }
                    } else {
                        c1001770c4C = new HalfToEntranceDismissAnimator(interfaceC983780bbBLIZ, this, this.LIZIZ);
                    }
                } else {
                    Application application = ApplicationHolder.getApplication();
                    Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                    c1001770c4C = new C1001770c4C(this, application, this.LIZIZ);
                }
                if (!this.LIZJ.contains(c1001770c4C)) {
                    this.LIZJ.add(c1001770c4C);
                }
            } else {
                c1001770c4C = null;
            }
            CloseAnimationConfig closeAnimationConfig4 = c1001780c4D.LIZJ;
            if (closeAnimationConfig4 != null && (animationConfig = closeAnimationConfig4.getAnimationConfig()) != null) {
                numValueOf2 = Integer.valueOf(animationConfig.getTargetAnimType());
            }
            if (C547560LSt.LIZIZ(0, numValueOf2) > 0 && !(c1001770c4C instanceof InterfaceC1002000c4Z)) {
                C1001730c48 c1001730c48 = new C1001730c48(interfaceC983780bbBLIZ, this, c1001780c4D);
                if (!this.LIZJ.contains(c1001730c48)) {
                    this.LIZJ.add(c1001730c48);
                }
            }
            if (this.LIZJ.isEmpty()) {
                PriorityBlockingQueue<InterfaceC1001900c4P> priorityBlockingQueue = this.LIZJ;
                Application application2 = ApplicationHolder.getApplication();
                Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
                priorityBlockingQueue.add(new C1001770c4C(this, application2, c1001780c4D));
            }
        } else if (c1001780c4D.LIZ.getHalfType() == NearbyHalfType.COMMON_HALF) {
            PriorityBlockingQueue<InterfaceC1001900c4P> priorityBlockingQueue2 = this.LIZJ;
            Application application3 = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application3, "getApplication(...)");
            priorityBlockingQueue2.add(new C1001770c4C(this, application3, c1001780c4D));
        }
        if (this.LIZJ.isEmpty()) {
            LIZIZ();
            return;
        }
        InterfaceC1001900c4P interfaceC1001900c4PPoll = this.LIZJ.poll();
        if (interfaceC1001900c4PPoll != null) {
            interfaceC1001900c4PPoll.F();
        }
        if (!((Boolean) NearbyHalfEntranceDismissSetting.LIZIZ.getValue()).booleanValue()) {
            return;
        }
        QmiHandler.removeCallbacks2(this.LJI, this.LJFF);
        this.LJI.postDelayed(this.LJFF, ((Number) NearbyHalfEntranceDismissSetting.LIZ.getValue()).intValue());
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0c4T] */
    public C1001740c49(NearbyPageType pageType, C1001780c4D animConfig) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(animConfig, "animConfig");
        this.LIZ = pageType;
        this.LIZIZ = animConfig;
        this.LIZJ = new PriorityBlockingQueue<>();
        this.LJFF = new Runnable() { // from class: X.0c4T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ();
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NearbyHalfDismissAnimationHandler_<init>_handler");
        this.LJI = transmitHandler;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e7, code lost:
    
        if (r11 != false) goto L27;
     */
    @Override // X.InterfaceC1001950c4U
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.InterfaceC1001900c4P r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1001740c49.LIZ(X.0c4P, boolean):void");
    }
}

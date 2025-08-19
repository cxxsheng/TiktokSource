package Y;

import X.C1ELJ;
import X.C1ELK;
import X.C1EMY;
import X.C1EMZ;
import X.C2215191BgA;
import X.C2268501Djx;
import X.C2292831Ei6;
import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.als.ThreadUtility;
import com.bytedance.android.livesdk.drawer.LiveDrawerDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.xelement.input.LynxInputScrollHelper;
import com.bytedance.ies.xelement.viewpager.LynxFoldView;
import com.bytedance.ies.xelement.viewpager.LynxTabBarView;
import com.bytedance.ies.xelement.viewpager.viewpager.BaseLynxViewPager;
import com.bytedance.sdk.bdlynx.navigator.BDLynxNavigationModule;
import com.bytedance.xelement.markdown.MarkdownShadowNode;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.view.dtxt.DouIMTextView;
import com.ss.android.ugc.aweme.live.LivePlayActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class ARunnableS385S0100000_49 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$0(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        ((ComponentActivity) aRunnableS385S0100000_49.l0).invalidateMenu();
    }

    public static final void run$1(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        ActivityCompat.lambda$recreate$0((Activity) aRunnableS385S0100000_49.l0);
    }

    public static final void run$10(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        ((LiveDrawerDialog) aRunnableS385S0100000_49.l0).lambda$dismissWhenEnterMultiWinMode$1();
    }

    public static final void run$14(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        ((DmtToast) aRunnableS385S0100000_49.l0).lambda$cancel$0();
    }

    public static final void run$15(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        ((DmtToast) aRunnableS385S0100000_49.l0).lambda$show$1();
    }

    public static final void run$2(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        ProcessLifecycleOwner.delayedPauseRunnable$lambda$0((ProcessLifecycleOwner) aRunnableS385S0100000_49.l0);
    }

    public static final void run$23(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        LynxFoldView.m560updateTabViewOnLynxUITree$lambda0((LynxFoldView) aRunnableS385S0100000_49.l0);
    }

    public static final void run$8(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        BDLynxNavigationModule.m629registerRoute$lambda0((ReadableMap) aRunnableS385S0100000_49.l0);
    }

    public static final void run$9(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        LivePlayActivity.q4((LivePlayActivity) aRunnableS385S0100000_49.l0);
    }

    @Override // java.lang.Runnable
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
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                run$25(this);
                break;
            case 26:
                run$26(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$21(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        ((MarkdownShadowNode) aRunnableS385S0100000_49.l0).markDirty();
    }

    public static final void run$3(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        throw ((ThreadUtility.IncorrectThreadException) aRunnableS385S0100000_49.l0);
    }

    public static final void run$5(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        ((C1EMZ) aRunnableS385S0100000_49.l0).FV();
    }

    public static final void run$6(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        ((C1EMY) aRunnableS385S0100000_49.l0).FV();
    }

    public static final void run$11(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        ((C1ELJ) aRunnableS385S0100000_49.l0).LIZ.d.mTopBarContainer.setVisibility(8);
    }

    public static final void run$12(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        ((C1ELK) aRunnableS385S0100000_49.l0).LIZ.d.mTopBarContainer.setVisibility(8);
    }

    public static final void run$16(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        ((LynxUI) aRunnableS385S0100000_49.l0).setVisibilityForView(4);
    }

    public static final void run$17(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        ((LynxUI) aRunnableS385S0100000_49.l0).setVisibilityForView(0);
    }

    public static final void run$22(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        DouIMTextView douIMTextView = (DouIMTextView) aRunnableS385S0100000_49.l0;
        View.OnLongClickListener onLongClickListener = douIMTextView.x;
        if (onLongClickListener != null) {
            onLongClickListener.onLongClick(douIMTextView);
        }
    }

    public static final void run$24(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        LynxTabBarView this$0 = (LynxTabBarView) aRunnableS385S0100000_49.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.bindTabOnSelectedListener();
    }

    public static final void run$4(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        C1EMZ c1emz = (C1EMZ) aRunnableS385S0100000_49.l0;
        c1emz.y.setVisibility(0);
        c1emz.B.setVisibility(0);
    }

    public static final void run$7(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        BaseLynxViewPager this$0 = (BaseLynxViewPager) aRunnableS385S0100000_49.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.notifyDefaultTabSelected();
    }

    public static final void run$13(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        C2268501Djx c2268501Djx = (C2268501Djx) aRunnableS385S0100000_49.l0;
        c2268501Djx.LIZIZ(c2268501Djx.LJIIIZ);
        C2215191BgA.LIZIZ("HH", "unbind Handoff Service", null);
        try {
            c2268501Djx.LJFF.a.unbindService(c2268501Djx.LJI);
        } catch (Throwable unused) {
        }
    }

    public static final void run$18(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) aRunnableS385S0100000_49.l0;
        markdownShadowNode.o = markdownShadowNode.f8150m;
        markdownShadowNode.r = false;
        markdownShadowNode.I = false;
        markdownShadowNode.f8148J = false;
        markdownShadowNode.K = 0L;
        markdownShadowNode.L = 0;
        markdownShadowNode.markDirty();
    }

    public static final void run$25(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        LynxInputScrollHelper this$0 = (LynxInputScrollHelper) aRunnableS385S0100000_49.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LJFF.start();
        this$0.LIZJ();
    }

    public static final void run$26(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        LynxInputScrollHelper this$0 = (LynxInputScrollHelper) aRunnableS385S0100000_49.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LJFF.start();
        this$0.LIZJ();
    }

    public static final void run$20(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) aRunnableS385S0100000_49.l0;
        markdownShadowNode.f8149O = true;
        markdownShadowNode.g = null;
        markdownShadowNode.h = null;
        markdownShadowNode.i = null;
        markdownShadowNode.j = null;
        markdownShadowNode.o = 0;
        markdownShadowNode.r = false;
        markdownShadowNode.s = 0;
        markdownShadowNode.f8151t = 0;
        markdownShadowNode.x = 0.0f;
        markdownShadowNode.y = 0.0f;
        markdownShadowNode.z = 0.0f;
        markdownShadowNode.I = false;
        markdownShadowNode.f8148J = false;
        markdownShadowNode.K = 0L;
        markdownShadowNode.L = 0;
        markdownShadowNode.M = null;
    }

    public static final void run$19(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        boolean z;
        MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) aRunnableS385S0100000_49.l0;
        boolean z2 = false;
        if (!markdownShadowNode.f8148J && markdownShadowNode.n == 1 && markdownShadowNode.l > 0.0f && !markdownShadowNode.r) {
            z = true;
        } else {
            z = false;
        }
        if (markdownShadowNode.q > 0.0f) {
            C2292831Ei6 c2292831Ei6 = markdownShadowNode.N;
            if (Float.compare(c2292831Ei6.LJ, c2292831Ei6.LIZIZ) != 0) {
                z2 = true;
            }
        }
        if (z || z2) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            float f = markdownShadowNode.p;
            long jMax = 0;
            if (f > 0.0f) {
                jMax = Math.max(0L, (markdownShadowNode.K + ((long) (1000.0d / f))) - jElapsedRealtime);
            }
            if (!z2) {
                jMax = Math.max(jMax, (markdownShadowNode.K + ((long) (1000.0d / markdownShadowNode.l))) - jElapsedRealtime);
            }
            ARunnableS385S0100000_49 aRunnableS385S0100000_492 = new ARunnableS385S0100000_49(markdownShadowNode, 21);
            if (markdownShadowNode.F != null) {
                markdownShadowNode.G.postDelayed(aRunnableS385S0100000_492, jMax);
            } else {
                UIThreadUtils.runOnUiThread(aRunnableS385S0100000_492, jMax);
            }
        }
    }

    public ARunnableS385S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}

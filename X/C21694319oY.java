package X;

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Window;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdkapi.model.WindowFpsConfig;
import com.bytedance.common.jato.views.fps.WindowFPSManager;
import com.bytedance.common.jato.views.fps.WindowState;
import com.bytedance.common.jato.views.fps.WindowStateListener;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.19oY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21694319oY {
    public static C21694319oY LJI;
    public final HashMap<String, Integer> LIZIZ;
    public final HashMap<Integer, WindowState> LIZJ = new HashMap<>();
    public int LIZLLL = -1;
    public String LJ = null;
    public final RunnableC21694419oZ LJFF = new Runnable() { // from class: X.19oZ
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C21694319oY c21694319oY = this.a;
            int iLJFF = c21694319oY.LJFF(c21694319oY.LJ);
            C21694319oY c21694319oY2 = this.a;
            WindowState windowState = c21694319oY2.LIZJ.get(Integer.valueOf(c21694319oY2.LIZLLL));
            C21694319oY c21694319oY3 = this.a;
            c21694319oY3.LIZLLL = -1;
            c21694319oY3.LJ = null;
            if (iLJFF > 0 && windowState != null) {
                windowState.setTargetFPSSelfWindow(iLJFF);
            }
        }
    };
    public final WindowFPSManager LIZ = WindowFPSManager.getInstance();

    public static boolean LJ() {
        return C21694519oa.LIZ.getValue().LIZ;
    }

    public static C21694319oY LJI() {
        if (LJI == null) {
            synchronized (C21694319oY.class) {
                if (LJI == null) {
                    LJI = new C21694319oY();
                }
            }
        }
        return LJI;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.19oZ] */
    public C21694319oY() {
        HashMap<String, Integer> map = new HashMap<>();
        WindowFpsConfig value = C21694519oa.LIZ.getValue();
        map.put("com.bytedance.android.livesdk.livecommerce.iron.ui.IronPromotionListFragment", Integer.valueOf(value.LIZJ));
        map.put("com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListFragment", Integer.valueOf(value.LIZJ));
        map.put("com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment", Integer.valueOf(value.LIZJ));
        map.put("com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesDialogFragment", Integer.valueOf(value.LIZLLL));
        map.put("com.ss.android.ugc.aweme.trade.goods.view.GoodsDetailDialogFragment", Integer.valueOf(value.LIZLLL));
        map.put("live.LivePlayActivity", Integer.valueOf(value.mActivityFps));
        map.put("live.LivePlayActivityV2", Integer.valueOf(value.mActivityFps));
        map.put("detail.ui.DetailActivity", Integer.valueOf(value.mActivityFps));
        this.LIZIZ = map;
    }

    public final int LJFF(String str) {
        Integer num;
        if (TextUtils.isEmpty(str) || (num = this.LIZIZ.get(str)) == null || num.intValue() <= 0) {
            return -1;
        }
        return num.intValue();
    }

    public final void LIZ(Activity activity) {
        WindowState windowStateAttachWindow;
        if (!LJ() || activity == null || activity.getWindow() == null || (windowStateAttachWindow = this.LIZ.attachWindow(activity, activity.getLocalClassName(), activity.getWindow(), null)) == null) {
            return;
        }
        LJII(activity, true);
        this.LIZJ.put(Integer.valueOf(activity.getWindow().hashCode()), windowStateAttachWindow);
    }

    public final void LIZJ(Activity activity) {
        WindowState windowStateRemove;
        if (LJ() && activity != null && activity.getWindow() != null && (windowStateRemove = this.LIZJ.remove(Integer.valueOf(activity.getWindow().hashCode()))) != null) {
            windowStateRemove.setTargetFPSSelfWindow(-1);
            this.LIZ.detachWindow(activity, windowStateRemove);
        }
    }

    public final void LJIIIIZZ(Activity activity) {
        if (!LJ() || activity == null || activity.getWindow() == null || LJFF(activity.getLocalClassName()) < 0) {
            return;
        }
        this.LIZLLL = -1;
        this.LJ = null;
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJFF);
        WindowState windowState = this.LIZJ.get(Integer.valueOf(activity.getWindow().hashCode()));
        if (windowState != null) {
            windowState.setTargetFPSSelfWindow(-1);
        }
    }

    public final void LJII(Activity activity, boolean z) {
        long j;
        if (!LJ() || activity == null || activity.getWindow() == null || LJFF(activity.getLocalClassName()) < 0) {
            return;
        }
        this.LIZLLL = -1;
        this.LJ = null;
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.LJFF);
        if (z) {
            j = C21694519oa.LIZ.getValue().mDurationEnterRoomDelay;
        } else {
            j = C21694519oa.LIZ.getValue().mDurationAnimDelay;
        }
        if (j > 0) {
            this.LIZLLL = activity.getWindow().hashCode();
            this.LJ = activity.getLocalClassName();
            GlobalHandler.LIZIZ().postDelayed(this.LJFF, j);
        }
    }

    public final void LIZLLL(Activity activity, String str, Window window) {
        WindowState windowStateRemove;
        if (LJ() && activity != null && !TextUtils.isEmpty(str) && window != null && (windowStateRemove = this.LIZJ.remove(Integer.valueOf(window.hashCode()))) != null) {
            windowStateRemove.setStateListener(null);
            this.LIZ.detachWindow(activity, windowStateRemove);
        }
    }

    public final void LJIIIZ(Activity activity, String str, Window window) {
        WindowState windowState;
        if (LJ() && activity != null && !TextUtils.isEmpty(str) && window != null && (windowState = this.LIZJ.get(Integer.valueOf(window.hashCode()))) != null && C21694519oa.LIZ.getValue().LIZIZ) {
            windowState.setStopBackgroundFrame(true);
        }
    }

    public final void LJIIJ(Activity activity, String str, Window window) {
        WindowState windowState;
        if (LJ() && activity != null && !TextUtils.isEmpty(str) && window != null && (windowState = this.LIZJ.get(Integer.valueOf(window.hashCode()))) != null) {
            windowState.setStopBackgroundFrame(false);
        }
    }

    public final void LIZIZ(Activity activity, String str, Window window, final Function2<Boolean, Integer, Unit> function2) {
        int iLJFF;
        WindowState windowStateAttachWindow;
        if (!LJ() || activity == null || TextUtils.isEmpty(str) || window == null || (iLJFF = LJFF(str)) < 0 || (windowStateAttachWindow = this.LIZ.attachWindow(activity, str, window, null)) == null) {
            return;
        }
        windowStateAttachWindow.setOtherBgMinInterval(iLJFF);
        windowStateAttachWindow.setStateListener(new WindowStateListener() { // from class: X.19oX
            @Override // com.bytedance.common.jato.views.fps.WindowStateListener
            public final void onMotionEventToWindow(WindowState windowState, MotionEvent motionEvent) {
            }

            @Override // com.bytedance.common.jato.views.fps.WindowStateListener
            public final void onWindowPreDrawFrame(WindowState windowState) {
            }

            @Override // com.bytedance.common.jato.views.fps.WindowStateListener
            public final void onWindowLimitChanged(WindowState windowState, boolean z, int i) {
                Function2 function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.valueOf(z), Integer.valueOf(i));
                }
            }
        });
        this.LIZJ.put(Integer.valueOf(window.hashCode()), windowStateAttachWindow);
    }
}

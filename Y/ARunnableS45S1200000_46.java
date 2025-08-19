package Y;

import X.AbstractC1298010jm0;
import X.AbstractC2206101BFt;
import X.C1BGL;
import X.C1BGM;
import X.C20059413Tx;
import X.C2178761A8p;
import X.C2178841A8x;
import X.C2206211BGe;
import X.InterfaceC2206251BGi;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class ARunnableS45S1200000_46 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS45S1200000_46 aRunnableS45S1200000_46) {
        final AbstractC2206101BFt detector = (AbstractC2206101BFt) aRunnableS45S1200000_46.l1;
        final C1BGL this$0 = (C1BGL) aRunnableS45S1200000_46.l2;
        final String msg = aRunnableS45S1200000_46.s0;
        Intrinsics.checkNotNullParameter(detector, "$detector");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(msg, "$msg");
        final long j = detector.LIZJ;
        Runnable runnable = new Runnable() { // from class: X.1BGR
            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                C1BGL this$02 = this$0;
                AbstractC2206101BFt detector2 = detector;
                String msg2 = msg;
                long j2 = j;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(detector2, "$detector");
                Intrinsics.checkNotNullParameter(msg2, "$msg");
                if (!this$02.LJIIIIZZ) {
                    if (this$02.LJIIIZ != null && detector2.LIZIZ) {
                        C1703300uJh.LIZ(this$02.LIZ, this$02.LJIIJ);
                        InterfaceC2206251BGi interfaceC2206251BGi = this$02.LJIIJJI;
                        if (interfaceC2206251BGi != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("clear deduplication, because of detector(");
                            sb.append(detector2);
                            sb.append("), when ");
                            sb.append(msg2);
                            interfaceC2206251BGi.log(StringBuilderCache.release(sb));
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(detector2);
                    sb2.append('.');
                    sb2.append(msg2);
                    String strRelease = StringBuilderCache.release(sb2);
                    if (!this$02.LJII && j2 <= 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    this$02.LJ(strRelease, z, new C1298000jlz(detector2.LIZ));
                }
            }
        };
        this$0.getClass();
        C1BGL.LJFF(j, runnable);
    }

    public static final void run$2(ARunnableS45S1200000_46 aRunnableS45S1200000_46) throws JSONException {
        C2178841A8x c2178841A8x = (C2178841A8x) aRunnableS45S1200000_46.l1;
        String str = aRunnableS45S1200000_46.s0;
        JSONObject jSONObject = (JSONObject) aRunnableS45S1200000_46.l2;
        c2178841A8x.getClass();
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEvent event ");
            sb.append(str);
            TTVideoEngineLog.i("AppLogEngineUploader", StringBuilderCache.release(sb));
        }
        C2178841A8x.LIZIZ();
        if (C2178841A8x.LIZIZ != null && C2178841A8x.LIZJ != null) {
            try {
                jSONObject.put("session_id", (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C2178841A8x.LIZIZ, null, new Object[0]));
                jSONObject.put("auto_report", 1);
                AtomicInteger atomicInteger = C2178841A8x.LJ;
                if (1 == atomicInteger.get()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C2178841A8x.LIZJ, null, new Object[]{c2178841A8x.LIZ, str, jSONObject});
                } else if (2 == atomicInteger.get()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C2178841A8x.LIZJ, null, new Object[]{str, jSONObject});
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.log.app28", "lameve2", "java/lang/Exception", ProfileManager.VERSION);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("upload error ");
                    sb2.append(e.toString());
                    TTVideoEngineLog.e("AppLogEngineUploader", StringBuilderCache.release(sb2));
                }
            }
        }
        VideoEventManager.showEvent(jSONObject);
        C2178761A8p.LIZ.getClass();
        if (PlayerSettingCenter.INSTANCE.getEnablePlayerInstanceMonitor()) {
            if (str.equals("video_playq")) {
                C20059413Tx.LIZJ().onEvent("simkitdemo_one_play_event", jSONObject);
            } else {
                C20059413Tx.LIZJ().onEvent("simkitdemo_mdl_log", jSONObject);
            }
        }
    }

    public static final void run$1(ARunnableS45S1200000_46 aRunnableS45S1200000_46) {
        C2206211BGe c2206211BGe;
        boolean globalVisibleRect;
        int i;
        boolean z;
        String str;
        String shortString;
        C1BGM this$0 = (C1BGM) aRunnableS45S1200000_46.l1;
        AbstractC1298010jm0 targetReason = (AbstractC1298010jm0) aRunnableS45S1200000_46.l2;
        String source = aRunnableS45S1200000_46.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(targetReason, "$targetReason");
        Intrinsics.checkNotNullParameter(source, "$source");
        String simpleName = null;
        this$0.LJIILJJIL = null;
        long jNanoTime = System.nanoTime();
        if (this$0.LJIJ && this$0.LJIJI) {
            Object parent = this$0.LIZJ.getParent();
            if (this$0.LIZJ.getVisibility() != 0 || parent == null || ((this$0.LIZJ.getAlpha() == 0.0f && (!(parent instanceof RecyclerView) || !((RecyclerView) parent).isAnimating())) || !this$0.LIZJ.isShown() || ((parent instanceof View) && !C1BGM.LIZ((View) parent)))) {
                StringBuilder sb = new StringBuilder("visibility(");
                sb.append(this$0.LIZJ.getVisibility());
                sb.append("), alpha(");
                sb.append(this$0.LIZJ.getAlpha());
                sb.append(") or parent(");
                ViewParent parent2 = this$0.LIZJ.getParent();
                if (parent2 != null) {
                    simpleName = parent2.getClass().getSimpleName();
                }
                sb.append((Object) simpleName);
                sb.append(')');
                this$0.LJIJJ = sb.toString();
                c2206211BGe = C1BGM.LJJI;
            } else {
                Rect rect = C1BGM.LJJ;
                rect.setEmpty();
                if (this$0.LJIIIIZZ) {
                    try {
                        globalVisibleRect = C1BGM.LIZLLL(this$0.LIZJ);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.sight.SightChecker", "computeVisibility", "java/lang/Exception", ProfileManager.VERSION);
                        InterfaceC2206251BGi interfaceC2206251BGi = this$0.LJII;
                        if (interfaceC2206251BGi != null) {
                            interfaceC2206251BGi.log("getGlobalVisibleRect, optimize error, optimizeClip: false, e: " + e);
                        }
                        globalVisibleRect = this$0.LIZJ.getGlobalVisibleRect(C1BGM.LJJ);
                    }
                } else {
                    globalVisibleRect = this$0.LIZJ.getGlobalVisibleRect(rect);
                }
                Rect rect2 = C1BGM.LJJ;
                int i2 = rect2.top;
                int i3 = rect2.left;
                if (!globalVisibleRect) {
                    this$0.LJIJJ = "globalVisibleRect(" + rect2.toShortString() + ')';
                    c2206211BGe = C1BGM.LJJI;
                } else {
                    View rootView = this$0.LIZJ.getRootView();
                    int i4 = rect2.bottom;
                    int i5 = rect2.right;
                    if (i4 > 0 && i4 > rootView.getTop()) {
                        if (i2 < this$0.LJIIL && i2 < rootView.getBottom()) {
                            if (i5 > 0 && i5 > rootView.getLeft()) {
                                if (i3 < this$0.LJIIJJI && i3 <= rootView.getRight()) {
                                    Rect rect3 = this$0.LJIIZILJ;
                                    if (rect3 != null && !rect2.intersect(rect3)) {
                                        Rect rect4 = this$0.LJIIZILJ;
                                        if (rect4 == null) {
                                            shortString = null;
                                        } else {
                                            shortString = rect4.toShortString();
                                        }
                                        this$0.LJIJJ = Intrinsics.stringPlus("visibleRect: ", shortString);
                                        z = false;
                                        i = 0;
                                    } else {
                                        try {
                                            if (!((ArrayList) this$0.LJIILLIIL).isEmpty()) {
                                                this$0.LJI();
                                            }
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.b.ie.sight.SightChecker", "computeVisibility", "java/lang/Exception", ProfileManager.VERSION);
                                            InterfaceC2206251BGi interfaceC2206251BGi2 = this$0.LJII;
                                            if (interfaceC2206251BGi2 != null) {
                                                interfaceC2206251BGi2.log(Intrinsics.stringPlus("updateRectByMask, error, e: ", e2));
                                            }
                                        }
                                        Rect rect5 = C1BGM.LJJ;
                                        float fMin = Math.min(rect5.width() / this$0.LIZJ.getWidth(), rect5.height() / this$0.LIZJ.getHeight());
                                        i = (int) (100 * fMin);
                                        if ((!this$0.LJIILIIL || fMin <= this$0.LJFF) && fMin <= this$0.LJ) {
                                            z = false;
                                            str = "masks or percent";
                                        } else {
                                            z = true;
                                            str = "null";
                                        }
                                        this$0.LJIJJ = str;
                                    }
                                    c2206211BGe = C1BGM.LJJIFFI;
                                    c2206211BGe.LIZ = z;
                                    c2206211BGe.LIZIZ = i;
                                } else {
                                    this$0.LJIJJ = "右边出屏幕";
                                }
                            } else {
                                this$0.LJIJJ = "左边出屏幕";
                            }
                        } else {
                            this$0.LJIJJ = "底部出屏幕";
                        }
                    } else {
                        this$0.LJIJJ = "顶部出屏幕";
                    }
                    i = 0;
                    z = false;
                    c2206211BGe = C1BGM.LJJIFFI;
                    c2206211BGe.LIZ = z;
                    c2206211BGe.LIZIZ = i;
                }
            }
        } else {
            this$0.LJIJJ = "activityActive(" + this$0.LJIJ + "), appActive(" + this$0.LJIJI + ')';
            c2206211BGe = C1BGM.LJJI;
        }
        if (this$0.LJIIJ && c2206211BGe.LIZ && !this$0.LJIILIIL) {
            this$0.LIZJ(true, targetReason);
            this$0.LIZIZ(c2206211BGe.LIZIZ, source);
        } else {
            this$0.LIZIZ(c2206211BGe.LIZIZ, source);
            this$0.LIZJ(c2206211BGe.LIZ, targetReason);
        }
        long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000;
        if (this$0.LJII != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("source: ");
            sb2.append(source);
            sb2.append(", checkVisibility, duration: ");
            sb2.append(jNanoTime2);
            sb2.append(" microsecond, visible: ");
            sb2.append(this$0.LJIILIIL);
            sb2.append(", reason: ");
            sb2.append(this$0.LJIJJ);
            this$0.LJII.log(StringBuilderCache.release(sb2));
        }
    }

    public ARunnableS45S1200000_46(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}

package X;

import Y.ARunnableS376S0100000_40;
import android.app.Activity;
import android.graphics.ColorSpace;
import android.os.Build;
import android.os.Process;
import android.view.Choreographer;
import android.view.Display;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20038513Lw implements InterfaceC1288720jX1 {
    public static Method LJIIIIZZ;
    public Choreographer LIZLLL;
    public String LIZ = "";
    public final AtomicInteger LIZIZ = new AtomicInteger();
    public final AtomicInteger LIZJ = new AtomicInteger();
    public float LJ = 0.0f;
    public Display LJFF = null;
    public float[] LJI = null;
    public Display.Mode[] LJII = null;

    public C20038513Lw() {
        if (Process.myPid() == Process.myTid()) {
            this.LIZLLL = Choreographer.getInstance();
        } else {
            MainThreadExecutor.INSTANCE.execute(new ARunnableS376S0100000_40(this, 36));
        }
    }

    public final String LIZJ() {
        Display.Mode[] modeArr = this.LJII;
        if (modeArr == null || modeArr.length == 0) {
            return "";
        }
        float f = 0.0f;
        Display.Mode mode = null;
        for (Display.Mode mode2 : modeArr) {
            float physicalWidth = mode2.getPhysicalWidth() * mode2.getPhysicalHeight();
            if (f < physicalWidth) {
                mode = mode2;
                f = physicalWidth;
            }
        }
        if (mode == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(mode.getPhysicalWidth());
        sb.append("x");
        sb.append(mode.getPhysicalHeight());
        return StringBuilderCache.release(sb);
    }

    public final String LIZLLL() {
        Display.Mode[] modeArr = this.LJII;
        if (modeArr == null || modeArr.length == 0) {
            return "";
        }
        float f = 2.14748365E9f;
        Display.Mode mode = null;
        for (Display.Mode mode2 : modeArr) {
            float physicalWidth = mode2.getPhysicalWidth() * mode2.getPhysicalHeight();
            if (f > physicalWidth) {
                mode = mode2;
                f = physicalWidth;
            }
        }
        if (mode == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(mode.getPhysicalWidth());
        sb.append("x");
        sb.append(mode.getPhysicalHeight());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1288720jX1
    public final String LIZ(String str) {
        return this.LIZ;
    }

    @Override // X.InterfaceC1288720jX1
    public final void start(String str) {
        if (this.LIZLLL != null) {
            final int iIncrementAndGet = this.LIZIZ.incrementAndGet();
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.13Lu
                @Override // java.lang.Runnable
                public final void run() {
                    Display defaultDisplay;
                    C20038513Lw c20038513Lw = this.a;
                    int i = iIncrementAndGet;
                    c20038513Lw.getClass();
                    Activity topActivity = ActivityStack.getTopActivity();
                    if (topActivity != null) {
                        if (Build.VERSION.SDK_INT >= 30) {
                            defaultDisplay = topActivity.getDisplay();
                        } else {
                            defaultDisplay = topActivity.getWindowManager().getDefaultDisplay();
                        }
                        if (defaultDisplay != null) {
                            c20038513Lw.LJ = defaultDisplay.getRefreshRate();
                            if (c20038513Lw.LJFF != defaultDisplay) {
                                c20038513Lw.LJFF = defaultDisplay;
                                c20038513Lw.LJI = defaultDisplay.getSupportedRefreshRates();
                                c20038513Lw.LJII = defaultDisplay.getSupportedModes();
                            }
                        }
                    }
                    c20038513Lw.LIZJ.set(i);
                }
            });
        }
    }

    @Override // X.InterfaceC1288720jX1
    public final void stop(String str) {
        if (this.LIZIZ.get() > 0) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.13Lv
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    float f;
                    int i;
                    Display.HdrCapabilities hdrCapabilities;
                    C20038513Lw c20038513Lw = this.a;
                    if (c20038513Lw.LIZIZ.get() <= c20038513Lw.LIZJ.get()) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("refresh_rate", c20038513Lw.LJ);
                            jSONObject.put("support_rates", Arrays.toString(c20038513Lw.LJI));
                            float[] fArr = c20038513Lw.LJI;
                            float f2 = 0.0f;
                            int i2 = 0;
                            if (fArr == null) {
                                f = 0.0f;
                            } else {
                                f = 0.0f;
                                for (float f3 : fArr) {
                                    if (f3 > f) {
                                        f = f3;
                                    }
                                }
                            }
                            jSONObject.put("max_refresh_rate", f);
                            float[] fArr2 = c20038513Lw.LJI;
                            if (fArr2 != null && fArr2.length != 0) {
                                f2 = 65536.0f;
                                for (float f4 : fArr2) {
                                    if (f4 < f2) {
                                        f2 = f4;
                                    }
                                }
                            }
                            jSONObject.put("min_refresh_rate", f2);
                            jSONObject.put("max_screen_size", c20038513Lw.LIZJ());
                            jSONObject.put("min_screen_size", c20038513Lw.LIZLLL());
                            Display display = c20038513Lw.LJFF;
                            if (display != null) {
                                jSONObject.put("display_name", display.getName());
                                jSONObject.put("display_state", display.getState());
                                jSONObject.put("vsync_offset", display.getAppVsyncOffsetNanos());
                                jSONObject.put("presentation_deadline", display.getPresentationDeadlineNanos());
                                int i3 = Build.VERSION.SDK_INT;
                                if (i3 >= 26 && display.isHdr()) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                jSONObject.put("is_hdr", i);
                                if (i3 >= 24 && (hdrCapabilities = display.getHdrCapabilities()) != null) {
                                    jSONObject.put("hdr_support_types", Arrays.toString(hdrCapabilities.getSupportedHdrTypes()));
                                    jSONObject.put("hdr_max_luminance", hdrCapabilities.getDesiredMaxLuminance());
                                    jSONObject.put("hdr_max_average_luminance", hdrCapabilities.getDesiredMaxAverageLuminance());
                                    jSONObject.put("hdr_min_luminance", hdrCapabilities.getDesiredMinLuminance());
                                }
                                if (i3 >= 26 && display.isWideColorGamut()) {
                                    i2 = 1;
                                }
                                jSONObject.put("is_wide_color", i2);
                                if (i3 < 29) {
                                    if (i3 >= 25) {
                                    }
                                } else {
                                    ColorSpace preferredWideGamutColorSpace = display.getPreferredWideGamutColorSpace();
                                    if (preferredWideGamutColorSpace != null) {
                                        jSONObject.put("prefer_wide_color", preferredWideGamutColorSpace.getName());
                                    }
                                }
                                jSONObject.put("supported_color_mode", Arrays.toString(C20038513Lw.LIZIZ(display)));
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("vsync", jSONObject);
                            c20038513Lw.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fp.at.vsy", "sta24", "org/json/JSONException", ProfileManager.VERSION);
                            c20038513Lw.LIZ = "";
                        }
                    }
                }
            });
        }
    }

    public static int[] LIZIZ(Display display) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = LJIIIIZZ;
        if (declaredMethod == null) {
            try {
                declaredMethod = Display.class.getDeclaredMethod("getSupportedColorModes", new Class[0]);
                LJIIIIZZ = declaredMethod;
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fp.at.vsy", "gsup1colmod5", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            }
        }
        if (declaredMethod != null) {
            try {
                return (int[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, display, new Object[0]);
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fp.at.vsy", "gsup1colmod5", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                return null;
            } catch (InvocationTargetException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fp.at.vsy", "gsup1colmod5", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}

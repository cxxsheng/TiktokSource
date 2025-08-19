package X;

import android.graphics.Bitmap;
import android.os.Build;
import android.view.PixelCopy;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.utils.SCXMonitor;
import com.bytedance.scx.utils.ScxPool;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0wp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799590wp0 implements InterfaceC1800180wpx {
    public static final C1799590wp0 LIZ = new C1799590wp0();
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;

    public static void LIZ(Surface surface, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC1757870vji pixelCopyOnPixelCopyFinishedListenerC1757870vji, TransmitHandler transmitHandler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surface, bitmap, pixelCopyOnPixelCopyFinishedListenerC1757870vji, transmitHandler);
            return;
        }
        Object[] objArr = {surface, bitmap, pixelCopyOnPixelCopyFinishedListenerC1757870vji, transmitHandler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surface, bitmap, pixelCopyOnPixelCopyFinishedListenerC1757870vji, transmitHandler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(1127963844);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, bitmap, pixelCopyOnPixelCopyFinishedListenerC1757870vji, transmitHandler);
    }

    public final void LIZIZ() {
        if (!LIZLLL) {
            C19802412Tb.LIZ("V1GameRecorderCompact", "onOrientationChanged not initialized");
            return;
        }
        C19802412Tb.LIZ("V1GameRecorderCompact", "onOrientationChanged");
        try {
            if (!LIZIZ && LIZJ) {
                C1799580woz.LIZ.LIZLLL();
            } else {
                C1799570woy.LIZ.LIZIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.scx.rec1.V1GameRecorderCompact", "oori2cha1", "java/lang/Throwable", ProfileManager.VERSION);
            C19802412Tb.LIZJ("V1GameRecorderCompact", "onOrientationChanged", th);
            SCXMonitor.LIZIZ("RecorderCompact_onOrientationChanged", th);
        }
    }

    public final void LIZLLL() {
        try {
            if (!LIZIZ && LIZJ) {
                C1799580woz.LIZ.LJFF();
            } else {
                C1799570woy.LIZ.LIZLLL();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.scx.rec1.V1GameRecorderCompact", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            C19802412Tb.LIZIZ("V1GameRecorderCompact", "release error:" + th);
            SCXMonitor.LIZIZ("RecorderCompact_release", th);
        }
    }

    public final void LIZJ() {
        if (!LIZLLL) {
            C19802412Tb.LIZ("V1GameRecorderCompact", "pauseRecording not initialized");
            return;
        }
        C19802412Tb.LIZ("V1GameRecorderCompact", "pauseRecording");
        try {
            if (!LIZIZ && LIZJ) {
                C1799580woz.LIZ.LJ();
            } else {
                C1799570woy.LIZ.LIZJ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.scx.rec1.V1GameRecorderCompact", "pauseRecording", "java/lang/Throwable", ProfileManager.VERSION);
            C19802412Tb.LIZIZ("V1GameRecorderCompact", "pauseRecording error:" + th);
            SCXMonitor.LIZIZ("RecorderCompact_pauseRecording", th);
        }
    }

    public final void LJ() {
        if (!LIZLLL) {
            C19802412Tb.LIZ("V1GameRecorderCompact", "resumeRecording not initialized");
            return;
        }
        C19802412Tb.LIZ("V1GameRecorderCompact", "resumeRecording");
        try {
            if (!LIZIZ && LIZJ) {
                C1799580woz.LIZ.LJI();
            } else {
                C1799570woy.LIZ.LJ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.scx.rec1.V1GameRecorderCompact", "resumeRecording", "java/lang/Throwable", ProfileManager.VERSION);
            C19802412Tb.LIZIZ("V1GameRecorderCompact", "resumeRecording error:" + th);
            SCXMonitor.LIZIZ("RecorderCompact_resumeRecording", th);
        }
    }

    public final void LJII() {
        if (!LIZLLL) {
            C19802412Tb.LIZ("V1GameRecorderCompact", "stopRecording not initialized");
            return;
        }
        C19802412Tb.LIZ("V1GameRecorderCompact", "stopRecording");
        try {
            if (!LIZIZ && LIZJ) {
                C1799580woz.LIZ.LJIIIZ();
            } else {
                C1799570woy.LIZ.LJI();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.scx.rec1.V1GameRecorderCompact", "stopRecording", "java/lang/Throwable", ProfileManager.VERSION);
            C19802412Tb.LIZIZ("V1GameRecorderCompact", "stopRecording error:" + th);
            SCXMonitor.LIZIZ("RecorderCompact_stopRecording", th);
        }
    }

    public final void LJI(boolean z, String filePath, C1775550wCE c1775550wCE) throws JSONException {
        boolean z2;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!LIZLLL) {
            try {
                RecorderLog.LIZLLL = true;
                z2 = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.scx.rec1.V1GameRecorderCompact", "checkSupportOldRecorder", "java/lang/Throwable", ProfileManager.VERSION);
                z2 = false;
            }
            LIZIZ = z2;
            C19802412Tb.LIZ("V1GameRecorderCompact", "checkSupportOldRecorder:" + LIZIZ);
            LIZLLL = true;
        }
        LIZJ = z;
        try {
            if (!LIZIZ && z) {
                C1799580woz c1799580woz = C1799580woz.LIZ;
                c1799580woz.LIZIZ();
                c1799580woz.LJIIIIZZ(true, filePath, c1775550wCE);
            } else {
                C1799570woy c1799570woy = C1799570woy.LIZ;
                c1799570woy.LIZ();
                c1799570woy.LJFF(z, filePath, c1775550wCE);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.scx.rec1.V1GameRecorderCompact", "strec17", "java/lang/Throwable", ProfileManager.VERSION);
            C19802412Tb.LIZIZ("V1GameRecorderCompact", "startRecording error:" + th2);
            c1775550wCE.onRecordError(-1000, "RecorderCompact_startRecording_error");
            SCXMonitor.LIZIZ("RecorderCompact_startRecording", th2);
        }
    }

    /* JADX WARN: Type inference failed for: r8v0, types: [X.0vji] */
    public final void LJFF(Surface surface, final int i, final int i2, final String filePath, final C1757490vj6 c1757490vj6) throws JSONException {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        C19802412Tb.LIZ("V1GameRecorderCompact", "snapshot");
        if (Build.VERSION.SDK_INT >= 24 && surface != null) {
            if (!surface.isValid()) {
                C19802412Tb.LIZIZ("V1GameRecorderCompact", "snapshot abort, surface is not valid");
                c1757490vj6.LIZ(0, 0, "", false);
                return;
            }
            try {
                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                ?? r8 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0vji
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i3) {
                        if (i3 == 0) {
                            C19802412Tb.LIZ("V1GameRecorderCompact", "snapshot success");
                            Lazy lazy = ScxPool.LIZ;
                            final String str = filePath;
                            final Bitmap bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                            final InterfaceC1757820vjd interfaceC1757820vjd = c1757490vj6;
                            final int i4 = i;
                            final int i5 = i2;
                            ScxPool.LIZ(new Runnable() { // from class: X.0HRD
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws IOException {
                                    try {
                                        File file = new File(str);
                                        file.createNewFile();
                                        Bitmap bitmap2 = bitmap;
                                        if (bitmap2 != null) {
                                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                                            bitmap2.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                                            fileOutputStream.flush();
                                            fileOutputStream.close();
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("save snapshot success:");
                                        sb.append(file);
                                        C19802412Tb.LIZ("V1GameRecorderCompact", StringBuilderCache.release(sb));
                                        InterfaceC1757820vjd interfaceC1757820vjd2 = interfaceC1757820vjd;
                                        if (interfaceC1757820vjd2 != null) {
                                            interfaceC1757820vjd2.LIZ(i4, i5, file.getAbsolutePath(), true);
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.scx.rec1.V1GameRecorderCompact$snapshot$1$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("save snapshot error:");
                                        sb2.append(e);
                                        C19802412Tb.LIZIZ("V1GameRecorderCompact", StringBuilderCache.release(sb2));
                                        InterfaceC1757820vjd interfaceC1757820vjd3 = interfaceC1757820vjd;
                                        if (interfaceC1757820vjd3 != null) {
                                            interfaceC1757820vjd3.LIZ(0, 0, "", false);
                                        }
                                    }
                                }
                            });
                        }
                    }
                };
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "V1GameRecorderCompact_snapshot");
                LIZ(surface, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, r8, transmitHandler);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.scx.rec1.V1GameRecorderCompact", "snapshot", "java/lang/Throwable", ProfileManager.VERSION);
                c1757490vj6.LIZ(0, 0, "", false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("snapshot error:");
                sb.append(th);
                C19802412Tb.LIZIZ("V1GameRecorderCompact", StringBuilderCache.release(sb));
                SCXMonitor.LIZIZ("RecorderCompact_snapshot", th);
            }
        }
    }
}

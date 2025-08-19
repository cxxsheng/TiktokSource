package X;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.view.View;
import android.view.Window;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441600HDf extends ContentObserver implements InterfaceC1277160jEN {
    public static final String[] d = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap"};
    public static final boolean e;
    public AsyncContext _async_context;
    public final Context a;
    public int b;
    public volatile boolean c;

    public static int LIZIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(293040221);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static void LIZJ(ContentResolver contentResolver, ContentObserver contentObserver) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(contentObserver);
            return;
        }
        Object[] objArr = {contentObserver};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(contentObserver);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(402874134);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(contentObserver);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZLLL(z);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // X.InterfaceC1277160jEN
    public final void onMainActivityResumed() {
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterForeground() {
        LJFF();
    }

    @Override // X.InterfaceC1277160jEN
    public final void onAppEnterBackGround() {
        synchronized (this) {
            if (!this.c) {
                return;
            }
            LIZJ(this.a.getContentResolver(), this);
            this.c = false;
        }
    }

    public final synchronized void LJFF() {
        if (this.c) {
            return;
        }
        try {
            LIZ(this.a.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, this);
            this.c = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bug.pri1", "reg", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    static {
        boolean z = false;
        if (C701902hq.LIZ()) {
            try {
                if (ContextCompat.checkSelfPermission(AppContextManager.INSTANCE.getApplicationContext(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
                    z = true;
                }
            } catch (RuntimeException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bug.pri1", "chpe", "java/lang/RuntimeException", ProfileManager.VERSION);
            }
        }
        e = z;
    }

    public final synchronized void LJ() {
        if (!this.c) {
            CrashlyticsWrapper.log(4, "PrintViewScreenshotCont", "on background,do nothing!");
            return;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            Window window = currentActivity.getWindow();
            if (window != null) {
                View v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                Intrinsics.checkNotNullParameter(v, "v");
                StringBuilder sb = new StringBuilder();
                C0XNQ.LIZJ(v, sb, 0);
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                CrashlyticsWrapper.log(4, "PrintViewScreenshotCont", string);
            }
        } else {
            CrashlyticsWrapper.log(4, "PrintViewScreenshotCont", "onAppScreenCapSuccess,but ");
        }
    }

    public C441600HDf(Context context) {
        super(null);
        this.a = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ae, code lost:
    
        LJ();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(boolean r16) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C441600HDf.LIZLLL(boolean):void");
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, ContentObserver contentObserver) {
        if (contentObserver != null) {
            CallbackContextCarrier.captureAndSet(contentObserver);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.FALSE, contentObserver};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-166406905);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, false, contentObserver);
    }
}

package X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0HKP, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HKP {
    public final Context LIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public final ArrayList<String> LIZIZ = new ArrayList<>();
    public final C0HKQ LJ = new ContentObserver() { // from class: X.0HKQ
        public AsyncContext _async_context;

        {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                super.onChange(z);
                this.LIZ.LIZ();
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };

    public final void LIZ() throws Settings.SettingNotFoundException {
        int i;
        if (this.LIZLLL && this.LIZIZ.size() <= 100) {
            HashMap map = new HashMap();
            try {
                i = Settings.System.getInt(this.LIZ.getContentResolver(), "screen_brightness");
            } catch (Settings.SettingNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ut.scr55", "getSystemBrightness", "android/provider/Settings$SettingNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                i = 0;
            }
            map.put("b", Float.valueOf((i * 1.0f) / 255.0f));
            map.put("t", Long.valueOf(System.currentTimeMillis()));
            C0HKT.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)), this.LIZIZ);
        }
    }

    public final void LIZJ() {
        if (!this.LIZJ) {
            return;
        }
        this.LIZJ = false;
        ContentResolver contentResolver = this.LIZ.getContentResolver();
        C0HKQ c0hkq = this.LJ;
        if (!HeliosOptimize.shouldSkip(100601, contentResolver)) {
            Object[] objArr = {c0hkq};
            if (!HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(1417664674);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.unregisterContentObserver(c0hkq);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0HKQ] */
    public C0HKP(Context context) {
        this.LIZ = context.getApplicationContext();
    }

    public static void LIZIZ(ContentResolver contentResolver, Uri uri, C0HKQ c0hkq) {
        if (c0hkq != null) {
            CallbackContextCarrier.captureAndSet(c0hkq);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.TRUE, c0hkq};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(1680857805);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, true, c0hkq);
    }
}

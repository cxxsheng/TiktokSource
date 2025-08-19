package X;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;

/* renamed from: X.0HDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC441620HDh extends ContentObserver {
    public static final String[] LIZIZ = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "截屏"};
    public volatile long LIZ;
    public AsyncContext _async_context;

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
        extraInfo.setHashTokenValue(-1886015153);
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

    public abstract boolean LIZ(String str);

    public abstract Uri LIZLLL();

    public abstract void LJ();

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri, int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZJ();
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final void LIZJ() {
        Object objCreateFailure;
        String str;
        if (AppMonitor.INSTANCE.isAppBackground()) {
            return;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (PermissionUtils.checkExternalStoragePermission(applicationContext) != 0) {
            return;
        }
        try {
            String[] strArr = new String[2];
            strArr[0] = "date_added";
            int i = Build.VERSION.SDK_INT;
            String str2 = "_data";
            if (i >= 29) {
                str = "relative_path";
            } else {
                str = "_data";
            }
            strArr[1] = str;
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(applicationContext.getContentResolver(), LIZLLL(), strArr, null, null, "date_added desc");
            objCreateFailure = null;
            Throwable th = null;
            objCreateFailure = null;
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                if (i >= 29) {
                    str2 = "relative_path";
                }
                try {
                    int iLIZIZ = LIZIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, str2);
                    int iLIZIZ2 = LIZIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "date_added");
                    if (iLIZIZ >= 0 && iLIZIZ2 >= 0) {
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iLIZIZ);
                        long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(iLIZIZ2);
                        if (LIZ(string) && System.currentTimeMillis() - (1000 * j) < ImSdkSlowDbOpCostLimitSettings.DEFAULT && j > this.LIZ) {
                            this.LIZ = j;
                            LJ();
                        }
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                        objCreateFailure = Unit.INSTANCE;
                    } else {
                        C790970Utg c790970Utg = C790970Utg.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("index error: ");
                        sb.append(iLIZIZ);
                        sb.append(", ");
                        sb.append(iLIZIZ2);
                        c790970Utg.LIZLLL("ScreenCaptureUtil", StringBuilderCache.release(sb));
                        CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
                        return;
                    }
                } catch (Throwable th2) {
                    try {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bas58", "com_ss_android_ugc_aweme_BaseScreenCaptureObserver_fork_by_transmit_onChange", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th2;
                            CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            }
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.bas58", "com_ss_android_ugc_aweme_BaseScreenCaptureObserver_fork_by_transmit_onChange", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th5);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C2208591BPi.LIZIZ.LIZIZ("PageSwitch", "ScreenCaptureUtil: onChanged error", thM1869exceptionOrNullimpl);
        }
    }

    public AbstractC441620HDh(Handler handler) {
        super(handler);
    }
}

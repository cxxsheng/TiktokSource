package X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.screenshot.AdScreenShotMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0HDR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HDR extends ContentObserver {
    public static final String[] LJ = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "截屏"};
    public final Uri LIZ;
    public final Lazy LIZIZ;
    public int LIZJ;
    public final List<String> LIZLLL;
    public AsyncContext _async_context;

    public static int LIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1679118139);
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

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZIZ(z);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0HDR(Uri uri) {
        super(null);
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(3));
        this.LIZJ = -1;
        this.LIZLLL = new ArrayList();
    }

    public final void LIZIZ(boolean z) throws Throwable {
        ContentResolver contentResolver;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        C0HDU c0hdu;
        super.onChange(z);
        if (C440450H8u.c.get()) {
            return;
        }
        String[] strArr = {"_data", "date_added"};
        Context contextLIZLLL = AdScreenShotMonitor.LIZLLL();
        if (contextLIZLLL != null && (contentResolver = contextLIZLLL.getContentResolver()) != null && (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, this.LIZ, strArr, null, null, "date_modified desc")) != null) {
            Throwable th = null;
            try {
                int count = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getCount();
                if (this.LIZJ >= count) {
                    this.LIZJ = count;
                } else {
                    this.LIZJ = count;
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        int iLIZ = LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "date_added");
                        int iLIZ2 = LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_data");
                        long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(iLIZ) * 1000;
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iLIZ2);
                        Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(pathIndex)");
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        String lowerCase = string.toLowerCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        if (lowerCase.length() != 0 && !((ArrayList) this.LIZLLL).contains(lowerCase)) {
                            if (((ArrayList) this.LIZLLL).size() >= 20) {
                                int i = 0;
                                do {
                                    ((ArrayList) this.LIZLLL).remove(0);
                                    i++;
                                } while (i < 5);
                            }
                            ((ArrayList) this.LIZLLL).add(lowerCase);
                            if (lowerCase.length() != 0 && ((Regex) this.LIZIZ.getValue()).containsMatchIn(lowerCase)) {
                                Iterator<C0HDQ> it = AdScreenShotMonitor.LIZLLL.iterator();
                                while (it.hasNext()) {
                                    C0HDQ next = it.next();
                                    if (next.LIZIZ < j && Math.abs(System.currentTimeMillis() - j) < ImSdkSlowDbOpCostLimitSettings.DEFAULT && (c0hdu = next.LIZ.get()) != null) {
                                        c0hdu.LIZ();
                                    }
                                }
                            }
                        }
                    }
                }
                CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, null);
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.a.ad.sd.scr.AdScreenShotMonitor$ScreenShotObserver", "com_bytedance_android_ad_sdk_screenshot_AdScreenShotMonitor$ScreenShotObserver_fork_by_transmit_onChange", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    throw th2;
                } catch (Throwable th4) {
                    th = th4;
                    th = th2;
                    CloseableKt.closeFinally(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, th);
                    throw th;
                }
            }
        }
    }
}

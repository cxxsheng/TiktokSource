package X;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Lazy;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HEO, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HEO extends ContentObserver {
    public final Uri LIZ;
    public final C0HEQ LIZIZ;
    public String LIZJ;
    public final Object LIZLLL;
    public boolean LJ;
    public final boolean LJFF;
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
        extraInfo.setHashTokenValue(1438404581);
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

    public final void LIZLLL() {
        synchronized (this.LIZLLL) {
            this.LJ = true;
        }
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset:");
        sb.append(this.LIZ);
        LogUtil.LIZ("MediaContentObserver", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.database.Cursor, android.net.Uri, java.lang.Object] */
    public final void LIZIZ(boolean z) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        super.onChange(z);
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChange mContentUri:");
        sb.append(this.LIZ);
        sb.append(",selfChange:");
        sb.append(z);
        LogUtil.LIZ("MediaContentObserver", StringBuilderCache.release(sb));
        if (this.LJ) {
            this.LJ = false;
            LogUtil.LIZ("MediaContentObserver", "first callback, return");
            return;
        }
        if (!this.LJFF) {
            LogUtil.LIZ("MediaContentObserver", "no permission, return");
            C0HEQ c0heq = this.LIZIZ;
            if (c0heq != null) {
                ((C0HES) c0heq).LIZ(null, 0L);
                return;
            }
            return;
        }
        ?? r6 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleMediaContentChange contentUri:");
        sb2.append((Object) r6);
        LogUtil.LIZ("MediaContentObserver", StringBuilderCache.release(sb2));
        try {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("android:query-arg-limit", 1);
                    bundle.putString("android:query-arg-sql-sort-order", "date_added desc");
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(C1223300hpV.LIZ().getContentResolver(), r6, C0HEP.LJII, bundle, null);
                } else {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(C1223300hpV.LIZ().getContentResolver(), r6, C0HEP.LJII, null, null, "date_added desc limit 1");
                }
                try {
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ham.im.scr.med18", "hmedcon2cha", "java/lang/Exception", ProfileManager.VERSION);
                    LogUtil.LIZJ("MediaContentObserver", "handleMediaContentChange fail", e);
                    C0HEQ c0heq2 = this.LIZIZ;
                    if (c0heq2 != null) {
                        ((C0HES) c0heq2).LIZ(null, 0L);
                    }
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null || cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                        return;
                    }
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                }
            } catch (Throwable th) {
                if (r6 != 0 && !r6.isClosed()) {
                    r6.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        }
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
            LogUtil.LIZLLL("MediaContentObserver", "handleMediaContentChange cursor == null");
            C0HEQ c0heq3 = this.LIZIZ;
            if (c0heq3 != null) {
                ((C0HES) c0heq3).LIZ(null, 0L);
                return;
            }
            return;
        }
        if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
            LogUtil.LIZLLL("MediaContentObserver", "handleMediaContentChange !cursor.moveToFirst()");
            C0HEQ c0heq4 = this.LIZIZ;
            if (c0heq4 != null) {
                ((C0HES) c0heq4).LIZ(null, 0L);
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                return;
            }
        } else {
            int iLIZ = LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_data");
            int iLIZ2 = LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "datetaken");
            String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iLIZ);
            long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(iLIZ2);
            synchronized (this.LIZLLL) {
                LIZJ(string, j);
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                return;
            }
        }
        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
    }

    public final void LIZJ(String str, long j) {
        if (C12TL.LIZJ()) {
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleMediaRowData data: ");
            sb.append(str);
            sb.append(" lastScreenShotPath: ");
            sb.append(this.LIZJ);
            LogUtil.LIZ("MediaContentObserver", StringBuilderCache.release(sb));
        }
        if (TextUtils.equals(str, this.LIZJ)) {
            Lazy lazy2 = LogUtil.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("same screen shot file, ignore!!!  path = ");
            sb2.append(str);
            LogUtil.LIZLLL("MediaContentObserver", StringBuilderCache.release(sb2));
            return;
        }
        String lowerCase = str.toLowerCase();
        String[] strArr = C0HEP.LJFF;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i < length) {
                if (lowerCase.contains(strArr[i])) {
                    break;
                } else {
                    i++;
                }
            } else {
                String str2 = Build.MANUFACTURER;
                if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "HUAWEI", false, 2, (Object) null) && lowerCase.contains("/dcim/camera/")) {
                    for (String str3 : C0HEP.LJI) {
                        if (!lowerCase.contains(str3)) {
                        }
                    }
                }
                if (C12TL.LIZJ()) {
                    Lazy lazy3 = LogUtil.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Not screenshot event data:");
                    sb3.append(str);
                    LogUtil.LIZ("MediaContentObserver", StringBuilderCache.release(sb3));
                }
                C0HEQ c0heq = this.LIZIZ;
                if (c0heq != null) {
                    ((C0HES) c0heq).LIZ(null, 0L);
                    return;
                }
                return;
            }
        }
        this.LIZJ = str;
        C0HEQ c0heq2 = this.LIZIZ;
        if (c0heq2 != null) {
            ((C0HES) c0heq2).LIZ(str, j);
            if (C12TL.LIZJ()) {
                Lazy lazy4 = LogUtil.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("handleMediaRowData data:");
                sb4.append(str);
                sb4.append("dateTaken:");
                sb4.append(j);
                LogUtil.LIZ("MediaContentObserver", StringBuilderCache.release(sb4));
            }
        }
    }

    public C0HEO(Uri uri, C0HEQ c0heq, Boolean bool) {
        super(null);
        this.LIZLLL = new Object();
        this.LJ = true;
        this.LJFF = false;
        this.LIZ = uri;
        this.LIZIZ = c0heq;
        this.LJFF = bool.booleanValue();
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaContentObserver mContentUri:");
        sb.append(uri);
        LogUtil.LIZ("MediaContentObserver", StringBuilderCache.release(sb));
    }
}

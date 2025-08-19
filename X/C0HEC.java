package X;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.device.manager.ICaptureScreenManager;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.context.BdpAppContextService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0HEC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HEC {
    public final List<ICaptureScreenManager.CaptureScreenListener> LIZIZ = new CopyOnWriteArrayList();
    public final C0HEB LIZ = new C0HEB(new C0HEE(this));

    /* JADX WARN: Type inference failed for: r2v3, types: [X.0HEA] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0HEA] */
    public final void LIZ(ICaptureScreenManager.CaptureScreenListener captureScreenListener) {
        String str;
        if (captureScreenListener == null) {
            return;
        }
        if (((CopyOnWriteArrayList) this.LIZIZ).size() == 0) {
            C0HEB c0heb = this.LIZ;
            boolean z = false;
            if (c0heb.LIZ) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("TakeScreenshotManager", "observers is register");
                }
            } else {
                int i = Build.VERSION.SDK_INT;
                if (i >= 33) {
                    str = "android.permission.READ_MEDIA_IMAGES";
                } else {
                    str = "android.permission.READ_EXTERNAL_STORAGE";
                }
                if (ContextCompat.checkSelfPermission(c0heb.LJ, str) != 0) {
                    BdpLogger.i("TakeScreenshotManager", "no storage permission, should not register contentObserver");
                } else {
                    BdpLogger.i("TakeScreenshotManager", "registerTakeScreenShotObserver");
                    if (c0heb.LIZIZ == null) {
                        final Uri uri = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
                        final C0HEG c0heg = c0heb.LIZLLL;
                        c0heb.LIZIZ = new ContentObserver(uri, c0heg) { // from class: X.0HEA
                            public final Uri LIZ;
                            public final Object LIZIZ;
                            public final C0HEG LIZJ;
                            public String LIZLLL;
                            public boolean LJ;
                            public AsyncContext _async_context;

                            public static int LIZ(Cursor cursor, String str2) {
                                if (HeliosOptimize.shouldSkip(104503, cursor)) {
                                    return cursor.getColumnIndex(str2);
                                }
                                Object[] objArr = {str2};
                                if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                                    return cursor.getColumnIndex(str2);
                                }
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                                extraInfo.setHashTokenValue(-1257821635);
                                extraInfo.psm = 0;
                                Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                                if (resultPreInvoke.isIntercept()) {
                                    heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                    return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                                }
                                int columnIndex = cursor.getColumnIndex(str2);
                                heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                                return columnIndex;
                            }

                            @Override // android.database.ContentObserver
                            public final void onChange(boolean z2) {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    LIZIZ(z2);
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }

                            public final void LIZIZ(boolean z2) {
                                super.onChange(z2);
                                if (DebugUtil.DEBUGLOG) {
                                    BdpLogger.d("MediaContentObserver", "onChange mContentUri:", this.LIZ, "selfChange:", Boolean.valueOf(z2));
                                }
                                if (this.LJ) {
                                    this.LJ = false;
                                    BdpLogger.d("MediaContentObserver", "first callback, return");
                                    return;
                                }
                                Uri uri2 = this.LIZ;
                                Iterator<BdpAppContext> it = ((BdpAppContextService) BdpManager.getInst().getService(BdpAppContextService.class)).getAllAppContext().iterator();
                                boolean z3 = false;
                                while (it.hasNext()) {
                                    if (!((ForeBackgroundService) it.next().getService(ForeBackgroundService.class)).isBackground()) {
                                        z3 = true;
                                    }
                                }
                                if (!z3) {
                                    BdpLogger.i("MediaContentObserver", "current not miniapp foreground,should not query album");
                                    return;
                                }
                                Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
                                try {
                                    try {
                                        if (Build.VERSION.SDK_INT >= 26) {
                                            Bundle bundle = new Bundle();
                                            bundle.putInt("android:query-arg-limit", 1);
                                            bundle.putString("android:query-arg-sql-sort-order", "date_added desc");
                                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getContentResolver(), uri2, C0HEB.LJII, bundle, null);
                                        } else {
                                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getContentResolver(), uri2, C0HEB.LJII, null, null, "date_added desc limit 1");
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.bd.app.se.pro12.dev.onu.med18", "hmedcon2cha", "java/lang/Exception", ProfileManager.VERSION);
                                        BdpLogger.e("MediaContentObserver", "handleMediaContentChange fail", e);
                                        if (0 == 0 || cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                            return;
                                        }
                                    }
                                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                                        BdpLogger.i("MediaContentObserver", "handleMediaContentChange cursor == null");
                                        return;
                                    }
                                    if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                                        BdpLogger.i("MediaContentObserver", "handleMediaContentChange !cursor.moveToFirst()");
                                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                            return;
                                        }
                                    } else {
                                        int iLIZ = LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_data");
                                        int iLIZ2 = LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "datetaken");
                                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iLIZ);
                                        long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(iLIZ2);
                                        synchronized (this.LIZIZ) {
                                            LIZJ(string, j);
                                        }
                                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                            return;
                                        }
                                    }
                                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                } catch (Throwable th) {
                                    if (0 != 0 && !cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                    }
                                    throw th;
                                }
                            }

                            {
                                super(null);
                                this.LIZIZ = new Object();
                                this.LJ = true;
                                this.LIZ = uri;
                                this.LIZJ = c0heg;
                            }

                            public final void LIZJ(String str2, long j) {
                                boolean z2;
                                if (DebugUtil.DEBUGLOG) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("handleMediaRowData data: ");
                                    sb.append(str2);
                                    sb.append(" lastScreenShotPath: ");
                                    sb.append(this.LIZLLL);
                                    BdpLogger.d("MediaContentObserver", StringBuilderCache.release(sb));
                                }
                                if (TextUtils.equals(str2, this.LIZLLL)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("same screen shot file, ignore!!!  path = ");
                                    sb2.append(str2);
                                    BdpLogger.i("MediaContentObserver", StringBuilderCache.release(sb2));
                                    return;
                                }
                                String lowerCase = str2.toLowerCase();
                                String[] strArr = C0HEB.LJFF;
                                int length = strArr.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 < length) {
                                        if (lowerCase.contains(strArr[i2])) {
                                            break;
                                        } else {
                                            i2++;
                                        }
                                    } else {
                                        if (DevicesUtil.isHuawei() && lowerCase.contains("/dcim/camera/")) {
                                            for (String str3 : C0HEB.LJI) {
                                                if (!lowerCase.contains(str3)) {
                                                }
                                            }
                                        }
                                        z2 = false;
                                    }
                                }
                                z2 = true;
                                if (z2) {
                                    this.LIZLLL = str2;
                                    C0HEG c0heg2 = this.LIZJ;
                                    if (c0heg2 != null) {
                                        Iterator it = ((CopyOnWriteArrayList) ((C0HEE) c0heg2).LIZ.LIZIZ).iterator();
                                        while (it.hasNext()) {
                                            ((ICaptureScreenManager.CaptureScreenListener) it.next()).onCaptureScreen(str2, j);
                                        }
                                        if (DebugUtil.DEBUGLOG) {
                                            BdpLogger.d("MediaContentObserver", "handleMediaRowData data:", str2, "dateTaken:", Long.valueOf(j));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                if (DebugUtil.DEBUGLOG) {
                                    BdpLogger.d("MediaContentObserver", "Not screenshot event data:", str2);
                                }
                            }
                        };
                    }
                    if (c0heb.LIZJ == null) {
                        final Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        final C0HEG c0heg2 = c0heb.LIZLLL;
                        c0heb.LIZJ = new ContentObserver(uri2, c0heg2) { // from class: X.0HEA
                            public final Uri LIZ;
                            public final Object LIZIZ;
                            public final C0HEG LIZJ;
                            public String LIZLLL;
                            public boolean LJ;
                            public AsyncContext _async_context;

                            public static int LIZ(Cursor cursor, String str2) {
                                if (HeliosOptimize.shouldSkip(104503, cursor)) {
                                    return cursor.getColumnIndex(str2);
                                }
                                Object[] objArr = {str2};
                                if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
                                    return cursor.getColumnIndex(str2);
                                }
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
                                extraInfo.setHashTokenValue(-1257821635);
                                extraInfo.psm = 0;
                                Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
                                if (resultPreInvoke.isIntercept()) {
                                    heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                                    return ((Integer) resultPreInvoke.getReturnValue()).intValue();
                                }
                                int columnIndex = cursor.getColumnIndex(str2);
                                heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
                                return columnIndex;
                            }

                            @Override // android.database.ContentObserver
                            public final void onChange(boolean z2) {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    LIZIZ(z2);
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }

                            public final void LIZIZ(boolean z2) {
                                super.onChange(z2);
                                if (DebugUtil.DEBUGLOG) {
                                    BdpLogger.d("MediaContentObserver", "onChange mContentUri:", this.LIZ, "selfChange:", Boolean.valueOf(z2));
                                }
                                if (this.LJ) {
                                    this.LJ = false;
                                    BdpLogger.d("MediaContentObserver", "first callback, return");
                                    return;
                                }
                                Uri uri22 = this.LIZ;
                                Iterator<BdpAppContext> it = ((BdpAppContextService) BdpManager.getInst().getService(BdpAppContextService.class)).getAllAppContext().iterator();
                                boolean z3 = false;
                                while (it.hasNext()) {
                                    if (!((ForeBackgroundService) it.next().getService(ForeBackgroundService.class)).isBackground()) {
                                        z3 = true;
                                    }
                                }
                                if (!z3) {
                                    BdpLogger.i("MediaContentObserver", "current not miniapp foreground,should not query album");
                                    return;
                                }
                                Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
                                try {
                                    try {
                                        if (Build.VERSION.SDK_INT >= 26) {
                                            Bundle bundle = new Bundle();
                                            bundle.putInt("android:query-arg-limit", 1);
                                            bundle.putString("android:query-arg-sql-sort-order", "date_added desc");
                                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getContentResolver(), uri22, C0HEB.LJII, bundle, null);
                                        } else {
                                            cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication().getContentResolver(), uri22, C0HEB.LJII, null, null, "date_added desc limit 1");
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.bd.app.se.pro12.dev.onu.med18", "hmedcon2cha", "java/lang/Exception", ProfileManager.VERSION);
                                        BdpLogger.e("MediaContentObserver", "handleMediaContentChange fail", e);
                                        if (0 == 0 || cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                            return;
                                        }
                                    }
                                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                                        BdpLogger.i("MediaContentObserver", "handleMediaContentChange cursor == null");
                                        return;
                                    }
                                    if (!cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                                        BdpLogger.i("MediaContentObserver", "handleMediaContentChange !cursor.moveToFirst()");
                                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                            return;
                                        }
                                    } else {
                                        int iLIZ = LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "_data");
                                        int iLIZ2 = LIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query, "datetaken");
                                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(iLIZ);
                                        long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(iLIZ2);
                                        synchronized (this.LIZIZ) {
                                            LIZJ(string, j);
                                        }
                                        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                            return;
                                        }
                                    }
                                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                } catch (Throwable th) {
                                    if (0 != 0 && !cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.isClosed()) {
                                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                                    }
                                    throw th;
                                }
                            }

                            {
                                super(null);
                                this.LIZIZ = new Object();
                                this.LJ = true;
                                this.LIZ = uri2;
                                this.LIZJ = c0heg2;
                            }

                            public final void LIZJ(String str2, long j) {
                                boolean z2;
                                if (DebugUtil.DEBUGLOG) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("handleMediaRowData data: ");
                                    sb.append(str2);
                                    sb.append(" lastScreenShotPath: ");
                                    sb.append(this.LIZLLL);
                                    BdpLogger.d("MediaContentObserver", StringBuilderCache.release(sb));
                                }
                                if (TextUtils.equals(str2, this.LIZLLL)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("same screen shot file, ignore!!!  path = ");
                                    sb2.append(str2);
                                    BdpLogger.i("MediaContentObserver", StringBuilderCache.release(sb2));
                                    return;
                                }
                                String lowerCase = str2.toLowerCase();
                                String[] strArr = C0HEB.LJFF;
                                int length = strArr.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 < length) {
                                        if (lowerCase.contains(strArr[i2])) {
                                            break;
                                        } else {
                                            i2++;
                                        }
                                    } else {
                                        if (DevicesUtil.isHuawei() && lowerCase.contains("/dcim/camera/")) {
                                            for (String str3 : C0HEB.LJI) {
                                                if (!lowerCase.contains(str3)) {
                                                }
                                            }
                                        }
                                        z2 = false;
                                    }
                                }
                                z2 = true;
                                if (z2) {
                                    this.LIZLLL = str2;
                                    C0HEG c0heg22 = this.LIZJ;
                                    if (c0heg22 != null) {
                                        Iterator it = ((CopyOnWriteArrayList) ((C0HEE) c0heg22).LIZ.LIZIZ).iterator();
                                        while (it.hasNext()) {
                                            ((ICaptureScreenManager.CaptureScreenListener) it.next()).onCaptureScreen(str2, j);
                                        }
                                        if (DebugUtil.DEBUGLOG) {
                                            BdpLogger.d("MediaContentObserver", "handleMediaRowData data:", str2, "dateTaken:", Long.valueOf(j));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                if (DebugUtil.DEBUGLOG) {
                                    BdpLogger.d("MediaContentObserver", "Not screenshot event data:", str2);
                                }
                            }
                        };
                    }
                    if (i > 28) {
                        z = true;
                    }
                    C0HEB.LIZ(c0heb.LJ.getContentResolver(), MediaStore.Images.Media.INTERNAL_CONTENT_URI, z, c0heb.LIZIZ);
                    C0HEB.LIZ(c0heb.LJ.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, z, c0heb.LIZJ);
                    c0heb.LIZ = true;
                }
            }
        }
        ((CopyOnWriteArrayList) this.LIZIZ).add(captureScreenListener);
    }
}

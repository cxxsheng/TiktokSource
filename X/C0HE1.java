package X;

import Y.AComparatorS64S0000000_10;
import android.content.ContentUris;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HE1, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HE1 extends ContentObserver {
    public static final String[] LJ = {"tmp.png"};
    public static final String[] LJFF = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "截屏", "截屏录屏"};
    public final Uri LIZ;
    public final Context LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public AsyncContext _async_context;

    public void LIZLLL() {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZIZ();
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri, int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(uri, i);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final void LIZIZ() throws Throwable {
        boolean z;
        String str;
        int columnIndexOrThrow;
        boolean z2;
        this.LIZJ = System.currentTimeMillis();
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserCaptureScreen ScreenCaptureObserver.onChange, timestamp=");
        sb.append(this.LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        bulletLogger.printTridentLog(strRelease, null, LogLevel.I, "", "", "", "");
        Context context = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i < 30) {
                z = false;
            } else {
                z = true;
            }
            String[] strArr = C0HE2.LIZ;
            if (z) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query(context.getContentResolver(), uri, strArr, C0HE2.LIZ(), null);
            } else if (i >= 29) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, strArr, null, null, "date_added");
            } else {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), uri, C0HE2.LIZIZ, null, null, "date_added");
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                int columnIndexOrThrow2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_id");
                int columnIndexOrThrow3 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_display_name");
                int columnIndexOrThrow4 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("date_modified");
                int columnIndexOrThrow5 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("date_added");
                int columnIndexOrThrow6 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("mime_type");
                int columnIndexOrThrow7 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_size");
                int columnIndexOrThrow8 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("width");
                int columnIndexOrThrow9 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("height");
                int columnIndexOrThrow10 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("datetaken");
                int columnIndexOrThrow11 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("orientation");
                if (i < 29) {
                    columnIndexOrThrow = 0;
                } else {
                    try {
                        columnIndexOrThrow = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("relative_path");
                    } catch (Throwable th) {
                        th = th;
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                        throw th;
                    }
                }
                int columnIndexOrThrow12 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_data");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                sb2.append("/");
                int length = StringBuilderCache.release(sb2).length();
                while (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext()) {
                    C0HE4 c0he4 = new C0HE4();
                    long j = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow2);
                    c0he4.LIZ = j;
                    c0he4.LIZIZ = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow3);
                    c0he4.LIZJ = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow4);
                    c0he4.LIZLLL = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow5);
                    c0he4.LJ = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow6);
                    c0he4.LJFF = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow7);
                    c0he4.LJI = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(columnIndexOrThrow8);
                    c0he4.LJII = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(columnIndexOrThrow9);
                    c0he4.LJIIJ = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getLong(columnIndexOrThrow10);
                    c0he4.LJIIJJI = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getInt(columnIndexOrThrow11);
                    if (Build.VERSION.SDK_INT < 29) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow);
                        if (string == null) {
                            String string2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow12);
                            String str2 = File.separator;
                            int iLastIndexOf = string2.lastIndexOf(str2);
                            try {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(string2.substring(length, iLastIndexOf));
                                sb3.append(str2);
                                string = StringBuilderCache.release(sb3);
                            } catch (IndexOutOfBoundsException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.bul.con.ut.bdm1", "gima", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                                c0he4.LJIIIZ = "";
                            }
                        }
                        c0he4.LJIIIZ = string;
                    } else {
                        String string3 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(columnIndexOrThrow12);
                        String str3 = File.separator;
                        try {
                            String strSubstring = string3.substring(length, string3.lastIndexOf(str3));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(strSubstring);
                            sb4.append(str3);
                            c0he4.LJIIIZ = StringBuilderCache.release(sb4);
                        } catch (IndexOutOfBoundsException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.con.ut.bdm1", "gima", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                            c0he4.LJIIIZ = "";
                        }
                    }
                    c0he4.LJIIIIZZ = ContentUris.withAppendedId(uri, j);
                    arrayList.add(c0he4);
                }
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("onUserCaptureScreen ScreenCaptureObserver.onChange，imageCount=");
            sb5.append(this.LIZLLL);
            sb5.append(", images.size=");
            sb5.append(arrayList.size());
            bulletLogger2.printTridentLog(StringBuilderCache.release(sb5), null, LogLevel.I, "", "", "", "");
            if (this.LIZLLL >= arrayList.size()) {
                this.LIZLLL = arrayList.size();
                return;
            }
            this.LIZLLL = arrayList.size();
            List images = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS64S0000000_10(22));
            Intrinsics.checkNotNullExpressionValue(images, "images");
            C0HE4 c0he42 = (C0HE4) CollectionsKt___CollectionsKt.firstOrNull(images);
            if (c0he42 != null && (str = c0he42.LJIIIZ) != null) {
                LIZJ(c0he42.LIZLLL, str);
            }
        } catch (Throwable th2) {
            th = th2;
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null) {
                throw th;
            }
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            onChange(z, null);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0HE1(Uri uri, Context appContext) {
        super(null);
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = uri;
        this.LIZIZ = appContext;
        this.LIZJ = Long.MIN_VALUE;
        this.LIZLLL = -1;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            onChange(z, uri, 4);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final void LIZ(Uri uri, int i) {
        if (C0HDP.LJ.get()) {
            return;
        }
        if (IConditionCallKt.fixMultiMediaQuery() && Build.VERSION.SDK_INT >= 30 && (i & 4) != 4) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserCaptureScreen ScreenCaptureObserver.onChange, uri=");
            sb.append(uri);
            sb.append(", flags=");
            sb.append(i);
            bulletLogger.printTridentLog(StringBuilderCache.release(sb), null, LogLevel.I, "", "", "", "");
            return;
        }
        LIZLLL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(long j, String relativePath) {
        boolean z;
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserCaptureScreen ScreenCaptureObserver.dispatchScreenCapture, timestamp=");
        long j2 = 1000;
        sb.append(this.LIZJ / j2);
        sb.append(", dateAdded=");
        sb.append(j);
        bulletLogger.printTridentLog(StringBuilderCache.release(sb), null, LogLevel.I, "", "", "", "");
        boolean z2 = false;
        if (this.LIZJ - (j * j2) < 5000) {
            z = 1;
        } else {
            z = 0;
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = relativePath.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String[] strArr = LJFF;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i < length) {
                if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) strArr[i], false, 2, (Object) null)) {
                    break;
                } else {
                    i++;
                }
            } else if (DeviceUtils.isHuawei() && StringsKt__StringsKt.contains$default((CharSequence) relativePath, (CharSequence) "/dcim/camera/", false, 2, (Object) null)) {
                for (String str : LJ) {
                    if (!StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str, false, 2, (Object) null)) {
                    }
                }
            }
        }
        z2 = true;
        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onUserCaptureScreen ScreenCaptureObserver.dispatchScreenCapture, matchDateAdded=");
        sb2.append(z);
        sb2.append(", matchPath=");
        sb2.append(z2);
        bulletLogger2.printTridentLog(StringBuilderCache.release(sb2), null, LogLevel.I, "", "", "", "");
        int i2 = !z;
        if (!z2) {
            i2 |= 2;
        }
        C439310H4k c439310H4k = C0HDP.LIZ;
        Iterator<WeakReference<C0HE3>> it = C0HDP.LIZLLL.iterator();
        while (it.hasNext()) {
            C0HE3 c0he3 = it.next().get();
            if (c0he3 != null) {
                c0he3.LIZ(i2);
            }
        }
    }
}

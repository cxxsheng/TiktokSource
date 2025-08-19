package X;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0M6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567300M6r extends C1EA9 {
    public static final Uri LJIJI = MediaStore.Files.getContentUri("external");
    public static final String[] LJIJJ = {"_id", "bucket_id", "bucket_display_name", "mime_type", "uri", "count"};
    public static final String[] LJIJJLI = {"_id", "bucket_id", "bucket_display_name", "mime_type", "COUNT(*) AS count"};
    public static final String[] LJIL = {"_id", "bucket_id", "bucket_display_name", "mime_type"};
    public static final String[] LJJ = {String.valueOf(1), String.valueOf(3)};
    public static final String[] LJJI = {String.valueOf(1), String.valueOf(3), "image/gif"};

    public static int LJIIIIZZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-681782334);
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

    public static int LJIIIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1375216072);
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

    @Override // X.C1EAA
    public final void LIZIZ() {
    }

    @Override // X.C1EA9, X.C1EAB
    public final /* bridge */ /* synthetic */ Cursor LJFF() {
        return LJFF();
    }

    @Override // X.C1EA9, X.C1EAB
    public final void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("album load canceled, preload model alive? ");
        sb.append(C567340M6v.isAlive());
        MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb));
        if (!C567340M6v.isAlive()) {
            super.LIZLLL();
        }
    }

    @Override // X.C1EA9
    /* renamed from: LJII */
    public final Cursor LJFF() {
        Cursor cursorLJFF;
        boolean z;
        Uri uriLJIIJ;
        long jValueOf;
        int i;
        Uri uriLJIIJ2;
        if (!C459910Hty.LIZ()) {
            MediaChooseHelper.LIZIZ("album media load return 非前台");
            return null;
        }
        try {
            cursorLJFF = super.LJFF();
            try {
                int i2 = 0;
                if (Build.VERSION.SDK_INT >= 29) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    C567310M6s c567310M6s = new C567310M6s(LJIJJ);
                    if (cursorLJFF != null) {
                        i = 0;
                        while (cursorLJFF.moveToNext()) {
                            long j = cursorLJFF.getLong(LJIIIZ(cursorLJFF, "_id"));
                            long j2 = cursorLJFF.getLong(LJIIIZ(cursorLJFF, "bucket_id"));
                            String string = cursorLJFF.getString(LJIIIZ(cursorLJFF, "bucket_display_name"));
                            String string2 = cursorLJFF.getString(LJIIIZ(cursorLJFF, "mime_type"));
                            Uri uriLJIIJ3 = LJIIJ(cursorLJFF);
                            int i3 = cursorLJFF.getInt(LJIIIZ(cursorLJFF, "count"));
                            c567310M6s.addRow(new String[]{Long.toString(j), Long.toString(j2), string, string2, uriLJIIJ3.toString(), String.valueOf(i3)});
                            i += i3;
                        }
                        if (!cursorLJFF.moveToFirst()) {
                            i2 = i;
                            i = i2;
                            uriLJIIJ2 = null;
                        } else {
                            uriLJIIJ2 = LJIIJ(cursorLJFF);
                        }
                    } else {
                        i = i2;
                        uriLJIIJ2 = null;
                    }
                    c567310M6s.b = i;
                    c567310M6s.a = uriLJIIJ2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("album load success before ten otherAlbums count = ");
                    sb.append(c567310M6s.getCount());
                    MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb));
                    return c567310M6s;
                }
                HashMap map = new HashMap();
                if (cursorLJFF != null) {
                    while (cursorLJFF.moveToNext()) {
                        long j3 = cursorLJFF.getLong(LJIIIZ(cursorLJFF, "bucket_id"));
                        Long l = (Long) map.get(Long.valueOf(j3));
                        if (l == null) {
                            jValueOf = 1L;
                        } else {
                            jValueOf = Long.valueOf(l.longValue() + 1);
                        }
                        map.put(Long.valueOf(j3), jValueOf);
                    }
                }
                C567310M6s c567310M6s2 = new C567310M6s(LJIJJ);
                if (cursorLJFF != null && cursorLJFF.moveToFirst()) {
                    uriLJIIJ = LJIIJ(cursorLJFF);
                    HashSet hashSet = new HashSet();
                    i2 = 0;
                    do {
                        long j4 = cursorLJFF.getLong(LJIIIZ(cursorLJFF, "bucket_id"));
                        if (!hashSet.contains(Long.valueOf(j4))) {
                            long j5 = cursorLJFF.getLong(LJIIIZ(cursorLJFF, "_id"));
                            String string3 = cursorLJFF.getString(LJIIIZ(cursorLJFF, "bucket_display_name"));
                            String string4 = cursorLJFF.getString(LJIIIZ(cursorLJFF, "mime_type"));
                            Uri uriLJIIJ4 = LJIIJ(cursorLJFF);
                            long jLongValue = ((Long) map.get(Long.valueOf(j4))).longValue();
                            c567310M6s2.addRow(new String[]{Long.toString(j5), Long.toString(j4), string3, string4, uriLJIIJ4.toString(), String.valueOf(jLongValue)});
                            hashSet.add(Long.valueOf(j4));
                            i2 = (int) (i2 + jLongValue);
                        }
                    } while (cursorLJFF.moveToNext());
                } else {
                    uriLJIIJ = null;
                }
                c567310M6s2.b = i2;
                c567310M6s2.a = uriLJIIJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("album load success otherAlbums count = ");
                sb2.append(c567310M6s2.getCount());
                MediaChooseHelper.LIZIZ(StringBuilderCache.release(sb2));
                return c567310M6s2;
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.loa.alb3", "loinba", "java/lang/Throwable", ProfileManager.VERSION);
                MediaChooseHelper.LIZJ("album load error", th);
                if (cursorLJFF != null && !cursorLJFF.isClosed()) {
                    cursorLJFF.close();
                    return null;
                }
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            cursorLJFF = null;
        }
    }

    public static Uri LJIIJ(Cursor cursor) {
        Uri contentUri;
        long j = cursor.getLong(LJIIIIZZ(cursor, "_id"));
        String string = cursor.getString(LJIIIIZZ(cursor, "mime_type"));
        if (string != null && StringsKt__StringsJVMKt.startsWith$default(string, "image", false, 2, null)) {
            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (C0M6X.LIZ(string)) {
            contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            contentUri = MediaStore.Files.getContentUri("external");
        }
        return ContentUris.withAppendedId(contentUri, j);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C567300M6r(Context context, String str, String[] strArr) {
        String[] strArr2;
        Uri uri = LJIJI;
        if (Build.VERSION.SDK_INT < 29) {
            strArr2 = LJIJJLI;
        } else {
            strArr2 = LJIL;
        }
        super(context, uri, strArr2, str, strArr, "date_modified DESC");
    }
}

package X;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538150Kws {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final Uri LJI;
    public static final Uri LJII;
    public static final Uri LJIIIIZZ;

    static {
        Uri contentUri;
        Uri contentUri2;
        Uri contentUri3;
        String str = Environment.DIRECTORY_PICTURES;
        LIZ = str;
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(str);
        Intrinsics.checkExpressionValueIsNotNull(externalStoragePublicDirectory, "Environment.getExternalS…nment.DIRECTORY_PICTURES)");
        LIZIZ = externalStoragePublicDirectory.getPath();
        String str2 = Environment.DIRECTORY_MOVIES;
        LIZJ = str2;
        File externalStoragePublicDirectory2 = Environment.getExternalStoragePublicDirectory(str2);
        Intrinsics.checkExpressionValueIsNotNull(externalStoragePublicDirectory2, "Environment.getExternalS…ronment.DIRECTORY_MOVIES)");
        LIZLLL = externalStoragePublicDirectory2.getPath();
        String str3 = Environment.DIRECTORY_ALARMS;
        LJ = str3;
        File externalStoragePublicDirectory3 = Environment.getExternalStoragePublicDirectory(str3);
        Intrinsics.checkExpressionValueIsNotNull(externalStoragePublicDirectory3, "Environment.getExternalS…ronment.DIRECTORY_ALARMS)");
        LJFF = externalStoragePublicDirectory3.getPath();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            contentUri = MediaStore.Images.Media.getContentUri("external_primary");
        } else {
            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        }
        LJI = contentUri;
        if (i >= 29) {
            contentUri2 = MediaStore.Video.Media.getContentUri("external_primary");
        } else {
            contentUri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        }
        LJII = contentUri2;
        if (i >= 29) {
            contentUri3 = MediaStore.Audio.Media.getContentUri("external_primary");
        } else {
            contentUri3 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        }
        LJIIIIZZ = contentUri3;
    }

    public static String LJ(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmss", Locale.getDefault());
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        Intrinsics.checkExpressionValueIsNotNull(calendar, "Calendar.getInstance(Tim…one.getTimeZone(\"GMT+8\"))");
        Date time = calendar.getTime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleDateFormat.format(time));
        sb.append(".");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(C538250Kx2 c538250Kx2) {
        String strRelease;
        int i = C538200Kwx.LIZ[c538250Kx2.LJI.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (c538250Kx2.LJFF != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(LJFF);
                        sb.append(File.separator);
                        sb.append(c538250Kx2.LJFF);
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        strRelease = LJFF;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (c538250Kx2.LJFF != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(LIZLLL);
                sb2.append(File.separator);
                sb2.append(c538250Kx2.LJFF);
                strRelease = StringBuilderCache.release(sb2);
            } else {
                strRelease = LIZLLL;
            }
        } else if (c538250Kx2.LJFF != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(LIZIZ);
            sb3.append(File.separator);
            sb3.append(c538250Kx2.LJFF);
            strRelease = StringBuilderCache.release(sb3);
        } else {
            strRelease = LIZIZ;
        }
        File file = new File(strRelease);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease);
        sb4.append(File.separator);
        sb4.append(c538250Kx2.LIZIZ);
        return StringBuilderCache.release(sb4);
    }

    public static Uri LIZ(Context context, C538250Kx2 c538250Kx2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", c538250Kx2.LIZIZ);
        contentValues.put("mime_type", c538250Kx2.LIZ);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        if (Build.VERSION.SDK_INT >= 29) {
            String str = c538250Kx2.LJFF;
            if (str == null) {
                str = LJ;
            }
            contentValues.put("relative_path", str);
            contentValues.put("is_pending", (Integer) 1);
        } else {
            contentValues.put("_data", LIZLLL(c538250Kx2));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), LJIIIIZZ, contentValues);
    }

    public static Uri LIZIZ(Context context, C538250Kx2 c538250Kx2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", c538250Kx2.LIZIZ);
        contentValues.put("mime_type", c538250Kx2.LIZ);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        if (Build.VERSION.SDK_INT >= 29) {
            String str = c538250Kx2.LJFF;
            if (str == null) {
                str = LIZ;
            }
            contentValues.put("relative_path", str);
            contentValues.put("is_pending", (Integer) 1);
        } else {
            contentValues.put("_data", LIZLLL(c538250Kx2));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), LJI, contentValues);
    }

    public static Uri LIZJ(Context context, C538250Kx2 c538250Kx2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", c538250Kx2.LIZIZ);
        contentValues.put("mime_type", c538250Kx2.LIZ);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        contentValues.put("date_added", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("date_modified", Long.valueOf(jCurrentTimeMillis));
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        if (Build.VERSION.SDK_INT >= 29) {
            String str = c538250Kx2.LJFF;
            if (str == null) {
                str = LIZJ;
            }
            contentValues.put("relative_path", str);
            contentValues.put("is_pending", (Integer) 1);
        } else {
            contentValues.put("_data", LIZLLL(c538250Kx2));
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), LJII, contentValues);
    }
}

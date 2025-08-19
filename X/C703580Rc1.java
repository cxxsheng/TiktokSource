package X;

import O.O;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Rc1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703580Rc1 {
    public static final String[] LIZ = {"_id", "_data", "date_added", "date_modified", "mime_type", "duration", "_size", "latitude", "longitude", "_data", "width", "height", "datetaken"};
    public static final String[] LIZIZ = {"_id", "_data", "date_added", "date_modified", "mime_type", "_size", "latitude", "longitude", "_data", "orientation", "width", "height", "datetaken"};

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final MediaModel LIZLLL(Context context, String str) {
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
        Cursor cursor;
        Intrinsics.checkNotNullParameter(context, "context");
        MediaModel mediaModelLIZ = null;
        if (FileAdapterUtils.LJIJJLI(str)) {
            if (str == null || str.length() == 0) {
                return null;
            }
            try {
                mediaModelLIZ = null;
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), Uri.parse(str), LIZIZ, null, null, null);
            } catch (Throwable th) {
                th = th;
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = mediaModelLIZ;
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == 0) {
                return null;
            }
            try {
                boolean zMoveToNext = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToNext();
                cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                if (zMoveToNext) {
                    mediaModelLIZ = LIZ(context, cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query);
                    cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.med6.h.med8", "gimdfolocuri", "java/lang/Throwable", ProfileManager.VERSION);
                    cursor = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query;
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == 0) {
                        return mediaModelLIZ;
                    }
                    return mediaModelLIZ;
                } finally {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != 0) {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    }
                }
            }
            return mediaModelLIZ;
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        List<MediaModel> listLJ = LJ(context, -1, -1, new C0RYG(null, 0L, 0L, null, "_data = ?", new String[]{str}, false, false, 975));
        if (listLJ.isEmpty()) {
            return null;
        }
        return listLJ.get(0);
    }

    public static MediaModel LIZ(Context context, Cursor cursor) {
        long j = cursor.getLong(0);
        String string = cursor.getString(1);
        long j2 = cursor.getLong(2);
        long j3 = cursor.getLong(3);
        String string2 = cursor.getString(4);
        long j4 = cursor.getLong(5);
        double d = cursor.getDouble(6);
        double d2 = cursor.getDouble(7);
        String string3 = cursor.getString(8);
        int i = cursor.getInt(9);
        int i2 = cursor.getInt(10);
        int i3 = cursor.getInt(11);
        long j5 = cursor.getLong(12);
        if (j4 <= 0 && BdMediaFileSystem.getLength(context, Uri.fromFile(new File(string))) <= 0) {
            return null;
        }
        MediaModel mediaModel = new MediaModel(j);
        mediaModel.setFileLocalUriPath(string);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        mediaModel.setRelativePath(string);
        mediaModel.setDate(j2);
        mediaModel.setFileSize(j4);
        mediaModel.setThumbnail(string3);
        mediaModel.setLatitude(d);
        mediaModel.setLongitude(d2);
        mediaModel.setModify(j3);
        mediaModel.setDateToken(j5);
        mediaModel.setOrientation(i);
        mediaModel.setRotateDegree(i);
        mediaModel.setWidth(i2);
        mediaModel.setHeight(i3);
        if (string2 != null && StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) "gif", false, 2, (Object) null)) {
            mediaModel.setType(2);
            return mediaModel;
        }
        mediaModel.setType(1);
        return mediaModel;
    }

    public static MediaModel LIZIZ(Context context, Cursor cursor) {
        long j = cursor.getLong(0);
        String string = cursor.getString(1);
        long j2 = cursor.getLong(2);
        long j3 = cursor.getLong(3);
        String string2 = cursor.getString(4);
        long j4 = cursor.getLong(5);
        long length = cursor.getLong(6);
        double d = cursor.getDouble(7);
        double d2 = cursor.getDouble(8);
        String string3 = cursor.getString(9);
        int i = cursor.getInt(10);
        int i2 = cursor.getInt(11);
        long j5 = cursor.getLong(12);
        if (length <= 0) {
            length = BdMediaFileSystem.getLength(context, Uri.fromFile(new File(string)));
            if (length <= 0) {
                return null;
            }
        }
        MediaModel mediaModel = new MediaModel(j);
        mediaModel.setFileLocalUriPath(string);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        mediaModel.setRelativePath(string);
        mediaModel.setDate(j2);
        mediaModel.setModify(j3);
        mediaModel.setMimeType(string2);
        mediaModel.setDuration(j4);
        mediaModel.setFileSize(length);
        mediaModel.setType(4);
        mediaModel.setThumbnail(string3);
        mediaModel.setLatitude(d);
        mediaModel.setLongitude(d2);
        mediaModel.setWidth(i);
        mediaModel.setHeight(i2);
        mediaModel.setDateToken(j5);
        return mediaModel;
    }

    public static void LIZJ(MediaModel mediaModel, boolean z, boolean z2) {
        boolean z3;
        C0QW5 c0qw5LIZLLL;
        if (!z2 && mediaModel.getWidth() > 0 && mediaModel.getHeight() > 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (Build.VERSION.SDK_INT >= 29 && z) {
            try {
                c0qw5LIZLLL = FileMetaInfoQueryManager.LIZLLL(12, mediaModel.getFileLocalUriPath(), z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.med6.h.med8", "fil1medmet1di", "java/lang/Throwable", ProfileManager.VERSION);
                c0qw5LIZLLL = null;
            }
            if (TextUtils.isEmpty(mediaModel.getLngLatStr()) && c0qw5LIZLLL != null) {
                try {
                    mediaModel.setLatitude(c0qw5LIZLLL.LIZIZ);
                    mediaModel.setLongitude(c0qw5LIZLLL.LIZ);
                    mediaModel.setRotateDegree(c0qw5LIZLLL.LJ);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.med6.h.med8", "fil1medloc1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } else {
            c0qw5LIZLLL = null;
        }
        if (!z3) {
            return;
        }
        if (mediaModel.getWidth() > 0 && mediaModel.getHeight() > 0) {
            return;
        }
        if (mediaModel.getMimeType() != null) {
            String mimeType = mediaModel.getMimeType();
            Intrinsics.checkNotNullExpressionValue(mimeType, "getMimeType(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) mimeType, (CharSequence) "gif", false, 2, (Object) null)) {
                return;
            }
            String mimeType2 = mediaModel.getMimeType();
            Intrinsics.checkNotNullExpressionValue(mimeType2, "getMimeType(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) mimeType2, (CharSequence) LiveAudienceAvatarConfig.V2, false, 2, (Object) null)) {
                return;
            }
        }
        try {
            if (c0qw5LIZLLL != null) {
                mediaModel.setWidth(c0qw5LIZLLL.LJFF);
                mediaModel.setHeight(c0qw5LIZLLL.LJI);
                mediaModel.setRotateDegree(c0qw5LIZLLL.LJ);
            } else {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                FileAdapterUtils.LIZLLL(mediaModel.getFileLocalUriPath(), options);
                mediaModel.setWidth(options.outWidth);
                mediaModel.setHeight(options.outHeight);
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.med6.h.med8", "fil1medsi", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static C0RYH LJIIIZ(C0RYG c0ryg, int i, int i2) {
        String str;
        String strLIZ;
        String[] strArr;
        long j;
        boolean z;
        boolean z2;
        if (c0ryg == null || (str = c0ryg.LIZLLL) == null) {
            str = "DESC";
        }
        String str2 = null;
        if (c0ryg != null) {
            strLIZ = c0ryg.LJ;
            strArr = c0ryg.LJFF;
            str2 = c0ryg.LIZ;
        } else {
            strLIZ = null;
            strArr = null;
        }
        long j2 = -1;
        if (c0ryg != null) {
            j = c0ryg.LIZIZ;
            j2 = c0ryg.LIZJ;
        } else {
            j = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("date_modified ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" LIMIT ");
        sb2.append(i2);
        sb2.append(" OFFSET ");
        sb2.append(i * i2);
        String strRelease2 = StringBuilderCache.release(sb2);
        ArrayList arrayList = new ArrayList();
        boolean z3 = false;
        if (strArr != null && strArr.length != 0) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, strArr);
        }
        if (!TextUtils.isEmpty(str2)) {
            if (strLIZ != null && strLIZ.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                strLIZ = "_data like ?";
            } else {
                strLIZ = C0RYJ.LIZ(strLIZ, "_data like ?");
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('%');
            sb3.append(str2);
            sb3.append('%');
            arrayList.add(StringBuilderCache.release(sb3));
        }
        if (j > 0) {
            if (strLIZ != null && strLIZ.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                strLIZ = "date_modified >= ?";
            } else {
                strLIZ = C0RYJ.LIZ(strLIZ, "date_modified >= ?");
            }
            arrayList.add(String.valueOf(j));
        }
        if (j2 > 0) {
            if (strLIZ == null || strLIZ.length() == 0) {
                z3 = true;
            }
            if (z3) {
                strLIZ = "date_modified <= ?";
            } else {
                strLIZ = C0RYJ.LIZ(strLIZ, "date_modified <= ?");
            }
            arrayList.add(String.valueOf(j2));
        }
        C0RYH c0ryh = new C0RYH();
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        c0ryh.LIZ = strRelease;
        Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
        c0ryh.LIZIZ = strRelease2;
        c0ryh.LIZJ = strLIZ;
        c0ryh.LIZLLL = arrayList;
        return c0ryh;
    }

    @JvmStatic
    public static final List<MediaModel> LJ(Context context, int i, int i2, C0RYG c0ryg) {
        boolean z;
        C0RYG c0ryg2 = c0ryg;
        Intrinsics.checkNotNullParameter(context, "context");
        C0RYH c0ryhLJIIIZ = LJIIIZ(c0ryg2, i2, i);
        String[] strArr = null;
        if (c0ryg2 == null || !c0ryg2.LJIIIIZZ) {
            String str = c0ryhLJIIIZ.LIZJ;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            String strLIZ = "mime_type not like ?";
            if (!z) {
                String str2 = c0ryhLJIIIZ.LIZJ;
                if (str2 != null) {
                    strLIZ = C0RYJ.LIZ(str2, "mime_type not like ?");
                } else {
                    strLIZ = null;
                }
            }
            c0ryhLJIIIZ.LIZJ = strLIZ;
            c0ryhLJIIIZ.LIZLLL.add("%gif%");
        }
        if (c0ryhLJIIIZ.LIZLLL.size() > 0) {
            strArr = (String[]) c0ryhLJIIIZ.LIZLLL.toArray(new String[0]);
        }
        if (i <= 0) {
            if (FileAdapterUtils.LJIL()) {
                String str3 = c0ryhLJIIIZ.LIZJ;
                String str4 = c0ryhLJIIIZ.LIZ;
                if (c0ryg2 == null) {
                    c0ryg2 = new C0RYG(null, 0L, 0L, null, null, null, false, false, 1023);
                }
                return LJI(context, str3, strArr, str4, -1, -1, c0ryg2);
            }
            String str5 = c0ryhLJIIIZ.LIZJ;
            String str6 = c0ryhLJIIIZ.LIZ;
            if (c0ryg2 == null) {
                c0ryg2 = new C0RYG(null, 0L, 0L, null, null, null, false, false, 1023);
            }
            return LJFF(context, str5, strArr, str6, c0ryg2);
        }
        if (FileAdapterUtils.LJIL()) {
            String str7 = c0ryhLJIIIZ.LIZJ;
            String str8 = c0ryhLJIIIZ.LIZ;
            int i3 = i2 * i;
            if (c0ryg2 == null) {
                c0ryg2 = new C0RYG(null, 0L, 0L, null, null, null, false, false, 1023);
            }
            return LJI(context, str7, strArr, str8, i, i3, c0ryg2);
        }
        String str9 = c0ryhLJIIIZ.LIZJ;
        new StringBuilder();
        String strC = O.C(c0ryhLJIIIZ.LIZ, c0ryhLJIIIZ.LIZIZ);
        if (c0ryg2 == null) {
            c0ryg2 = new C0RYG(null, 0L, 0L, null, null, null, false, false, 1023);
        }
        return LJFF(context, str9, strArr, strC, c0ryg2);
    }

    @JvmStatic
    public static final List<MediaModel> LJIIJJI(Context context, int i, int i2, C0RYG c0ryg) {
        String[] strArr;
        C0RYG c0ryg2 = c0ryg;
        Intrinsics.checkNotNullParameter(context, "context");
        C0RYH c0ryhLJIIIZ = LJIIIZ(c0ryg2, i2, i);
        if (c0ryhLJIIIZ.LIZLLL.size() > 0) {
            strArr = (String[]) c0ryhLJIIIZ.LIZLLL.toArray(new String[0]);
        } else {
            strArr = null;
        }
        if (i == -1) {
            if (FileAdapterUtils.LJIL()) {
                String str = c0ryhLJIIIZ.LIZJ;
                String str2 = c0ryhLJIIIZ.LIZ;
                if (c0ryg2 == null) {
                    c0ryg2 = new C0RYG(null, 0L, 0L, null, null, null, false, false, 1023);
                }
                return LJIIJ(context, str, strArr, str2, -1, -1, c0ryg2);
            }
            String str3 = c0ryhLJIIIZ.LIZJ;
            String str4 = c0ryhLJIIIZ.LIZ;
            if (c0ryg2 == null) {
                c0ryg2 = new C0RYG(null, 0L, 0L, null, null, null, false, false, 1023);
            }
            return LJIIL(context, str3, strArr, str4, c0ryg2);
        }
        if (FileAdapterUtils.LJIL()) {
            String str5 = c0ryhLJIIIZ.LIZJ;
            String str6 = c0ryhLJIIIZ.LIZ;
            int i3 = i2 * i;
            if (c0ryg2 == null) {
                c0ryg2 = new C0RYG(null, 0L, 0L, null, null, null, false, false, 1023);
            }
            return LJIIJ(context, str5, strArr, str6, i, i3, c0ryg2);
        }
        String str7 = c0ryhLJIIIZ.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0ryhLJIIIZ.LIZ);
        sb.append(c0ryhLJIIIZ.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        if (c0ryg2 == null) {
            c0ryg2 = new C0RYG(null, 0L, 0L, null, null, null, false, false, 1023);
        }
        return LJIIL(context, str7, strArr, strRelease, c0ryg2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJFF(android.content.Context r13, java.lang.String r14, java.lang.String[] r15, java.lang.String r16, X.C0RYG r17) {
        /*
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            android.net.Uri r8 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            r6 = 0
            android.content.ContentResolver r7 = r13.getContentResolver()     // Catch: java.lang.Throwable -> L5f
            java.lang.String[] r9 = X.C703580Rc1.LIZIZ     // Catch: java.lang.Throwable -> L5f
            r12 = r16
            r11 = r15
            r10 = r14
            android.database.Cursor r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L5f
            if (r6 != 0) goto L19
            return r5
        L19:
            int r4 = r6.getCount()     // Catch: java.lang.Throwable -> L5f
            r3 = 0
        L1e:
            boolean r0 = r6.moveToNext()     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L4d
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r2 = LIZ(r13, r6)     // Catch: java.lang.Throwable -> L5f
            if (r2 != 0) goto L2c
            int r3 = r3 + 1
        L2c:
            if (r2 == 0) goto L1e
            r7 = r17
            boolean r1 = r7.LJII     // Catch: java.lang.Throwable -> L5f
            boolean r0 = r7.LJI     // Catch: java.lang.Throwable -> L5f
            LIZJ(r2, r1, r0)     // Catch: java.lang.Throwable -> L5f
            X.0M8f r0 = r7.LJIIIZ     // Catch: java.lang.Throwable -> L5f
            if (r0 == 0) goto L43
            boolean r1 = r0.LIZ(r2)     // Catch: java.lang.Throwable -> L5f
            r0 = 1
            if (r1 != r0) goto L43
            goto L44
        L43:
            r0 = 0
        L44:
            if (r0 == 0) goto L49
            int r3 = r3 + 1
            goto L1e
        L49:
            r5.add(r2)     // Catch: java.lang.Throwable -> L5f
            goto L1e
        L4d:
            r6.close()
            if (r4 == 0) goto L5e
            if (r3 != r4) goto L5e
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r1 = com.ss.android.ugc.aweme.mediachoose.helper.MediaModel.EMPTY_MEDIA_MODEL_HOLDER
            java.lang.String r0 = "EMPTY_MEDIA_MODEL_HOLDER"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r5.add(r1)
        L5e:
            return r5
        L5f:
            r0 = move-exception
            if (r6 == 0) goto L65
            r6.close()
        L65:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703580Rc1.LJFF(android.content.Context, java.lang.String, java.lang.String[], java.lang.String, X.0RYG):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJIIL(android.content.Context r13, java.lang.String r14, java.lang.String[] r15, java.lang.String r16, X.C0RYG r17) {
        /*
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            android.net.Uri r8 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI
            r5 = 0
            android.content.ContentResolver r7 = r13.getContentResolver()     // Catch: java.lang.Throwable -> L55
            java.lang.String[] r9 = X.C703580Rc1.LIZ     // Catch: java.lang.Throwable -> L55
            r12 = r16
            r11 = r15
            r10 = r14
            android.database.Cursor r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L55
            if (r5 != 0) goto L19
            return r6
        L19:
            int r4 = r5.getCount()     // Catch: java.lang.Throwable -> L55
            r3 = 0
        L1e:
            boolean r0 = r5.moveToNext()     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r2 = LIZIZ(r13, r5)     // Catch: java.lang.Throwable -> L55
            if (r2 != 0) goto L2c
            int r3 = r3 + 1
        L2c:
            if (r2 == 0) goto L1e
            r0 = r17
            X.0M8f r0 = r0.LJIIIZ     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L3c
            boolean r1 = r0.LIZ(r2)     // Catch: java.lang.Throwable -> L55
            r0 = 1
            if (r1 != r0) goto L3c
            goto L3d
        L3c:
            r0 = 0
        L3d:
            if (r0 != 0) goto L1e
            r6.add(r2)     // Catch: java.lang.Throwable -> L55
            goto L1e
        L43:
            r5.close()
            if (r4 == 0) goto L54
            if (r3 != r4) goto L54
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r1 = com.ss.android.ugc.aweme.mediachoose.helper.MediaModel.EMPTY_MEDIA_MODEL_HOLDER
            java.lang.String r0 = "EMPTY_MEDIA_MODEL_HOLDER"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r6.add(r1)
        L54:
            return r6
        L55:
            r0 = move-exception
            if (r5 == 0) goto L5b
            r5.close()
        L5b:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703580Rc1.LJIIL(android.content.Context, java.lang.String, java.lang.String[], java.lang.String, X.0RYG):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJII(android.content.Context r14, java.lang.String r15, java.lang.String[] r16, java.lang.String r17, X.C0RYG r18) {
        /*
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.String r5 = "_id"
            java.lang.String r6 = "title"
            java.lang.String r7 = "album_id"
            java.lang.String r8 = "album"
            java.lang.String r9 = "artist"
            java.lang.String r10 = "_display_name"
            java.lang.String r11 = "duration"
            java.lang.String r12 = "_size"
            java.lang.String r13 = "_data"
            java.lang.String[] r9 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11, r12, r13}
            android.net.Uri r1 = android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI
            java.lang.String r0 = "EXTERNAL_CONTENT_URI"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r6 = 0
            android.content.ContentResolver r7 = r14.getContentResolver()     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            r12 = r17
            r11 = r16
            r10 = r15
            r8 = r1
            android.database.Cursor r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
        L31:
            r1 = 1
            if (r6 == 0) goto L3c
            boolean r0 = r6.moveToNext()     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            if (r0 != r1) goto L3c
            r0 = 1
            goto L3d
        L3c:
            r0 = 0
        L3d:
            if (r0 == 0) goto Ld8
            java.lang.String r0 = "_id"
            int r0 = r6.getColumnIndexOrThrow(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            long r7 = r6.getLong(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            java.lang.String r0 = "title"
            int r0 = r6.getColumnIndexOrThrow(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            java.lang.String r13 = r6.getString(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            java.lang.String r0 = "album_id"
            int r0 = r6.getColumnIndexOrThrow(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            long r9 = r6.getLong(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            java.lang.String r0 = "album"
            int r0 = r6.getColumnIndexOrThrow(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            java.lang.String r15 = r6.getString(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            java.lang.String r0 = "artist"
            int r0 = r6.getColumnIndexOrThrow(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            java.lang.String r14 = r6.getString(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            java.lang.String r0 = "_display_name"
            int r0 = r6.getColumnIndexOrThrow(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            java.lang.String r5 = r6.getString(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            java.lang.String r0 = "duration"
            int r0 = r6.getColumnIndexOrThrow(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            long r2 = r6.getLong(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            java.lang.String r0 = "_size"
            int r0 = r6.getColumnIndexOrThrow(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            long r0 = r6.getLong(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            java.lang.String r11 = "_data"
            int r11 = r6.getColumnIndexOrThrow(r11)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            java.lang.String r12 = r6.getString(r11)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r11 = new com.ss.android.ugc.aweme.mediachoose.helper.MediaModel     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            r11.<init>(r7)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            r11.setFileName(r5)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            com.ss.android.ugc.aweme.mediachoose.helper.MediaAudio r5 = r11.getAudio()     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            r5.c = r15     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            com.ss.android.ugc.aweme.mediachoose.helper.MediaAudio r5 = r11.getAudio()     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            r5.a = r14     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            com.ss.android.ugc.aweme.mediachoose.helper.MediaAudio r5 = r11.getAudio()     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            r5.b = r13     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            com.ss.android.ugc.aweme.mediachoose.helper.MediaAudio r5 = r11.getAudio()     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            r5.d = r9     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            r11.setDuration(r2)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            r11.setFileSize(r0)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            r11.setFileLocalUriPath(r12)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            r0 = r18
            X.0M8f r0 = r0.LJIIIZ     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            if (r0 == 0) goto Ld0
            boolean r1 = r0.LIZ(r11)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            r0 = 1
            if (r1 != r0) goto Ld0
            goto Ld1
        Ld0:
            r0 = 0
        Ld1:
            if (r0 != 0) goto L31
            r4.add(r11)     // Catch: java.lang.Exception -> Ldb java.lang.Throwable -> Lf0
            goto L31
        Ld8:
            if (r6 == 0) goto Lef
            goto Lec
        Ldb:
            r5 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.med6.h.med8"
            java.lang.String r2 = "gmufolocpat"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lf0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)     // Catch: java.lang.Throwable -> Lf0
            if (r6 == 0) goto Lef
        Lec:
            r6.close()
        Lef:
            return r4
        Lf0:
            r0 = move-exception
            if (r6 == 0) goto Lf6
            r6.close()
        Lf6:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703580Rc1.LJII(android.content.Context, java.lang.String, java.lang.String[], java.lang.String, X.0RYG):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJI(android.content.Context r11, java.lang.String r12, java.lang.String[] r13, java.lang.String r14, int r15, int r16, X.C0RYG r17) {
        /*
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r9 = r15
            r15 = r9
            java.util.List r1 = bytedance.io.BdMediaFileSystem.getImages(r11, r12, r13, r14, r15, r16)
            boolean r0 = X.C410370FwG.LIZ(r1)
            if (r0 == 0) goto L12
            return r6
        L12:
            java.util.Iterator r10 = r1.iterator()
            r8 = 0
            r7 = 0
        L18:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Lc3
            java.lang.Object r5 = r10.next()
            bytedance.io.BdMediaItem r5 = (bytedance.io.BdMediaItem) r5
            long r3 = r5.g
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L34
            android.net.Uri r0 = r5.getUri()
            long r3 = bytedance.io.BdMediaFileSystem.getLength(r11, r0)
        L34:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lb6
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r2 = new com.ss.android.ugc.aweme.mediachoose.helper.MediaModel
            long r0 = r5.a
            r2.<init>(r0)
            android.net.Uri r0 = r5.getUri()
            java.lang.String r0 = r0.toString()
            r2.setFileLocalUriPath(r0)
            java.lang.String r0 = r5.getRelativePath()
            r2.setRelativePath(r0)
            java.lang.String r0 = r5.b
            r2.setFileName(r0)
            long r0 = r5.getDateAdded()
            r2.setDate(r0)
            r2.setFileSize(r3)
            long r0 = r5.c
            r2.setModify(r0)
            java.lang.String r0 = r5.e
            r2.setMimeType(r0)
            int r0 = r5.h
            r2.setWidth(r0)
            int r0 = r5.i
            r2.setHeight(r0)
            long r0 = r5.f5104m
            r2.setDateToken(r0)
            int r0 = r5.n
            r2.setOrientation(r0)
            long r0 = r5.f5104m
            r2.setDateToken(r0)
            int r0 = r5.n
            r2.setRotateDegree(r0)
            java.lang.String r0 = r2.getMimeType()
            r5 = 1
            if (r0 == 0) goto Lbf
            java.lang.String r4 = r2.getMimeType()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.String r3 = "gif"
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r3, r8, r1, r0)
            if (r0 == 0) goto Lbf
            r2.setType(r1)
        La3:
            r3 = r17
            boolean r1 = r3.LJII
            boolean r0 = r3.LJI
            LIZJ(r2, r1, r0)
            X.0M8f r0 = r3.LJIIIZ
            if (r0 == 0) goto Lba
            boolean r0 = r0.LIZ(r2)
            if (r0 != r5) goto Lba
        Lb6:
            int r7 = r7 + 1
            goto L18
        Lba:
            r6.add(r2)
            goto L18
        Lbf:
            r2.setType(r5)
            goto La3
        Lc3:
            if (r9 == 0) goto Ld1
            if (r7 != r9) goto Ld1
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r1 = com.ss.android.ugc.aweme.mediachoose.helper.MediaModel.EMPTY_MEDIA_MODEL_HOLDER
            java.lang.String r0 = "EMPTY_MEDIA_MODEL_HOLDER"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r6.add(r1)
        Ld1:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703580Rc1.LJI(android.content.Context, java.lang.String, java.lang.String[], java.lang.String, int, int, X.0RYG):java.util.List");
    }

    public static List LJIIIIZZ(Context context, String str, String[] strArr, String str2, int i, int i2, C0RYG c0ryg) {
        ArrayList arrayList = new ArrayList();
        List<BdMediaItem> listLJII = BdMediaFileSystem.LJII(context, str, strArr, str2, i, i2);
        if (C410370FwG.LIZ(listLJII)) {
            return arrayList;
        }
        Iterator it = ((ArrayList) listLJII).iterator();
        while (it.hasNext()) {
            BdMediaItem bdMediaItem = (BdMediaItem) it.next();
            if (bdMediaItem.g <= 0) {
                long length = BdMediaFileSystem.getLength(context, bdMediaItem.getUri());
                bdMediaItem.g = length;
                if (length <= 0) {
                }
            }
            MediaModel mediaModel = new MediaModel(bdMediaItem.a);
            mediaModel.setFileName(bdMediaItem.b);
            mediaModel.getAudio().c = bdMediaItem.p;
            mediaModel.getAudio().d = bdMediaItem.s;
            mediaModel.getAudio().a = bdMediaItem.q;
            mediaModel.getAudio().b = bdMediaItem.r;
            mediaModel.setDuration(bdMediaItem.f);
            mediaModel.setFileSize(bdMediaItem.g);
            mediaModel.setFileLocalUriPath(bdMediaItem.getUri().toString());
            mediaModel.setRelativePath(bdMediaItem.getRelativePath());
            InterfaceC567700M8f interfaceC567700M8f = c0ryg.LJIIIZ;
            if (interfaceC567700M8f == null || !interfaceC567700M8f.LIZ(mediaModel)) {
                arrayList.add(mediaModel);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJIIJ(android.content.Context r9, java.lang.String r10, java.lang.String[] r11, java.lang.String r12, int r13, int r14, X.C0RYG r15) {
        /*
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.List r1 = bytedance.io.BdMediaFileSystem.getVideos(r9, r10, r11, r12, r13, r14)
            boolean r0 = X.C410370FwG.LIZ(r1)
            if (r0 == 0) goto L10
            return r3
        L10:
            java.util.Iterator r8 = r1.iterator()
            r4 = 0
        L15:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r5 = r8.next()
            bytedance.io.BdMediaItem r5 = (bytedance.io.BdMediaItem) r5
            long r0 = r5.g
            r6 = 0
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 > 0) goto L3a
            android.net.Uri r0 = r5.getUri()
            long r0 = bytedance.io.BdMediaFileSystem.getLength(r9, r0)
            r5.g = r0
            int r2 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r2 > 0) goto L3a
        L37:
            int r4 = r4 + 1
            goto L15
        L3a:
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r2 = new com.ss.android.ugc.aweme.mediachoose.helper.MediaModel
            long r0 = r5.a
            r2.<init>(r0)
            android.net.Uri r0 = r5.getUri()
            java.lang.String r0 = r0.toString()
            r2.setFileLocalUriPath(r0)
            java.lang.String r0 = r5.getRelativePath()
            r2.setRelativePath(r0)
            java.lang.String r0 = r5.b
            r2.setFileName(r0)
            long r0 = r5.getDateAdded()
            r2.setDate(r0)
            long r0 = r5.g
            r2.setFileSize(r0)
            long r0 = r5.c
            r2.setModify(r0)
            java.lang.String r0 = r5.e
            r2.setMimeType(r0)
            int r0 = r5.h
            r2.setWidth(r0)
            int r0 = r5.i
            r2.setHeight(r0)
            long r0 = r5.f
            r2.setDuration(r0)
            long r0 = r5.f5104m
            r2.setDateToken(r0)
            r0 = 4
            r2.setType(r0)
            X.0M8f r0 = r15.LJIIIZ
            if (r0 == 0) goto L92
            boolean r1 = r0.LIZ(r2)
            r0 = 1
            if (r1 != r0) goto L92
            goto L37
        L92:
            r3.add(r2)
            goto L15
        L96:
            if (r13 == 0) goto La4
            if (r4 != r13) goto La4
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r1 = com.ss.android.ugc.aweme.mediachoose.helper.MediaModel.EMPTY_MEDIA_MODEL_HOLDER
            java.lang.String r0 = "EMPTY_MEDIA_MODEL_HOLDER"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.add(r1)
        La4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C703580Rc1.LJIIJ(android.content.Context, java.lang.String, java.lang.String[], java.lang.String, int, int, X.0RYG):java.util.List");
    }
}

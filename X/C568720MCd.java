package X;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.components.album.data.model.MediaItem;
import com.ss.ugc.android.editor.components.album.data.model.MediaType;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MCd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568720MCd {
    public final C568730MCe LIZ;
    public final C568730MCe LIZIZ;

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
        extraInfo.setHashTokenValue(-735491829);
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

    public C568720MCd(C568730MCe imageQueryParams, C568730MCe videoQueryParams) {
        Intrinsics.checkNotNullParameter(imageQueryParams, "imageQueryParams");
        Intrinsics.checkNotNullParameter(videoQueryParams, "videoQueryParams");
        this.LIZ = imageQueryParams;
        this.LIZIZ = videoQueryParams;
    }

    public static List LIZLLL(Cursor cursor, MediaType mediaType) {
        long j;
        Uri uri;
        ArrayList arrayList = new ArrayList();
        int iLIZ = LIZ(cursor, "_id");
        int iLIZ2 = LIZ(cursor, "_data");
        int iLIZ3 = LIZ(cursor, "mime_type");
        int iLIZ4 = LIZ(cursor, "_size");
        int iLIZ5 = LIZ(cursor, "_display_name");
        int iLIZ6 = LIZ(cursor, "date_added");
        int iLIZ7 = LIZ(cursor, "width");
        int iLIZ8 = LIZ(cursor, "height");
        int iLIZ9 = LIZ(cursor, "duration");
        int i = -1;
        if (iLIZ == -1 || iLIZ3 == -1) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        while (cursor.moveToNext()) {
            int i2 = cursor.getInt(iLIZ);
            String string = cursor.getString(iLIZ2);
            String string2 = cursor.getString(iLIZ3);
            long j2 = cursor.getLong(iLIZ4);
            String string3 = cursor.getString(iLIZ5);
            long j3 = cursor.getLong(iLIZ6);
            int i3 = cursor.getInt(iLIZ7);
            int i4 = cursor.getInt(iLIZ8);
            if (iLIZ9 == i) {
                j = 0;
            } else {
                j = cursor.getLong(iLIZ9);
            }
            int i5 = C568740MCf.LIZ[mediaType.ordinal()];
            if (i5 != 1) {
                if (i5 == 2) {
                    uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            }
            long j4 = i2;
            Uri uriWithAppendedId = ContentUris.withAppendedId(uri, j4);
            Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
            Intrinsics.checkNotNull(string2);
            Intrinsics.checkNotNull(string);
            Intrinsics.checkNotNull(string3);
            arrayList.add(new MediaItem(mediaType, string2, string, uriWithAppendedId, j3, string3, j4, i3, i4, j2, j));
            i = -1;
        }
        cursor.close();
        return arrayList;
    }

    public final List<MediaItem> LIZIZ(Context context, C568730MCe c568730MCe, C568730MCe c568730MCe2) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(LIZLLL(LIZJ(this, context, c568730MCe), c568730MCe.LIZ));
        arrayList.addAll(LIZLLL(LIZJ(this, context, c568730MCe2), c568730MCe2.LIZ));
        return arrayList;
    }

    public static Cursor LIZJ(C568720MCd c568720MCd, Context context, C568730MCe c568730MCe) throws Exception {
        String strRelease;
        c568720MCd.getClass();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("_id", "_data", "mime_type", "_size", "_display_name", "date_added", "date_modified", "width", "height");
        if (c568730MCe.LIZ == MediaType.VIDEO) {
            listMutableListOf.add("duration");
        }
        ContentResolver contentResolver = context.getContentResolver();
        Uri contentUri = c568730MCe.LIZ.getContentUri();
        String[] strArr = (String[]) listMutableListOf.toArray(new String[0]);
        String[] strArr2 = c568730MCe.LIZIZ;
        if (strArr2 != null) {
            int length = strArr2.length - 1;
            String strRelease2 = "";
            for (int i = 0; i < length; i++) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease2);
                sb.append("mime_type=? or ");
                strRelease2 = StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease2);
            sb2.append("mime_type=?");
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = null;
        }
        Cursor cursorLIZ = C0M9Z.LIZ(contentResolver, contentUri, strArr, strRelease, c568730MCe.LIZIZ, "date_modified DESC", null);
        Intrinsics.checkNotNull(cursorLIZ);
        return cursorLIZ;
    }
}

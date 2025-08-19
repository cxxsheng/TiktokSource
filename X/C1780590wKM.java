package X;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.provider.MediaStore;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.EncodedImage;
import java.io.File;
import java.io.FileInputStream;
import java.util.concurrent.Executor;

/* renamed from: X.0wKM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1780590wKM extends AbstractC1888200z7v implements InterfaceC1887850z7M<EncodedImage> {
    public static final Class<?> LIZLLL = C1780590wKM.class;
    public static final String[] LJ = {"_id", "_data"};
    public static final String[] LJFF = {"_data"};
    public static final Rect LJI = new Rect(0, 0, 512, 384);
    public static final Rect LJII = new Rect(0, 0, 96, 96);
    public final ContentResolver LIZJ;

    public static int LIZLLL(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1731470878);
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

    public static int LJ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("_data");
        }
        Object[] objArr = {"_data"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("_data");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1051755366);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("_data");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int LJFF(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        Object[] objArr = {"Orientation", 1};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(603676628);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt("Orientation", 1);
    }

    @Override // X.AbstractC1888200z7v
    public final String LIZJ() {
        return "LocalContentUriThumbnailFetchProducer";
    }

    @Override // X.InterfaceC1887850z7M
    public boolean canProvideImageForSize(ResizeOptions resizeOptions) {
        Rect rect = LJI;
        return C1887840z7L.isImageBigEnough(rect.width(), rect.height(), resizeOptions);
    }

    public static int LJII(ResizeOptions resizeOptions) {
        Rect rect = LJII;
        if (C1887840z7L.isImageBigEnough(rect.width(), rect.height(), resizeOptions)) {
            return 3;
        }
        Rect rect2 = LJI;
        if (C1887840z7L.isImageBigEnough(rect2.width(), rect2.height(), resizeOptions)) {
            return 1;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        if (r2 == null) goto L52;
     */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0098: IF  (r2 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:90:? (LINE:17236120), block:B:44:0x0098 */
    @Override // X.AbstractC1888200z7v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.facebook.imagepipeline.image.EncodedImage LIZIZ(com.facebook.imagepipeline.request.ImageRequest r13) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1780590wKM.LIZIZ(com.facebook.imagepipeline.request.ImageRequest):com.facebook.imagepipeline.image.EncodedImage");
    }

    public final EncodedImage LJI(int i, ResizeOptions resizeOptions) {
        int length;
        int iLJII = LJII(resizeOptions);
        if (iLJII == 0) {
            return null;
        }
        Cursor cursorQueryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.LIZJ, i, iLJII, LJFF);
        if (cursorQueryMiniThumbnail == null) {
            return null;
        }
        try {
            cursorQueryMiniThumbnail.moveToFirst();
            if (cursorQueryMiniThumbnail.getCount() > 0) {
                String string = cursorQueryMiniThumbnail.getString(LJ(cursorQueryMiniThumbnail));
                if (new File(string).exists()) {
                    FileInputStream fileInputStream = new FileInputStream(string);
                    if (string == null) {
                        length = -1;
                    } else {
                        length = (int) new File(string).length();
                    }
                    return LIZ(length, fileInputStream);
                }
            }
            return null;
        } finally {
            cursorQueryMiniThumbnail.close();
        }
    }

    public C1780590wKM(Executor executor, InterfaceC1888230z7y interfaceC1888230z7y, ContentResolver contentResolver) {
        super(executor, interfaceC1888230z7y);
        this.LIZJ = contentResolver;
    }
}

package X;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdinstall.Level;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21663719jc {
    public final C21664919jo LIZ;

    public C21663719jc(C21664919jo c21664919jo) {
        this.LIZ = c21664919jo;
    }

    public final String LIZ(Context context, String str) {
        if (this.LIZ.LJIJJ) {
            if (str.contains("?")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("&");
                sb.append("tt_data=a");
                str = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("?");
                sb2.append("tt_data=a");
                str = StringBuilderCache.release(sb2);
            }
        }
        return C21665119jq.LIZJ(this.LIZ.LJLLLLLL(context, str, true, Level.L1), C0IE7.LIZJ);
    }

    public final String[] LIZIZ(C21664819jn c21664819jn, boolean z, C21670419kh c21670419kh) {
        String[] strArr;
        String[] strArr2;
        C21659119is c21659119isLJIIIIZZ = c21664819jn.LJIIIIZZ();
        if (z) {
            strArr = c21659119isLJIIIIZZ.LIZIZ;
        } else {
            strArr = c21659119isLJIIIIZZ.LIZ;
        }
        if (c21670419kh != null && (!TextUtils.isEmpty(c21670419kh.LJI) || !TextUtils.isEmpty(c21670419kh.LJII))) {
            if (c21670419kh.LJIIIIZZ == null) {
                c21670419kh.LJIIIIZZ = new String[strArr.length];
                for (int i = 0; i < strArr.length; i++) {
                    int iIndexOf = strArr[i].indexOf("/service/2/app_log/");
                    if (iIndexOf > 0) {
                        String strSubstring = strArr[i].substring(0, iIndexOf);
                        String strSubstring2 = strArr[i].substring(iIndexOf);
                        if (!TextUtils.isEmpty(c21670419kh.LJI) && c21670419kh.LJI.startsWith("https://") && !c21670419kh.LJI.endsWith("/")) {
                            strSubstring = c21670419kh.LJI;
                        }
                        if (!TextUtils.isEmpty(c21670419kh.LJII) && c21670419kh.LJII.startsWith("/") && c21670419kh.LJII.endsWith("/")) {
                            strSubstring2 = c21670419kh.LJII;
                        }
                        String[] strArr3 = c21670419kh.LJIIIIZZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strSubstring);
                        sb.append(strSubstring2);
                        strArr3[i] = StringBuilderCache.release(sb);
                    } else {
                        c21670419kh.LJIIIIZZ[i] = strArr[i];
                    }
                }
            }
            if (!c21670419kh.LJIIIZ && (strArr2 = c21670419kh.LJIIIIZZ) != null && strArr2.length > 0 && strArr2.length > 0) {
                strArr = strArr2;
            }
        }
        Application application = c21664819jn.c.LJIIIZ;
        int length = strArr.length;
        String[] strArr4 = new String[length];
        for (int i2 = 0; i2 < length; i2++) {
            strArr4[i2] = LIZ(application, strArr[i2]);
        }
        return strArr4;
    }
}

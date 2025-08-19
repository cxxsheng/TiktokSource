package X;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Ua0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778770Ua0 {
    public static String LIZ;
    public static final ConcurrentHashMap<Integer, String> LIZIZ = new ConcurrentHashMap<>();

    public static void LIZ(String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (LIZ == null) {
            LIZ = str;
            if (TextUtils.equals(C13YK.LIZJ, LIZ)) {
                ConcurrentHashMap<Integer, String> concurrentHashMap = LIZIZ;
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                concurrentHashMap.put(1, str2);
                if (str == null) {
                    str3 = "";
                } else {
                    str3 = str;
                }
                concurrentHashMap.put(2, str3);
                if (str == null) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                concurrentHashMap.put(3, str4);
                if (str == null) {
                    str5 = "";
                } else {
                    str5 = str;
                }
                concurrentHashMap.put(4, str5);
                if (str == null) {
                    str6 = "";
                } else {
                    str6 = str;
                }
                concurrentHashMap.put(5, str6);
                if (str == null) {
                    str = "";
                }
                concurrentHashMap.put(6, str);
            }
        }
    }
}

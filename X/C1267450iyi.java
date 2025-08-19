package X;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: X.0iyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267450iyi {
    public final String[] LIZ;

    public C1267450iyi() {
        String[] strArr = {"^", Constants.WAVE_SEPARATOR, "&", "|", "<<", ">>", "+", Constants.ACCEPT_TIME_SEPARATOR_SERVER, "*", "/", "%", "++", "--", ".", Constants.ACCEPT_TIME_SEPARATOR_SP, Constants.COLON_SEPARATOR, ";", "(", ")", "{", "}", "[", "]", "?", "!", "<", ">", "<=", ">=", "==", "!=", "&&", "||", "=", "/**", "**/", "->"};
        this.LIZ = strArr;
        Arrays.sort(strArr, new Comparator<T>() { // from class: X.02Hy
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                String str = (String) obj;
                String str2 = (String) obj2;
                if (str.length() == str2.length()) {
                    return 0;
                }
                if (str.length() > str2.length()) {
                    return -1;
                }
                return 1;
            }
        });
        this.LIZ = strArr;
    }
}

package X;

import android.text.TextUtils;

/* renamed from: X.01c9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC411801c9 {
    public static final C411701c8 LIZ = new InterfaceC411801c9() { // from class: X.01c8
        @Override // X.InterfaceC411801c9
        public final String LIZ(String str) {
            if (!TextUtils.isEmpty(str) && !"null".equals(str)) {
                return str;
            }
            return "";
        }
    };

    String LIZ(String str);
}

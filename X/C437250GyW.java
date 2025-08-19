package X;

import java.util.Comparator;

/* renamed from: X.0GyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C437250GyW implements Comparator<String> {
    @Override // java.util.Comparator
    public final int compare(String str, String str2) {
        String str3 = str;
        String str4 = str2;
        if (str3.length() == str4.length()) {
            return str3.compareTo(str4);
        }
        return str3.length() - str4.length();
    }
}

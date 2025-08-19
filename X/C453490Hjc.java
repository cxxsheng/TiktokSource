package X;

import java.util.Random;

/* renamed from: X.0Hjc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453490Hjc {
    public static String LIZ() {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        int i = 0;
        do {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
            i++;
        } while (i < 16);
        return stringBuffer.toString();
    }
}

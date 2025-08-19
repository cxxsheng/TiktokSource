package X;

import java.io.IOException;

/* renamed from: X.1EsC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2299091EsC {
    public static void LIZ(C2299081EsB c2299081EsB, char c) {
        try {
            c2299081EsB.append(c);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

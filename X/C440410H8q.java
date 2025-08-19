package X;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* renamed from: X.0H8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440410H8q {
    public static String LIZ(String str) {
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Error decoding url", e);
        }
    }
}

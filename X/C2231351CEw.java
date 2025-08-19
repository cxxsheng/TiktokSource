package X;

import android.service.media.MediaBrowserService;
import java.lang.reflect.Field;

/* renamed from: X.1CEw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2231351CEw {
    public static final Field LIZ;

    static {
        try {
            Field declaredField = MediaBrowserService.Result.class.getDeclaredField("mFlags");
            LIZ = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException unused) {
        }
    }
}

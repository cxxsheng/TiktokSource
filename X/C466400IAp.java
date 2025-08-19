package X;

import java.util.TimeZone;

/* renamed from: X.0IAp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466400IAp {
    public static float LIZ() {
        return Math.max(-12.0f, Math.min(14.0f, (TimeZone.getDefault().getOffset(System.currentTimeMillis()) * 1.0f) / 3600000.0f));
    }
}

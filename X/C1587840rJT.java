package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;

/* renamed from: X.0rJT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587840rJT {
    public static final float LIZ = 1.1428572f;
    public static final int LIZIZ;
    public static final int LIZJ;

    static {
        float fLIZ;
        if (PublicScreenABHelper.LIZJ()) {
            fLIZ = C1587880rJX.LIZ() * PublicScreenABHelper.LJI() * 14.0f;
        } else {
            fLIZ = C1587880rJX.LIZ() * 16.0f;
        }
        LIZIZ = (int) fLIZ;
        LIZJ = (int) (C1587880rJX.LIZ() * 16.0f);
    }
}

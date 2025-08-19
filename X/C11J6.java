package X;

import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;

/* renamed from: X.11J6, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11J6 {
    public static final float LIZ;
    public static final float LIZIZ;

    static {
        float f;
        float f2;
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        if (iPadCommonServiceDelegate.isPad()) {
            f = 120.0f;
        } else {
            f = 90.0f;
        }
        LIZ = f;
        if (iPadCommonServiceDelegate.isPad()) {
            f2 = 48.0f;
        } else {
            f2 = 36.0f;
        }
        LIZIZ = f2;
    }
}

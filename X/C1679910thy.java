package X;

import com.ss.android.ugc.aweme.utils.imm.RomUtils;

/* renamed from: X.0thy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679910thy {
    public static final boolean LIZ;

    static {
        boolean z;
        if (!RomUtils.isHuaweiOrHonor() && !RomUtils.isVivoRom()) {
            z = false;
        } else {
            z = true;
        }
        LIZ = z;
    }
}

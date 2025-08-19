package X;

import android.media.MediaCodecInfo;

/* renamed from: X.13Ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20062713Ve implements InterfaceC20062913Vg {
    public final String LIZ;

    public C20062713Ve(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC20062913Vg
    public final boolean LIZ(MediaCodecInfo mediaCodecInfo) {
        for (String str : mediaCodecInfo.getSupportedTypes()) {
            if (str.equalsIgnoreCase(this.LIZ)) {
                return true;
            }
        }
        return false;
    }
}

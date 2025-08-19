package X;

import android.media.MediaCodecInfo;

/* renamed from: X.13Vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20062813Vf implements InterfaceC20062913Vg {
    @Override // X.InterfaceC20062913Vg
    public final boolean LIZ(MediaCodecInfo mediaCodecInfo) {
        if (!mediaCodecInfo.isEncoder()) {
            return true;
        }
        return false;
    }
}

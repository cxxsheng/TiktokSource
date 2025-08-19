package X;

import com.livecore.base.tinyjson.annotations.Serialized;

/* renamed from: X.0OZS, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0OZS {

    @Serialized("bytevc0")
    public C0OZT bytevc0Roi;

    @Serialized("bytevc1")
    public C0OZT bytevc1Roi;

    @Serialized("hardBytevc1")
    public C0OZT hardBytevc1Roi;

    @Serialized("hardH264")
    public C0OZT hardH264Roi;

    @Serialized("roi_stretch")
    public boolean roiStretch;

    public final C0OZT LIZ(int i, boolean z) {
        String strLIZIZ = C0OZP.LIZIZ(i, z);
        if (strLIZIZ.equals("hardH264")) {
            return this.hardH264Roi;
        }
        if (strLIZIZ.equals("bytevc0")) {
            return this.bytevc0Roi;
        }
        if (strLIZIZ.equals("hardBytevc1")) {
            return this.hardBytevc1Roi;
        }
        if (strLIZIZ.equals("bytevc1")) {
            return this.bytevc1Roi;
        }
        return null;
    }

    public final void LIZIZ(int i, boolean z, C0OZT c0ozt) {
        String strLIZIZ = C0OZP.LIZIZ(i, z);
        if (strLIZIZ.equals("hardH264")) {
            this.hardH264Roi = c0ozt;
        }
        if (strLIZIZ.equals("bytevc0")) {
            this.bytevc0Roi = c0ozt;
        }
        if (strLIZIZ.equals("hardBytevc1")) {
            this.hardBytevc1Roi = c0ozt;
        }
        if (strLIZIZ.equals("bytevc1")) {
            this.bytevc1Roi = c0ozt;
        }
    }
}

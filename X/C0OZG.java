package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0OZG, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OZG {

    @Serialized("bottom_line")
    public int bottomLine;

    @Serialized("default_bitrate")
    public int defaultBitrate;

    @Serialized("fps")
    public int fps;

    @Serialized("height")
    public int height;

    @Serialized("level")
    public int level;

    @Serialized("max_bitrate")
    public int maxBitrate;

    @Serialized("min_bitrate")
    public int minBitrate;

    @Serialized("upper_line")
    public int upperLine;

    @Serialized("video_capture_height")
    public int videoCaptureHeight;

    @Serialized("video_capture_width")
    public int videoCaptureWidth;

    @Serialized("width")
    public int width;

    public final Object[] LJI() {
        return new Object[]{Integer.valueOf(this.level), Integer.valueOf(this.width), Integer.valueOf(this.height), Integer.valueOf(this.videoCaptureWidth), Integer.valueOf(this.videoCaptureHeight), Integer.valueOf(this.minBitrate), Integer.valueOf(this.defaultBitrate), Integer.valueOf(this.maxBitrate), Integer.valueOf(this.fps), Integer.valueOf(this.upperLine), Integer.valueOf(this.bottomLine)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0OZG) {
            return CheckNpe.checkEqual(((C0OZG) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoResolution:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final int LIZIZ() {
        return this.defaultBitrate;
    }

    public final int LIZJ() {
        return this.fps;
    }

    public final int LIZLLL() {
        return this.height;
    }

    public final int LJ() {
        return this.maxBitrate;
    }

    public final int LJFF() {
        return this.minBitrate;
    }

    public final int LJII() {
        return this.videoCaptureHeight;
    }

    public final int LJIIIIZZ() {
        return this.videoCaptureWidth;
    }

    public final int LJIIIZ() {
        return this.width;
    }

    public C0OZG() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
    }

    public static C0OZG LIZ(C0OZG c0ozg, int i) {
        int i2 = c0ozg.width;
        int i3 = c0ozg.height;
        int i4 = c0ozg.videoCaptureWidth;
        int i5 = c0ozg.videoCaptureHeight;
        int i6 = c0ozg.minBitrate;
        int i7 = c0ozg.defaultBitrate;
        int i8 = c0ozg.maxBitrate;
        int i9 = c0ozg.fps;
        int i10 = c0ozg.upperLine;
        int i11 = c0ozg.bottomLine;
        c0ozg.getClass();
        return new C0OZG(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11);
    }

    public C0OZG(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        this.level = i;
        this.width = i2;
        this.height = i3;
        this.videoCaptureWidth = i4;
        this.videoCaptureHeight = i5;
        this.minBitrate = i6;
        this.defaultBitrate = i7;
        this.maxBitrate = i8;
        this.fps = i9;
        this.upperLine = i10;
        this.bottomLine = i11;
    }
}

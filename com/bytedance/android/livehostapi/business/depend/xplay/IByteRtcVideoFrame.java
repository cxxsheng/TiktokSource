package com.bytedance.android.livehostapi.business.depend.xplay;

import android.opengl.EGLContext;
import java.nio.ByteBuffer;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes8.dex */
public interface IByteRtcVideoFrame {
    String LIZ();

    String getColorSpace();

    EGLContext getEglContext();

    int getHeight();

    ByteBuffer getI420ByteBuffer();

    String getPixelFormat();

    ByteBuffer getPlaneData(int i);

    int getPlaneStride(int i);

    int getRotation();

    int getTextureId();

    float[] getTextureMatrix();

    long getTimestampUs();

    int getWidth();

    void release();

    void retain();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PixelFormat {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PixelFormat[] $VALUES;
        public static final PixelFormat I420;
        public static final PixelFormat NV12;
        public static final PixelFormat NV21;
        public static final PixelFormat RGBA;
        public static final PixelFormat TEXTURE_2D;
        public static final PixelFormat TEXTURE_OES;
        public static final PixelFormat UNKNOWN;
        public final int intValue;
        public final String stringValue;

        public static EnumEntries<PixelFormat> getEntries() {
            return $ENTRIES;
        }

        public final int getIntValue() {
            return this.intValue;
        }

        public final String getStringValue() {
            return this.stringValue;
        }

        public static PixelFormat[] values() {
            return (PixelFormat[]) $VALUES.clone();
        }

        static {
            PixelFormat pixelFormat = new PixelFormat("UNKNOWN", 0, 0, "kVideoPixelFormatUnknown");
            UNKNOWN = pixelFormat;
            PixelFormat pixelFormat2 = new PixelFormat("I420", 1, 1, "kVideoPixelFormatI420");
            I420 = pixelFormat2;
            PixelFormat pixelFormat3 = new PixelFormat("NV12", 2, 2, "kVideoPixelFormatNV12");
            NV12 = pixelFormat3;
            PixelFormat pixelFormat4 = new PixelFormat("NV21", 3, 3, "kVideoPixelFormatNV21");
            NV21 = pixelFormat4;
            PixelFormat pixelFormat5 = new PixelFormat("RGBA", 4, 5, "kVideoPixelFormatRGBA");
            RGBA = pixelFormat5;
            PixelFormat pixelFormat6 = new PixelFormat("TEXTURE_2D", 5, 3553, "kVideoPixelFormatTexture2D");
            TEXTURE_2D = pixelFormat6;
            PixelFormat pixelFormat7 = new PixelFormat("TEXTURE_OES", 6, 36197, "kVideoPixelFormatTextureOES");
            TEXTURE_OES = pixelFormat7;
            PixelFormat[] pixelFormatArr = {pixelFormat, pixelFormat2, pixelFormat3, pixelFormat4, pixelFormat5, pixelFormat6, pixelFormat7};
            $VALUES = pixelFormatArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pixelFormatArr);
        }

        public static PixelFormat valueOf(String str) {
            return (PixelFormat) Enum.valueOf(PixelFormat.class, str);
        }

        public PixelFormat(String str, int i, int i2, String str2) {
            this.intValue = i2;
            this.stringValue = str2;
        }
    }
}

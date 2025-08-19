package com.bytedance.android.livesdk.event;

import android.text.style.ImageSpan;
import com.bytedance.android.live.api.IImageModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ImageSendInfo implements ISendInfo {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final ImageSpan LJFF;
    public final IImageModel LJI;
    public final float LJII;
    public final float LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, this.LJI, Float.valueOf(this.LJII), Float.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ImageSendInfo) {
            return CheckNpe.checkEqual(((ImageSendInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageSendInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final IImageModel getImageModel() {
        return this.LJI;
    }

    public final ImageSpan getImageSpan() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.livesdk.event.ISendInfo
    public int getLength() {
        return this.LJ;
    }

    public final float getSelfDanmakuScale() {
        return this.LJIIIIZZ;
    }

    public final float getSelfPublicScreenScale() {
        return this.LJII;
    }

    @Override // com.bytedance.android.livesdk.event.ISendInfo
    public int getStart() {
        return this.LIZLLL;
    }

    public final String getText() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.livesdk.event.ISendInfo
    public final int getType() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdk.event.ISendInfo
    public final String getValue() {
        return this.LIZIZ;
    }

    public ImageSendInfo(int i, String value, String text, int i2, int i3, ImageSpan imageSpan, IImageModel imageModel, float f, float f2) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(imageSpan, "imageSpan");
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        this.LIZ = i;
        this.LIZIZ = value;
        this.LIZJ = text;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = imageSpan;
        this.LJI = imageModel;
        this.LJII = f;
        this.LJIIIIZZ = f2;
    }
}

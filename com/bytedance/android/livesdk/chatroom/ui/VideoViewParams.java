package com.bytedance.android.livesdk.chatroom.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VideoViewParams implements Parcelable {
    public static final Parcelable.Creator<VideoViewParams> CREATOR = new Parcelable.Creator<VideoViewParams>() { // from class: X.0aUb
        @Override // android.os.Parcelable.Creator
        public final VideoViewParams[] newArray(int i) {
            return new VideoViewParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoViewParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoViewParams(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readFloat());
        }
    };
    public final int a;
    public final int b;
    public final int c;
    public final float d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + Float.floatToIntBits(this.d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeInt(this.c);
        dest.writeFloat(this.d);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoViewParams[");
        sb.append(hashCode());
        sb.append("]: width=");
        sb.append(this.a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", marginTop=");
        sb.append(this.c);
        sb.append(", xOffset=");
        sb.append(this.d);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        VideoViewParams videoViewParams;
        if (obj instanceof VideoViewParams) {
            videoViewParams = (VideoViewParams) obj;
        } else {
            videoViewParams = null;
        }
        if (videoViewParams == null || videoViewParams.a != this.a || videoViewParams.b != this.b || videoViewParams.c != this.c || videoViewParams.d != this.d) {
            return false;
        }
        return true;
    }

    public VideoViewParams(int i, int i2, int i3, float f) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
    }
}

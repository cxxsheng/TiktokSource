package com.bytedance.android.ec.model.entranceinfo;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class EntranceInfoScene implements Parcelable {
    public static final Parcelable.Creator<EntranceInfoScene> CREATOR = new Parcelable.Creator<EntranceInfoScene>() { // from class: X.0G68
        @Override // android.os.Parcelable.Creator
        public final EntranceInfoScene[] newArray(int i) {
            return new EntranceInfoScene[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EntranceInfoScene createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EntranceInfoScene(parcel.readString(), parcel.readString());
        }
    };
    public final String a;
    public final String b;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EntranceInfoScene) {
            return CheckNpe.checkEqual(((EntranceInfoScene) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EntranceInfoScene:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
    }

    public final String getPage() {
        return this.a;
    }

    public final String getScene() {
        return this.b;
    }

    public final String flag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append('.');
        sb.append(this.b);
        return StringBuilderCache.release(sb);
    }

    public EntranceInfoScene(String page, String scene) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = page;
        this.b = scene;
    }
}

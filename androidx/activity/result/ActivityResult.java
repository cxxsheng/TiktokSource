package androidx.activity.result;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.activity.result.ActivityResult;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes46.dex */
public final class ActivityResult implements Parcelable {
    public static final Parcelable.Creator<ActivityResult> CREATOR = new Parcelable.Creator<ActivityResult>() { // from class: X.1Djn
        @Override // android.os.Parcelable.Creator
        public final ActivityResult[] newArray(int i) {
            return new ActivityResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ActivityResult createFromParcel(Parcel parcel) {
            return new ActivityResult(parcel);
        }
    };
    public final int a;
    public final Intent b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Intent getData() {
        return this.b;
    }

    public int getResultCode() {
        return this.a;
    }

    public final String toString() {
        String strValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityResult{resultCode=");
        int i = this.a;
        if (i != -1) {
            if (i != 0) {
                strValueOf = String.valueOf(i);
            } else {
                strValueOf = "RESULT_CANCELED";
            }
        } else {
            strValueOf = "RESULT_OK";
        }
        sb.append(strValueOf);
        sb.append(", data=");
        sb.append(this.b);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ActivityResult(Parcel parcel) {
        Intent intent;
        this.a = parcel.readInt();
        if (parcel.readInt() == 0) {
            intent = null;
        } else {
            intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
        }
        this.b = intent;
    }

    public ActivityResult(int i, Intent intent) {
        this.a = i;
        this.b = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeInt(this.a);
        if (this.b == null) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        parcel.writeInt(i2);
        Intent intent = this.b;
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }
}

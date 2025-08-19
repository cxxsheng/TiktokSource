package androidx.compose.runtime;

import X.C0F0U;
import X.C0F7U;
import X.C0FOO;
import X.C385960Exz;
import X.C388910F6o;
import X.C394040FQh;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ParcelableSnapshotMutableState<T> extends C394040FQh<T> implements Parcelable {
    public static final Parcelable.Creator<ParcelableSnapshotMutableState<Object>> CREATOR = new Parcelable.ClassLoaderCreator<ParcelableSnapshotMutableState<Object>>() { // from class: X.0FQp
        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new ParcelableSnapshotMutableState[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return LIZ(parcel, null);
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public final /* bridge */ /* synthetic */ ParcelableSnapshotMutableState<Object> createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return LIZ(parcel, classLoader);
        }

        public static ParcelableSnapshotMutableState LIZ(Parcel parcel, ClassLoader classLoader) {
            C0FOO c0foo;
            if (classLoader == null) {
                classLoader = C394120FQp.class.getClassLoader();
            }
            Object value = parcel.readValue(classLoader);
            int i = parcel.readInt();
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        C388910F6o.LJIIJ();
                        c0foo = C0F7U.LIZ;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unsupported MutableState policy ");
                        sb.append(i);
                        sb.append(" was restored");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                } else {
                    C388910F6o.LJIILIIL();
                    c0foo = C385960Exz.LIZ;
                }
            } else {
                C388910F6o.LJI();
                c0foo = C0F0U.LIZ;
            }
            return new ParcelableSnapshotMutableState(value, c0foo);
        }
    };

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public ParcelableSnapshotMutableState(T t2, C0FOO<T> c0foo) {
        super(t2, c0foo);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        C0FOO<T> c0foo = this.b;
        C388910F6o.LJI();
        if (Intrinsics.areEqual(c0foo, C0F0U.LIZ)) {
            i2 = 0;
        } else {
            C388910F6o.LJIILIIL();
            if (Intrinsics.areEqual(c0foo, C385960Exz.LIZ)) {
                i2 = 1;
            } else {
                C388910F6o.LJIIJ();
                if (Intrinsics.areEqual(c0foo, C0F7U.LIZ)) {
                    i2 = 2;
                } else {
                    throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
                }
            }
        }
        parcel.writeInt(i2);
    }
}

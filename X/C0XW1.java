package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XW1, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XW1 {
    public Context LIZ;
    public final String LIZIZ;
    public final JsonElement LIZJ;
    public Fragment LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XW1)) {
            return false;
        }
        C0XW1 c0xw1 = (C0XW1) obj;
        return Intrinsics.areEqual(this.LIZ, c0xw1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xw1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xw1.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JsonElement jsonElement = this.LIZJ;
        return iHashCode2 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopCornerEntranceContext(context=");
        sb.append(this.LIZ);
        sb.append(", entranceId=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Fragment LIZ() {
        Fragment fragment = this.LIZLLL;
        if (fragment != null) {
            return fragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragment");
        return null;
    }

    public C0XW1(Context context, String str, JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = jsonElement;
    }
}

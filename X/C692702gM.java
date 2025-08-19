package X;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02gM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C692702gM {
    public final Activity LIZ;
    public final Bundle LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C692702gM)) {
            return false;
        }
        C692702gM c692702gM = (C692702gM) obj;
        return Intrinsics.areEqual(this.LIZ, c692702gM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c692702gM.LIZIZ);
    }

    public final int hashCode() {
        Activity activity = this.LIZ;
        int iHashCode = (activity == null ? 0 : activity.hashCode()) * 31;
        Bundle bundle = this.LIZIZ;
        return iHashCode + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityEvent(activity=");
        sb.append(this.LIZ);
        sb.append(", bundle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C692702gM(Activity activity, Bundle bundle) {
        this.LIZ = activity;
        this.LIZIZ = bundle;
    }
}

package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04OA, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04OA {
    public final View LIZ;
    public final Configuration LIZIZ;
    public final Bundle LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04OA)) {
            return false;
        }
        C04OA c04oa = (C04OA) obj;
        return Intrinsics.areEqual(this.LIZ, c04oa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c04oa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c04oa.LIZJ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        Configuration configuration = this.LIZIZ;
        int iHashCode2 = (iHashCode + (configuration == null ? 0 : configuration.hashCode())) * 31;
        Bundle bundle = this.LIZJ;
        return iHashCode2 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnContainerChangerData(rootView=");
        sb.append(this.LIZ);
        sb.append(", newConfig=");
        sb.append(this.LIZIZ);
        sb.append(", outState=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C04OA(View view, Configuration configuration, Bundle bundle) {
        this.LIZ = view;
        this.LIZIZ = configuration;
        this.LIZJ = bundle;
    }
}

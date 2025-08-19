package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20203913uk {
    public final Activity LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final AbstractC20195513tO LIZLLL;
    public final InterfaceC20194413tD LJ;
    public final String LJFF;
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20203913uk)) {
            return false;
        }
        C20203913uk c20203913uk = (C20203913uk) obj;
        return Intrinsics.areEqual(this.LIZ, c20203913uk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20203913uk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20203913uk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20203913uk.LIZLLL) && Intrinsics.areEqual(this.LJ, c20203913uk.LJ) && Intrinsics.areEqual(this.LJFF, c20203913uk.LJFF) && Intrinsics.areEqual(this.LJI, c20203913uk.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        AbstractC20195513tO abstractC20195513tO = this.LIZLLL;
        return ((((((iHashCode + (abstractC20195513tO == null ? 0 : abstractC20195513tO.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListenAwemeListContext(activity=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", flow=");
        sb.append(this.LIZLLL);
        sb.append(", listenAwemeCallback=");
        sb.append(this.LJ);
        sb.append(", enterFrom=");
        sb.append(this.LJFF);
        sb.append(", enterMethod=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20203913uk(Activity activity, String scene, String title, AbstractC20195513tO abstractC20195513tO, C20196613tZ listenAwemeCallback, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(listenAwemeCallback, "listenAwemeCallback");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = activity;
        this.LIZIZ = scene;
        this.LIZJ = title;
        this.LIZLLL = abstractC20195513tO;
        this.LJ = listenAwemeCallback;
        this.LJFF = enterFrom;
        this.LJI = enterMethod;
    }
}

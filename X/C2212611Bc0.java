package X;

import com.byted.cast.common.source.ServiceInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bc0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2212611Bc0 implements C07HG {
    public final ServiceInfo LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final String LJI;

    @Override // X.C07HG
    public final String getData() {
        return this.LJFF;
    }

    @Override // X.C07HG
    public final String getName() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        return (((((((((this.LIZIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    @Override // X.C07HG
    public final boolean LIZ(C07HG serviceInfo) {
        Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
        return Intrinsics.areEqual(this, serviceInfo);
    }

    public C2212611Bc0(ServiceInfo serviceInfo) {
        Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
        this.LIZ = serviceInfo;
        String str = serviceInfo.name;
        this.LIZIZ = str == null ? "" : str;
        String str2 = serviceInfo.ip;
        this.LIZJ = str2 == null ? "" : str2;
        String str3 = serviceInfo.manufacture;
        this.LIZLLL = str3 == null ? "" : str3;
        this.LJ = serviceInfo.port;
        String str4 = serviceInfo.data;
        this.LJFF = str4 == null ? "" : str4;
        String str5 = serviceInfo.protocols;
        this.LJI = str5 != null ? str5 : "";
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C2212611Bc0.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.castscreen.pad.model.LiveServiceInfo");
        C2212611Bc0 c2212611Bc0 = (C2212611Bc0) obj;
        if (Intrinsics.areEqual(this.LIZIZ, c2212611Bc0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2212611Bc0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2212611Bc0.LIZLLL) && this.LJ == c2212611Bc0.LJ && Intrinsics.areEqual(this.LJFF, c2212611Bc0.LJFF) && Intrinsics.areEqual(this.LJI, c2212611Bc0.LJI)) {
            return true;
        }
        return false;
    }
}

package X;

import android.content.Context;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HzI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463210HzI {
    public final Context LIZ;
    public final C463120Hz9 LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final InterfaceC463320HzT LJFF;
    public final NetworkClient LJI;
    public final InterfaceC455950Hna LJII;
    public final InterfaceC457220Hpd LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C463210HzI)) {
            return false;
        }
        C463210HzI c463210HzI = (C463210HzI) obj;
        return Intrinsics.areEqual(this.LIZ, c463210HzI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c463210HzI.LIZIZ) && this.LIZJ == c463210HzI.LIZJ && this.LIZLLL == c463210HzI.LIZLLL && Intrinsics.areEqual(this.LJ, c463210HzI.LJ) && Intrinsics.areEqual(this.LJFF, c463210HzI.LJFF) && Intrinsics.areEqual(this.LJI, c463210HzI.LJI) && Intrinsics.areEqual(this.LJII, c463210HzI.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c463210HzI.LJIIIIZZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        boolean z = this.LIZJ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iHashCode2 = (((((((((((iHashCode + i) * 31) + (this.LIZLLL ? 1 : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        InterfaceC457220Hpd interfaceC457220Hpd = this.LJIIIIZZ;
        return iHashCode2 + (interfaceC457220Hpd == null ? 0 : interfaceC457220Hpd.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EngagementConfiguration(context=");
        sb.append(this.LIZ);
        sb.append(", appInfo=");
        sb.append(this.LIZIZ);
        sb.append(", debugMode=");
        sb.append(this.LIZJ);
        sb.append(", enableALog=");
        sb.append(this.LIZLLL);
        sb.append(", host=");
        sb.append(this.LJ);
        sb.append(", eventAbility=");
        sb.append(this.LJFF);
        sb.append(", networkAbility=");
        sb.append(this.LJI);
        sb.append(", requestCommonHeaderAbility=");
        sb.append(this.LJII);
        sb.append(", hostStateChecker=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C463210HzI(Context context, NetworkClient networkAbility, InterfaceC463320HzT eventAbility, InterfaceC457220Hpd interfaceC457220Hpd, InterfaceC455950Hna requestCommonHeaderAbility, C463120Hz9 appInfo, String host, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(eventAbility, "eventAbility");
        Intrinsics.checkNotNullParameter(networkAbility, "networkAbility");
        Intrinsics.checkNotNullParameter(requestCommonHeaderAbility, "requestCommonHeaderAbility");
        this.LIZ = context;
        this.LIZIZ = appInfo;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = host;
        this.LJFF = eventAbility;
        this.LJI = networkAbility;
        this.LJII = requestCommonHeaderAbility;
        this.LJIIIIZZ = interfaceC457220Hpd;
    }
}

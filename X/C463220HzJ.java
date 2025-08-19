package X;

import android.content.Context;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463220HzJ {
    public final Context LIZ;
    public final C463120Hz9 LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final InterfaceC463320HzT LJFF;
    public final NetworkClient LJI;
    public final InterfaceC455950Hna LJII;
    public final InterfaceC457220Hpd LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C463220HzJ)) {
            return false;
        }
        C463220HzJ c463220HzJ = (C463220HzJ) obj;
        return Intrinsics.areEqual(this.LIZ, c463220HzJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c463220HzJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c463220HzJ.LIZJ) && this.LIZLLL == c463220HzJ.LIZLLL && this.LJ == c463220HzJ.LJ && Intrinsics.areEqual(this.LJFF, c463220HzJ.LJFF) && Intrinsics.areEqual(this.LJI, c463220HzJ.LJI) && Intrinsics.areEqual(this.LJII, c463220HzJ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c463220HzJ.LJIIIIZZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        boolean z = this.LIZLLL;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iHashCode2 = (((((((((iHashCode + i) * 31) + (this.LJ ? 1 : 0)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        InterfaceC457220Hpd interfaceC457220Hpd = this.LJIIIIZZ;
        return iHashCode2 + (interfaceC457220Hpd == null ? 0 : interfaceC457220Hpd.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Builder(context=");
        sb.append(this.LIZ);
        sb.append(", appInfo=");
        sb.append(this.LIZIZ);
        sb.append(", host=");
        sb.append(this.LIZJ);
        sb.append(", debugMode=");
        sb.append(this.LIZLLL);
        sb.append(", enableALog=");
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

    public C463220HzJ(Context context, C463120Hz9 appInfo, InterfaceC463320HzT eventAbility, InterfaceC455950Hna requestCommonHeaderAbility, InterfaceC457220Hpd interfaceC457220Hpd) {
        NetworkClient networkClient = NetworkClient.getDefault();
        Intrinsics.checkNotNullExpressionValue(networkClient, "getDefault()");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(eventAbility, "eventAbility");
        Intrinsics.checkNotNullParameter(requestCommonHeaderAbility, "requestCommonHeaderAbility");
        this.LIZ = context;
        this.LIZIZ = appInfo;
        this.LIZJ = "https://ib.snssdk.com";
        this.LIZLLL = false;
        this.LJ = true;
        this.LJFF = eventAbility;
        this.LJI = networkClient;
        this.LJII = requestCommonHeaderAbility;
        this.LJIIIIZZ = interfaceC457220Hpd;
    }
}

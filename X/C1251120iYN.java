package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.ComponentType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iYN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251120iYN implements InterfaceC1254700ie9 {
    public static final C1251090iYK LJIIL = new C1251090iYK();
    public C1251100iYL LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public Intent LJI;
    public String LJII;
    public ComponentType LJIIIIZZ;
    public final long LJIIIZ;
    public final ConcurrentHashMap<String, Object> LJIIJ;
    public final C1251250iYa<InterfaceC1251330iYi> LJIIJJI;

    @Override // X.InterfaceC1254700ie9
    public final String LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1254700ie9
    public final String LIZIZ() {
        String str = this.LJFF;
        if (str == null) {
            return this.LJ;
        }
        return str;
    }

    public final boolean LIZLLL() {
        return Intrinsics.areEqual(this.LIZ, C1251100iYL.LJ);
    }

    public final boolean LJ() {
        return Intrinsics.areEqual(this.LIZ, C1251100iYL.LIZIZ);
    }

    public final boolean LJFF() {
        return Intrinsics.areEqual(this.LIZ, C1251100iYL.LIZJ);
    }

    public final void LJI() {
        Intent intent;
        if (this.LIZLLL.length() <= 0 && (intent = this.LJI) != null) {
            String stringExtra = intent.getStringExtra("___route_out_monitor_session___");
            if (stringExtra == null) {
                stringExtra = "";
            }
            this.LIZLLL = stringExtra;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(":{launchMode=");
        sb.append(this.LIZ);
        sb.append(", referrer=");
        sb.append(this.LIZIZ);
        sb.append(", isColdBoot=");
        sb.append(this.LIZJ);
        sb.append(", firstComponentClassName=");
        sb.append(this.LJII);
        sb.append(", launchComponentType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", openUrl=");
        sb.append(this.LJ);
        sb.append(", realUrl=");
        sb.append(this.LJFF);
        sb.append(", extraData=");
        sb.append(this.LJIIJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final Object LIZJ(String str) {
        return this.LJIIJ.get(str);
    }

    public C1251120iYN(boolean z, int i) {
        C1251100iYL c1251100iYL;
        if ((i & 1) != 0) {
            c1251100iYL = C1251100iYL.LJFF;
        } else {
            c1251100iYL = null;
        }
        String str = (i & 2) != 0 ? "" : null;
        z = (i & 4) != 0 ? false : z;
        this.LIZ = c1251100iYL;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = "";
        this.LJ = "";
        this.LJII = "";
        this.LJIIIIZZ = ComponentType.UNKNOWN;
        this.LJIIIZ = System.currentTimeMillis();
        this.LJIIJ = new ConcurrentHashMap<>();
        this.LJIIJJI = new C1251250iYa<>();
    }
}

package X;

import com.bytedance.apm.ApmContext;
import com.bytedance.apm.util.TopK;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0jTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286750jTq implements InterfaceC1286800jTv {
    public final InterfaceC1286800jTv LIZ;

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC1286800jTv
    public final TopK<C1286980jUD> LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJII() {
        return this.LIZ.LJII();
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // X.InterfaceC1286800jTv
    public final long LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // X.InterfaceC1286800jTv
    public final void clear() {
        this.LIZ.clear();
    }

    @Override // X.InterfaceC1286800jTv
    public final void start() {
        this.LIZ.start();
    }

    public C1286750jTq() {
        if (ApmContext.isMainProcess()) {
            this.LIZ = new C1286740jTp();
        } else {
            this.LIZ = new C1286770jTs();
        }
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJI(String str) {
        this.LIZ.LJI(str);
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJIIIIZZ(double d) {
        this.LIZ.LJIIIIZZ(d);
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJIIIZ(JSONObject jSONObject) {
        this.LIZ.LJIIIZ(jSONObject);
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJIIJ(double d) {
        this.LIZ.LJIIJ(d);
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJIIL(String str) {
        return this.LIZ.LJIIL(str);
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJIILJJIL(String str) {
        this.LIZ.LJIILJJIL(str);
    }

    @Override // X.InterfaceC1286800jTv
    public final void LIZ(String str, JSONObject jSONObject) {
        this.LIZ.LIZ(str, jSONObject);
    }

    @Override // X.InterfaceC1286800jTv
    public final void LIZJ(long j, String str, String str2) {
        this.LIZ.LIZJ(j, str, str2);
    }

    @Override // X.InterfaceC1286800jTv
    public final void LIZIZ(long j, String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2) {
        if (ApmContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BizTrafficStats.trafficStats ");
            sb.append(j);
            sb.append(", ");
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            C1284320jPv.LIZLLL("APM-Traffic-Detail", StringBuilderCache.release(sb));
        }
        this.LIZ.LIZIZ(j, str, str2, str3, jSONObject, jSONObject2);
    }
}

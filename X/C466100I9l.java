package X;

import android.accounts.Account;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0I9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466100I9l implements C0IE0, InterfaceC466590IBi {
    public C466030I9e LIZ;
    public C0IBH LIZIZ;
    public final InterfaceC466660IBp LIZJ;

    @Override // X.C0IE0
    public final void LIZ(C0IBU c0ibu) {
    }

    @Override // X.C0IE0
    public final void LIZIZ(Account account) {
    }

    @Override // X.C0IE0
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.C0IE0
    public final void LJ(C0IBU c0ibu) {
    }

    @Override // X.C0IE0
    public final boolean LJFF() {
        return false;
    }

    @Override // X.C0IE0
    public final void LJII(Map map) {
    }

    @Override // X.C0IE0
    public final boolean LJIIIIZZ(JSONObject jSONObject) {
        return false;
    }

    @Override // X.C0IE0
    public final void LJIIIZ(Context context, Map map, boolean z) {
    }

    @Override // X.C0IE0
    public final void LJIIJ(C0IBU c0ibu, long j, InterfaceC466510IBa interfaceC466510IBa) {
    }

    @Override // X.C0IE0
    public final void start() {
    }

    @Override // X.C0IE0
    public final C466030I9e LIZLLL() {
        C466030I9e c466030I9e = this.LIZ;
        if (c466030I9e == null) {
            return null;
        }
        return c466030I9e.clone();
    }

    @Override // X.C0IE0
    public final String getDid() {
        C466030I9e c466030I9e = this.LIZ;
        if (c466030I9e == null) {
            return null;
        }
        return c466030I9e.a;
    }

    @Override // X.C0IE0
    public final void LJI(C466030I9e c466030I9e) {
        this.LIZ = c466030I9e;
    }

    public C466100I9l(C466190I9u c466190I9u) {
        this.LIZJ = c466190I9u;
        C0I9Q.LIZ("OTHER PROCESS IMPL");
    }

    @Override // X.C0IE0
    public final void LJIIJJI(C466050I9g c466050I9g, C0IBU c0ibu) {
        Context context = c466050I9g.LIZJ;
        C466020I9d c466020I9d = new C466020I9d(context);
        c466020I9d.LIZIZ = c466050I9g;
        C0HH5.LIZ(context).LIZIZ(c466020I9d.LIZIZ.LIZ(), "install_info", new C0HH9() { // from class: X.0I9t
            @Override // X.C0HH9
            public final void LIZ(String str, String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("install_info onUpdate ");
                sb.append(str);
                C0I9Q.LIZ(StringBuilderCache.release(sb));
                C466030I9e c466030I9eLIZIZ = C466030I9e.LIZIZ(str);
                if (c466030I9eLIZIZ != null && !TextUtils.isEmpty(c466030I9eLIZIZ.a) && !TextUtils.isEmpty(c466030I9eLIZIZ.b)) {
                    InterfaceC466590IBi interfaceC466590IBi = this;
                    if (interfaceC466590IBi != null) {
                        C466100I9l c466100I9l = (C466100I9l) interfaceC466590IBi;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("install info changed : ");
                        sb2.append(c466030I9eLIZIZ);
                        C0I9Q.LIZ(StringBuilderCache.release(sb2));
                        C466190I9u c466190I9u = (C466190I9u) c466100I9l.LIZJ;
                        Context contextLJ = c466190I9u.LJ();
                        if (contextLJ != null) {
                            c466190I9u.LJII.LIZIZ(contextLJ).LJI(c466030I9eLIZIZ);
                        }
                        C0IBH c0ibh = c466100I9l.LIZIZ;
                        if (c0ibh != null) {
                            c0ibh.LIZ(new C0I9H(c466030I9eLIZIZ));
                            return;
                        }
                        return;
                    }
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("install_info onUpdate invalid value ");
                sb3.append(c466030I9eLIZIZ);
                C0I9Q.LIZ(StringBuilderCache.release(sb3));
            }
        });
        C454740Hld.LIZIZ(c466050I9g);
        C465940I8v.LIZIZ(C0IBO.class, new C457250Hpg(c466050I9g), String.valueOf(c466050I9g.LIZ));
    }
}

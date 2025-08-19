package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574780qyP {
    public Context LIZ;
    public C1565490qjQ LIZJ;
    public C1525440pgp LJII;
    public ILokiComponentLifeCycle LJIIIZ;
    public IHostResourceLoadDepend LJIIJJI;
    public InterfaceC1559530qZo LJIIL;
    public Map<String, ? extends List<String>> LJIILIIL;
    public List<String> LIZIZ = new ArrayList();
    public Map<String, ? extends ViewGroup> LIZLLL = new LinkedHashMap();
    public String LJ = "";
    public InterfaceC1574150qxO LJFF = new InterfaceC1574150qxO() { // from class: X.0qyt
        @Override // X.InterfaceC1574150qxO
        public final View z1(String str) {
            return null;
        }
    };
    public InterfaceC1574150qxO LJI = new InterfaceC1574150qxO() { // from class: X.0qys
        @Override // X.InterfaceC1574150qxO
        public final View z1(String str) {
            return null;
        }
    };
    public Map<String, Object> LJIIIIZZ = new LinkedHashMap();
    public C1574080qxH LJIIJ = C1574080qxH.LJI;

    public final C191Z LIZ() {
        Context context = this.LIZ;
        if (context != null) {
            C1574840qyV c1574840qyV = new C1574840qyV(context, new C1574930qye(this.LIZIZ, this.LIZJ), new C1574470qxu(this.LIZLLL, this.LJFF), this.LJ);
            c1574840qyV.LIZ = this.LJI;
            c1574840qyV.LIZIZ = this.LJII;
            c1574840qyV.LIZLLL = this.LJIIIIZZ;
            c1574840qyV.LJ = this.LJIIIZ;
            C1574080qxH c1574080qxH = this.LJIIJ;
            Intrinsics.checkNotNullParameter(c1574080qxH, "<set-?>");
            c1574840qyV.LJII = c1574080qxH;
            c1574840qyV.LIZJ = this.LJIIJJI;
            c1574840qyV.LJI = this.LJIIL;
            c1574840qyV.LJIIIIZZ = this.LJIILIIL;
            return C1565470qjO.LIZJ(c1574840qyV);
        }
        return null;
    }
}

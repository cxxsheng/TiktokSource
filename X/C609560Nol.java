package X;

import android.content.Context;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.repository.compat.WindowTabInfoProvider;
import com.bytedance.android.window.shop.repository.dto.WindowHeaderResponseDTO;
import com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Nol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609560Nol implements InterfaceC609570Nom {
    public final List<InterfaceC609570Nom> LIZ;

    public C609560Nol() {
        this(0);
    }

    @Override // X.InterfaceC609570Nom
    public final void LIZJ() {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LIZJ();
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LIZLLL() {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LIZLLL();
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJII() {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJII();
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIILIIL() {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJIILIIL();
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIILLIIL() {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJIILLIIL();
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIJ() {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJIJ();
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIJJ() {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJIJJ();
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIJJLI() {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJIJJLI();
        }
    }

    public C609560Nol(List<InterfaceC609570Nom> windowLifecycleMonitors) {
        Intrinsics.checkNotNullParameter(windowLifecycleMonitors, "windowLifecycleMonitors");
        this.LIZ = windowLifecycleMonitors;
    }

    public /* synthetic */ C609560Nol(int i) {
        this(new ArrayList());
    }

    @Override // X.InterfaceC609570Nom
    public final void LIZIZ(C0NP7 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LIZIZ(response);
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJ(ECWindowParam windowParam) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJ(windowParam);
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJI(WindowTabInfoProvider response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJI(response);
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIILJJIL(long j) {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJIILJJIL(j);
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIZILJ(ECWindowParam windowParam) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJIIZILJ(windowParam);
        }
    }

    @Override // X.InterfaceC609570Nom
    /* renamed from: LJIL, reason: merged with bridge method [inline-methods] */
    public final C609560Nol LJIIJJI(boolean z) {
        List<InterfaceC609570Nom> list = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC609570Nom) it.next()).LJIIJJI(z));
        }
        return new C609560Nol((List<InterfaceC609570Nom>) CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIIZ(Context context, ECWindowParam windowParam) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJIIIZ(context, windowParam);
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIJ(ECWindowParam windowParam, WindowHeaderResponseDTO response) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Intrinsics.checkNotNullParameter(response, "response");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJIIJ(windowParam, response);
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIJI(Context context, ECWindowParam windowParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJIJI(context, windowParam);
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIL(int i, Integer num, WindowTypeSeparatedAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJIIL(i, num, adapter);
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIILL(ECWindowParam windowParam, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJIILL(windowParam, jSONObject, jSONObject2);
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJFF(ECWindowParam windowParam, WindowTabInfoProvider response, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Intrinsics.checkNotNullParameter(response, "response");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJFF(windowParam, response, map);
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LIZ(ECWindowParam windowParam, long j, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LIZ(windowParam, j, jSONObject, jSONObject2);
        }
    }

    @Override // X.InterfaceC609570Nom
    public final void LJIIIIZZ(ECWindowParam windowParam, long j, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(windowParam, "windowParam");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC609570Nom) it.next()).LJIIIIZZ(windowParam, j, jSONObject, jSONObject2);
        }
    }
}

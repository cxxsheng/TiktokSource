package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.FocusTrigger;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.playerkit.model.MediaError;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0dyM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075030dyM extends ViewModel implements InterfaceC1074920dyB {
    public int i;
    public final C1072130dtg<Pair<Boolean, FocusTrigger>> a = new C1072130dtg<>();
    public final C1072130dtg<Boolean> b = new C1072130dtg<>();
    public final C1072130dtg<Pair<Boolean, FocusTrigger>> c = new C1072130dtg<>();
    public final C1072130dtg<Object> d = new C1072130dtg<>();
    public final C1072130dtg<Object> e = new C1072130dtg<>();
    public final C1072130dtg<Object> f = new C1072130dtg<>();
    public final C1072130dtg<MediaError> g = new C1072130dtg<>();
    public final C1072130dtg<MusicProgressParams> h = new C1072130dtg<>();
    public final C1072130dtg<Integer> j = new C1072130dtg<>();
    public final C1072130dtg<Integer> k = new C1072130dtg<>();
    public final Map<Integer, Boolean> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final C1072130dtg<Integer> f2912m = new C1072130dtg<>();
    public final C1072130dtg<Object> n = new C1072130dtg<>();
    public final C1072130dtg<Object> o = new C1072130dtg<>();

    @Override // X.InterfaceC1074920dyB
    public final C1072130dtg C31() {
        return this.j;
    }

    @Override // X.InterfaceC1074920dyB
    public final C1072130dtg Sc0() {
        return this.b;
    }

    @Override // X.InterfaceC1074920dyB
    public final int fF0() {
        return this.i;
    }

    @Override // X.InterfaceC1074920dyB
    public final C1072130dtg m41() {
        return this.a;
    }

    public final void Yk1(int i, boolean z) {
        Boolean bool = (Boolean) ((LinkedHashMap) this.l).get(Integer.valueOf(i));
        if (bool == null || z == bool.booleanValue()) {
            return;
        }
        this.l.put(Integer.valueOf(i), Boolean.valueOf(z));
        C1072130dtg<Integer> c1072130dtg = this.f2912m;
        Map<Integer, Boolean> map = this.l;
        int i2 = 0;
        if (!map.isEmpty()) {
            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                    i2++;
                }
            }
        }
        c1072130dtg.setValue(Integer.valueOf(i2));
    }
}

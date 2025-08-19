package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.bytedance.jedi.ext.adapter.internal.JediViewHolderProxyManager;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0D52, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D52 extends Fragment {
    public static final C0D51 g = new C0D51();
    public static final String h = C0D52.class.getCanonicalName();
    public Fragment c;
    public final Map<Integer, View> f = new LinkedHashMap();
    public final Map<Lifecycle, JediViewHolderProxyManager> d = new WeakHashMap();
    public final Set<Function0<Unit>> e = new LinkedHashSet();

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((LinkedHashMap) this.f).clear();
    }
}

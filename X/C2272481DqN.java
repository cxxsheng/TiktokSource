package X;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.widget.Widget;
import com.bytedance.widget.WidgetManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DqN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272481DqN extends Fragment {
    public static final String j = C2272481DqN.class.getCanonicalName();
    public Fragment c;
    public final Map<Integer, View> h = new LinkedHashMap();
    public final HashMap<Integer, Widget> d = new HashMap<>();
    public final List<InterfaceC2272491DqO> e = new ArrayList();
    public final Map<Lifecycle, WidgetManager> f = new WeakHashMap();
    public final Set<Function0<Unit>> g = new LinkedHashSet();

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((LinkedHashMap) this.h).clear();
    }

    public final void uV(Widget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            ((InterfaceC2272491DqO) it.next()).onWidgetLoaded();
        }
        if (widget.isFirstLoaded()) {
            widget.setFirstLoadedInternal$widget_release(false);
        }
    }

    public final void wV(Intent intent, int i, Widget widget) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.d.put(Integer.valueOf(i), widget);
        super.startActivityForResult(intent, i);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        Widget widget = this.d.get(Integer.valueOf(i));
        if (widget != null) {
            widget.onActivityResult(i, i2, intent);
        }
        this.d.remove(Integer.valueOf(i));
        SceneContextTracker.pop(zPush);
    }

    public final void vV(Intent intent, int i, Bundle bundle, Widget widget) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.d.put(Integer.valueOf(i), widget);
        super.startActivityForResult(intent, i, bundle);
    }
}

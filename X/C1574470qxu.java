package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qxu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574470qxu {
    public final Map<String, ViewGroup> LIZ;
    public final InterfaceC1574150qxO LIZIZ;

    public final ViewGroup LIZ(String str) {
        View viewZ1;
        View view = null;
        if (str == null) {
            return null;
        }
        ViewGroup viewGroup = this.LIZ.get(str);
        if (viewGroup != null) {
            return viewGroup;
        }
        InterfaceC1574150qxO interfaceC1574150qxO = this.LIZIZ;
        if (interfaceC1574150qxO != null) {
            viewZ1 = interfaceC1574150qxO.z1(str);
        } else {
            viewZ1 = null;
        }
        if (viewZ1 instanceof ViewGroup) {
            view = viewZ1;
        }
        return (ViewGroup) view;
    }

    public /* synthetic */ C1574470qxu(Map map, int i) {
        this((Map<String, ? extends ViewGroup>) ((i & 1) != 0 ? MapsKt__MapsKt.emptyMap() : map), (InterfaceC1574150qxO) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1574470qxu(Map<String, ? extends ViewGroup> containers, InterfaceC1574150qxO interfaceC1574150qxO) {
        Intrinsics.checkNotNullParameter(containers, "containers");
        this.LIZ = containers;
        this.LIZIZ = interfaceC1574150qxO;
    }
}

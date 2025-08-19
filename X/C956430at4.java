package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0at4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956430at4 {
    public static final HashMap<String, InterfaceC1896740zLh<? extends View>> LIZ = new HashMap<>();
    public static final HashMap<String, InterfaceC1896740zLh<? extends View>> LIZIZ = new HashMap<>();
    public static final HashMap<String, InterfaceC1896740zLh<? extends View>> LIZJ = new HashMap<>();

    public static void LIZ(String name, InterfaceC1896740zLh provider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        HashMap<String, InterfaceC1896740zLh<? extends View>> map = LIZJ;
        if (map.containsKey(name)) {
            return;
        }
        map.put(name, provider);
        SliceRender.INSTANCE.registerCustomElement(name, new ALambdaS921S0100000_37(provider, (InterfaceC1896740zLh<? extends View>) 52));
    }

    public static void LIZIZ(String name, InterfaceC1896740zLh provider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        HashMap<String, InterfaceC1896740zLh<? extends View>> map = LIZ;
        if (map.containsKey(name)) {
            return;
        }
        map.put(name, provider);
        SliceRender.INSTANCE.registerCustomElement(name, new ALambdaS921S0100000_37(provider, (InterfaceC1896740zLh<? extends View>) 52));
    }
}

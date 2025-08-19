package X;

import com.ss.android.ugc.aweme.utils.DetailMobScene;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kfV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332420kfV {
    @JvmStatic
    public static InterfaceC1335140kjt LIZIZ(Integer num) {
        if (num == null) {
            return null;
        }
        return C1334690kjA.LJIIIZ.get(num);
    }

    @JvmStatic
    public static void LIZ(int i, DetailMobScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        HashMap<Integer, InterfaceC1335140kjt> map = C1334690kjA.LJIIIZ;
        if (map.get(Integer.valueOf(i)) != null) {
            return;
        }
        map.put(Integer.valueOf(i), new C1334690kjA(scene));
    }
}

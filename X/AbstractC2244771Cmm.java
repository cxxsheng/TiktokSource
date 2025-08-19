package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cmm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2244771Cmm {
    public final List<AbsTabComponent> LIZ = new ArrayList();

    public abstract void LIZ(Fragment fragment);

    public final void LIZJ(AbsTabComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        ((ArrayList) this.LIZ).add(component);
    }

    public static void LIZIZ(Class clazz, IAbility ability, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C788130Up6.LIZ.getClass();
        C788130Up6.LIZ(clazz, ability, lifecycleOwner);
    }
}

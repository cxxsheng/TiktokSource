package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13v1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20205613v1 {
    public final List<AbsFollowPageComponent> LIZ = new ArrayList();

    public abstract void LIZ(Fragment fragment);

    public final void LIZJ(AbsFollowPageComponent component) {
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

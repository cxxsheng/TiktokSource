package X;

import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XT4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XT4 {
    public static final InterfaceC1296730jjw LIZ(Context context) {
        ComponentActivity componentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof FragmentActivity) || (componentActivity = (ComponentActivity) context) == null) {
            return null;
        }
        C788130Up6.LIZ.getClass();
        IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, componentActivity);
        if (iScrollSwitchAbility == null) {
            return null;
        }
        return iScrollSwitchAbility.Es0();
    }
}

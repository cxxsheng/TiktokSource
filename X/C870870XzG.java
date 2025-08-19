package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashSet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870870XzG {
    @JvmStatic
    public static void LIZ(FragmentActivity fragmentActivity, Object obj) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        if (obj == null) {
            return;
        }
        if (((Boolean) AnonymousClass0141.LIZ.getValue()).booleanValue()) {
            C870860XzF c870860XzF = (C870860XzF) ViewModelProviders.of(fragmentActivity).get(C870860XzF.class);
            if (!c870860XzF.b) {
                ((HashSet) c870860XzF.a).add(obj);
                EventBusWrapper.register(obj);
                return;
            }
            return;
        }
        EventBusWrapper.register(obj);
    }

    @JvmStatic
    public static void LIZIZ(FragmentActivity fragmentActivity, Object obj) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        if (obj == null) {
            return;
        }
        if (((Boolean) AnonymousClass0141.LIZ.getValue()).booleanValue()) {
            C870860XzF c870860XzF = (C870860XzF) ViewModelProviders.of(fragmentActivity).get(C870860XzF.class);
            if (!c870860XzF.b) {
                ((HashSet) c870860XzF.a).remove(obj);
                EventBusWrapper.unregister(obj);
                return;
            }
            return;
        }
        EventBusWrapper.unregister(obj);
    }
}

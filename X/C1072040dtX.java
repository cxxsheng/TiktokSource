package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072040dtX {
    public static final /* synthetic */ C1072040dtX LIZ = new C1072040dtX();

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Fragment fragment) {
        if (!fragment.isAdded()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("!isAdded ");
            sb.append(fragment);
            C105Y.LIZ(fragment, StringBuilderCache.release(sb));
            return;
        }
        if (fragment instanceof InterfaceC1072050dtY) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onFinish ");
            sb2.append(fragment);
            C105Y.LIZ(fragment, StringBuilderCache.release(sb2));
            ((InterfaceC1072050dtY) fragment).onFinish();
        }
        List<Fragment> fragments = fragment.getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment2 : fragments) {
            if (fragment2 != null) {
                LIZ(fragment2);
            }
        }
    }
}

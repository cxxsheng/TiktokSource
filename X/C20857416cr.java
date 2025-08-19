package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16cr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20857416cr implements InterfaceC20857516cs {
    @Override // X.InterfaceC20857516cs
    public final C0XU7 LIZ(FragmentActivity activity, ContextProviderFactory contextProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        C0XU7 c0xu7 = new C0XU7(contextProvider, activity);
        C1541590q6s c1541590q6s = new C1541590q6s(activity);
        c1541590q6s.LJFF(activity);
        c0xu7.setActivityWrapper(c1541590q6s);
        return c0xu7;
    }
}

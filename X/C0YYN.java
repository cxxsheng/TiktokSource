package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.helper.immersive.delegate.SearchAdImmersiveDelegate;
import com.ss.android.ugc.aweme.helper.immersive.delegate.SearchImmersiveDelegate;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YYN, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YYN {
    public final FragmentActivity LIZ;
    public final ArrayList<InterfaceC1177560gdj> LIZIZ;
    public InterfaceC1177560gdj LIZJ;

    public final <T extends InterfaceC1177560gdj> T LIZ() {
        T t2 = (T) this.LIZJ;
        if (t2 == null || !(t2 instanceof InterfaceC1177560gdj)) {
            return null;
        }
        return t2;
    }

    public C0YYN(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = CollectionsKt__CollectionsKt.arrayListOf(new SearchAdImmersiveDelegate(), new SearchImmersiveDelegate());
    }
}

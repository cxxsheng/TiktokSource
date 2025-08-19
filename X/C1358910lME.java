package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.familiar.tab.framework.compat.ISocialTabProfileLogicPanda;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lME, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358910lME extends C10TV {
    public final Set<ISocialTabProfileLogicPanda> d;

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "SocialTabPanda";
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return null;
    }

    public C1358910lME() {
        Set<ISocialTabProfileLogicPanda> services = ServiceManager.get().getServices(ISocialTabProfileLogicPanda.class);
        this.d = services == null ? SetsKt__SetsKt.emptySet() : services;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            ((ISocialTabProfileLogicPanda) it.next()).clearData();
        }
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            ((ISocialTabProfileLogicPanda) it.next()).W(user);
        }
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            ((ISocialTabProfileLogicPanda) it.next()).X(user);
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = this.d.iterator();
        while (it.hasNext()) {
            ((ISocialTabProfileLogicPanda) it.next()).LLFFF(activity);
        }
        return null;
    }
}

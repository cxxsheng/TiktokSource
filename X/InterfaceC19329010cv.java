package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.adapter.RecUserAdapter;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.10cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public interface InterfaceC19329010cv {
    void LJFF(Function1<? super User, Boolean> function1);

    RecUserAdapter LJI();

    int LJII();

    void LJIIIIZZ(C104Q c104q, boolean z, boolean z2);

    void LJIIIZ();

    void LJIIJ(boolean z);

    void LJIIJJI(boolean z);

    int LJIIL();

    List<User> LJIILIIL();

    void LJIILJJIL();

    RecUserAdapter adapter();

    boolean isDataEmpty();

    void reset();

    void showLoadMoreLoading();
}

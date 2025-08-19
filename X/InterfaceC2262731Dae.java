package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment;

/* renamed from: X.1Dae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2262731Dae {
    <T extends IAbility> T LIZ(Class<T> cls);

    boolean LIZIZ();

    String LIZJ();

    Fragment LIZLLL(Fragment fragment);

    String LJ();

    C2261671DXm getAdapter();

    Context getContext();

    FireFoxAwemeListFragment getFragment();

    RecyclerView getRecyclerView();

    User getUser();

    boolean isMyProfile();

    boolean isViewValid();
}

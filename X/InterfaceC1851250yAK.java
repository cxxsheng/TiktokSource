package X;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.sdk.model.BlockResponse;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* renamed from: X.0yAK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1851250yAK {
    void LIZ(Observer<User> observer);

    void LIZIZ(Observer<FollowStatus> observer);

    String LIZJ(InterfaceC1844670xzi interfaceC1844670xzi);

    void LIZLLL(InterfaceC1723110upe interfaceC1723110upe);

    void LJ(LifecycleOwner lifecycleOwner, Observer<C1851260yAL> observer);

    BlockResponse LJFF(int i, int i2, String str, String str2, String str3);

    void LJI(LifecycleOwner lifecycleOwner, Observer<C1724850usS> observer);

    void LJII(Bundle bundle, List list, int i);

    void LJIIIIZZ();

    void LJIIIZ(LifecycleOwner lifecycleOwner, Observer<FollowStatus> observer);

    void LJIIJ(C1851240yAJ c1851240yAJ);

    void LJIIJJI(LifecycleOwner lifecycleOwner, Observer<User> observer);

    void LJIIL();

    void LJIILIIL(LifecycleOwner lifecycleOwner, InterfaceC1723110upe interfaceC1723110upe);

    void LJIILJJIL(LifecycleOwner lifecycleOwner, C1851240yAJ c1851240yAJ);

    String LJIILL(InterfaceC1844670xzi interfaceC1844670xzi);
}

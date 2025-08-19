package X;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;

/* renamed from: X.0mXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404550mXq implements InterfaceC1404590mXu, InterfaceC1403360mVv {
    public InterfaceC1404590mXu a;

    @Override // X.InterfaceC1403360mVv
    public final Context requireContext() {
        return LLFII();
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1403840mWh LIZ() {
        return LIZIZ().LIZ();
    }

    public final InterfaceC1404590mXu LIZIZ() throws Exception {
        InterfaceC1404590mXu interfaceC1404590mXu = this.a;
        if (interfaceC1404590mXu != null) {
            return interfaceC1404590mXu;
        }
        throw new Exception("context not ready");
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1403360mVv LIZLLL() {
        return LIZIZ().LIZLLL();
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1400660mRZ LJIIIIZZ() {
        return LIZIZ().LJIIIIZZ();
    }

    @Override // X.InterfaceC1404590mXu
    public final MomentFeedPageParam LJIIJ() {
        return LIZIZ().LJIIJ();
    }

    @Override // X.InterfaceC1404590mXu
    public final IMomentPageFloorViewModel LJIILIIL() {
        return LIZIZ().LJIILIIL();
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1404620mXx LJIILJJIL() {
        return LIZIZ().LJIILJJIL();
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1659530tB6 LJJIFFI() {
        return LIZIZ().LJJIFFI();
    }

    @Override // X.InterfaceC1404590mXu
    public final InterfaceC1403360mVv LJJIJ() {
        return LIZIZ().LJJIJ();
    }

    @Override // X.InterfaceC1403360mVv
    public final ViewModelProvider LJJIJIIJI() {
        return LIZIZ().LJJIJ().LJJIJIIJI();
    }

    @Override // X.InterfaceC1403360mVv
    public final ViewModelProvider LJJJJLL() {
        return LIZIZ().LJJIJ().LJJJJLL();
    }

    @Override // X.InterfaceC1404590mXu
    public final C1402880mV9 LJJLI() {
        return LIZIZ().LJJLI();
    }

    @Override // X.InterfaceC1403360mVv
    public final Fragment LJLLILLLL() {
        return LIZIZ().LJJIJ().LJLLILLLL();
    }

    @Override // X.InterfaceC1403360mVv
    public final Fragment LLF() {
        return LIZIZ().LJJIJ().LLF();
    }

    @Override // X.InterfaceC1403360mVv
    public final AppCompatActivity LLFII() {
        return LIZIZ().LJJIJ().LLFII();
    }

    @Override // X.InterfaceC1403360mVv
    public final AppCompatActivity activity() {
        return LIZIZ().LJJIJ().activity();
    }

    @Override // X.InterfaceC1403360mVv
    public final FragmentManager fragmentManager() {
        return LIZIZ().LJJIJ().fragmentManager();
    }

    @Override // X.InterfaceC1403360mVv
    public final LifecycleOwner lifecycleOwner() {
        return LIZIZ().LJJIJ().lifecycleOwner();
    }
}

package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1403370mVw extends AbstractC1970207gv implements InterfaceC1403230mVi, InterfaceC1403360mVv {
    public final /* synthetic */ InterfaceC1403230mVi a;
    public final /* synthetic */ InterfaceC1403360mVv b;
    public final InterfaceC1403230mVi c;
    public final CompositeDisposable d;

    @Override // X.InterfaceC1403230mVi
    public final InterfaceC1403360mVv LIZLLL() {
        return this.a.LIZLLL();
    }

    @Override // X.InterfaceC1403230mVi
    public final InterfaceC1403200mVf LJIIIIZZ() {
        return this.a.LJIIIIZZ();
    }

    @Override // X.InterfaceC1403230mVi
    public final MomentFeedPageParam LJIIJ() {
        return this.a.LJIIJ();
    }

    @Override // X.InterfaceC1403230mVi
    public final IMomentPageFloorViewModel LJIILIIL() {
        return this.a.LJIILIIL();
    }

    @Override // X.InterfaceC1403230mVi
    public final InterfaceC1402500mUX LJIILJJIL() {
        return this.a.LJIILJJIL();
    }

    @Override // X.InterfaceC1403360mVv
    public final ViewModelProvider LJJIJIIJI() {
        return this.b.LJJIJIIJI();
    }

    @Override // X.InterfaceC1403360mVv
    public final ViewModelProvider LJJJJLL() {
        return this.b.LJJJJLL();
    }

    @Override // X.InterfaceC1403230mVi
    public final InterfaceC1402960mVH LJJLI() {
        return this.a.LJJLI();
    }

    @Override // X.InterfaceC1403360mVv
    public final Fragment LJLLILLLL() {
        return this.b.LJLLILLLL();
    }

    @Override // X.InterfaceC1403230mVi
    public final InterfaceC1403950mWs LJZ() {
        return this.a.LJZ();
    }

    @Override // X.InterfaceC1403360mVv
    public final Fragment LLF() {
        return this.b.LLF();
    }

    @Override // X.InterfaceC1403360mVv
    public final AppCompatActivity LLFII() {
        return this.b.LLFII();
    }

    public abstract void LLI(LifecycleOwner lifecycleOwner);

    @Override // X.InterfaceC1403360mVv
    public final AppCompatActivity activity() {
        return this.b.activity();
    }

    @Override // X.InterfaceC1403360mVv
    public final FragmentManager fragmentManager() {
        return this.b.fragmentManager();
    }

    @Override // X.InterfaceC1403360mVv
    public final LifecycleOwner lifecycleOwner() {
        return this.b.lifecycleOwner();
    }

    @Override // X.AbstractC1970207gv
    public final void onActivityCreated(Bundle bundle) {
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onCreate(Bundle bundle) {
    }

    @Override // X.AbstractC1970207gv
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroyView() {
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDetach() {
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onPause() {
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onResume() {
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onSaveInstanceState(Bundle bundle) {
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onStart() {
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onStop() {
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewStateRestored(Bundle bundle) {
    }

    @Override // X.InterfaceC1403360mVv
    public final Context requireContext() {
        return this.b.requireContext();
    }

    @Override // X.InterfaceC1403230mVi
    public final InterfaceC1403840mWh LIZ() {
        return this.c.LIZ();
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onDestroy() {
        this.d.dispose();
        this.d.clear();
    }

    public final boolean LLFZ() {
        if (getFragment().isAdded() && !getFragment().isDetached()) {
            return true;
        }
        return false;
    }

    public AbstractC1403370mVw(C1405340mZ7 mExtHelper) {
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
        C1403400mVz c1403400mVz = mExtHelper.LIZJ;
        this.a = c1403400mVz;
        this.b = c1403400mVz.e;
        this.c = c1403400mVz;
        this.d = new CompositeDisposable();
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onAttach(Activity activity, Fragment fragment) {
        super.onAttach(activity, fragment);
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        LifecycleOwner viewLifecycleOwner = getFragment().getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        LLI(viewLifecycleOwner);
    }
}

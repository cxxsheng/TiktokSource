package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* renamed from: X.07gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC1970207gv implements InterfaceC1403770mWa {
    public Activity activity;
    public Fragment fragment;

    public void onActivityCreated(Bundle bundle) {
    }

    @Override // X.InterfaceC1403770mWa
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // X.InterfaceC1403770mWa
    public void onCreate(Bundle bundle) {
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }

    @Override // X.InterfaceC1403770mWa
    public void onDestroy() {
    }

    @Override // X.InterfaceC1403770mWa
    public void onDestroyView() {
    }

    @Override // X.InterfaceC1403770mWa
    public void onDetach() {
        this.activity = null;
    }

    @Override // X.InterfaceC1403770mWa
    public void onPause() {
    }

    @Override // X.InterfaceC1403770mWa
    public void onResume() {
    }

    @Override // X.InterfaceC1403770mWa
    public void onSaveInstanceState(Bundle bundle) {
    }

    @Override // X.InterfaceC1403770mWa
    public void onStart() {
    }

    @Override // X.InterfaceC1403770mWa
    public void onStop() {
    }

    @Override // X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
    }

    @Override // X.InterfaceC1403770mWa
    public void onViewStateRestored(Bundle bundle) {
    }

    public Activity getActivity() {
        return this.activity;
    }

    public Context getContext() {
        return this.activity;
    }

    public Fragment getFragment() {
        return this.fragment;
    }

    @Override // X.InterfaceC1403770mWa
    public void onAttach(Activity activity, Fragment fragment) {
        this.activity = activity;
        this.fragment = fragment;
    }
}

package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.0lxx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1382300lxx extends AbstractC2274651Dts {
    public ViewGroup a;
    public LayoutInflater b;
    public Context c;
    public int d = -1;
    public int e = -1;

    public abstract ViewGroup LLJJIJIIJIL(LayoutInflater layoutInflater, ViewGroup viewGroup);

    @Override // com.bytedance.scene.Scene
    public final Context onGetSceneContext() {
        Context context = this.c;
        if (context != null) {
            return context;
        }
        return super.onGetSceneContext();
    }

    @Override // com.bytedance.scene.Scene
    public final LayoutInflater onGetLayoutInflater() {
        if (getActivity() != null) {
            LayoutInflater layoutInflater = this.b;
            if (layoutInflater != null) {
                return layoutInflater;
            }
            return super.onGetLayoutInflater();
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Scene is attached to the Activity.");
    }

    @Override // com.bytedance.scene.Scene
    public final void onAttach() {
        super.onAttach();
        int i = this.d;
        if (i == -1 && this.e == -1) {
            return;
        }
        if (i != requireActivity().hashCode() || this.e != requireActivity().getTheme().hashCode()) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        this.d = requireActivity().hashCode();
        this.e = requireActivity().getTheme().hashCode();
        this.b = getLayoutInflater();
        this.c = requireSceneContext();
        this.a = (ViewGroup) getView();
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 != null && viewGroup2.getParent() != null) {
            throw new IllegalArgumentException("ReuseGroupScene reuseView already have parent");
        }
        ViewGroup viewGroup3 = this.a;
        if (viewGroup3 != null) {
            return viewGroup3;
        }
        return LLJJIJIIJIL(layoutInflater, viewGroup);
    }
}

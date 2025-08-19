package X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.bytedance.ies.android.rifle.loader.prerender.PreRenderStatus;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.timon.scenecontext.SceneContextTracker;

/* renamed from: X.0q6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541610q6u extends AbsFragment {
    public C1541470q6g c;
    public C1541660q6z d;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/android/rifle/container/prerender/RiflePreRenderContainerFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RiflePreRenderContainerFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1541660q6z c1541660q6z = this.d;
        if (c1541660q6z != null) {
            c1541660q6z.LIZLLL();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C1541660q6z c1541660q6z = this.d;
        if (c1541660q6z != null) {
            c1541660q6z.LJ();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C1541660q6z c1541660q6z = this.d;
        if (c1541660q6z != null) {
            c1541660q6z.LJFF();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        C1543260q9Z c1543260q9Z;
        super.onDestroy();
        C1541660q6z c1541660q6z = this.d;
        if (c1541660q6z != null) {
            c1541660q6z.LIZJ();
        }
        C1541470q6g c1541470q6g = this.c;
        if (c1541470q6g != null && (c1543260q9Z = c1541470q6g.a) != null) {
            c1543260q9Z.LJIJJ();
        }
        C1541470q6g c1541470q6g2 = this.c;
        if (c1541470q6g2 != null) {
            c1541470q6g2.release();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C1541660q6z c1541660q6z = this.d;
        if (c1541660q6z != null) {
            c1541660q6z.LIZ();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C1541660q6z c1541660q6z = this.d;
        if (c1541660q6z != null) {
            c1541660q6z.LIZIZ();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ContextProviderFactory providerFactory;
        C1543260q9Z c1543260q9Z;
        super.onViewCreated(view, bundle);
        C1541660q6z c1541660q6z = this.d;
        if (c1541660q6z != null) {
            c1541660q6z.LJI(view);
        }
        C1541470q6g c1541470q6g = this.c;
        if (c1541470q6g != null && (c1543260q9Z = c1541470q6g.a) != null) {
            c1543260q9Z.LIZ();
        }
        C1541470q6g c1541470q6g2 = this.c;
        if (c1541470q6g2 != null) {
            c1541470q6g2.LJJIFFI();
        }
        C1541470q6g c1541470q6g3 = this.c;
        if (c1541470q6g3 != null && (providerFactory = c1541470q6g3.getProviderFactory()) != null) {
            providerFactory.registerHolder(PreRenderStatus.class, PreRenderStatus.PRE_RENDER);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
        /*
            r4 = this;
            X.0q6g r0 = r4.c
            r3 = 0
            if (r0 == 0) goto L22
            android.view.ViewGroup r2 = r0.getRootContainerView()
            if (r2 == 0) goto L23
            android.view.ViewParent r1 = r2.getParent()
        Lf:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L14
            r3 = r1
        L14:
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            if (r3 == 0) goto L1b
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r3, r2)
        L1b:
            if (r2 == 0) goto L25
            r0 = 0
            r2.setVisibility(r0)
            return r2
        L22:
            r2 = r3
        L23:
            r1 = r3
            goto Lf
        L25:
            android.view.View r2 = new android.view.View
            android.content.Context r0 = r4.getContext()
            r2.<init>(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1541610q6u.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}

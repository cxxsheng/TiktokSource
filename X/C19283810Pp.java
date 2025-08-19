package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnFavoriteMicroAppStatusListener;
import com.ss.android.ugc.aweme.miniapp_api.model.CollectedMicroAppListModel;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19283810Pp extends C10HT implements OnFavoriteMicroAppStatusListener {
    public final ExtraParams.Builder z = new ExtraParams.Builder();

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/MicroAppProfileFragment";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MicroAppProfileFragment";
    }

    @Override // X.C10HT
    public final void HV() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.bindModel(new CollectedMicroAppListModel(this.p, this.q));
        }
    }

    @Override // X.C10HT
    public final BaseAdapter<?> IV() {
        FragmentActivity activity = getActivity();
        ExtraParams extraParamsBuild = this.z.build();
        Intrinsics.checkNotNullExpressionValue(extraParamsBuild, "build(...)");
        return new C16L4(activity, extraParamsBuild);
    }

    @Override // X.C10HT
    public final void loadMore() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(4);
        }
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        IBaseLibDepend baseLibDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.removeFavoriteMicroAppStatusListener(this);
        }
        super.onDestroy();
    }

    @Override // X.C10HT
    public final void refreshData() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z && this.w) {
            refreshData();
            Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f117e9e), "getString(...)");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023 A[PHI: r6
      0x0023: PHI (r6v7 java.lang.String) = (r6v0 java.lang.String), (r6v8 java.lang.String) binds: [B:10:0x0021, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002b A[PHI: r6
      0x002b: PHI (r6v6 java.lang.String) = (r6v0 java.lang.String), (r6v7 java.lang.String) binds: [B:10:0x0021, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f A[PHI: r5 r6
      0x002f: PHI (r5v0 java.lang.String) = (r5v5 java.lang.String), (r5v6 java.lang.String) binds: [B:14:0x002d, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x002f: PHI (r6v1 java.lang.String) = (r6v6 java.lang.String), (r6v7 java.lang.String) binds: [B:14:0x002d, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0037 A[PHI: r5 r6
      0x0037: PHI (r5v4 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String) binds: [B:16:0x0035, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r6v5 java.lang.String) = (r6v1 java.lang.String), (r6v6 java.lang.String) binds: [B:16:0x0035, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b A[PHI: r4 r5 r6
      0x003b: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:16:0x0035, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x003b: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:16:0x0035, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x003b: PHI (r6v4 java.lang.String) = (r6v1 java.lang.String), (r6v5 java.lang.String) binds: [B:16:0x0035, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043 A[PHI: r4 r5 r6
      0x0043: PHI (r4v1 java.lang.String) = (r4v3 java.lang.String), (r4v4 java.lang.String) binds: [B:20:0x0041, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0043: PHI (r5v1 java.lang.String) = (r5v3 java.lang.String), (r5v4 java.lang.String) binds: [B:20:0x0041, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0043: PHI (r6v2 java.lang.String) = (r6v4 java.lang.String), (r6v5 java.lang.String) binds: [B:20:0x0041, B:18:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054 A[PHI: r1
      0x0054: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:27:0x0052, B:25:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r9) {
        /*
            r8 = this;
            super.onCreate(r9)
            r0 = 0
            com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppDependService r0 = com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(r0)
            com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend r0 = r0.getBaseLibDepend()
            if (r0 == 0) goto L11
            r0.addFavoriteMicroAppStatusListener(r8)
        L11:
            android.os.Bundle r7 = r8.getArguments()
            if (r7 == 0) goto L1f
            java.lang.String r0 = "launch_from"
            java.lang.String r6 = r7.getString(r0)
            if (r6 != 0) goto L23
        L1f:
            java.lang.String r6 = "setting_page"
            if (r7 == 0) goto L2b
        L23:
            java.lang.String r0 = "location"
            java.lang.String r5 = r7.getString(r0)
            if (r5 != 0) goto L2f
        L2b:
            java.lang.String r5 = "recently"
            if (r7 == 0) goto L37
        L2f:
            java.lang.String r0 = "scene"
            java.lang.String r4 = r7.getString(r0)
            if (r4 != 0) goto L3b
        L37:
            java.lang.String r4 = com.ss.android.ugc.aweme.miniapp_api.MicroConstants.Scene.MY_MINIAPP
            if (r7 == 0) goto L43
        L3b:
            java.lang.String r0 = "entrance_form"
            java.lang.String r3 = r7.getString(r0)
            if (r3 != 0) goto L45
        L43:
            java.lang.String r3 = "solid_entrance"
        L45:
            java.lang.String r2 = "collection"
            if (r7 == 0) goto L51
            java.lang.String r0 = "enter_from_merge"
            java.lang.String r1 = r7.getString(r0)
            if (r1 != 0) goto L54
        L51:
            r1 = r2
            if (r7 == 0) goto L5d
        L54:
            java.lang.String r0 = "enter_position"
            java.lang.String r0 = r7.getString(r0)
            if (r0 == 0) goto L5d
            r2 = r0
        L5d:
            com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams$Builder r0 = r8.z
            r0.enterFrom(r6)
            r0.position(r5)
            r0.scene(r4)
            r0.entranceFrom(r3)
            r0.enterFromMerge(r1)
            r0.enterPosition(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19283810Pp.onCreate(android.os.Bundle):void");
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.w) {
            Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f117e9e), "getString(...)");
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OnFavoriteMicroAppStatusListener
    public final void onFavoriteMicroAppStatusChanged(String str, MicroAppInfo microAppInfo, int i) {
        tryRefreshList();
    }
}

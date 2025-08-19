package X;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.setting.ui.PrivacyManagerFragmentArguments;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W0W, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W0W extends AmeBaseFragment implements C0W5X, InterfaceC817150Vuo, AmeSSActivity.IOnActivityResultListener {
    public static final /* synthetic */ int k = 0;
    public PrivacySettingViewModel d;
    public boolean g;
    public PrivacyManagerFragmentArguments h;
    public boolean j;
    public Map<Integer, View> c = new LinkedHashMap();
    public final List<C0W06> e = new ArrayList();
    public final Map<Integer, C0W06> f = new LinkedHashMap();

    @Override // X.C0W5X
    public final boolean S() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/setting/ui/NewPrivacyManagerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NewPrivacyManagerFragment";
    }

    @Override // X.InterfaceC817150Vuo
    public final void onEndBtnClick(View view) {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        InterfaceC820910W2c interfaceC820910W2c;
        CompositeDisposable compositeDisposable;
        super.onDestroy();
        PrivacySettingViewModel privacySettingViewModel = this.d;
        if (privacySettingViewModel != null && (compositeDisposable = privacySettingViewModel.a) != null) {
            compositeDisposable.dispose();
        }
        PrivacySettingViewModel privacySettingViewModel2 = this.d;
        if (privacySettingViewModel2 != null && (interfaceC820910W2c = privacySettingViewModel2.c) != null) {
            interfaceC820910W2c.LIZJ();
        }
        C2397761Imx.LIZIZ.getPushSettingsManager().LJ(this);
        C037B.d = false;
        C037B.c = C037B.b;
    }

    public final CommonItemView uV(int i) {
        return (CommonItemView) _$_findCachedViewById(i);
    }

    @Override // X.InterfaceC817150Vuo
    public final void onBackClick(View view) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        InterfaceC820910W2c interfaceC820910W2c;
        Intrinsics.checkNotNullParameter(e, "e");
        C779810Ubg.LIZ("privacy fragment, setting load failed");
        PrivacySettingViewModel privacySettingViewModel = this.d;
        if (privacySettingViewModel != null && (interfaceC820910W2c = privacySettingViewModel.c) != null) {
            interfaceC820910W2c.LIZ();
        }
        boolean z = true;
        if (this.d != null) {
            PrivacySettingViewModel.jl1(1);
        }
        if (this.d != null) {
            PrivacySettingViewModel.s.getValue().setValue(1);
        }
        int iLIZ = C855730Xaq.LIZJ.LIZ(-1, "not_mate_can_see");
        if (iLIZ == -1) {
            if (this.d != null) {
                PrivacySettingViewModel.D.getValue().setValue(null);
                PrivacySettingViewModel.C.getValue().setValue(null);
            }
        } else if (this.d != null) {
            if (iLIZ != 1) {
                z = false;
            }
            PrivacySettingViewModel.ll1(z, false);
        }
        if (getContext() != null) {
            DmtToast.makeNeutralToast(getContext(), getString(R.string.__res_0x7f116bbd)).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:179:? A[RETURN, SYNTHETIC] */
    @Override // X.C0W5X
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess(com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings r9) {
        /*
            Method dump skipped, instructions count: 917
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0W0W.onSuccess(com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings):void");
    }

    public final void wV(CommonItemView commonItemView, String str) {
        int i;
        C0W0S c0w0s = C0W0S.LIZ;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        c0w0s.getClass();
        C0W06 c0w06LIZ = C0W0S.LIZ(str, commonItemView, fragmentActivityRequireActivity);
        if (c0w06LIZ != null) {
            ((ArrayList) this.e).add(c0w06LIZ);
            if (commonItemView != null) {
                if (c0w06LIZ.isVisible()) {
                    i = 0;
                } else {
                    i = 8;
                }
                commonItemView.setVisibility(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, c0w06LIZ);
                if (commonItemView.getId() != -1) {
                    this.f.put(Integer.valueOf(commonItemView.getId()), c0w06LIZ);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04b3 A[LOOP:0: B:183:0x04ad->B:185:0x04b3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x051a  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x052e  */
    /* JADX WARN: Type inference failed for: r0v160, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r18, android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 1386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0W0W.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        PrivacySettingViewModel privacySettingViewModel;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (1 == i && (privacySettingViewModel = this.d) != null) {
            privacySettingViewModel.fl1();
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (C805902yc.LIZ()) {
            i = R.layout.__res_0x7f0d29fc;
        } else {
            i = R.layout.__res_0x7f0d32d2;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }

    public final void vV(CommonItemView commonItemView, boolean z, String str, boolean z2) {
        ViewGroup viewGroup;
        if (this.g) {
            return;
        }
        this.g = true;
        View view = getView();
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xy0);
        } else {
            viewGroup = null;
        }
        C2397761Imx.LIZIZ.startScrollAnimation(this, viewGroup, commonItemView, z, str, z2);
    }
}

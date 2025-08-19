package X;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253201D0x extends AmeBaseFragment {
    public static final Map<String, C1D11> f = new LinkedHashMap();
    public List<? extends C1D0Z> c = CollectionsKt__CollectionsKt.emptyList();
    public C2253121D0p d;
    public View e;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/familiar/tab/framework/ui/SocialTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SocialTabFragment";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C2253211D0y.LIZIZ(getArguments());
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((AbstractC1970207gv) it.next()).onDestroyView();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        Intrinsics.checkNotNullExpressionValue(sparseArrayRegisterComponents, "registerComponents(...)");
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, it.next());
        }
        return sparseArrayRegisterComponents;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        C1D11 c1d11;
        C2253221D0z c2253221D0z;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C2253121D0p c2253121D0p = this.d;
        if (c2253121D0p != null && (c1d11 = c2253121D0p.LJFF) != null && (c2253221D0z = c1d11.LJIIIZ) != null && c2253221D0z.LIZJ) {
            Object objInvoke = c2253121D0p.LJI.invoke(C1D0T.class);
            if (!(objInvoke instanceof C1D0T)) {
                objInvoke = null;
            }
            C1D0T c1d0t = (C1D0T) objInvoke;
            if (c1d0t != null) {
                c1d0t.LLIZ(newConfig);
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        String string;
        C1D11 c1d11;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("bundle_key_social_tab_config")) != null && (c1d11 = (C1D11) ((LinkedHashMap) f).get(string)) != null) {
            C2253211D0y.LIZ(arguments, string, c1d11);
        }
    }

    public final <T extends InterfaceC2252981D0b> T uV(Class<T> clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator<T> it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (clazz.isAssignableFrom(next.getClass())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC2252981D0b)) {
            return null;
        }
        return (T) next;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1D11 c1d11LIZIZ = C2253211D0y.LIZIZ(getArguments());
        if (c1d11LIZIZ == null) {
            super.onAttach(activity);
            return;
        }
        User user = c1d11LIZIZ.LIZ;
        C2253121D0p c2253121D0p = new C2253121D0p(user, Intrinsics.areEqual(user.getUid(), AccountProxyService.userService().getCurUserId()), c1d11LIZIZ.LJIIJ, this, this, c1d11LIZIZ, new ALambdaS932S0100000_48(this, 107));
        this.c = c1d11LIZIZ.LIZJ.LIZ(c2253121D0p);
        this.d = c2253121D0p;
        super.onAttach(activity);
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((AbstractC1970207gv) it.next()).onAttach(activity, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            ((AbstractC1970207gv) it.next()).onViewCreated(view, bundle);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int iIntValue;
        C1D11 c1d11;
        C1D10 c1d10;
        Integer numLayoutId;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C2253121D0p c2253121D0p = this.d;
        if (c2253121D0p != null && (c1d11 = c2253121D0p.LJFF) != null && (c1d10 = c1d11.LJIIIIZZ) != null && (numLayoutId = c1d10.layoutId()) != null) {
            iIntValue = numLayoutId.intValue();
        } else {
            iIntValue = R.layout.__res_0x7f0d12c1;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, iIntValue, viewGroup, false);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

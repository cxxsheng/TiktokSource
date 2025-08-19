package com.bytedance.android.anniex.container.ui;

import X.AbstractC1535720pxP;
import X.C1535500px3;
import X.C1535540px7;
import X.C1535660pxJ;
import X.C1535730pxQ;
import X.InterfaceC1535520px5;
import X.InterfaceC1535690pxM;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.lite.container.AnnieXFlowPageContainer;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXFragment extends Fragment implements SceneInterface {
    public C1535540px7 c;
    public String currentSchema;
    public String d;
    public InterfaceC1535690pxM e;
    public C1535730pxQ f;
    public View g;
    public boolean h;
    public final Lazy j;
    public final C1535660pxJ k;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/anniex/container/ui/AnnieXFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AnnieXFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void setArguments(Bundle bundle) {
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        InterfaceC1535690pxM interfaceC1535690pxM = this.e;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.onStop();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0pxJ] */
    public AnnieXFragment() {
        this.d = "default_bid";
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 31));
        this.k = new AbstractC1535720pxP() { // from class: X.0pxJ
            @Override // X.AbstractC1535330pwm
            public final void LIZ() {
                this.LIZ.requireActivity().finish();
            }

            @Override // X.AbstractC1535330pwm
            public final View LIZIZ() {
                InterfaceC1535690pxM interfaceC1535690pxM = this.LIZ.e;
                if (interfaceC1535690pxM != null) {
                    return C1533460ptl.LIZ(interfaceC1535690pxM);
                }
                return null;
            }

            @Override // X.AbstractC1535330pwm
            public final View LIZJ() {
                InterfaceC1535690pxM interfaceC1535690pxM = this.LIZ.e;
                if (interfaceC1535690pxM != null) {
                    return C1533460ptl.LIZIZ(interfaceC1535690pxM);
                }
                return null;
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1535730pxQ c1535730pxQ = this.f;
        if (c1535730pxQ != null) {
            c1535730pxQ.LIZ(this.e);
        }
        InterfaceC1535690pxM interfaceC1535690pxM = this.e;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.release();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        InterfaceC1535690pxM interfaceC1535690pxM = this.e;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.enterBackground();
        }
        InterfaceC1535690pxM interfaceC1535690pxM2 = this.e;
        if (interfaceC1535690pxM2 != null) {
            interfaceC1535690pxM2.onPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        InterfaceC1535690pxM interfaceC1535690pxM = this.e;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.enterForeground();
        }
        InterfaceC1535690pxM interfaceC1535690pxM2 = this.e;
        if (interfaceC1535690pxM2 != null) {
            interfaceC1535690pxM2.onResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        InterfaceC1535690pxM interfaceC1535690pxM = this.e;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.onStart();
        }
        C1535730pxQ c1535730pxQ = this.f;
        if (c1535730pxQ != null) {
            c1535730pxQ.LIZIZ(this.e);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        InterfaceC1535690pxM interfaceC1535690pxM = this.e;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.setUserVisibleHint(z);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        InterfaceC1535690pxM interfaceC1535690pxM = this.e;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.onConfigurationChanged(newConfig);
        }
        C1535730pxQ c1535730pxQ = this.f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnnieXFragment(C1535540px7 builder) {
        this();
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.c = builder;
        this.d = builder.LIZIZ;
        this.currentSchema = builder.LIZJ.getString("__x_inner_schema");
        this.h = builder.LIZJ.getBoolean("bundle_annie_x_flow");
        InterfaceC1535520px5 interfaceC1535520px5 = (InterfaceC1535520px5) this.j.getValue();
        if (interfaceC1535520px5 != null) {
            interfaceC1535520px5.LJI(this, builder.LIZJ);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("bid", this.d);
        outState.putString("__x_inner_schema", this.currentSchema);
        outState.putBoolean("bundle_on_reload", true);
        outState.putBoolean("bundle_annie_x_flow", this.h);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            String string = bundle.getString("bid");
            if (string == null) {
                string = "default_bid";
            }
            this.d = string;
            this.currentSchema = bundle.getString("__x_inner_schema");
            this.h = bundle.getBoolean("bundle_annie_x_flow");
            C1535540px7 c1535540px7 = new C1535540px7();
            String str = this.d;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c1535540px7.LIZIZ = str;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
            c1535540px7.LJ(fragmentActivityRequireActivity);
            c1535540px7.LIZIZ(bundle);
            if (this.e == null) {
                if (this.h) {
                    this.e = new AnnieXFlowPageContainer(c1535540px7);
                } else {
                    this.e = new C1535500px3(c1535540px7);
                }
            }
            this.c = c1535540px7;
        }
        InterfaceC1535690pxM interfaceC1535690pxM = this.e;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.onCreate(bundle);
        }
        InterfaceC1535690pxM interfaceC1535690pxM2 = this.e;
        if (interfaceC1535690pxM2 != null) {
            interfaceC1535690pxM2.LJIILJJIL(this.k);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        InterfaceC1535690pxM interfaceC1535690pxM;
        InterfaceC1535690pxM interfaceC1535690pxM2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.g;
        if (view2 != null && (interfaceC1535690pxM2 = this.e) != null) {
            interfaceC1535690pxM2.onViewCreated(view2, bundle);
        }
        C1535730pxQ c1535730pxQ = this.f;
        if (bundle != null && bundle.getBoolean("bundle_on_reload") && (str = this.currentSchema) != null && (interfaceC1535690pxM = this.e) != null) {
            interfaceC1535690pxM.loadSchema(str, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        InterfaceC1535520px5 interfaceC1535520px5 = (InterfaceC1535520px5) this.j.getValue();
        if (interfaceC1535520px5 != null) {
            interfaceC1535520px5.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1535730pxQ c1535730pxQ = this.f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0259, viewGroup, false);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        InterfaceC1535690pxM interfaceC1535690pxM = this.e;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        return this.g;
    }
}

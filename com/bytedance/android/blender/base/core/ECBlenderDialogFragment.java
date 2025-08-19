package com.bytedance.android.blender.base.core;

import X.C0O84;
import X.C1899440zQ3;
import X.C1EGD;
import X.C1EGO;
import X.C1EGP;
import X.C2032807r1;
import X.InterfaceC1899420zQ1;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ECBlenderDialogFragment extends BlenderPopupContainer implements SceneInterface {
    public static final C0O84 Companion = new Object() { // from class: X.0O84
    };
    public C1EGP blenderContext;
    public String btm;
    public Dialog dialog;
    public C1EGD ecBlenderInstance;
    public FragmentActivity mContext;
    public C1899440zQ3 pageLifecycleDispatcher;
    public String sessionId = "";

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/blender/base/core/ECBlenderDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ECBlenderDialogFragment";
    }

    public final WeakReference<C1EGP> getBlenderContext() {
        C1EGD c1egd = this.ecBlenderInstance;
        if (c1egd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
            c1egd = null;
        }
        return c1egd.LIZIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        String sessionId = this.sessionId;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C2032807r1.LIZ.remove(sessionId);
        C1EGD c1egd = this.ecBlenderInstance;
        if (c1egd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
            c1egd = null;
        }
        c1egd.LIZLLL();
    }

    private final void startMockActivity(Context context) {
        Intent intent = new Intent(context, (Class<?>) AbsActivity.class);
        intent.putExtra("sessionId", this.sessionId);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    public final void init$ec_blender_impl_release(FragmentActivity context) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("sessionId")) == null) {
            string = "";
        }
        this.sessionId = string;
        this.ecBlenderInstance = new C1EGD(context, string);
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString("btm")) != null) {
            str = string2;
        }
        this.btm = str;
        this.mContext = context;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            String sessionId = this.sessionId;
            WeakReference<ECBlenderDialogFragment> weakReference = new WeakReference<>(this);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            C2032807r1.LIZ.put(sessionId, weakReference);
            setStyle(0, R.style.__res_0x7f120317);
            C1EGD c1egd = this.ecBlenderInstance;
            String string = null;
            if (c1egd == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
                c1egd = null;
            }
            c1egd.LIZJ(null, null);
            C1EGD c1egd2 = this.ecBlenderInstance;
            if (c1egd2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
                c1egd2 = null;
            }
            C1EGP c1egp = c1egd2.LIZIZ().get();
            this.blenderContext = c1egp;
            if (c1egp != null) {
                setContainerModel(c1egp.LIZJ());
                InterfaceC1899420zQ1 interfaceC1899420zQ1 = (InterfaceC1899420zQ1) c1egp.getService(InterfaceC1899420zQ1.class);
                if (interfaceC1899420zQ1 != null) {
                    C1EGD c1egd3 = this.ecBlenderInstance;
                    if (c1egd3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
                        c1egd3 = null;
                    }
                    this.pageLifecycleDispatcher = new C1899440zQ3(interfaceC1899420zQ1, c1egd3.LIZIZ().get());
                }
                C1EGO c1ego = (C1EGO) c1egp.getService(C1EGO.class);
                if (c1ego != null) {
                    c1ego.LJIJI("page_container_type", "fragment");
                }
                C1899440zQ3 c1899440zQ3 = this.pageLifecycleDispatcher;
                if (c1899440zQ3 != null) {
                    getLifecycle().addObserver(c1899440zQ3);
                }
            }
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("source_btm_token");
            }
            String str = this.btm;
            if (str != null) {
                BtmSDK.INSTANCE.registerBtmPageOnCreate(this, str, string);
            }
            FragmentActivity fragmentActivity = this.mContext;
            if (fragmentActivity != null) {
                startMockActivity(fragmentActivity);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ecb15", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("ECBlenderActivity____onCreate", th);
        }
    }

    @Override // com.bytedance.android.blender.base.core.BlenderPopupContainer, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1EGD c1egd = this.ecBlenderInstance;
        C1EGD c1egd2 = null;
        if (c1egd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
            c1egd = null;
        }
        ViewGroup root = (ViewGroup) view;
        c1egd.getClass();
        Intrinsics.checkNotNullParameter(root, "root");
        c1egd.LJIILJJIL = root;
        C1EGD c1egd3 = this.ecBlenderInstance;
        if (c1egd3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ecBlenderInstance");
        } else {
            c1egd2 = c1egd3;
        }
        c1egd2.LJ();
    }
}

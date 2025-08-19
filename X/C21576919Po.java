package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpplatform.Bdp;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.19Po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21576919Po extends AbsFragment implements C19QO {
    public final Aweme c;
    public C1547710qGk d;
    public View e;
    public IBdpAppInstance f;
    public Runnable g;
    public final BdpStartUpParam h = new BdpStartUpParam();
    public final String j;
    public final C21577419Pt k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4501m;
    public boolean n;
    public boolean o;
    public final List<Runnable> p;

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/ad/lynx/MicroAppLynxContainerFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MicroAppLynxContainerFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        release();
    }

    @Override // X.C19QO
    public final boolean onBackPressed() {
        BdpAppContainer appContainer;
        IBdpAppInstance iBdpAppInstance = this.f;
        if (iBdpAppInstance != null && (appContainer = iBdpAppInstance.getAppContainer()) != null) {
            return appContainer.onBackPressed();
        }
        return false;
    }

    public final void uV() {
        IBdpAppInstance iBdpAppInstance = this.f;
        if (iBdpAppInstance != null) {
            iBdpAppInstance.finish();
        }
        this.f = null;
        this.n = true;
        this.l = false;
        this.f4501m = false;
        this.p.clear();
    }

    @Override // X.C19QO
    public final void OO() {
        if (this.f4501m) {
            return;
        }
        IBdpAppInstance iBdpAppInstance = this.f;
        if (iBdpAppInstance != null) {
            Intrinsics.checkNotNull(iBdpAppInstance);
            iBdpAppInstance.sendCustomEvent("drag_start", null);
        } else {
            this.p.add(new Runnable() { // from class: X.19Ps
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IBdpAppInstance iBdpAppInstance2 = this.a.f;
                    if (iBdpAppInstance2 != null) {
                        iBdpAppInstance2.sendCustomEvent("drag_start", null);
                    }
                }
            });
            vV(getActivity(), getView());
        }
    }

    @Override // X.C19QO
    public final void release() {
        uV();
        this.g = null;
        C1547710qGk c1547710qGk = this.d;
        if (c1547710qGk != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.remove(c1547710qGk);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            c1547710qGk.release();
        }
        this.d = null;
        UIUtils.setViewVisibility(this.e, 8);
    }

    @Override // X.C19QO
    public final void LLLLLJLJLL(RunnableC1569800qqN backTask) {
        Intrinsics.checkNotNullParameter(backTask, "backTask");
        this.g = backTask;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.n = false;
    }

    @Override // X.C19QO
    public final void Kw(boolean z) {
        if (this.f4501m) {
            return;
        }
        final Bundle bundle = new Bundle();
        bundle.putBoolean("result", z);
        IBdpAppInstance iBdpAppInstance = this.f;
        if (iBdpAppInstance != null) {
            Intrinsics.checkNotNull(iBdpAppInstance);
            iBdpAppInstance.sendCustomEvent("drag_result", bundle);
        } else {
            this.p.add(new Runnable() { // from class: X.19Pr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IBdpAppInstance iBdpAppInstance2 = this.a.f;
                    if (iBdpAppInstance2 != null) {
                        iBdpAppInstance2.sendCustomEvent("drag_result", bundle);
                    }
                }
            });
        }
    }

    public C21576919Po(Aweme aweme) {
        String microAppUrl;
        String nativeSiteAdInfo;
        Gson gson;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        this.c = aweme;
        C21577419Pt c21577419Pt = null;
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            microAppUrl = awemeRawAdLIZIZ2.getMicroAppUrl();
        } else {
            microAppUrl = null;
        }
        this.j = microAppUrl;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            nativeSiteAdInfo = awemeRawAdLIZIZ.getNativeSiteAdInfo();
        } else {
            nativeSiteAdInfo = null;
        }
        InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
        if (interfaceC1572150quALIZ != null && (gson = interfaceC1572150quALIZ.getGson()) != null) {
            c21577419Pt = (C21577419Pt) GsonProtectorUtils.fromJson(gson, nativeSiteAdInfo, C21577419Pt.class);
        }
        this.k = c21577419Pt;
        this.p = Collections.synchronizedList(new ArrayList());
    }

    @Override // X.C19QO
    public final void G3(boolean z) {
        if (z) {
            if (!this.f4501m) {
                IBdpAppInstance iBdpAppInstance = this.f;
                if (iBdpAppInstance != null) {
                    Intrinsics.checkNotNull(iBdpAppInstance);
                    BdpAppContainer appContainer = iBdpAppInstance.getAppContainer();
                    if (appContainer != null) {
                        appContainer.dispatchResume();
                    }
                    IBdpAppInstance iBdpAppInstance2 = this.f;
                    Intrinsics.checkNotNull(iBdpAppInstance2);
                    iBdpAppInstance2.executeCommand("resume", null);
                    return;
                }
                this.p.add(new Runnable() { // from class: X.19Pq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BdpAppContainer appContainer2;
                        IBdpAppInstance iBdpAppInstance3 = this.a.f;
                        if (iBdpAppInstance3 != null && (appContainer2 = iBdpAppInstance3.getAppContainer()) != null) {
                            appContainer2.dispatchResume();
                        }
                        IBdpAppInstance iBdpAppInstance4 = this.a.f;
                        if (iBdpAppInstance4 != null) {
                            iBdpAppInstance4.executeCommand("resume", null);
                        }
                    }
                });
                vV(getActivity(), getView());
                return;
            }
            return;
        }
        if (this.f4501m) {
            return;
        }
        IBdpAppInstance iBdpAppInstance3 = this.f;
        if (iBdpAppInstance3 != null) {
            Intrinsics.checkNotNull(iBdpAppInstance3);
            BdpAppContainer appContainer2 = iBdpAppInstance3.getAppContainer();
            if (appContainer2 != null) {
                appContainer2.dispatchPause();
            }
            IBdpAppInstance iBdpAppInstance4 = this.f;
            Intrinsics.checkNotNull(iBdpAppInstance4);
            iBdpAppInstance4.executeCommand("pause", null);
            return;
        }
        if (!this.l) {
            return;
        }
        this.p.add(new Runnable() { // from class: X.19Pp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppContainer appContainer3;
                IBdpAppInstance iBdpAppInstance5 = this.a.f;
                if (iBdpAppInstance5 != null && (appContainer3 = iBdpAppInstance5.getAppContainer()) != null) {
                    appContainer3.dispatchPause();
                }
                IBdpAppInstance iBdpAppInstance6 = this.a.f;
                if (iBdpAppInstance6 != null) {
                    iBdpAppInstance6.executeCommand("pause", null);
                }
            }
        });
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pv6);
        if (this.o) {
            vV(getActivity(), view);
            this.o = false;
        }
    }

    public final void vV(final FragmentActivity fragmentActivity, View view) {
        ViewGroup viewGroup;
        if (fragmentActivity != null && view != null) {
            if (this.l || (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qy5)) == null) {
                return;
            }
            this.l = true;
            final String strAppendToAdParams = BdpApiUtils.appendToAdParams(this.j, this.c, "");
            this.h.setAppContainer(new BdpAppContainer(viewGroup, fragmentActivity));
            Object obj = new Object() { // from class: X.19Pv
            };
            C21577419Pt c21577419Pt = this.k;
            if (c21577419Pt != null) {
                c21577419Pt.LIZ();
            }
            this.h.setStartMode("host");
            this.h.put("key.app.title.bar.settings", obj);
            Bdp.getInst().open(strAppendToAdParams, this.h, new AbsBdpAppStatusListener() { // from class: X.12hu
                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final void onAppCreate(IBdpAppInstance instance) {
                    Intrinsics.checkNotNullParameter(instance, "instance");
                    this.LIZ.f = instance;
                }

                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final void onAppExit(int i) {
                    Runnable runnable = this.LIZ.g;
                    if (runnable != null) {
                        runnable.run();
                    }
                }

                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final boolean onAppFallback(String str) {
                    C21576919Po c21576919Po = this.LIZ;
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    c21576919Po.f4501m = true;
                    if (fragmentActivity2 != null) {
                        TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity2, new RunnableC1550140qKf(c21576919Po, str));
                    }
                    return true;
                }

                @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
                public final void onLaunchFinish(int i, String msg, Bundle bundle) throws JSONException {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C21576919Po c21576919Po = this.LIZ;
                    if (c21576919Po.n) {
                        c21576919Po.uV();
                        return;
                    }
                    if (i == 0 && c21576919Po.f != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putBoolean("allow", true);
                        IBdpAppInstance iBdpAppInstance = this.LIZ.f;
                        Intrinsics.checkNotNull(iBdpAppInstance);
                        iBdpAppInstance.executeCommand("allow_intercepting_activity_lifecycle", bundle2);
                        List<Runnable> list = this.LIZ.p;
                        Intrinsics.checkNotNullExpressionValue(list, "access$getMPendingTaskList$p(...)");
                        C21576919Po c21576919Po2 = this.LIZ;
                        synchronized (list) {
                            Iterator<Runnable> it = c21576919Po2.p.iterator();
                            while (it.hasNext()) {
                                it.next().run();
                            }
                            c21576919Po2.p.clear();
                        }
                        return;
                    }
                    c21576919Po.p.clear();
                    C21576919Po c21576919Po3 = this.LIZ;
                    String str = strAppendToAdParams;
                    c21576919Po3.getClass();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, "open_error");
                    SchemaInfo schemaInfo = SchemaInfo.Companion.parse(str);
                    if (schemaInfo != null) {
                        jSONObject.put("mp_id", schemaInfo.getAppId());
                        jSONObject.put(Scene.SCENE_SERVICE, schemaInfo.getScene());
                        String customField = schemaInfo.getCustomField("sub_scene");
                        String str2 = "";
                        if (customField == null) {
                            customField = "";
                        }
                        jSONObject.put("sub_scene", customField);
                        String customField2 = schemaInfo.getCustomField("tech_type");
                        if (customField2 == null) {
                            customField2 = "0";
                        }
                        jSONObject.put("tech_type", customField2);
                        String customField3 = schemaInfo.getCustomField("launch_from");
                        if (customField3 == null) {
                            customField3 = "";
                        }
                        jSONObject.put("launch_from", customField3);
                        String customField4 = schemaInfo.getCustomField("bdp_log");
                        if (customField4 != null) {
                            str2 = customField4;
                        }
                        jSONObject.put("bdp_log", str2);
                        if (schemaInfo.getHost() == SchemaInfo.Host.MICROGAME) {
                            jSONObject.put("_param_for_special", "micro_game");
                        } else {
                            jSONObject.put("_param_for_special", "micro_app");
                        }
                    }
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3("mp_lynx_fallback", jSONObject, "com.ss.android.ugc.aweme.ad.lynx.MicroAppLynxContainerFragment", "com.ss.android.ugc.aweme.ad.lynx.MicroAppLynxContainerFragment", "sendFallbackEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                    C21576919Po c21576919Po4 = this.LIZ;
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    String str3 = strAppendToAdParams;
                    c21576919Po4.f4501m = true;
                    if (fragmentActivity2 != null) {
                        TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivity2, new RunnableC1550140qKf(c21576919Po4, str3));
                    }
                }
            });
            InterfaceC1549070qIw interfaceC1549070qIwLIZJ = C1033090csi.LIZ.LIZJ();
            if (interfaceC1549070qIwLIZJ != null) {
                interfaceC1549070qIwLIZJ.isLocalTest();
                return;
            }
            return;
        }
        if (!this.l) {
            this.o = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d24a9, viewGroup, false);
    }
}

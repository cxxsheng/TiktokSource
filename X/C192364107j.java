package X;

import Y.AContinuationS671S0100000_23;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.api.BrandNameDetailApi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.107j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192364107j extends C107W {
    public boolean f;

    @Override // X.C107W
    public final void LJIIIIZZ() {
        LIZIZ().getViewLifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0c24
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                C192364107j c192364107j = this.a;
                if (c192364107j.f) {
                    c192364107j.f = false;
                    BrandNameDetailApi.LIZ().continueWith(new AContinuationS671S0100000_23(c192364107j, 3), Task.UI_THREAD_EXECUTOR);
                }
            }
        });
    }

    @Override // X.C107W, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIJJI(this, view);
        } else {
            OperateMonitor.onClick(view, C192364107j.class.getName());
            LJIIJJI(this, view);
        }
    }

    @Override // X.C107W
    public final void LJI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LIZJ().setLeftText(LJ(R.string.__res_0x7f112b7e));
        LIZJ().setHintText(LJ(R.string.__res_0x7f117081));
        BrandNameDetailApi.LIZ().continueWith(new AContinuationS671S0100000_23(this, 3), Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.C107W
    public final boolean LJIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (!C192374107t.LIZLLL(user)) {
            return false;
        }
        EnterpriseServiceImpl.LJJJJLL();
        if (!C192374107t.LIZ(user, "BrandName")) {
            return false;
        }
        LIZJ().setVisibility(0);
        LJII("edit_profile_brandname_show");
        return true;
    }

    public static void LJIIJJI(C192364107j c192364107j, View view) {
        String schema;
        c192364107j.LJII("edit_profile_brandname_click");
        String simpleName = null;
        try {
            schema = C01Z8.LIZIZ.LIZ.getFeConfigCollection().getEnterpriseBrandUrl().getSchema();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.ent13", "opbranapag", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            schema = null;
        }
        if (TextUtils.isEmpty(schema)) {
            schema = "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Finsights%2Frn%2Fenterprise_brand%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel%3Dmp_lynx_enterprise_brand%26bundle%3Dindex.js%26module_name%3Dpage_enterprise_brand_list%26hide_nav_bar%3D1";
        }
        C16ZC c16zc = new C16ZC(schema);
        c16zc.LJ = true;
        c16zc.LIZJ = "edit";
        c16zc.LIZLLL = true;
        c16zc.LIZ();
        c192364107j.f = true;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c192364107j.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.edi.fra.mod.BrandNameItemModule", "com_ss_android_ugc_aweme_profile_edit_fragment_module_BrandNameItemModule_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}

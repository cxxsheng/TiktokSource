package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpEnsureService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import com.tt.miniapphost.util.ProcessIpcUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0J5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractActivityC490530J5k extends AbstractActivityC494880JMd {
    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.act.AbsOpenSchemaRelayActivity", "com_minigame_merge_miniapp_activity_AbsOpenSchemaRelayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void W3(final Function2<Boolean, String, Unit> function2) {
        final String stringExtra = getIntent().getStringExtra("schema");
        if (TextUtils.isEmpty(stringExtra)) {
            ((BdpEnsureService) BdpManager.getInst().getService(BdpEnsureService.class)).ensureNotReachHere("mgl_open_schema_exception");
            function2.invoke(Boolean.FALSE, "schema is empty");
        } else {
            final AsyncIpcHandler asyncIpcHandlerGenerateAsyncIpcHandlerFromUri = ProcessIpcUtil.generateAsyncIpcHandlerFromUri(Uri.parse(stringExtra));
            ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(this, stringExtra, new Function2() { // from class: X.0J5j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i;
                    boolean z;
                    AbstractActivityC490530J5k abstractActivityC490530J5k = this.a;
                    Function2 function22 = function2;
                    AsyncIpcHandler asyncIpcHandler = asyncIpcHandlerGenerateAsyncIpcHandlerFromUri;
                    String str = stringExtra;
                    abstractActivityC490530J5k.getClass();
                    if (((Boolean) obj).booleanValue()) {
                        if (((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).isEnableOpenSchemaAnimation()) {
                            abstractActivityC490530J5k.overridePendingTransition(C496360JRv.LJIIIZ(), R.anim.minigame_microapp_i_stay_out);
                        }
                        if (function22 != null) {
                            function22.invoke(Boolean.TRUE, null);
                        }
                        z = true;
                        i = 0;
                    } else {
                        if (function22 != null) {
                            function22.invoke(Boolean.FALSE, obj2);
                        }
                        i = 1;
                        z = false;
                    }
                    if (asyncIpcHandler != null) {
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("openSchemaResult", z);
                        bundle.putInt("openSchemaFailType", i);
                        asyncIpcHandler.callback(bundle);
                    } else {
                        C0JTV.LIZLLL("AbsOpenSchemaRelayActivity", "asyncIpcHandler ==null");
                    }
                    AppBrandLogger.i("AbsOpenSchemaRelayActivity", "openSchema schema:", str, "openSchemaSuccess:", Boolean.valueOf(z));
                    return null;
                }
            });
        }
    }
}

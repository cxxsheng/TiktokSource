package X;

import android.app.Activity;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0faI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136990faI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1133120fU3 c1133120fU3) {
        if (c1133120fU3 != null) {
            String strLIZLLL = c1133120fU3.LIZLLL();
            String strLJ = c1133120fU3.LJ();
            if (strLJ != null) {
                if (Intrinsics.areEqual(strLJ, ProfileManager.VERSION)) {
                    if (strLIZLLL != null) {
                        try {
                            Uri uri = Uri.parse(strLIZLLL);
                            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                            if (currentActivity == null) {
                                currentActivity = ActivityStack.getTopActivity();
                            }
                            if (currentActivity != null) {
                                BulletSdk bulletSdk = BulletSdk.INSTANCE;
                                Intrinsics.checkNotNull(uri);
                                RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                                LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("rawData", "rawData"));
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                routerOpenConfig.setLynxInitData(companion.fromString(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                                routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0faJ
                                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                    public final void onClose(IBulletUIComponent component) {
                                        Intrinsics.checkNotNullParameter(component, "component");
                                        ALog.i("PlayletPendantClickHandler", "onClose is called.");
                                    }

                                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                    public final void onLoadSuccess(IBulletUIComponent component) {
                                        Intrinsics.checkNotNullParameter(component, "component");
                                        ALog.i("PlayletPendantClickHandler", "onLoadSuccess is called.");
                                    }

                                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                    public final void onOpen(IBulletUIComponent component) {
                                        Intrinsics.checkNotNullParameter(component, "component");
                                        ALog.i("PlayletPendantClickHandler", "onOpen is called.");
                                    }

                                    @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                                    public final void onLoadFailed(IBulletUIComponent iBulletUIComponent, Throwable throwable) {
                                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("onLoadFailed is called, throwable msg = ");
                                        sb.append(throwable.getMessage());
                                        ALog.i("PlayletPendantClickHandler", StringBuilderCache.release(sb));
                                    }
                                });
                                Result.m1866constructorimpl(Boolean.valueOf(bulletSdk.open(currentActivity, uri, routerOpenConfig, "default_bid")));
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.pen.pla13.hep.pla61", "stapan2", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return;
                        }
                    }
                    return;
                }
                if (Intrinsics.areEqual(strLJ, "2")) {
                    Activity currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity2 == null) {
                        currentActivity2 = ActivityStack.getTopActivity();
                    }
                    if (currentActivity2 instanceof FragmentActivity) {
                        HashMap<String, String> map = new HashMap<>();
                        map.put("enter_source", "gold_page");
                        PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIILJJIL((FragmentActivity) currentActivity2, map);
                        ALog.i("PlayletPendantClickHandler", "openSeriesPocketDialog is called.");
                    }
                }
            }
        }
    }
}

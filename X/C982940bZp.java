package X;

import android.app.Activity;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.homepage.edit.pintop.component.PzPinTopTask;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982940bZp implements JsEventSubscriber, InterfaceC2208541BPd {
    public final NearbyContainerViewModel a;

    @Override // X.InterfaceC2208541BPd
    public final void onSuccess() {
        Log.d("ForwardJsbTabPinTop", "pin onSuccess");
        Log.d("Craig", "pin onSuccess");
        CrashlyticsWrapper.log("ForwardJsbTabPinTop", "pin onSuccess");
        C983010bZw.LIZ.getClass();
        String strLIZJ = C983010bZw.LIZ().LIZJ();
        if (strLIZJ != null && strLIZJ.length() > 0) {
            try {
                C983040bZz.LIZ.getClass();
                if (SettingsManager.getInstance().getBooleanValue("nearby_guide_open_success_use_bullet", false)) {
                    BulletSdk bulletSdk = BulletSdk.INSTANCE;
                    Activity topActivity = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                    Uri uri = Uri.parse(strLIZJ);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    bulletSdk.open(topActivity, uri, null, "default_bid");
                    return;
                }
                SmartRouter.buildRoute(ActivityStack.getTopActivity(), strLIZJ).open();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.gu.pin5.fe.lif44", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("after success open schema failed:");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                sb.append(Unit.INSTANCE);
                CrashlyticsWrapper.log("ForwardJsbTabPinTop", StringBuilderCache.release(sb));
            }
        }
    }

    public C982940bZp(NearbyContainerViewModel containerVM) {
        Intrinsics.checkNotNullParameter(containerVM, "containerVM");
        this.a = containerVM;
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        String string;
        String componentId;
        InterfaceC1009050cFw pinTopAbility;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        XReadableMap params = jsEvent.getParams();
        String str = "";
        if (params == null || (string = params.getString(Scene.SCENE_SERVICE)) == null) {
            string = "";
        }
        if (Intrinsics.areEqual(C980980bWf.LIZ(string), "feed_insert_card")) {
            CrashlyticsWrapper.log("ForwardJsbTabPinTop", "调用插卡event，清空掉卡片的缓存");
            C981960bYF.LIZ.storeBoolean("card_showing", false);
        }
        InterfaceC983050ba0 cacheGuideTask = this.a.getCacheGuideTask();
        String str2 = "homepage_groupon";
        if (cacheGuideTask != null) {
            String strLIZ = cacheGuideTask.LIZ();
            if (strLIZ != null) {
                str2 = strLIZ;
            }
            String strLIZ2 = cacheGuideTask.LIZ();
            if (strLIZ2 != null) {
                str = strLIZ2;
            }
            cacheGuideTask.LIZLLL(this, new C1009540cGj(str2, 0, str, null, this.a.getExtraMap(), 17));
            this.a.setCacheGuideTask(null);
            return;
        }
        InterfaceC983030bZy guideConfig = this.a.getGuideConfig();
        if (guideConfig == null || (componentId = guideConfig.getComponentId()) == null || (pinTopAbility = EzHomePage.getPinTopAbility()) == null) {
            return;
        }
        pinTopAbility.ym(componentId, "homepage_groupon", new InterfaceC1006720cCB() { // from class: X.0bZs
            @Override // X.InterfaceC1006720cCB
            public final void LIZ(PzPinTopTask pzPinTopTask, PinTopFailedReason reason, String str3) {
                String str4;
                Intrinsics.checkNotNullParameter(reason, "reason");
                if (pzPinTopTask != null && reason == PinTopFailedReason.SUCCESS) {
                    CrashlyticsWrapper.log("getPinTopComponent to pinTop：success，try to pin");
                    if (pzPinTopTask != null) {
                        C982940bZp c982940bZp = this.LIZ;
                        String str5 = pzPinTopTask.LIZIZ;
                        if (str5 == null) {
                            str4 = "homepage_groupon";
                            str5 = "";
                        } else {
                            str4 = str5;
                        }
                        pzPinTopTask.LIZLLL(c982940bZp, new C1009540cGj(str4, 0, str5, null, c982940bZp.a.getExtraMap(), 17));
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPinTopComponent to pinTop：failed, component(");
                sb.append(pzPinTopTask);
                sb.append(")， reason(");
                sb.append(reason);
                sb.append(')');
                CrashlyticsWrapper.log("ForwardJsbTabPinTop", StringBuilderCache.release(sb));
            }
        });
    }

    @Override // X.InterfaceC2208541BPd
    public final void LJ(PinTopFailedReason reason, String str) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyTabPinTopMgr ; onFailed ; reason : ");
        sb.append(reason.getErrorCode());
        sb.append(" ; strategyType : ");
        sb.append(str);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        if (reason.getErrorCode() < 100) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onFailed ; reason : ");
            sb2.append(reason);
            sb2.append(", ; strategyType : ");
            sb2.append(str);
            C0LQI.LIZ(StringBuilderCache.release(sb2));
        }
    }
}

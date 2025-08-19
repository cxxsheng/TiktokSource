package X;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostRouterDepend;
import com.bytedance.sdk.xbridge.cn.utils.UGLogger;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeFeedTaskGuideService;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.taskguidecard.FeedTaskGuideCardManager;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ffY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140250ffY extends AbstractC520601th {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.Boolean] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        String str;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        char c;
        Object objLIZ;
        int[] luckyBagLocation;
        Window window;
        InterfaceC520701ti params = (InterfaceC520701ti) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String containerID = params.getContainerID();
        final List<String> containerIDs = params.getContainerIDs();
        final Boolean animated = params.getAnimated();
        String containerID2 = bridgeContext.getContainerID();
        UGLogger.Context context = new UGLogger.Context();
        context.pushStage("session_id", containerID2);
        UGLogger uGLogger = UGLogger.INSTANCE;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("method", this.a);
        Object obj = "null";
        if (containerID == null) {
            str = "null";
        } else {
            str = containerID;
        }
        pairArr[1] = TuplesKt.to("containerID", str);
        if (containerIDs != null) {
            obj = containerIDs;
        }
        pairArr[2] = TuplesKt.to("containerIDs", obj);
        pairArr[3] = TuplesKt.to("animated", animated);
        pairArr[4] = TuplesKt.to("curSession", containerID2);
        uGLogger.i("BulletSdk", "x.closeParam", "BridgeParam", MapsKt__MapsKt.mapOf(pairArr), context);
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if (ownerActivity != null && (window = ownerActivity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        boolean zIsLuckyBagVisible = GoldBoosterDowngradeImpl.LIZ().isLuckyBagVisible();
        if (ownerActivity != null && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null && zIsLuckyBagVisible) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            final IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
            if (iGoldBoosterServiceLIZ != null) {
                luckyBagLocation = iGoldBoosterServiceLIZ.getLuckyBagLocation();
            } else {
                luckyBagLocation = null;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (luckyBagLocation != null && luckyBagLocation.length == 2 && (luckyBagLocation[0] != 0 || luckyBagLocation[1] != 0)) {
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, luckyBagLocation[0], luckyBagLocation[1]);
                scaleAnimation.setDuration(400L);
                scaleAnimation.setInterpolator(new PathInterpolator(0.82f, 0.12f, 0.31f, 0.89f));
                c = 2;
                scaleAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0ffW
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Boolean] */
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        Ref.ObjectRef<Boolean> objectRef2 = objectRef;
                        C1140250ffY c1140250ffY = this;
                        List<String> list = containerIDs;
                        String str2 = containerID;
                        IBDXBridgeContext iBDXBridgeContext = bridgeContext;
                        Boolean bool = animated;
                        c1140250ffY.getClass();
                        objectRef2.element = C1140250ffY.LIZ(list, str2, iBDXBridgeContext, bool);
                        IGoldBoosterService iGoldBoosterService = iGoldBoosterServiceLIZ;
                        if (iGoldBoosterService != null) {
                            iGoldBoosterService.playLuckyBagAni();
                        }
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) throws JSONException {
                        if (!DowngradeFeedTaskGuideService.LIZ().isUseNewFeedCardFrame()) {
                            FeedTaskGuideCardManager.LJIILIIL = true;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("card_key", FeedTaskGuideCardManager.LIZ());
                            EventCenter.enqueueEvent(new Event("lite_luckycat_new_task_card_appear", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
                        }
                    }
                });
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.startAnimation(scaleAnimation);
            } else {
                c = 2;
                objectRef.element = LIZ(containerIDs, containerID, bridgeContext, animated);
            }
            objLIZ = objectRef.element;
        } else {
            c = 2;
            objLIZ = LIZ(containerIDs, containerID, bridgeContext, animated);
        }
        XBaseResultModel xBaseResultModel = (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC515101so.class));
        Pair[] pairArr2 = new Pair[3];
        pairArr2[0] = TuplesKt.to("method", this.a);
        if (objLIZ == null) {
            objLIZ = "unknown";
        }
        pairArr2[1] = TuplesKt.to("closeSuccess", objLIZ);
        pairArr2[c] = TuplesKt.to("callback", String.valueOf(xBaseResultModel.convert()));
        uGLogger.i("BulletSdk", "x.closeResult", "BridgeResult", MapsKt__MapsKt.mapOf(pairArr2), context);
        CompletionBlock.DefaultImpls.onSuccess$default(callback, xBaseResultModel, null, 2, null);
    }

    public static Boolean LIZ(List list, String str, IBDXBridgeContext iBDXBridgeContext, Boolean bool) {
        boolean zBooleanValue;
        boolean zBooleanValue2 = false;
        if (list != null && (!list.isEmpty())) {
            Iterator it = list.iterator();
            while (true) {
                Boolean boolValueOf = null;
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    IHostRouterDepend iHostRouterDependLJI = C0KVJ.LJI();
                    if (iHostRouterDependLJI != null) {
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        boolValueOf = Boolean.valueOf(iHostRouterDependLJI.closeView(iBDXBridgeContext, str2, zBooleanValue));
                    }
                }
                return boolValueOf;
            }
        }
        IHostRouterDepend iHostRouterDependLJI2 = C0KVJ.LJI();
        if (iHostRouterDependLJI2 == null) {
            return null;
        }
        if (bool != null) {
            zBooleanValue2 = bool.booleanValue();
        }
        return Boolean.valueOf(iHostRouterDependLJI2.closeView(iBDXBridgeContext, str, zBooleanValue2));
    }
}

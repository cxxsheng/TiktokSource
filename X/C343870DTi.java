package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.model.ECShopShareQrCodeInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.api.host.IECShareHostService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343870DTi implements IECShareHostService {
    public static final C343870DTi LIZIZ = new C343870DTi();
    public final /* synthetic */ IECShareHostService LIZ = C2399551Ipq.LIZIZ.getIECHostShareService();

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void beginMetric(String monitorName, String name) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ.beginMetric(monitorName, name);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void clearShareAnchorV3Good() {
        this.LIZ.clearShareAnchorV3Good();
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void createDurationMonitor(String monitorName, String eventName) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ.createDurationMonitor(monitorName, eventName);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void endMetric(String monitorName, String name) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ.endMetric(monitorName, name);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void endMetricWhenNetError(String monitorName, String name) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ.endMetricWhenNetError(monitorName, name);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void getFirstFriendHeadImage(Function2<? super Boolean, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.getFirstFriendHeadImage(callback);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void getGoodQrScreenShotBitmap(Context context, Bundle requestBundle, Bitmap screenshotBitmap, Function3<? super Boolean, ? super String, ? super Bundle, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestBundle, "requestBundle");
        Intrinsics.checkNotNullParameter(screenshotBitmap, "screenshotBitmap");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.getGoodQrScreenShotBitmap(context, requestBundle, screenshotBitmap, callback);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final boolean isShareEnable() {
        return this.LIZ.isShareEnable();
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void openGoodsJSBPanel(JSONObject jsbParams, IECSendJsEventCallBack callback, View view) {
        Intrinsics.checkNotNullParameter(jsbParams, "jsbParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.openGoodsJSBPanel(jsbParams, callback, view);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void openJsbPanel(JSONObject jsbParams, IECSendJsEventCallBack callback) {
        Intrinsics.checkNotNullParameter(jsbParams, "jsbParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.openJsbPanel(jsbParams, callback);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void openShopSharePanel(boolean z, boolean z2, Activity activity, View view, String shopId, String secShopId, ECUrlModel eCUrlModel, String str, String str2, String str3, ECShopShareQrCodeInfo eCShopShareQrCodeInfo, C601320NbT c601320NbT) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(secShopId, "secShopId");
        this.LIZ.openShopSharePanel(z, z2, activity, view, shopId, secShopId, eCUrlModel, str, str2, str3, eCShopShareQrCodeInfo, c601320NbT);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void reportAnchorV4ShareClick(Object obj, String str, String str2, Boolean bool) {
        this.LIZ.reportAnchorV4ShareClick(obj, str, str2, bool);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void reportECShareClick(Object obj, String str, String str2) {
        this.LIZ.reportECShareClick(obj, str, str2);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void reportECShareSuccess(String str, String shareItemType, String shareType, String shareObject, String str2) {
        Intrinsics.checkNotNullParameter(shareItemType, "shareItemType");
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        Intrinsics.checkNotNullParameter(shareObject, "shareObject");
        this.LIZ.reportECShareSuccess(str, shareItemType, shareType, shareObject, str2);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void shareAnchorV3Good(Bundle bundle, Activity activity, View view, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.shareAnchorV3Good(bundle, activity, view, function0);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void shareGoodWindow(Activity activity, View view, String uid, String secUid, ECUrlModel eCUrlModel, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZ.shareGoodWindow(activity, view, uid, secUid, eCUrlModel, str);
    }

    @Override // com.bytedance.android.shopping.api.host.IECShareHostService
    public final void shareGoodWindowComplete() {
        this.LIZ.shareGoodWindowComplete();
    }
}

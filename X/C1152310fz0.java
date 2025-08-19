package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.OnPermissionResult;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.bullet.service.schema.interceptor.BundleInterceptor;
import com.bytedance.ies.bullet.service.schema.interceptor.PackagesInterceptor;
import com.bytedance.ies.bullet.service.sdk.SchemaConfig;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1152310fz0 extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "campaign.screenshot";
    public WeakReference<BulletContainerView> b;
    public int c;
    public int d;
    public long e;
    public String f;
    public volatile boolean g;
    public XBridgeMethod.Callback h;
    public final C0L6O i;
    public final C0L6P j;
    public final C0L6N k;
    public final TransmitHandler l;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0L6O] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0L6P] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0L6N] */
    public C1152310fz0() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.c = DeviceUtils.getScreenHeight(appContextManager.getApplicationContext());
        this.d = DeviceUtils.getScreenWidth(appContextManager.getApplicationContext());
        this.f = "";
        this.i = new JsEventSubscriber() { // from class: X.0L6O
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                final C1152310fz0 c1152310fz0 = this.a;
                c1152310fz0.l.post(new Runnable() { // from class: X.0L6M
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BulletContainerView bulletContainerView;
                        try {
                            CampaignLogger.INSTANCE.d("ScreenshotFeViewMethod_V2", "call back in onReceiveJsEvent");
                            WeakReference<BulletContainerView> weakReference = c1152310fz0.b;
                            if (weakReference != null && (bulletContainerView = weakReference.get()) != null) {
                                final C1152310fz0 c1152310fz02 = c1152310fz0;
                                int screenWidth = DeviceUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
                                final Bitmap bitmapLIZ = c1152310fz02.LIZ(screenWidth, (int) (screenWidth * (c1152310fz02.c / c1152310fz02.d)), bulletContainerView);
                                if (bitmapLIZ != null) {
                                    final XBridgeMethod.Callback callback = c1152310fz02.h;
                                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                    UGPermissionsCert.LIZ.getClass();
                                    UGFileUtilsKt.doWithStoragePermission(currentActivity, UGPermissionsCert.LJ, new OnPermissionResult() { // from class: X.0L6I
                                        @Override // com.bytedance.android.ug.OnPermissionResult
                                        public final void onFailed() {
                                            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "需要授权相册才能保存图片哦～").show();
                                            XBridgeMethod.Callback callback2 = callback;
                                            if (callback2 != null) {
                                                C1152310fz0 c1152310fz03 = c1152310fz02;
                                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                linkedHashMap.put("status_code", -6);
                                                linkedHashMap.put("message", "未开启相册权限");
                                                XCoreBridgeMethod.onFailure$default(c1152310fz03, callback2, 0, null, linkedHashMap, 4, null);
                                            }
                                            C1152310fz0 c1152310fz04 = c1152310fz02;
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            C1152310fz0 c1152310fz05 = c1152310fz02;
                                            c1152310fz04.LIZIZ(-3, (int) (jCurrentTimeMillis - c1152310fz05.e), c1152310fz05.f);
                                            CampaignLogger.INSTANCE.d("ScreenshotFeViewMethod_V2", "can't require  WRITE_EXTERNAL_STORAGE permission");
                                        }

                                        @Override // com.bytedance.android.ug.OnPermissionResult
                                        public final void onSuccess() {
                                            try {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("/IMG_");
                                                sb.append(DigestUtils.md5Hex(String.valueOf(System.currentTimeMillis())));
                                                sb.append(".png");
                                                String strRelease = StringBuilderCache.release(sb);
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append(UGFileUtilsKt.getStorageDir("/share", true));
                                                sb2.append(strRelease);
                                                String strRelease2 = StringBuilderCache.release(sb2);
                                                Bitmap bitmap = bitmapLIZ;
                                                UGPermissionsCert uGPermissionsCert = UGPermissionsCert.LIZ;
                                                UGFileUtilsKt.saveBitmap(bitmap, strRelease2, uGPermissionsCert.getProviderQrcodeCert());
                                                File file = new File(strRelease2);
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append(UGFileUtilsKt.getExternalStorageDirectory("/Camera", true));
                                                sb3.append('/');
                                                sb3.append(file.getName());
                                                UGFileUtilsKt.copyFile(strRelease2, StringBuilderCache.release(sb3), uGPermissionsCert.getProviderQrcodeCert());
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                                XBridgeMethod.Callback callback2 = callback;
                                                if (callback2 != null) {
                                                    C1152310fz0 c1152310fz03 = c1152310fz02;
                                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                    linkedHashMap.put("status_code", 1);
                                                    XCoreBridgeMethod.onSuccess$default(c1152310fz03, callback2, linkedHashMap, null, 4, null);
                                                }
                                                C1152310fz0 c1152310fz04 = c1152310fz02;
                                                long jCurrentTimeMillis = System.currentTimeMillis();
                                                C1152310fz0 c1152310fz05 = c1152310fz02;
                                                c1152310fz04.LIZIZ(1, (int) (jCurrentTimeMillis - c1152310fz05.e), c1152310fz05.f);
                                                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("success save screenshot to gallery for schema ");
                                                sb4.append(c1152310fz02.f);
                                                campaignLogger.d("ScreenshotFeViewMethod_V2", StringBuilderCache.release(sb4));
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.bri.ScreenshotFeViewMethod$saveBitmapToGallery$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                                                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("Exception when save bitmap to gallery ");
                                                sb5.append(e);
                                                campaignLogger2.e("ScreenshotFeViewMethod_V2", StringBuilderCache.release(sb5));
                                                XBridgeMethod.Callback callback3 = callback;
                                                if (callback3 != null) {
                                                    C1152310fz0 c1152310fz06 = c1152310fz02;
                                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                                    StringBuilder sb6 = StringBuilderCache.get();
                                                    sb6.append("Exception when save bitmap to gallery ");
                                                    sb6.append(e);
                                                    linkedHashMap2.put("message", StringBuilderCache.release(sb6));
                                                    XCoreBridgeMethod.onFailure$default(c1152310fz06, callback3, 0, null, linkedHashMap2, 4, null);
                                                }
                                                C1152310fz0 c1152310fz07 = c1152310fz02;
                                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                                C1152310fz0 c1152310fz08 = c1152310fz02;
                                                c1152310fz07.LIZIZ(0, (int) (jCurrentTimeMillis2 - c1152310fz08.e), c1152310fz08.f);
                                            }
                                        }
                                    });
                                }
                            } else {
                                C1152310fz0 c1152310fz03 = c1152310fz0;
                                XBridgeMethod.Callback callback2 = c1152310fz03.h;
                                if (callback2 != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("message", "Exception when onReceiveJsEvent, the BulletView is unaccessable");
                                    XCoreBridgeMethod.onFailure$default(c1152310fz03, callback2, 0, null, linkedHashMap, 4, null);
                                }
                            }
                            c1152310fz0.LIZJ();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.bri.ScreenshotFeViewMethod$eventSubscriber$1$onReceiveJsEvent$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Exception when handle event : ");
                            sb.append(e);
                            campaignLogger.e("ScreenshotFeViewMethod_V2", StringBuilderCache.release(sb));
                            C1152310fz0 c1152310fz04 = c1152310fz0;
                            XBridgeMethod.Callback callback3 = c1152310fz04.h;
                            if (callback3 != null) {
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Exception when save bit map : ");
                                sb2.append(e);
                                linkedHashMap2.put("message", StringBuilderCache.release(sb2));
                                XCoreBridgeMethod.onFailure$default(c1152310fz04, callback3, 0, null, linkedHashMap2, 4, null);
                            }
                            C1152310fz0 c1152310fz05 = c1152310fz0;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C1152310fz0 c1152310fz06 = c1152310fz0;
                            c1152310fz05.LIZIZ(0, (int) (jCurrentTimeMillis - c1152310fz06.e), c1152310fz06.f);
                        }
                    }
                });
            }
        };
        this.j = new ByteXGenericLifecycleObserver() { // from class: X.0L6P
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                QmiHandler.removeCallbacksAndMessages2(this.a.l, null);
                this.a.LIZJ();
                CampaignLogger.INSTANCE.d("ScreenshotFeViewMethod_V2", "called in onDestroy, ready to release resource");
            }
        };
        this.k = new Runnable() { // from class: X.0L6N
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CampaignLogger.INSTANCE.d("ScreenshotFeViewMethod_V2", "timeout, send fail to server and release resource");
                C1152310fz0 c1152310fz0 = this.a;
                XBridgeMethod.Callback callback = c1152310fz0.h;
                if (callback != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("status_code", -1002);
                    linkedHashMap.put("message", "请稍后重试");
                    XCoreBridgeMethod.onFailure$default(c1152310fz0, callback, 0, null, linkedHashMap, 4, null);
                }
                C1152310fz0 c1152310fz02 = this.a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1152310fz0 c1152310fz03 = this.a;
                c1152310fz02.LIZIZ(-2, (int) (jCurrentTimeMillis - c1152310fz03.e), c1152310fz03.f);
                this.a.LIZJ();
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ScreenshotFeViewMethod_<init>_timeoutHandler");
        this.l = transmitHandler;
    }

    public final void LIZJ() {
        BulletContainerView bulletContainerView;
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View rootView;
        ViewGroup viewGroup;
        CampaignLogger.INSTANCE.d("ScreenshotFeViewMethod_V2", "call release resource");
        WeakReference<BulletContainerView> weakReference = this.b;
        if (weakReference != null && (bulletContainerView = weakReference.get()) != null) {
            Context context = bulletContainerView.getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (rootView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.content)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, bulletContainerView);
            }
        }
        EventCenter.unregisterJsEventSubscriber("shareImageLoadSuccess", this.i);
        this.g = false;
        QmiHandler.removeCallbacksAndMessages2(this.l, null);
        this.b = null;
        this.h = null;
    }

    public final void LIZIZ(int i, int i2, String str) {
        HashMap map = new HashMap();
        map.put("code", String.valueOf(i));
        map.put("cost", String.valueOf(i2));
        map.put("schema", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("screen_shot_fe_view_result", map, "com.ss.android.ugc.aweme.campaign_impl.bridges.ScreenshotFeViewMethod", "com.ss.android.ugc.aweme.campaign_impl.bridges.ScreenshotFeViewMethod", "mobCurrentState", "(IILjava/lang/String;)V", "0");
    }

    public final Bitmap LIZ(int i, int i2, View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success draw the view on a bitmap with width ");
        sb.append(i);
        sb.append(" and height ");
        sb.append(i2);
        campaignLogger.d("ScreenshotFeViewMethod_V2", StringBuilderCache.release(sb));
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Object objCreateFailure;
        String strOptString;
        int intValue;
        WeakReference<BulletContainerView> weakReference;
        Uri uri;
        Bundle bundle;
        WeakReference<BulletContainerView> weakReference2;
        BulletContainerView bulletContainerView;
        ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL;
        BulletContainerView bulletContainerViewLIZJ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        C20710515uG.LIZ(this.a);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            CampaignLogger.INSTANCE.d("ScreenshotFeViewMethod_V2", "the activity is null ,return");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("message", "the activity is null");
            XCoreBridgeMethod.onFailure$default(this, callback, 0, null, linkedHashMap, 4, null);
            return;
        }
        this.e = System.currentTimeMillis();
        try {
            CampaignLogger.INSTANCE.d("ScreenshotFeViewMethod_V2", "start handle the task");
            QmiHandler.removeCallbacksAndMessages2(this.l, null);
            if (!this.g) {
                EventCenter.registerJsEventSubscriber("shareImageLoadSuccess", this.i);
                this.g = true;
            }
            HashMap<String, Object> mapLIZ = C1150860fwf.LIZ(params, "raw_data");
            if (mapLIZ == null) {
                mapLIZ = new HashMap<>();
            }
            strOptString = XCollectionsKt.optString(params, "schema", "");
            XBaseParamModel.Companion companion = XBaseParamModel.Companion;
            intValue = companion.getIntValue(params, "time_out", 5);
            this.c = companion.getIntValue(params, "height", this.c);
            this.d = companion.getIntValue(params, "width", this.d);
            String strLIZ = C602102Gi.LIZ(strOptString);
            ILuckyBaseService iLuckyBaseServiceLIZ = C1157360g79.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("snssdk");
            sb.append(AppContextManager.INSTANCE.getAppId());
            if (iLuckyBaseServiceLIZ.isLuckySchema(strLIZ, StringBuilderCache.release(sb)) && (iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL()) != null && (bulletContainerViewLIZJ = iLuckyDogServiceProviderLJIILJJIL.LIZJ(currentActivity)) != null) {
                weakReference = new WeakReference<>(bulletContainerViewLIZJ);
            } else {
                weakReference = new WeakReference<>(new BulletContainerView(currentActivity, null, 0));
            }
            this.b = weakReference;
            this.f = strLIZ;
            uri = Uri.parse(strLIZ);
            bundle = new Bundle();
            bundle.putString("initial_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mapLIZ)));
            SchemaConfig schemaConfig = new SchemaConfig();
            schemaConfig.addInterceptor(new PackagesInterceptor(CollectionsKt__CollectionsJVMKt.listOf("campaign")));
            schemaConfig.addInterceptor(new BundleInterceptor(bundle));
            SchemaService companion2 = SchemaService.Companion.getInstance();
            Intrinsics.checkNotNull(uri);
            companion2.bindConfig(uri, schemaConfig);
            weakReference2 = this.b;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.bri.scr60", "h", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (weakReference2 != null && (bulletContainerView = weakReference2.get()) != null) {
            bulletContainerView.setClickable(false);
            bulletContainerView.setFocusable(false);
            bulletContainerView.loadUri(uri, bundle, null);
            bulletContainerView.setAlpha(0.0f);
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(currentActivity.getWindow()).getRootView(), R.id.content)).addView(bulletContainerView);
            if (currentActivity instanceof FragmentActivity) {
                ((FragmentActivity) currentActivity).getLifecycle().addObserver(this.j);
            }
            this.h = callback;
            objCreateFailure = Boolean.valueOf(this.l.postDelayed(this.k, intValue * 1000));
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Exception when call handle ");
                sb2.append(callback);
                linkedHashMap2.put("message", StringBuilderCache.release(sb2));
                XCoreBridgeMethod.onFailure$default(this, callback, 0, null, linkedHashMap2, 4, null);
                LIZIZ(0, (int) (System.currentTimeMillis() - this.e), this.f);
                return;
            }
            return;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("message", "Exception when get a BulletView");
        XCoreBridgeMethod.onFailure$default(this, callback, 0, null, linkedHashMap3, 4, null);
        LIZIZ(0, (int) (System.currentTimeMillis() - this.e), strOptString);
        LIZJ();
        this.h = null;
    }
}

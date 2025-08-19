package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.xbridge.BridgeScheduleStrategy;
import com.bytedance.ug.sdk.luckydog.service.ISaveBitmapCallBack;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1152320fz1 extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "luckydogScreenShot";
    public final Context b;
    public WeakReference<BulletContainerView> c;
    public int d;
    public int e;
    public long f;
    public String g;
    public String h;
    public int i;
    public final String j;
    public final String k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public XBridgeMethod.Callback f2958m;
    public final C1152360fz5 n;
    public final C1152350fz4 o;
    public final RunnableC1152340fz3 p;
    public final TransmitHandler q;

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
    public final boolean canRunInBackground() {
        List<String> listLIZ;
        C541650L6a strategySettings = BridgeScheduleStrategy.INSTANCE.getStrategySettings();
        if (strategySettings != null && (listLIZ = strategySettings.LIZ()) != null) {
            return listLIZ.contains(this.a);
        }
        return super.canRunInBackground();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0fz3] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0fz4] */
    public C1152320fz1() {
        Context appContext = LuckyCatConfigManager.getInstance().getAppContext();
        this.b = appContext;
        this.d = DeviceUtils.getScreenHeight(appContext);
        this.e = DeviceUtils.getScreenWidth(appContext);
        this.g = "";
        this.i = 1;
        this.j = "jpg";
        this.k = "png";
        this.n = new C1152360fz5(this);
        this.o = new ByteXGenericLifecycleObserver() { // from class: X.0fz4
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                QmiHandler.removeCallbacksAndMessages2(this.a.q, null);
                this.a.LIZLLL();
                this.a.f2958m = null;
            }
        };
        this.p = new Runnable() { // from class: X.0fz3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1152320fz1 c1152320fz1 = this.a;
                XBridgeMethod.Callback callback = c1152320fz1.f2958m;
                if (callback != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("status_code", -1002);
                    linkedHashMap.put("message", "请稍后重试");
                    XCoreBridgeMethod.onFailure$default(c1152320fz1, callback, 0, null, linkedHashMap, 4, null);
                }
                C1152320fz1 c1152320fz12 = this.a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1152320fz1 c1152320fz13 = this.a;
                c1152320fz12.LIZJ(-2, (int) (jCurrentTimeMillis - c1152320fz13.f), c1152320fz13.g);
                this.a.LIZLLL();
                this.a.f2958m = null;
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyDogScreenshotFeViewXBridge_<init>_timeoutHandler");
        this.q = transmitHandler;
    }

    public final void LIZLLL() {
        BulletContainerView bulletContainerView;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View rootView;
        ViewGroup viewGroup;
        WeakReference<BulletContainerView> weakReference = this.c;
        if (weakReference != null && (bulletContainerView = weakReference.get()) != null) {
            Context context = bulletContainerView.getContext();
            if (!(context instanceof Activity)) {
                context = null;
            }
            Activity activity = (Activity) context;
            if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (rootView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.content)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, bulletContainerView);
            }
        }
        EventCenter.unregisterJsEventSubscriber("shareImageLoadSuccess", this.n);
        this.l = false;
        QmiHandler.removeCallbacksAndMessages2(this.q, null);
        this.c = null;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod
    public final <T> T provideContext(Class<T> cls) {
        ContextProviderFactory contextProviderFactory;
        T t2;
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (t2 = (T) contextProviderFactory.provideInstance(cls)) != null) {
            return t2;
        }
        XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
        if (contextProviderFactory3 != null) {
            return (T) contextProviderFactory3.provideInstance(cls);
        }
        return null;
    }

    public final void LJ(final Bitmap bitmap) {
        final Bitmap.CompressFormat compressFormat;
        if (TextUtils.isEmpty(this.h)) {
            LJFF(0, bitmap, "", "", true);
            return;
        }
        final String str = this.h;
        if (str == null) {
            Intrinsics.throwNpe();
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            LJFF(0, bitmap, "", "unSupported fileName format", false);
            return;
        }
        Object obj = listSplit$default.get(1);
        if (Intrinsics.areEqual(obj, this.j)) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        } else {
            if (Intrinsics.areEqual(obj, this.k)) {
                compressFormat = Bitmap.CompressFormat.PNG;
            }
            LJFF(0, bitmap, "", "unSupported image format", false);
        }
        if (compressFormat != null) {
            RunnableC436420GxB.LIZ(new Runnable() { // from class: X.0HM9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    File file;
                    FileOutputStream fileOutputStream;
                    FileOutputStream fileOutputStream2 = null;
                    try {
                        try {
                            try {
                                Context context = this.a.b;
                                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                                File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "lucky_screenshot");
                                if (!file2.exists()) {
                                    file2.mkdir();
                                }
                                file = new File(file2, str);
                                fileOutputStream = new FileOutputStream(file);
                            } catch (Exception e) {
                                e = e;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (fileOutputStream2 != null) {
                            }
                            throw th;
                        }
                        try {
                            bitmap.compress(compressFormat, 100, fileOutputStream);
                            fileOutputStream.flush();
                            C1152320fz1 c1152320fz1 = this.a;
                            String absolutePath = file.getAbsolutePath();
                            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "file.absolutePath");
                            c1152320fz1.LJFF(1, bitmap, absolutePath, "success", true);
                            fileOutputStream.close();
                        } catch (Exception e2) {
                            e = e2;
                            fileOutputStream2 = fileOutputStream;
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.LuckyDogScreenshotFeViewXBridge$saveBitmap$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            this.a.LJFF(0, bitmap, "", "create file fail", false);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStream2 = fileOutputStream;
                            try {
                                fileOutputStream2.close();
                                throw th;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.ug.sd.lu.con.js.xb.LuckyDogScreenshotFeViewXBridge$saveBitmap$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                throw th;
                            }
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.ug.sd.lu.con.js.xb.LuckyDogScreenshotFeViewXBridge$saveBitmap$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return;
        }
        LJFF(0, bitmap, "", "unSupported image format", false);
    }

    public final void LIZJ(int i, int i2, String str) {
        HashMap map = new HashMap();
        map.put("code", String.valueOf(i));
        map.put("cost", String.valueOf(i2));
        map.put("schema", str);
    }

    public final Bitmap LIZ(int i, int i2, View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("success draw the view on a bitmap with width ");
        sb.append(i);
        sb.append(" and height ");
        sb.append(i2);
        StringBuilderCache.release(sb);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.XReadableMap r22, com.bytedance.ies.xbridge.XBridgeMethod.Callback r23, com.bytedance.ies.xbridge.XBridgePlatformType r24) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1152320fz1.handle(com.bytedance.ies.xbridge.XReadableMap, com.bytedance.ies.xbridge.XBridgeMethod$Callback, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }

    public final void LJFF(final int i, Bitmap bitmap, final String str, final String str2, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filePath: ");
        sb.append(str);
        sb.append(", cacheMessage: ");
        sb.append(str2);
        sb.append(", cacheStatusCode: ");
        sb.append(i);
        sb.append(", isSaveImageSuccess: ");
        sb.append(z);
        C1160410gC4.LIZ("ScreenshotFeViewMethod", StringBuilderCache.release(sb));
        if (this.i == 0) {
            C1160410gC4.LIZ("ScreenshotFeViewMethod", "not permit save to ablum");
            LIZIZ(i, 1, str, str2, z, false, "success");
        } else {
            LuckyCatConfigManager.getInstance().cacheBitmapToAlbum(bitmap, "png", new ISaveBitmapCallBack() { // from class: X.0fz6
                @Override // com.bytedance.ug.sdk.luckydog.service.ISaveBitmapCallBack
                public final void onFail() {
                    this.LIZ.LIZIZ(i, 0, str, str2, z, false, "save bit map to local failed");
                }

                @Override // com.bytedance.ug.sdk.luckydog.service.ISaveBitmapCallBack
                public final void onNoPermission() {
                    this.LIZ.LIZIZ(i, -6, str, str2, z, false, "no album permissions");
                }

                @Override // com.bytedance.ug.sdk.luckydog.service.ISaveBitmapCallBack
                public final void onSuccess() {
                    this.LIZ.LIZIZ(i, 1, str, str2, z, true, "success");
                }
            });
        }
    }

    public final void LIZIZ(int i, int i2, String str, String str2, boolean z, boolean z2, String str3) {
        boolean z3 = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSaveImageSuccess: ");
        sb.append(z3);
        sb.append(", cacheMessage: ");
        sb.append(str2);
        sb.append(", ");
        sb.append("cacheStatusCode: ");
        sb.append(i);
        sb.append(", isSaveImageToAlbumSuccess: ");
        sb.append(z2);
        sb.append(", message: ");
        sb.append(str3);
        sb.append(", statusCode: ");
        sb.append(i2);
        C1160410gC4.LIZJ("ScreenshotFeViewMethod", StringBuilderCache.release(sb));
        if (this.i == 1) {
            if (z3 && z2) {
                z3 = true;
            } else {
                z3 = false;
            }
        }
        if (z3) {
            XBridgeMethod.Callback callback = this.f2958m;
            if (callback != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("status_code", Integer.valueOf(i2));
                linkedHashMap.put("message", str3);
                linkedHashMap.put("cache_status_code", Integer.valueOf(i));
                linkedHashMap.put("cache_message", str2);
                linkedHashMap.put("file_path", str);
                XCoreBridgeMethod.onSuccess$default(this, callback, linkedHashMap, null, 4, null);
            }
        } else {
            XBridgeMethod.Callback callback2 = this.f2958m;
            if (callback2 != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("status_code", Integer.valueOf(i2));
                linkedHashMap2.put("message", str3);
                linkedHashMap2.put("cache_status_code", Integer.valueOf(i));
                linkedHashMap2.put("cache_message", str2);
                linkedHashMap2.put("file_path", str);
                XCoreBridgeMethod.onFailure$default(this, callback2, 0, null, linkedHashMap2, 4, null);
            }
        }
        this.f2958m = null;
    }
}

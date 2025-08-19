package com.bytedance.android.annie.business.web;

import X.C1538060q1B;
import X.C1545090qCW;
import X.C1781420wLh;
import X.InterfaceC1545140qCb;
import Y.ACListenerS24S1300000_31;
import Y.ACListenerS3S0600000_31;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent;
import com.bytedance.android.annie.business.web.AnnieXLiveWebChromeClient;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.secure.WebViewPermissionKeva;
import com.bytedance.ies.bullet.service.base.web.IPermissionRequest;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDependV2;
import com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback;
import com.bytedance.sdk.xbridge.cn.runtime.depend.PermissionState;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class AnnieXLiveWebChromeClient extends BulletWebChromeClient {
    public final Context a;
    public final ContextProviderFactory b;
    public final CopyOnWriteArrayList<C1538060q1B> c;
    public C1781420wLh d;
    public WeakReference<AlertDialog> e;
    public WeakReference<AlertDialog> f;

    public static void LJIIIZ(GeolocationPermissions.Callback callback, String str, boolean z, boolean z2) {
        if (HeliosOptimize.shouldSkip(100012, callback)) {
            callback.invoke(str, z, z2);
            return;
        }
        Object[] objArr = {str, Boolean.valueOf(z), Boolean.valueOf(z2)};
        if (HeliosOptimize.shouldSkip(100012, callback, objArr)) {
            callback.invoke(str, z, z2);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
        extraInfo.setHashTokenValue(442198788);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        callback.invoke(str, z, z2);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        return super.getDefaultVideoPoster();
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        Activity activity;
        Object objProvideInstance = this.b.provideInstance(Context.class);
        if ((objProvideInstance instanceof AppCompatActivity) && (activity = (Activity) objProvideInstance) != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0qCX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AlertDialog alertDialog;
                    WeakReference<AlertDialog> weakReference = this.a.f;
                    if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
                        alertDialog.dismiss();
                    }
                }
            });
        }
        super.onGeolocationPermissionsHidePrompt();
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        super.onHideCustomView();
        Iterator<C1538060q1B> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJIILLIIL();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        Activity activity;
        Object objProvideInstance = this.b.provideInstance(Context.class);
        if ((objProvideInstance instanceof AppCompatActivity) && (activity = (Activity) objProvideInstance) != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0qCY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AlertDialog alertDialog;
                    WeakReference<AlertDialog> weakReference = this.a.e;
                    if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
                        alertDialog.dismiss();
                    }
                }
            });
        }
        super.onPermissionRequestCanceled(permissionRequest);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void openFileChooser(ValueCallback<Uri> uploadMsg) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        C1781420wLh c1781420wLh = this.d;
        if (c1781420wLh != null) {
            c1781420wLh.wV(new ALambdaS915S0100000_31(uploadMsg, (ValueCallback<Uri[]>) 20), null, false, false);
        }
    }

    public final List<String> LJIIJJI(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(obj, "android.webkit.resource.AUDIO_CAPTURE")) {
                arrayList.add("android.permission.RECORD_AUDIO");
            } else if (Intrinsics.areEqual(obj, "android.webkit.resource.VIDEO_CAPTURE")) {
                arrayList.add("android.permission.CAMERA");
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient
    public final void setWebKitViewService(IWebKitViewService iWebKitViewService) {
        FragmentActivity fragmentActivity;
        super.setWebKitViewService(iWebKitViewService);
        Object objProvideInstance = this.b.provideInstance(Context.class);
        if ((objProvideInstance instanceof AppCompatActivity) && (fragmentActivity = (FragmentActivity) objProvideInstance) != null) {
            C1781420wLh c1781420wLh = new C1781420wLh();
            Context context = this.a;
            Intrinsics.checkNotNullParameter(context, "context");
            c1781420wLh.c = context;
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(c1781420wLh, "web_view_upload_file");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            this.d = c1781420wLh;
            HybridLogger.INSTANCE.i("AnnieXLiveWebChromeClient", "========init upload file fragment========", null, null);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void onPermissionRequest(final IPermissionRequest iPermissionRequest) {
        final AppCompatActivity appCompatActivity;
        Object[] objArr = {iPermissionRequest};
        if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Lcom/bytedance/ies/bullet/service/base/web/IPermissionRequest;)V");
            extraInfo.setHashTokenValue(-945924194);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(102604, "com/bytedance/android/annie/business/web/AnnieXLiveWebChromeClient", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        if (iPermissionRequest != null) {
            final Uri origin = iPermissionRequest.getOrigin();
            if (origin == null) {
                iPermissionRequest.deny();
                return;
            }
            final ArrayList arrayList = new ArrayList();
            for (String str : iPermissionRequest.getResources()) {
                if (Intrinsics.areEqual(str, "android.webkit.resource.AUDIO_CAPTURE")) {
                    arrayList.add(str);
                } else if (Intrinsics.areEqual(str, "android.webkit.resource.VIDEO_CAPTURE")) {
                    arrayList.add(str);
                }
            }
            if (arrayList.isEmpty()) {
                iPermissionRequest.deny();
                return;
            }
            final ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String resource = (String) it.next();
                Lazy lazy = WebViewPermissionKeva.LIZ;
                Intrinsics.checkNotNullParameter(resource, "resource");
                String string = origin.toString();
                Intrinsics.checkNotNullExpressionValue(string, "origin.toString()");
                C1545090qCW c1545090qCWLIZIZ = WebViewPermissionKeva.LIZIZ(string, resource);
                if (c1545090qCWLIZIZ == null) {
                    arrayList2.add(resource);
                } else if (c1545090qCWLIZIZ.LIZ) {
                    arrayList3.add(resource);
                } else {
                    arrayList4.add(resource);
                }
            }
            if (!arrayList4.isEmpty()) {
                iPermissionRequest.deny();
                return;
            }
            Object objProvideInstance = this.b.provideInstance(Context.class);
            if ((objProvideInstance instanceof AppCompatActivity) && (appCompatActivity = (AppCompatActivity) objProvideInstance) != null) {
                if (arrayList3.size() == arrayList.size()) {
                    LJII(appCompatActivity, arrayList, iPermissionRequest);
                    return;
                }
                TimonTransmit.android_app_Activity_runOnUiThread(appCompatActivity, new Runnable() { // from class: X.0qCQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Pair pair;
                        AlertDialog alertDialog;
                        WeakReference<AlertDialog> weakReference = this.e;
                        if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
                            alertDialog.dismiss();
                        }
                        AlertDialog.Builder builder = new AlertDialog.Builder(appCompatActivity);
                        AnnieXLiveWebChromeClient annieXLiveWebChromeClient = this;
                        Uri uri = origin;
                        List<String> list = arrayList2;
                        annieXLiveWebChromeClient.getClass();
                        String string2 = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "origin.toString()");
                        if (list.size() == 1 && list.contains("android.webkit.resource.AUDIO_CAPTURE")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("是否允许 ");
                            sb.append(string2);
                            sb.append(" 访问你当前设备的麦克风?");
                            pair = new Pair("麦克风授权", StringBuilderCache.release(sb));
                        } else if (list.size() == 1 && list.contains("android.webkit.resource.VIDEO_CAPTURE")) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("是否允许 ");
                            sb2.append(string2);
                            sb2.append(" 访问你当前设备的摄像头?");
                            pair = new Pair("摄像头授权", StringBuilderCache.release(sb2));
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("是否允许 ");
                            sb3.append(string2);
                            sb3.append(" 访问你当前设备的摄像头和麦克风?");
                            pair = new Pair("麦克风和摄像头授权", StringBuilderCache.release(sb3));
                        }
                        String str2 = (String) pair.getFirst();
                        String str3 = (String) pair.getSecond();
                        builder.setTitle(str2);
                        builder.setMessage(str3);
                        Uri uri2 = origin;
                        List<String> list2 = arrayList2;
                        ACListenerS3S0600000_31 aCListenerS3S0600000_31 = new ACListenerS3S0600000_31(uri2, appCompatActivity, this, iPermissionRequest, list2, arrayList, 0);
                        builder.setNegativeButton(R.string.__res_0x7f1166b4, aCListenerS3S0600000_31);
                        builder.setPositiveButton(R.string.__res_0x7f1166b3, aCListenerS3S0600000_31);
                        builder.setNeutralButton(R.string.__res_0x7f1166b5, aCListenerS3S0600000_31);
                        builder.setCancelable(false);
                        this.e = new WeakReference<>(GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder));
                    }
                });
            }
        }
        super.onPermissionRequest(iPermissionRequest);
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        Iterator<C1538060q1B> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJIJ(webView, i);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        Iterator<C1538060q1B> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJIL(str);
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
        Iterator<C1538060q1B> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJJI(view, customViewCallback);
        }
    }

    public AnnieXLiveWebChromeClient(Context mContext, ContextProviderFactory providerFactory) {
        AnnieXLiveHybridComponent annieXLiveHybridComponent;
        CopyOnWriteArrayList<C1538060q1B> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.a = mContext;
        this.b = providerFactory;
        Object objProvideInstance = providerFactory.provideInstance(IHybridComponent.class);
        this.c = (!(objProvideInstance instanceof AnnieXLiveHybridComponent) || (annieXLiveHybridComponent = (AnnieXLiveHybridComponent) objProvideInstance) == null || (copyOnWriteArrayList = annieXLiveHybridComponent.p) == null) ? new CopyOnWriteArrayList<>() : copyOnWriteArrayList;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
        Object[] objArr = {str, callback};
        if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
            extraInfo.setHashTokenValue(-1058310502);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100003, "com/bytedance/android/annie/business/web/AnnieXLiveWebChromeClient", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            LJIIJ(str, callback);
        } else {
            WebLancet.reportMonitor(str);
            LJIIJ(str, callback);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
        C1781420wLh c1781420wLh = this.d;
        if (c1781420wLh != null) {
            c1781420wLh.wV(new ALambdaS915S0100000_31(uploadMsg, (ValueCallback<Uri[]>) 21), null, false, false);
        }
    }

    public final void LJIIJ(final String str, final GeolocationPermissions.Callback callback) {
        final AppCompatActivity appCompatActivity;
        if (str != null && str.length() != 0 && callback != null) {
            Object objProvideInstance = this.b.provideInstance(Context.class);
            if ((objProvideInstance instanceof AppCompatActivity) && (appCompatActivity = (AppCompatActivity) objProvideInstance) != null) {
                C1545090qCW c1545090qCWLIZIZ = WebViewPermissionKeva.LIZIZ(str, "location");
                if (c1545090qCWLIZIZ == null) {
                    TimonTransmit.android_app_Activity_runOnUiThread(appCompatActivity, new Runnable() { // from class: X.0qCR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AlertDialog alertDialog;
                            WeakReference<AlertDialog> weakReference = this.f;
                            if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
                                alertDialog.dismiss();
                            }
                            AlertDialog.Builder builder = new AlertDialog.Builder(appCompatActivity);
                            builder.setTitle(R.string.__res_0x7f1135f6);
                            builder.setMessage(appCompatActivity.getString(R.string.__res_0x7f1135f5, str));
                            ACListenerS24S1300000_31 aCListenerS24S1300000_31 = new ACListenerS24S1300000_31(callback, appCompatActivity, this, str, 0);
                            builder.setNegativeButton(R.string.__res_0x7f1166b4, aCListenerS24S1300000_31);
                            builder.setPositiveButton(R.string.__res_0x7f1166b3, aCListenerS24S1300000_31);
                            builder.setNeutralButton(R.string.__res_0x7f1166b5, aCListenerS24S1300000_31);
                            builder.setCancelable(false);
                            this.f = new WeakReference<>(GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(builder));
                        }
                    });
                    return;
                }
                if (c1545090qCWLIZIZ.LIZ) {
                    LJIIIIZZ(appCompatActivity, callback, str, c1545090qCWLIZIZ.LIZIZ);
                    return;
                }
                if (!HeliosOptimize.shouldSkip(100012, callback)) {
                    Object[] objArr = {str, Boolean.FALSE, Boolean.TRUE};
                    if (!HeliosOptimize.shouldSkip(100012, callback, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
                        extraInfo.setHashTokenValue(898422702);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                callback.invoke(str, false, true);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, InterfaceC1545140qCb interfaceC1545140qCb) {
        C1781420wLh c1781420wLh;
        if (interfaceC1545140qCb != null && (c1781420wLh = this.d) != null) {
            c1781420wLh.wV(new ALambdaS915S0100000_31(valueCallback, (ValueCallback<Uri[]>) 19), interfaceC1545140qCb.LIZIZ(), interfaceC1545140qCb.LIZ(), interfaceC1545140qCb.LIZJ());
            return true;
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType, String capture) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
        Intrinsics.checkNotNullParameter(capture, "capture");
        C1781420wLh c1781420wLh = this.d;
        if (c1781420wLh != null) {
            c1781420wLh.wV(new ALambdaS915S0100000_31(uploadMsg, (ValueCallback<Uri[]>) 22), null, true, false);
        }
    }

    public final void LJII(AppCompatActivity appCompatActivity, final List<String> list, final IPermissionRequest iPermissionRequest) {
        List<String> listLJIIJJI = LJIIJJI(list);
        if (!listLJIIJJI.isEmpty()) {
            Iterator<String> it = listLJIIJJI.iterator();
            while (it.hasNext()) {
                if (ContextCompat.checkSelfPermission(appCompatActivity, it.next()) != 0) {
                    XBaseRuntime.INSTANCE.getClass();
                    IHostPermissionDependV2 iHostPermissionDependV2 = XBaseRuntime.LJIILIIL;
                    if (iHostPermissionDependV2 == null) {
                        iPermissionRequest.deny();
                        return;
                    } else {
                        String[] strArr = (String[]) LJIIJJI(list).toArray(new String[0]);
                        iHostPermissionDependV2.requestPermissions(appCompatActivity, (String[]) Arrays.copyOf(strArr, strArr.length), new OnPermissionCallback() { // from class: X.0qCU
                            @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback
                            public final void onResult(boolean z, Map<String, ? extends PermissionState> result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                if (z) {
                                    iPermissionRequest.grant((String[]) list.toArray(new String[0]));
                                } else {
                                    iPermissionRequest.deny();
                                }
                            }
                        });
                        return;
                    }
                }
            }
        }
        iPermissionRequest.grant((String[]) list.toArray(new String[0]));
    }

    public final void LJIIIIZZ(AppCompatActivity appCompatActivity, final GeolocationPermissions.Callback callback, final String str, final boolean z) {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                if (ContextCompat.checkSelfPermission(appCompatActivity, (String) it.next()) != 0) {
                    XBaseRuntime.INSTANCE.getClass();
                    IHostPermissionDependV2 iHostPermissionDependV2 = XBaseRuntime.LJIILIIL;
                    if (iHostPermissionDependV2 == null) {
                        LJIIIZ(callback, str, false, false);
                        return;
                    } else {
                        String[] strArr = (String[]) listListOf.toArray(new String[0]);
                        iHostPermissionDependV2.requestPermissions(appCompatActivity, (String[]) Arrays.copyOf(strArr, strArr.length), new OnPermissionCallback() { // from class: X.0qCB
                            public static void LIZ(GeolocationPermissions.Callback callback2, String str2, boolean z2, boolean z3) {
                                if (HeliosOptimize.shouldSkip(100012, callback2)) {
                                    callback2.invoke(str2, z2, z3);
                                    return;
                                }
                                Object[] objArr = {str2, Boolean.valueOf(z2), Boolean.valueOf(z3)};
                                if (HeliosOptimize.shouldSkip(100012, callback2, objArr)) {
                                    callback2.invoke(str2, z2, z3);
                                    return;
                                }
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
                                extraInfo.setHashTokenValue(-1742540504);
                                extraInfo.psm = 0;
                                if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback2, objArr, "void", extraInfo).isIntercept()) {
                                    return;
                                }
                                callback2.invoke(str2, z2, z3);
                            }

                            @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.OnPermissionCallback
                            public final void onResult(boolean z2, Map<String, ? extends PermissionState> result) {
                                Intrinsics.checkNotNullParameter(result, "result");
                                if (z2) {
                                    LIZ(callback, str, true, z);
                                } else {
                                    LIZ(callback, str, false, false);
                                }
                            }
                        });
                        return;
                    }
                }
            }
        }
        LJIIIZ(callback, str, true, z);
    }
}

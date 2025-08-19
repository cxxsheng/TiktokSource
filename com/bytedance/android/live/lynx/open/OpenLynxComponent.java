package com.bytedance.android.live.lynx.open;

import X.C1486500og1;
import X.C1GXV;
import X.InterfaceC1426560n7L;
import android.text.TextUtils;
import com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.lynx.api.IOpenLynxComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class OpenLynxComponent implements IOpenLynxComponent {
    public static int LJII;
    public C1486500og1 LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public final LynxView LIZLLL;
    public final JsBridge2 LJ;
    public final HashMap<String, Object> LJFF;
    public InterfaceC1426560n7L LJI;

    @Override // X.InterfaceC1476370oPg
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1476370oPg
    public final LynxView getLynxView() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1476370oPg
    public final String getUrl() {
        return this.LIZJ;
    }

    public final class LiveLynxClient extends LynxViewClient {
        public final /* synthetic */ OpenLynxComponent a;

        @Override // com.lynx.tasm.LynxViewClient
        public final void onPageUpdate() {
        }

        @Override // com.lynx.tasm.LynxViewClient
        public final void onFirstScreen() {
            OpenLynxComponent openLynxComponent = this.a;
            C1486500og1 c1486500og1 = openLynxComponent.LIZ;
            if (c1486500og1 != null) {
                c1486500og1.LIZIZ(openLynxComponent.LIZLLL);
            }
        }

        @Override // com.lynx.tasm.LynxViewClient
        public final void onRuntimeReady() {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this.a, 567));
        }

        @Override // com.lynx.tasm.LynxViewClient
        public final void onLoadSuccess() {
            OpenLynxComponent openLynxComponent = this.a;
            C1486500og1 c1486500og1 = openLynxComponent.LIZ;
            if (c1486500og1 != null) {
                c1486500og1.LIZLLL(openLynxComponent.LIZLLL);
            }
            this.a.getClass();
        }

        @Override // com.lynx.tasm.LynxViewClient
        public final void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) {
            super.onFirstLoadPerfReady(lynxPerfMetric);
            this.a.getClass();
        }

        @Override // com.lynx.tasm.LynxViewClient
        public final void onReceivedError(String str) {
            OpenLynxComponent openLynxComponent = this.a;
            C1486500og1 c1486500og1 = openLynxComponent.LIZ;
            if (c1486500og1 != null) {
                c1486500og1.LJ(openLynxComponent.LIZLLL, str);
            }
        }

        @Override // com.lynx.tasm.LynxViewClient
        public final void onUpdatePerfReady(LynxPerfMetric lynxPerfMetric) {
            super.onUpdatePerfReady(lynxPerfMetric);
            this.a.getClass();
        }

        @Override // com.lynx.tasm.LynxViewClient
        public final void onLoadFailed(String str) {
            this.a.getClass();
            C1486500og1 c1486500og1 = this.a.LIZ;
            if (c1486500og1 != null) {
                c1486500og1.LIZ();
            }
            OpenLynxComponent openLynxComponent = this.a;
            C1486500og1 c1486500og12 = openLynxComponent.LIZ;
            if (c1486500og12 != null) {
                c1486500og12.LIZJ(openLynxComponent.LIZLLL);
            }
        }

        @Override // com.lynx.tasm.LynxViewClient
        public final void onPageStart(String str) {
            System.currentTimeMillis();
            OpenLynxComponent openLynxComponent = this.a;
            if (openLynxComponent.LIZ != null) {
                LynxView lynxView = openLynxComponent.LIZLLL;
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            }
        }

        @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
        public final String shouldRedirectImageUrl(String str) {
            boolean z;
            Object objCreateFailure;
            StringBuilder sb;
            boolean z2 = true;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            Object obj = "";
            if (z) {
                return "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("res:///");
            sb2.append(R.drawable.__res_0x7f08170d);
            if (Intrinsics.areEqual(str, StringBuilderCache.release(sb2))) {
                return str;
            }
            String str2 = this.a.LIZIZ;
            if (str2 != null && str2.length() != 0) {
                z2 = false;
            }
            if (z2) {
                return "";
            }
            if (!TextUtils.isEmpty(str)) {
                String absolutePath = null;
                if (StringsKt__StringsJVMKt.startsWith$default(str, "res://", false, 2, null)) {
                    String strSubstring = str.substring(6);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) this.a.LIZIZ, (CharSequence) "http", false, 2, (Object) null)) {
                        if (StringsKt__StringsJVMKt.startsWith$default(strSubstring, "/", false, 2, null)) {
                            sb = StringBuilderCache.get();
                            sb.append(this.a.LIZIZ);
                        } else {
                            sb = StringBuilderCache.get();
                            sb.append(this.a.LIZIZ);
                            sb.append('/');
                        }
                        sb.append(strSubstring);
                        return StringBuilderCache.release(sb);
                    }
                    OpenLynxComponent openLynxComponent = this.a;
                    try {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("file://");
                        File fileResolve = FilesKt__UtilsKt.resolve(new File(openLynxComponent.LIZIZ), strSubstring);
                        if (fileResolve != null) {
                            absolutePath = fileResolve.getAbsolutePath();
                        }
                        sb3.append(absolutePath);
                        objCreateFailure = StringBuilderCache.release(sb3);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.ly.ope1.ope71", "shored1imur", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    return (String) obj;
                }
            }
            return str;
        }

        public LiveLynxClient(OpenLynxComponent openLynxComponent, LynxView lynxView) {
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            this.a = openLynxComponent;
        }
    }

    @Override // X.InterfaceC1476370oPg
    public final void release() {
        this.LIZLLL.onEnterBackground();
        this.LIZLLL.destroy();
        this.LJ.release();
        this.LJFF.clear();
        this.LIZ = null;
    }

    @Override // X.InterfaceC1476370oPg
    public final void LIZIZ(LynxOpenPlugin.AnonymousClass1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }

    @Override // X.InterfaceC1474610oMq
    public final void LJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LJ.LJII(name);
    }

    @Override // X.InterfaceC1476370oPg
    public final void LIZLLL(Object valueObj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(valueObj, "valueObj");
        this.LJFF.put(key, valueObj);
    }

    @Override // X.InterfaceC1474610oMq
    public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LJ.LJ(name, provider);
    }

    @Override // X.InterfaceC1476370oPg
    public final <T> void sendJsEvent(String name, T data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        if (!this.LJ.LJFF) {
            this.LJ.LJI(name, data);
        }
    }

    @Override // X.InterfaceC1476370oPg
    public final void LIZ(String path, Map params, byte[] template) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!StringsKt__StringsKt.startsWith$default((CharSequence) path, '/', false, 2, (Object) null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('/');
            sb.append(path);
            path = StringBuilderCache.release(sb);
        }
        this.LIZJ = path;
        LIZLLL(path, "relative_url");
        C1GXV.LIZ.LIZ(this.LJFF, this.LIZLLL);
        this.LIZLLL.setGlobalProps((Map<String, Object>) params);
        this.LIZLLL.renderTemplateWithBaseUrl(template, params, this.LIZJ);
    }

    @Override // com.bytedance.android.live.lynx.api.IOpenLynxComponent
    public final void loadUrl(String path, String url, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZLLL(path, "relative_url");
        C1GXV.LIZ.LIZ(this.LJFF, this.LIZLLL);
        if (!StringsKt__StringsKt.startsWith$default((CharSequence) path, '/', false, 2, (Object) null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('/');
            sb.append(path);
            path = StringBuilderCache.release(sb);
        }
        this.LIZJ = path;
        this.LIZLLL.setGlobalProps(params);
        this.LIZLLL.renderTemplateUrl(url, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d6 A[Catch: all -> 0x01c7, TryCatch #0 {all -> 0x01c7, blocks: (B:7:0x00a3, B:9:0x00b5, B:10:0x00b8, B:12:0x00cc, B:17:0x00e1, B:19:0x00eb, B:20:0x00ef, B:30:0x011e, B:31:0x0120, B:35:0x0138, B:37:0x013e, B:39:0x0149, B:43:0x016a, B:47:0x0193, B:49:0x019e, B:51:0x01a6, B:52:0x01ab, B:53:0x01c1, B:48:0x0199, B:40:0x0154, B:42:0x015a, B:27:0x0115, B:28:0x0118, B:29:0x011b, B:16:0x00d6), top: B:61:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011b A[Catch: all -> 0x01c7, TryCatch #0 {all -> 0x01c7, blocks: (B:7:0x00a3, B:9:0x00b5, B:10:0x00b8, B:12:0x00cc, B:17:0x00e1, B:19:0x00eb, B:20:0x00ef, B:30:0x011e, B:31:0x0120, B:35:0x0138, B:37:0x013e, B:39:0x0149, B:43:0x016a, B:47:0x0193, B:49:0x019e, B:51:0x01a6, B:52:0x01ab, B:53:0x01c1, B:48:0x0199, B:40:0x0154, B:42:0x015a, B:27:0x0115, B:28:0x0118, B:29:0x011b, B:16:0x00d6), top: B:61:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0154 A[Catch: all -> 0x01c7, TryCatch #0 {all -> 0x01c7, blocks: (B:7:0x00a3, B:9:0x00b5, B:10:0x00b8, B:12:0x00cc, B:17:0x00e1, B:19:0x00eb, B:20:0x00ef, B:30:0x011e, B:31:0x0120, B:35:0x0138, B:37:0x013e, B:39:0x0149, B:43:0x016a, B:47:0x0193, B:49:0x019e, B:51:0x01a6, B:52:0x01ab, B:53:0x01c1, B:48:0x0199, B:40:0x0154, B:42:0x015a, B:27:0x0115, B:28:0x0118, B:29:0x011b, B:16:0x00d6), top: B:61:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x015a A[Catch: all -> 0x01c7, TryCatch #0 {all -> 0x01c7, blocks: (B:7:0x00a3, B:9:0x00b5, B:10:0x00b8, B:12:0x00cc, B:17:0x00e1, B:19:0x00eb, B:20:0x00ef, B:30:0x011e, B:31:0x0120, B:35:0x0138, B:37:0x013e, B:39:0x0149, B:43:0x016a, B:47:0x0193, B:49:0x019e, B:51:0x01a6, B:52:0x01ab, B:53:0x01c1, B:48:0x0199, B:40:0x0154, B:42:0x015a, B:27:0x0115, B:28:0x0118, B:29:0x011b, B:16:0x00d6), top: B:61:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0193 A[Catch: all -> 0x01c7, TRY_ENTER, TryCatch #0 {all -> 0x01c7, blocks: (B:7:0x00a3, B:9:0x00b5, B:10:0x00b8, B:12:0x00cc, B:17:0x00e1, B:19:0x00eb, B:20:0x00ef, B:30:0x011e, B:31:0x0120, B:35:0x0138, B:37:0x013e, B:39:0x0149, B:43:0x016a, B:47:0x0193, B:49:0x019e, B:51:0x01a6, B:52:0x01ab, B:53:0x01c1, B:48:0x0199, B:40:0x0154, B:42:0x015a, B:27:0x0115, B:28:0x0118, B:29:0x011b, B:16:0x00d6), top: B:61:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0199 A[Catch: all -> 0x01c7, TryCatch #0 {all -> 0x01c7, blocks: (B:7:0x00a3, B:9:0x00b5, B:10:0x00b8, B:12:0x00cc, B:17:0x00e1, B:19:0x00eb, B:20:0x00ef, B:30:0x011e, B:31:0x0120, B:35:0x0138, B:37:0x013e, B:39:0x0149, B:43:0x016a, B:47:0x0193, B:49:0x019e, B:51:0x01a6, B:52:0x01ab, B:53:0x01c1, B:48:0x0199, B:40:0x0154, B:42:0x015a, B:27:0x0115, B:28:0x0118, B:29:0x011b, B:16:0x00d6), top: B:61:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01a6 A[Catch: all -> 0x01c7, TryCatch #0 {all -> 0x01c7, blocks: (B:7:0x00a3, B:9:0x00b5, B:10:0x00b8, B:12:0x00cc, B:17:0x00e1, B:19:0x00eb, B:20:0x00ef, B:30:0x011e, B:31:0x0120, B:35:0x0138, B:37:0x013e, B:39:0x0149, B:43:0x016a, B:47:0x0193, B:49:0x019e, B:51:0x01a6, B:52:0x01ab, B:53:0x01c1, B:48:0x0199, B:40:0x0154, B:42:0x015a, B:27:0x0115, B:28:0x0118, B:29:0x011b, B:16:0x00d6), top: B:61:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01c1 A[Catch: all -> 0x01c7, TRY_LEAVE, TryCatch #0 {all -> 0x01c7, blocks: (B:7:0x00a3, B:9:0x00b5, B:10:0x00b8, B:12:0x00cc, B:17:0x00e1, B:19:0x00eb, B:20:0x00ef, B:30:0x011e, B:31:0x0120, B:35:0x0138, B:37:0x013e, B:39:0x0149, B:43:0x016a, B:47:0x0193, B:49:0x019e, B:51:0x01a6, B:52:0x01ab, B:53:0x01c1, B:48:0x0199, B:40:0x0154, B:42:0x015a, B:27:0x0115, B:28:0x0118, B:29:0x011b, B:16:0x00d6), top: B:61:0x00a3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public OpenLynxComponent(android.content.Context r12, java.lang.Integer r13, com.bytedance.android.live.browser.LynxThreadStrategy r14, X.C1486500og1 r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.lynx.open.OpenLynxComponent.<init>(android.content.Context, java.lang.Integer, com.bytedance.android.live.browser.LynxThreadStrategy, X.0og1, java.lang.String):void");
    }
}

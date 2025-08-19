package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.abs.SaveTemplateResultModel;
import com.bytedance.android.annie.card.ContainerInitialPropsManager;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E6C, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E6C extends AbstractC1411250mie<C1E6F, SaveTemplateResultModel> {
    public static final List<String> u = CollectionsKt__CollectionsJVMKt.listOf("webcast_lynxview");
    public static final List<String> v = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{".png", ".jpg", ".jpeg", ".webp"});
    public final IHybridComponent a;
    public final IInnerHybridFragment b;
    public final double c;
    public double d;
    public boolean e;
    public int f;
    public int g;
    public String h;
    public Bitmap.CompressFormat i;
    public int j;
    public HybridCard k;
    public WeakReference<Context> l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f4767m;
    public final C1E6I n;
    public volatile boolean o;
    public volatile boolean p;
    public final TransmitHandler q;
    public final C1E6G r;
    public final C1E6H s;

    /* renamed from: t, reason: collision with root package name */
    public final C1E6D f4768t;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        LJIIJJI();
    }

    public final void LJIIJJI() {
        Context context;
        C1484260ocP.LIZLLL("Annie_SaveTemplateMethod", "release resources begin", false);
        if (this.f4767m) {
            EventCenter.unregisterJsEventSubscriber("saveTemplateStart", this.s);
            this.f4767m = false;
        }
        QmiHandler.removeCallbacksAndMessages2(this.q, null);
        WeakReference<Context> weakReference = this.l;
        if (weakReference != null && (context = weakReference.get()) != null) {
            if ((context instanceof FragmentActivity) && this.o) {
                ((ComponentActivity) context).getLifecycle().removeObserver(this.n);
                this.o = false;
            }
            if ((context instanceof Activity) && this.k != null && this.p) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()).getRootView(), R.id.content), this.k);
                this.p = false;
            }
            WeakReference<Context> weakReference2 = this.l;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
        }
        this.l = null;
        HybridCard hybridCard = this.k;
        if (hybridCard != null) {
            hybridCard.close();
            hybridCard.release();
        }
        this.k = null;
        C1484260ocP.LIZLLL("Annie_SaveTemplateMethod", "release resources done", false);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1E6I] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.1E6G] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1E6H] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1E6D] */
    public C1E6C(IHybridComponent hybridComponent) {
        Intrinsics.checkNotNullParameter(hybridComponent, "hybridComponent");
        this.c = C1539540q3Z.LJI();
        this.d = C1539540q3Z.LJFF();
        this.f = 10000;
        this.g = 100;
        this.h = "";
        this.i = Bitmap.CompressFormat.PNG;
        this.j = 1073741824;
        this.n = new ByteXGenericLifecycleObserver() { // from class: X.1E6I
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.LJIIJJI();
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SaveTemplateMethod_<init>_timeoutHandler");
        this.q = transmitHandler;
        this.r = new Runnable() { // from class: X.1E6G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1E6C c1e6c = this.a;
                SaveTemplateResultModel saveTemplateResultModel = new SaveTemplateResultModel();
                saveTemplateResultModel.LIZ(SaveTemplateResultModel.Code.Timeout);
                saveTemplateResultModel.LIZJ("timeout");
                c1e6c.finishWithResult(saveTemplateResultModel);
                this.a.LJIIJJI();
            }
        };
        this.s = new JsEventSubscriber() { // from class: X.1E6H
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                C1E6C c1e6c = this.a;
                c1e6c.q.post(c1e6c.f4768t);
            }
        };
        this.f4768t = new Runnable() { // from class: X.1E6D
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Not initialized variable reg: 2, insn: 0x01d5: IGET (r3 I:X.1E6C) = (r2 I:X.1E6D) A[Catch: all -> 0x01f2] (LINE:459221) X.1E6D.a X.1E6C, block:B:74:0x01ca */
            /* JADX WARN: Not initialized variable reg: 2, insn: 0x01f3: IGET (r0 I:X.1E6C) = (r2 I:X.1E6D) (LINE:459251) X.1E6D.a X.1E6C, block:B:78:0x01f3 */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00d5 A[Catch: Exception -> 0x01c9, all -> 0x01f2, TryCatch #1 {Exception -> 0x01c9, blocks: (B:3:0x0002, B:5:0x0010, B:7:0x0016, B:9:0x0024, B:10:0x002f, B:12:0x0035, B:14:0x003d, B:16:0x004d, B:19:0x0054, B:21:0x005b, B:23:0x0061, B:25:0x0089, B:26:0x0094, B:29:0x00a1, B:31:0x00ae, B:33:0x00b2, B:35:0x00b8, B:37:0x00c4, B:38:0x00ca, B:40:0x00ce, B:44:0x00d7, B:43:0x00d5, B:45:0x00d9, B:47:0x00e1, B:50:0x00f7, B:60:0x0114, B:64:0x011f, B:66:0x015c, B:68:0x0169, B:55:0x0109, B:48:0x00e6, B:69:0x0173, B:70:0x01ab, B:71:0x01b5, B:72:0x01bf), top: B:80:0x0002, outer: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:53:0x0106 A[PHI: r0
              0x0106: PHI (r0v20 java.lang.Integer) = (r0v15 java.lang.Integer), (r0v30 java.lang.Integer) binds: [B:49:0x00f5, B:51:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:62:0x011c  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x011f A[Catch: Exception -> 0x01c9, all -> 0x01f2, TryCatch #1 {Exception -> 0x01c9, blocks: (B:3:0x0002, B:5:0x0010, B:7:0x0016, B:9:0x0024, B:10:0x002f, B:12:0x0035, B:14:0x003d, B:16:0x004d, B:19:0x0054, B:21:0x005b, B:23:0x0061, B:25:0x0089, B:26:0x0094, B:29:0x00a1, B:31:0x00ae, B:33:0x00b2, B:35:0x00b8, B:37:0x00c4, B:38:0x00ca, B:40:0x00ce, B:44:0x00d7, B:43:0x00d5, B:45:0x00d9, B:47:0x00e1, B:50:0x00f7, B:60:0x0114, B:64:0x011f, B:66:0x015c, B:68:0x0169, B:55:0x0109, B:48:0x00e6, B:69:0x0173, B:70:0x01ab, B:71:0x01b5, B:72:0x01bf), top: B:80:0x0002, outer: #0 }] */
            /* JADX WARN: Removed duplicated region for block: B:65:0x015a  */
            /* JADX WARN: Type inference failed for: r2v0, types: [X.1E6D] */
            /* JADX WARN: Type inference failed for: r2v1, types: [X.1E6D] */
            /* JADX WARN: Type inference failed for: r2v3, types: [X.1E6D] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 505
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1E6D.run():void");
            }
        };
        this.a = hybridComponent;
    }

    public static Uri LJIIIIZZ(C1E6F c1e6f) {
        Uri uri = Uri.parse(c1e6f.LJI());
        if (c1e6f.LIZJ() != null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            Lazy lazy = ContainerInitialPropsManager.LIZ;
            ((HashMap) ContainerInitialPropsManager.LIZ.getValue()).put(string, c1e6f.LIZJ());
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.appendQueryParameter("__initialProps_data_key", string);
            Uri uriBuild = builderBuildUpon.build();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BuildUri: ");
            sb.append(uriBuild);
            C1484260ocP.LIZLLL("Annie_SaveTemplateMethod", StringBuilderCache.release(sb), false);
            Intrinsics.checkNotNullExpressionValue(uriBuild, "uriBuilder.build().apply…ri: $this\")\n            }");
            return uriBuild;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BuildUri: ");
        sb2.append(uri);
        C1484260ocP.LIZLLL("Annie_SaveTemplateMethod", StringBuilderCache.release(sb2), false);
        Intrinsics.checkNotNullExpressionValue(uri, "uri");
        return uri;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1E6I] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.1E6G] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1E6H] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.1E6D] */
    public C1E6C(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.c = C1539540q3Z.LJI();
        this.d = C1539540q3Z.LJFF();
        this.f = 10000;
        this.g = 100;
        this.h = "";
        this.i = Bitmap.CompressFormat.PNG;
        this.j = 1073741824;
        this.n = new ByteXGenericLifecycleObserver() { // from class: X.1E6I
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.LJIIJJI();
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SaveTemplateMethod_<init>_timeoutHandler");
        this.q = transmitHandler;
        this.r = new Runnable() { // from class: X.1E6G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1E6C c1e6c = this.a;
                SaveTemplateResultModel saveTemplateResultModel = new SaveTemplateResultModel();
                saveTemplateResultModel.LIZ(SaveTemplateResultModel.Code.Timeout);
                saveTemplateResultModel.LIZJ("timeout");
                c1e6c.finishWithResult(saveTemplateResultModel);
                this.a.LJIIJJI();
            }
        };
        this.s = new JsEventSubscriber() { // from class: X.1E6H
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                C1E6C c1e6c = this.a;
                c1e6c.q.post(c1e6c.f4768t);
            }
        };
        this.f4768t = new Runnable() { // from class: X.1E6D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                /*
                    Method dump skipped, instructions count: 505
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1E6D.run():void");
            }
        };
        IHybridComponent iHybridComponent = (IHybridComponent) contextProviderFactory.provideInstance(IHybridComponent.class);
        if (iHybridComponent != null) {
            this.a = iHybridComponent;
        }
        IInnerHybridFragment iInnerHybridFragment = (IInnerHybridFragment) contextProviderFactory.provideInstance(IInnerHybridFragment.class);
        if (iInnerHybridFragment != null) {
            this.b = iInnerHybridFragment;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.C1E6F r12) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1E6C.LJIIIZ(X.1E6F):void");
    }

    public final void LJIIL(String str, SaveTemplateResultModel.Code code) {
        SaveTemplateResultModel saveTemplateResultModel = new SaveTemplateResultModel();
        if (code == null) {
            code = SaveTemplateResultModel.Code.Failed;
        }
        saveTemplateResultModel.LIZ(code);
        saveTemplateResultModel.LIZJ(str);
        finishWithResult(saveTemplateResultModel);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveTemplateFailCallback: ");
        sb.append(str);
        C1484260ocP.LIZIZ("Annie_SaveTemplateMethod", StringBuilderCache.release(sb), false);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Object objCreateFailure;
        Object objCreateFailure2;
        C1E6F model = (C1E6F) obj;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            LJIIIZ(model);
            C1484260ocP.LIZLLL("Annie_SaveTemplateMethod", "Parameters check done", false);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.br.met.sav12", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1484260ocP.LIZIZ("Annie_SaveTemplateMethod", "Parameters invalid", false);
            SaveTemplateResultModel saveTemplateResultModel = new SaveTemplateResultModel();
            saveTemplateResultModel.LIZJ(thM1869exceptionOrNullimpl.getMessage());
            saveTemplateResultModel.LIZ(SaveTemplateResultModel.Code.InvalidParam);
            finishWithResult(saveTemplateResultModel);
            return;
        }
        try {
            Context context2 = context.getContext();
            this.l = new WeakReference<>(context2);
            if (context2 instanceof FragmentActivity) {
                ((FragmentActivity) context2).getLifecycle().addObserver(this.n);
                this.o = true;
            }
            Context context3 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "context.context");
            Uri uriLJIIIIZZ = LJIIIIZZ(model);
            String bizKey = context.getBizKey();
            Intrinsics.checkNotNullExpressionValue(bizKey, "context.bizKey");
            HybridCard hybridCardLIZ = Annie.LJIIZILJ(context3, uriLJIIIIZZ, bizKey).LIZ();
            if (hybridCardLIZ != null) {
                hybridCardLIZ.setAlpha(0.0f);
                hybridCardLIZ.setClickable(false);
                hybridCardLIZ.setFocusable(false);
                hybridCardLIZ.setTranslationY(C1539540q3Z.LJFF());
                Context context4 = context.getContext();
                Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type android.app.Activity");
                ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context4).getWindow()).getRootView(), R.id.content)).addView(hybridCardLIZ);
                this.p = true;
                hybridCardLIZ.load(null, null);
                if (!this.f4767m) {
                    EventCenter.registerJsEventSubscriber("saveTemplateStart", this.s);
                    this.f4767m = true;
                }
                this.q.postDelayed(this.r, this.f);
            } else {
                hybridCardLIZ = null;
            }
            this.k = hybridCardLIZ;
            if (hybridCardLIZ == null) {
                C1484260ocP.LIZIZ("Annie_SaveTemplateMethod", "Invoke Annie.getHybridCreate failed", false);
                LJIIL("Invoke Annie.getHybridCreate failed", SaveTemplateResultModel.Code.Failed);
                LJIIJJI();
            }
            objCreateFailure2 = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ann.br.met.sav12", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 == null) {
            return;
        }
        C1484260ocP.LIZIZ("Annie_SaveTemplateMethod", "Invoke receive fail", false);
        LJIIL(thM1869exceptionOrNullimpl2.getMessage(), SaveTemplateResultModel.Code.Failed);
        LJIIJJI();
    }

    public final Bitmap LJIIJ(int i, int i2, View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, this.j), View.MeasureSpec.makeMeasureSpec(i2, this.j));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createBitmap measured, width: ");
        sb.append(view.getMeasuredWidth());
        sb.append(", height: ");
        sb.append(view.getMeasuredHeight());
        sb.append('.');
        C1484260ocP.LIZLLL("Annie_SaveTemplateMethod", StringBuilderCache.release(sb), false);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(v.width, v.… Bitmap.Config.ARGB_8888)");
        view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}

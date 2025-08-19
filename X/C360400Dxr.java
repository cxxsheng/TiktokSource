package X;

import android.graphics.Rect;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360400Dxr {
    public static final C360400Dxr LIZ = new C360400Dxr();
    public static final C346400DbH LIZIZ = new C346400DbH();
    public static final HandlerC361090Dyy LIZJ;

    static {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0Dyy
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                Intrinsics.checkNotNullParameter(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "looper");
            }

            public final void LJI(Message msg) {
                String message;
                Intrinsics.checkNotNullParameter(msg, "msg");
                try {
                    super.handleMessage(msg);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.ut.car19", "com_bytedance_android_shopping_new_cart_utils_CartHandler_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                    C360400Dxr c360400Dxr = C360400Dxr.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(e.getMessage());
                    sb.append(", ");
                    Throwable cause = e.getCause();
                    if (cause != null) {
                        message = cause.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    sb.append(", ");
                    sb.append(e.getClass().getName());
                    C360400Dxr.LJIIIIZZ("CartHandler error", StringBuilderCache.release(sb), null, MapsKt__MapsKt.emptyMap());
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "CartCommonUtils_<clinit>_mainDispatcher");
        LIZJ = (HandlerC361090Dyy) transmitHandler;
        new Rect();
    }

    public static void LJFF(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (ECSettingKeys.INSTANCE.getYATA_CART_OPT_ENSURE_UI_THREAD_LOGIC()) {
            if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                action.run();
                return;
            } else {
                LIZJ.post(action);
                return;
            }
        }
        LIZJ.post(action);
    }

    public final void LIZLLL(Runnable task, String errorType) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(task, "task");
        LIZJ(null, errorType, task, null);
    }

    @Deprecated(message = "会内存泄露，不要用了")
    public static void LJ(long j, Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (ECSettingKeys.INSTANCE.getYATA_CART_OPT_ENSURE_UI_THREAD_LOGIC()) {
            if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) && j == 0) {
                action.run();
                return;
            } else {
                LIZJ.postDelayed(action, j);
                return;
            }
        }
        LIZJ.postDelayed(action, j);
    }

    public static void LIZIZ(String result, String newSourceType) {
        Map extra = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(newSourceType, "newSourceType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C346400DbH c346400DbH = LIZIZ;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("operate_type", "write"), TuplesKt.to("result", result), TuplesKt.to("new_source_type", newSourceType), TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"));
        mapMutableMapOf.putAll(extra);
        c346400DbH.LIZ("cart_cache_operate", null, null, mapMutableMapOf);
    }

    public static void LIZ(String result, String renderNewSourceType, String cachedNewSourceType) {
        Map extra = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(renderNewSourceType, "renderNewSourceType");
        Intrinsics.checkNotNullParameter(cachedNewSourceType, "cachedNewSourceType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C346400DbH c346400DbH = LIZIZ;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("operate_type", "read"), TuplesKt.to("result", result), TuplesKt.to("reader_new_source_type", renderNewSourceType), TuplesKt.to("cached_new_source_type", cachedNewSourceType), TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI"));
        mapMutableMapOf.putAll(extra);
        c346400DbH.LIZ("cart_cache_operate", null, null, mapMutableMapOf);
    }

    public static void LIZJ(CartViewModel cartViewModel, String errorType, Runnable task, Runnable runnable) {
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(task, "task");
        try {
            task.run();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.new7.ut.car15", "car1rucat1", "java/lang/Throwable", ProfileManager.VERSION);
            if (runnable != null) {
                runnable.run();
            }
            if (cartViewModel != null) {
                LJI(cartViewModel, errorType, th.getMessage(), MapsKt__MapsKt.emptyMap());
                return;
            }
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            LJIIIIZZ(errorType, message, null, MapsKt__MapsKt.emptyMap());
        }
    }

    public static void LJI(CartViewModel cartVM, String str, String str2, Map params) {
        Intrinsics.checkNotNullParameter(cartVM, "cartVM");
        Intrinsics.checkNotNullParameter(params, "params");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(PushMessageHelper.ERROR_TYPE, str), TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, str2));
        mapMutableMapOf.putAll(params);
        cartVM.Zk1("yata_cart_monitor", null, mapMutableMapOf);
    }

    public static void LJIIIIZZ(String str, String errorMessage, PageFinder pageFinder, Map extra) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C346400DbH c346400DbH = LIZIZ;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(PushMessageHelper.ERROR_TYPE, str), TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, errorMessage));
        mapMutableMapOf.putAll(extra);
        c346400DbH.LIZ("yata_cart_monitor", null, pageFinder, mapMutableMapOf);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0016  */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0DzL] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(android.view.View r2, java.lang.String r3, final java.lang.String r4, final boolean r5) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r3.hashCode()
            switch(r0) {
                case -1377687758: goto L25;
                case 3556653: goto L30;
                case 100313435: goto L3b;
                case 100358090: goto L46;
                default: goto L16;
            }
        L16:
            r0 = 0
        L17:
            X.0DzL r1 = new X.0DzL
            r1.<init>()
            X.0Dxt r0 = new X.0Dxt
            r0.<init>()
            androidx.core.view.ViewCompat.setAccessibilityDelegate(r2, r0)
            return
        L25:
            java.lang.String r0 = "button"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L16
            java.lang.String r0 = "android.widget.Button"
            goto L17
        L30:
            java.lang.String r0 = "text"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L16
            java.lang.String r0 = "android.widget.TextView"
            goto L17
        L3b:
            java.lang.String r0 = "image"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L16
            java.lang.String r0 = "android.widget.ImageView"
            goto L17
        L46:
            java.lang.String r0 = "input"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L16
            java.lang.String r0 = "android.widget.EditText"
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C360400Dxr.LJII(android.view.View, java.lang.String, java.lang.String, boolean):void");
    }
}

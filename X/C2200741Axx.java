package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.sdk.profile.OrderStatusCode;
import com.ss.android.ugc.aweme.commercialize.model.OrderMessage;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Axx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200741Axx implements InterfaceC2200691Axs, WeakHandler.IHandler {
    public final InterfaceC2200781Ay1 a;
    public OrderMessage b;
    public OrderMessage c;
    public OrderMessage d;
    public final WeakHandler e;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // X.InterfaceC2200691Axs
    public final void LIZIZ() {
        LIZ();
    }

    @Override // X.InterfaceC2200691Axs
    public final void LIZ() {
        OrderMessage orderMessage = this.b;
        if (orderMessage != null) {
            InterfaceC2200781Ay1 interfaceC2200781Ay1 = this.a;
            Intrinsics.checkNotNull(orderMessage);
            interfaceC2200781Ay1.LIZIZ(orderMessage);
        }
    }

    @Override // X.InterfaceC2200691Axs
    public final void LIZJ() {
        OrderMessage orderMessage = this.b;
        if (orderMessage != null) {
            OrderMessage orderMessage2 = new OrderMessage();
            orderMessage2.setToastContent(orderMessage.getToastContent());
            orderMessage2.setUpdateime(orderMessage.getUpdateime());
            OrderStatusCode orderStatusCode = OrderStatusCode.HIDE;
            orderMessage2.setStatusCode(Integer.valueOf(orderStatusCode.ordinal()));
            this.b = orderMessage2;
            InterfaceC2200781Ay1 interfaceC2200781Ay1 = this.a;
            Intrinsics.checkNotNull(orderMessage2);
            interfaceC2200781Ay1.LIZIZ(orderMessage2);
            OrderMessage orderMessage3 = this.d;
            if (orderMessage3 != null) {
                orderMessage3.setStatusCode(Integer.valueOf(orderStatusCode.ordinal()));
                OrderMessage orderMessage4 = this.d;
                Intrinsics.checkNotNull(orderMessage4);
                C08CN.LIZ("latest_logistics_message", orderMessage4);
            }
        }
    }

    public C2200741Axx(C2200681Axr listener) {
        boolean z;
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "OrderLogisticsDelegateV1_<init>_msgHandler");
        WeakHandler weakHandler2 = weakHandler;
        this.e = weakHandler2;
        this.c = LIZLLL("latest_order_message");
        this.d = LIZLLL("latest_logistics_message");
        OrderMessage orderMessage = this.b;
        orderMessage = orderMessage == null ? new OrderMessage() : orderMessage;
        this.b = orderMessage;
        OrderMessage orderMessage2 = this.c;
        if (orderMessage2 != null) {
            Intrinsics.checkNotNull(orderMessage2);
            C2200751Axy.LIZIZ(orderMessage, orderMessage2);
            z = true;
        } else {
            z = false;
        }
        OrderMessage orderMessage3 = this.d;
        if (orderMessage3 != null) {
            OrderMessage orderMessage4 = this.b;
            if (orderMessage4 != null) {
                Intrinsics.checkNotNull(orderMessage3);
                orderMessage4.setStatusCode(orderMessage3.getStatusCode());
            }
        } else if (!z) {
            return;
        }
        final OrderMessage orderMessage5 = this.b;
        if (orderMessage5 != null) {
            Intrinsics.checkNotNull(orderMessage5);
            weakHandler2.post(new Runnable() { // from class: X.1Ay0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.LIZIZ(orderMessage5);
                }
            });
        }
    }

    public static OrderMessage LIZLLL(String key) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj2 = null;
        try {
            String string = Keva.getRepo("CommercePreferences").getString(key, "");
            if (StringUtilsKt.isNonNullOrEmpty(string) && string != null) {
                String curUserId = AccountProxyService.userService().getCurUserId();
                if (curUserId != null && curUserId.length() > 0) {
                    obj2 = ((HashMap) GsonUtil.getGson().fromJson(string, new TypeToken<HashMap<String, OrderMessage>>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.delegate.OrderLogisticsDelegate$readMessage$1$2$1
                    }.getType())).get(curUserId);
                }
                obj = obj2;
                obj2 = Unit.INSTANCE;
            } else {
                obj = null;
            }
            try {
                Result.m1866constructorimpl(obj2);
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ord2.del.ord9", "reame", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return (OrderMessage) obj;
            }
        } catch (Throwable th2) {
            th = th2;
            obj = obj2;
        }
        return (OrderMessage) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066 A[Catch: all -> 0x00c7, TryCatch #1 {all -> 0x00c7, blocks: (B:3:0x0005, B:5:0x0014, B:7:0x0018, B:8:0x001d, B:10:0x0027, B:17:0x0040, B:19:0x004e, B:22:0x0056, B:24:0x005a, B:25:0x005e, B:27:0x0066, B:29:0x006c, B:30:0x006f, B:31:0x0076, B:33:0x0082, B:38:0x008e, B:40:0x0092, B:41:0x0096, B:43:0x009e, B:45:0x00a4, B:46:0x00ab, B:12:0x002d, B:14:0x0039), top: B:57:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009e A[Catch: all -> 0x00c7, TryCatch #1 {all -> 0x00c7, blocks: (B:3:0x0005, B:5:0x0014, B:7:0x0018, B:8:0x001d, B:10:0x0027, B:17:0x0040, B:19:0x004e, B:22:0x0056, B:24:0x005a, B:25:0x005e, B:27:0x0066, B:29:0x006c, B:30:0x006f, B:31:0x0076, B:33:0x0082, B:38:0x008e, B:40:0x0092, B:41:0x0096, B:43:0x009e, B:45:0x00a4, B:46:0x00ab, B:12:0x002d, B:14:0x0039), top: B:57:0x0005 }] */
    @Override // X.InterfaceC2200691Axs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onReceiveMessage(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            kotlin.jvm.internal.Ref$BooleanRef r3 = new kotlin.jvm.internal.Ref$BooleanRef     // Catch: java.lang.Throwable -> Lc7
            r3.<init>()     // Catch: java.lang.Throwable -> Lc7
            java.lang.Class<com.ss.android.ugc.aweme.commercialize.model.OrderMessage> r0 = com.ss.android.ugc.aweme.commercialize.model.OrderMessage.class
            java.lang.Object r4 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r12, r0)     // Catch: java.lang.Throwable -> Lc7
            com.ss.android.ugc.aweme.commercialize.model.OrderMessage r4 = (com.ss.android.ugc.aweme.commercialize.model.OrderMessage) r4     // Catch: java.lang.Throwable -> Lc7
            if (r4 == 0) goto Lb2
            com.ss.android.ugc.aweme.commercialize.model.OrderMessage r0 = r11.b     // Catch: java.lang.Throwable -> Lc7
            if (r0 != 0) goto L1d
            com.ss.android.ugc.aweme.commercialize.model.OrderMessage r0 = new com.ss.android.ugc.aweme.commercialize.model.OrderMessage     // Catch: java.lang.Throwable -> Lc7
            r0.<init>()     // Catch: java.lang.Throwable -> Lc7
        L1d:
            r11.b = r0     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r0 = r4.getToastContent()     // Catch: java.lang.Throwable -> Lc7
            r10 = 0
            r7 = 1
            if (r0 == 0) goto L2d
            int r0 = r0.length()     // Catch: java.lang.Throwable -> Lc7
            if (r0 != 0) goto L40
        L2d:
            java.lang.Integer r2 = r4.getStatusCode()     // Catch: java.lang.Throwable -> Lc7
            com.ss.android.ugc.aweme.commerce.sdk.profile.OrderStatusCode r0 = com.ss.android.ugc.aweme.commerce.sdk.profile.OrderStatusCode.SHOW     // Catch: java.lang.Throwable -> Lc7
            int r1 = r0.ordinal()     // Catch: java.lang.Throwable -> Lc7
            if (r2 == 0) goto L3f
            int r0 = r2.intValue()     // Catch: java.lang.Throwable -> Lc7
            if (r0 == r1) goto L40
        L3f:
            r10 = 1
        L40:
            java.lang.Integer r2 = r4.getMsgType()     // Catch: java.lang.Throwable -> Lc7
            com.ss.android.ugc.aweme.commerce.sdk.profile.OrderMessageType r0 = com.ss.android.ugc.aweme.commerce.sdk.profile.OrderMessageType.ORDER     // Catch: java.lang.Throwable -> Lc7
            int r1 = r0.getValue()     // Catch: java.lang.Throwable -> Lc7
            r8 = 0
            if (r2 == 0) goto L76
            int r0 = r2.intValue()     // Catch: java.lang.Throwable -> Lc7
            if (r0 != r1) goto L76
            if (r10 != 0) goto L66
            com.ss.android.ugc.aweme.commercialize.model.OrderMessage r0 = r11.c     // Catch: java.lang.Throwable -> Lc7
            if (r0 == 0) goto L89
            long r5 = r0.getUpdateime()     // Catch: java.lang.Throwable -> Lc7
        L5e:
            long r1 = r4.getUpdateime()     // Catch: java.lang.Throwable -> Lc7
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 > 0) goto L76
        L66:
            r3.element = r7     // Catch: java.lang.Throwable -> Lc7
            com.ss.android.ugc.aweme.commercialize.model.OrderMessage r0 = r11.b     // Catch: java.lang.Throwable -> Lc7
            if (r0 == 0) goto L6f
            X.C2200751Axy.LIZIZ(r0, r4)     // Catch: java.lang.Throwable -> Lc7
        L6f:
            java.lang.String r0 = "latest_order_message"
            X.C08CN.LIZ(r0, r4)     // Catch: java.lang.Throwable -> Lc7
            r11.c = r4     // Catch: java.lang.Throwable -> Lc7
        L76:
            java.lang.Integer r2 = r4.getMsgType()     // Catch: java.lang.Throwable -> Lc7
            com.ss.android.ugc.aweme.commerce.sdk.profile.OrderMessageType r0 = com.ss.android.ugc.aweme.commerce.sdk.profile.OrderMessageType.LOGISTICS     // Catch: java.lang.Throwable -> Lc7
            int r1 = r0.getValue()     // Catch: java.lang.Throwable -> Lc7
            if (r2 == 0) goto Lb2
            int r0 = r2.intValue()     // Catch: java.lang.Throwable -> Lc7
            if (r0 != r1) goto Lb2
            goto L8c
        L89:
            r5 = 0
            goto L5e
        L8c:
            if (r10 != 0) goto L9e
            com.ss.android.ugc.aweme.commercialize.model.OrderMessage r0 = r11.d     // Catch: java.lang.Throwable -> Lc7
            if (r0 == 0) goto L96
            long r8 = r0.getUpdateime()     // Catch: java.lang.Throwable -> Lc7
        L96:
            long r1 = r4.getUpdateime()     // Catch: java.lang.Throwable -> Lc7
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 > 0) goto Lb2
        L9e:
            r3.element = r7     // Catch: java.lang.Throwable -> Lc7
            com.ss.android.ugc.aweme.commercialize.model.OrderMessage r1 = r11.b     // Catch: java.lang.Throwable -> Lc7
            if (r1 == 0) goto Lab
            java.lang.Integer r0 = r4.getStatusCode()     // Catch: java.lang.Throwable -> Lc7
            r1.setStatusCode(r0)     // Catch: java.lang.Throwable -> Lc7
        Lab:
            java.lang.String r0 = "latest_logistics_message"
            X.C08CN.LIZ(r0, r4)     // Catch: java.lang.Throwable -> Lc7
            r11.d = r4     // Catch: java.lang.Throwable -> Lc7
        Lb2:
            com.bytedance.common.utility.collection.WeakHandler r1 = r11.e     // Catch: java.lang.Throwable -> Lc5
            X.1Axz r0 = new X.1Axz     // Catch: java.lang.Throwable -> Lc5
            r0.<init>()     // Catch: java.lang.Throwable -> Lc5
            boolean r0 = r1.post(r0)     // Catch: java.lang.Throwable -> Lc5
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> Lc5
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lc5
            return r4
        Lc5:
            r5 = move-exception
            goto Lc9
        Lc7:
            r5 = move-exception
            r4 = 0
        Lc9:
            java.lang.String r3 = "c.s.a.u.aw.com2.sd.ord2.del.ord34"
            java.lang.String r2 = "orec1me"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2200741Axx.onReceiveMessage(java.lang.String):java.lang.Object");
    }
}

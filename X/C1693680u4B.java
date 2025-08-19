package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u4B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1693680u4B implements JsEventSubscriber {
    public static String c;
    public final InterfaceC1693990u4g a;
    public final String b;

    public C1693640u47 LIZ(XReadableMap xReadableMap) {
        return new C1693640u47();
    }

    public C1693680u4B(InterfaceC1693990u4g listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.b = "BasePayRefreshJsEventSubscriber";
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d3  */
    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "jsEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onReceiveJsEvent param="
            r1.append(r0)
            com.bytedance.ies.xbridge.XReadableMap r0 = r7.getParams()
            r5 = 0
            if (r0 == 0) goto Ldf
            java.util.Map r0 = r0.toMap()
        L19:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BasePayRefreshJsEventSubscriber"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.payment.experiment.PaymentPagePullUpRepeatedlySetting.LIZ()
            if (r0 == 0) goto Ld9
            com.bytedance.ies.xbridge.XReadableMap r1 = r7.getParams()
            if (r1 == 0) goto L39
            java.lang.String r0 = "containerID"
            java.lang.String r4 = r1.getString(r0)
            if (r4 != 0) goto L3b
        L39:
            java.lang.String r4 = ""
        L3b:
            com.bytedance.ies.xbridge.XReadableMap r1 = r7.getParams()
            if (r1 == 0) goto L4b
            java.lang.String r0 = "status"
            int r0 = r1.getInt(r0)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L4b:
            java.lang.String r2 = r6.b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onReceiveJsEvent[before] previousContainerId = "
            r1.append(r0)
            java.lang.String r0 = X.C1693680u4B.c
            r1.append(r0)
            java.lang.String r3 = ", containerID = "
            r1.append(r3)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            java.lang.String r0 = X.C1693680u4B.c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto Ld3
            com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus r0 = com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus.CANCEL
            int r1 = r0.getType()
            if (r5 == 0) goto L80
            int r0 = r5.intValue()
            if (r0 == r1) goto L8e
        L80:
            com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus r0 = com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus.SUCCESS
            int r1 = r0.getType()
            if (r5 == 0) goto Ld3
            int r0 = r5.intValue()
            if (r0 != r1) goto Ld3
        L8e:
            X.0u3V r0 = X.C1693260u3V.LIZIZ
            r0.LJIJJ()
        L93:
            X.C1693680u4B.c = r4
            java.lang.String r2 = r6.b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onReceiveJsEvent[after] previousContainerId = "
            r1.append(r0)
            java.lang.String r0 = X.C1693680u4B.c
            r1.append(r0)
            r1.append(r3)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
        Lb2:
            com.bytedance.ies.xbridge.XReadableMap r0 = r7.getParams()
            X.0u47 r3 = r6.LIZ(r0)
            java.lang.String r2 = "fe"
            r3.LJIIJJI = r2
            int r1 = r3.LIZ
            com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus r0 = com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus.SUCCESS
            int r0 = r0.getType()
            if (r1 != r0) goto Le2
            X.0u7J r0 = X.C1695620u7J.LIZIZ
            r0.LJIL(r3, r2)
            X.0u4g r0 = r6.a
            r0.Ws0(r3)
            return
        Ld3:
            X.0u3V r0 = X.C1693260u3V.LIZIZ
            r0.LJIJI()
            goto L93
        Ld9:
            X.0u3V r0 = X.C1693260u3V.LIZIZ
            r0.LJIJI()
            goto Lb2
        Ldf:
            r0 = r5
            goto L19
        Le2:
            int r1 = r3.LIZ
            com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus r0 = com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus.TIME_OUT
            int r0 = r0.getType()
            if (r1 != r0) goto Lf1
            X.0u7J r0 = X.C1695620u7J.LIZIZ
            r0.LJIL(r3, r2)
        Lf1:
            X.0u4g r0 = r6.a
            r0.Vv0(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1693680u4B.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
    }
}

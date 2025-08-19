package X;

import com.bytedance.android.monitorV2.entity.JsbErrorData;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.ies.bullet.core.kit.bridge.IBridgeScope;
import com.bytedance.ies.bullet.lynx.bridge.LynxBridgeModule;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.jsbridge.Arguments;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pTS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517150pTS implements Function1<Throwable, Unit> {
    public final C1517160pTT a;
    public final String b;
    public final Callback c;
    public final long d;
    public final int e;
    public final LynxView f;
    public String g;
    public final /* synthetic */ LynxBridgeModule h;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th) {
        Throwable t2 = th;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (t2 instanceof IBridgeScope.BridgeNotFoundException) {
            C1517160pTT.LIZIZ(this.a);
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("code", -2);
            String message = t2.getMessage();
            if (message == null) {
                message = "";
            }
            writableMapCreateMap.putString("message", message);
            this.c.invoke(writableMapCreateMap);
            C1517160pTT c1517160pTT = this.a;
            LynxBridgeModule lynxBridgeModule = this.h;
            C1517160pTT.LIZJ(c1517160pTT);
            c1517160pTT.LJI = System.currentTimeMillis();
            lynxBridgeModule.onReady(c1517160pTT, this.b);
            LynxView lynxView = this.f;
            if (lynxView != null) {
                LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
                JsbErrorData jsbErrorData = new JsbErrorData();
                jsbErrorData.setBridgeName(this.b);
                jsbErrorData.setErrorCode(4);
                jsbErrorData.setErrorMessage("bridge method not found");
                instance.reportJsbError(lynxView, jsbErrorData);
            }
            String str = this.b;
            String str2 = this.g;
            long j = this.d;
            int i = this.e;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bridge method not found,");
            sb.append(t2);
            this.h.doMonitorLog(str, str2, j, "xbridge", i, false, 4, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public C1517150pTS(LynxBridgeModule lynxBridgeModule, C1517160pTT perfData, String func, Callback callback, long j, int i, LynxView lynxView) {
        Intrinsics.checkNotNullParameter(perfData, "perfData");
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.h = lynxBridgeModule;
        this.a = perfData;
        this.b = func;
        this.c = callback;
        this.d = j;
        this.e = i;
        this.f = lynxView;
        this.g = "lynx bridge rejected";
    }
}

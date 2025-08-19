package com.bytedance.android.livesdk.dispatch.handler;

import X.AbstractC1154104Wq;
import X.C1510005ot;
import X.C18B2;
import X.C1952307e2;
import X.C545001xd;
import X.InterfaceC1952507e4;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.dispatch.utils.DispatchLogUtil;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class GeneralPathDispatchHandler implements InterfaceC1952507e4 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(290));
    public final String LIZIZ = "DispatchInvokeException";

    @Override // X.InterfaceC1952507e4
    public final void LIZ(C1952307e2 card) {
        Intrinsics.checkNotNullParameter(card, "card");
    }

    @Override // X.InterfaceC1952507e4
    public final void LIZIZ(C1952307e2 card, IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback, C18B2 dispatchContext) throws Exception {
        Function3<C1510005ot, IBaseCallbackSchemaHandler.SchemaCallback<String>, String, Unit> function3;
        Map<String, Function3<C1510005ot, IBaseCallbackSchemaHandler.SchemaCallback<String>, String, Unit>> mapLIZ;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(dispatchContext, "dispatchContext");
        try {
            Lazy lazy = DispatchLogUtil.LIZ;
            DispatchLogUtil.LJ(3, card.LIZIZ, card.LIZJ, dispatchContext);
            String str = card.LIZIZ;
            String str2 = card.LIZJ;
            AbstractC1154104Wq abstractC1154104Wq = (AbstractC1154104Wq) ((LinkedHashMap) dispatchContext.b).get(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initClassInfo？   ");
            sb.append(abstractC1154104Wq);
            DispatchLogUtil.LIZ(StringBuilderCache.release(sb));
            if (abstractC1154104Wq == null || (mapLIZ = abstractC1154104Wq.LIZ()) == null) {
                function3 = null;
            } else {
                function3 = mapLIZ.get(str2);
            }
            C1510005ot c1510005ot = new C1510005ot(C545001xd.LIZ(card.LIZ));
            String string = card.LIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (function3 != null) {
                function3.invoke(c1510005ot, schemaCallback, string);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("invoke success,  schema 是 ");
            sb2.append(string);
            DispatchLogUtil.LIZ(StringBuilderCache.release(sb2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dis6.ha.gen35", "h", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy2 = DispatchLogUtil.LIZ;
            DispatchLogUtil.LJ(101, card.LIZIZ, card.LIZJ, dispatchContext);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("exception is ");
            sb3.append(e);
            ALogger.e("GeneralPathHandler", StringBuilderCache.release(sb3));
            String str3 = this.LIZIZ;
            SafetyGuard.ensureNotReachHere(str3, str3, e);
            if (((Boolean) this.LIZ.getValue()).booleanValue()) {
                throw e;
            }
        }
    }
}

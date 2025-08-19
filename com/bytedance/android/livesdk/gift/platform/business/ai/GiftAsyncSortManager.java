package com.bytedance.android.livesdk.gift.platform.business.ai;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1611370rvQ;
import X.C1641980sin;
import X.C1643470slC;
import X.C1643510slG;
import X.C20924216nd;
import X.C20936016pX;
import X.C658270Pl8;
import X.InterfaceC1643200skl;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.RunnableC1643490slE;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftAsyncSortManager {
    public static final Lazy<GiftAsyncSortManager> LJFF = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS330S0000000_32.get$arr$(126));
    public JSONObject LIZ;
    public final HashMap<String, String> LIZIZ = new HashMap<>();
    public boolean LIZJ = true;
    public final C1643470slC LIZLLL = (C1643470slC) C1643510slG.LJIILJJIL.getValue(null, C1643510slG.LIZ[13]);
    public final RunnableC1643490slE LJ = new Runnable() { // from class: X.0slE
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws JSONException {
            if (this.a.LIZJ) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("trigger_name", "livesdk_timer");
                this.a.LIZIZ(jSONObject, true);
            }
        }
    };

    public final void LIZ(String logId) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        this.LIZIZ.put("logId", logId);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(this.LIZIZ);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_ai_async_sort", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            this.LIZIZ.clear();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void LIZIZ(JSONObject params, boolean z) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!C1641980sin.LJII() && this.LIZLLL.LIZ()) {
            ((InterfaceC1643200skl) C658270Pl8.LIZ(InterfaceC1643200skl.class)).triggerGiftAsyncSort(params);
            if (z && this.LIZJ) {
                GlobalHandler.LIZIZ().postDelayed(this.LJ, this.LIZLLL.LIZLLL());
            }
        }
    }
}

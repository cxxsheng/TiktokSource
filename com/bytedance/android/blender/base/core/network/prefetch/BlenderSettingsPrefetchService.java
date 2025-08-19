package com.bytedance.android.blender.base.core.network.prefetch;

import X.C023O;
import X.C0CZV;
import X.C1EGI;
import X.C1EGP;
import X.C1EGV;
import X.C1EGW;
import X.C2219771BnY;
import X.InterfaceC1899470zQ6;
import X.InterfaceC2282711EGk;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class BlenderSettingsPrefetchService implements InterfaceC2282711EGk {
    public final WeakReference<C1EGP> LIZ;
    public C1EGW LIZIZ;
    public C023O LIZLLL;
    public boolean LIZJ = true;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 12));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 14));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 15));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 13));
    public final C2219771BnY[] LJIIIIZZ = new C2219771BnY[0];

    public final void LIZ() {
        Logger.LJ("[framework][settings-prefetch] settings upToWork delay success", "SettingsPrefetchApiUpToWorkDelaySuccess");
        C2219771BnY[] c2219771BnYArr = this.LJIIIIZZ;
        if (c2219771BnYArr.length == 0) {
            return;
        }
        for (C2219771BnY c2219771BnY : c2219771BnYArr) {
            LIZIZ(c2219771BnY.LIZ, c2219771BnY.LIZIZ);
        }
    }

    public final void LIZJ() {
        C1EGP c1egp;
        C0CZV c0czvLJFF;
        JSONObject jSONObject;
        try {
            Logger.LJ("[framework][settings-prefetch] init", "SettingsPrefetchInit");
            WeakReference<C1EGP> weakReference = this.LIZ;
            if (weakReference != null && (c1egp = weakReference.get()) != null && (c0czvLJFF = c1egp.LJFF()) != null && (jSONObject = c0czvLJFF.LIZIZ) != null) {
                Logger.LJ("[framework][settings-prefetch] create config modal", "SettingsPrefetchCreateConfigModal");
                String strOptString = jSONObject.optString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = jSONObject.optString("version");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("api_config");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("page_dsl");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                this.LIZIZ = new C1EGW(strOptString, strOptString2, jSONObjectOptJSONObject, jSONObjectOptJSONObject2);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.n.pre3.BlenderSettingsPrefetchService", "inset1", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ(th);
        }
    }

    public BlenderSettingsPrefetchService(WeakReference<C1EGP> weakReference) {
        this.LIZ = weakReference;
    }

    public final void LIZIZ(C1EGV c1egv, long j) {
        if (c1egv == null) {
            Logger.LJ("[framework][settings-prefetch] settings apiResponse is null", "SettingsPrefetchApiError");
            return;
        }
        if (c1egv.LIZIZ) {
            String str = Logger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[framework][settings-prefetch] settings ");
            sb.append(c1egv.LIZ);
            sb.append(" is success");
            Logger.LJ(StringBuilderCache.release(sb), "SettingsPrefetchApiSuccess");
            InterfaceC1899470zQ6 interfaceC1899470zQ6 = (InterfaceC1899470zQ6) this.LJFF.getValue();
            if (interfaceC1899470zQ6 != null) {
                interfaceC1899470zQ6.LIZIZ(c1egv.LIZJ);
            }
        }
        C1EGI c1egi = (C1EGI) this.LJII.getValue();
        if (c1egi != null) {
            c1egi.LJIJJLI(c1egv, j);
        }
    }
}

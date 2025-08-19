package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.annie.lynx.bridge.AnnieLynxBridgeModule;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0paH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521380paH extends AbstractBridge {
    public static final Scheduler LJIJJ;
    public final Context LJIILIIL;
    public final ConcurrentLinkedQueue<C1538050q1A> LJIILJJIL;
    public final String LJIILL;
    public final C1538380q1h LJIILLIIL;
    public final Function0<String> LJIIZILJ;
    public AnnieLynxBridgeModule LJIJ;
    public LynxView LJIJI;

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIIZ(Environment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
    }

    static {
        Scheduler schedulerSingle = Schedulers.single();
        Intrinsics.checkNotNullExpressionValue(schedulerSingle, "single()");
        LJIJJ = schedulerSingle;
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final String LJI() {
        return this.LJIIZILJ.invoke();
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final View getHybridView() {
        LynxView lynxView = this.LJIJI;
        if (lynxView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxView");
            return null;
        }
        return lynxView;
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final Context LJFF(Environment environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        return this.LJIILIIL;
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIJ(String str) throws JSONException {
        LJIJI(new JSONObject(str));
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIJJI(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        LJIJI(jsonObject);
    }

    public final void LJIJ(final Js2JavaCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        if (this.released) {
            return;
        }
        LJIJJ.scheduleDirect(new Runnable() { // from class: X.0pXp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1519850pXo c1519850pXo = new C1519850pXo();
                c1519850pXo.LIZLLL();
                c1519850pXo.LIZ = TimeLineEvent.Constants.LABEL_PRE_CALL_ORIGIN_URL;
                ((CopyOnWriteArrayList) call.LIZLLL).add(c1519850pXo.LIZIZ());
                this.LJII(call);
            }
        });
    }

    public final void LJIJI(JSONObject jSONObject) throws JSONException {
        String str;
        Object objRemove;
        Object objRemove2 = jSONObject.remove("__event_id");
        LynxView lynxView = null;
        if ((objRemove2 instanceof String) && (str = (String) objRemove2) != null && (objRemove = jSONObject.remove("__params")) != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", 1);
            jSONObject2.put("data", objRemove);
            WritableMap writableMapLIZLLL = C1516620pSb.LIZLLL(jSONObject2);
            if (writableMapLIZLLL != null) {
                LynxView lynxView2 = this.LJIJI;
                if (lynxView2 != null) {
                    lynxView = lynxView2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("lynxView");
                }
                lynxView.sendGlobalEvent(str, JavaOnlyArray.of(writableMapLIZLLL));
            }
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIL(String data, Js2JavaCall js2JavaCall) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (js2JavaCall == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(data);
        Iterator<C1538050q1A> it = this.LJIILJJIL.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ(jSONObject, js2JavaCall);
        }
        AnnieLynxBridgeModule annieLynxBridgeModule = this.LJIJ;
        if (annieLynxBridgeModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxBridgeModule");
            annieLynxBridgeModule = null;
        }
        annieLynxBridgeModule.invokeCallback$annie_lynx_release(jSONObject, js2JavaCall);
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIILIIL(JSONObject data, Js2JavaCall js2JavaCall) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (js2JavaCall == null) {
            return;
        }
        Iterator<C1538050q1A> it = this.LJIILJJIL.iterator();
        while (it.hasNext()) {
            it.next().LJIIIZ(data, js2JavaCall);
        }
        AnnieLynxBridgeModule annieLynxBridgeModule = this.LJIJ;
        if (annieLynxBridgeModule == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxBridgeModule");
            annieLynxBridgeModule = null;
        }
        annieLynxBridgeModule.invokeCallback$annie_lynx_release(data, js2JavaCall);
    }

    public C1521380paH(Context androidContext, ConcurrentLinkedQueue<C1538050q1A> lifecycleCallbacks, String str, C1538380q1h annieContext, Function0<String> url) {
        Intrinsics.checkNotNullParameter(androidContext, "androidContext");
        Intrinsics.checkNotNullParameter(lifecycleCallbacks, "lifecycleCallbacks");
        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LJIILIIL = androidContext;
        this.LJIILJJIL = lifecycleCallbacks;
        this.LJIILL = str;
        this.LJIILLIIL = annieContext;
        this.LJIIZILJ = url;
    }
}

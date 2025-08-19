package X;

import Y.AFunctionS463S0100000_30;
import android.app.Activity;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0muR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418560muR<T> implements ObservableTransformer<T, T> {
    public final Activity c;
    public final Map<String, Object> d;
    public final String a = C633220Olp.LIZ();
    public boolean b = false;
    public final String e = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource<T> apply(Observable<T> observable) {
        C1631590sS2 c1631590sS2 = (C1631590sS2) observable.as(new C923850a2W());
        AFunctionS463S0100000_30 aFunctionS463S0100000_30 = new AFunctionS463S0100000_30(this, 0);
        c1631590sS2.getClass();
        ObservableRetryWhen observableRetryWhen = new ObservableRetryWhen(c1631590sS2.LIZ, aFunctionS463S0100000_30);
        RxJavaPlugins.onAssembly(observableRetryWhen);
        return observableRetryWhen;
    }

    public C1418560muR(Activity activity, Map<String, Object> map) {
        this.c = activity;
        this.d = map;
    }

    public final void LIZIZ(String str, boolean z) {
        String str2;
        HashMap map = new HashMap();
        map.put("user_id", this.e);
        if (z) {
            str2 = "pass";
        } else {
            str2 = "fail";
        }
        map.put("certification_result", str2);
        map.put("failure_reason", str);
        C21063217Nz.LIZ("livesdk_real_name_authentication_result_return", map);
    }

    public final void LIZ(C1418530muO c1418530muO, boolean z, PublishSubject<Integer> publishSubject, ApiServerException apiServerException) {
        if (c1418530muO != null && c1418530muO.LIZLLL() != null && c1418530muO.LIZJ() != null) {
            Activity context = this.c;
            String scene = c1418530muO.LIZLLL();
            String flow = c1418530muO.LIZJ();
            String strLJ = c1418530muO.LJ();
            C1417300msP c1417300msP = new C1417300msP(this, z, apiServerException, publishSubject);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(flow, "flow");
            ALogger.i("DiamondBuyVerifier", "start to verify with certification version 3.0");
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, scene);
            pairArr[1] = TuplesKt.to("flow", flow);
            if (strLJ == null) {
                strLJ = "";
            }
            pairArr[2] = TuplesKt.to("ticket", strLJ);
            ((InterfaceC1417290msO) C658270Pl8.LIZ(InterfaceC1417290msO.class)).Mc1(context, MapsKt__MapsKt.hashMapOf(pairArr), new JSONObject(), z, c1417300msP);
        }
    }
}

package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.bridge.common.IdlCallbackKt$createCallback$1;
import com.lynx.react.bridge.JavaOnlyMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ajD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950320ajD {
    public static final void LIZ(Map<String, ? extends Object> params, Function1<? super Map<String, ? extends Object>, Unit> callback, Context context) {
        Activity activity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
                activity = new Activity();
            }
            new C0KKL().realHandle(new C950350ajG(new C1508310pFC("rts:name", new JavaOnlyMap(), ""), activity), C950500ajV.LIZ(C0KKL.class, params), new IdlCallbackKt$createCallback$1(callback));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sal1.br.LoginImplKt", "loginImpl", "java/lang/Exception", ProfileManager.VERSION);
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("code", 0), TuplesKt.to("msg", e.getMessage()));
            if (mapMapOf != null) {
                callback.invoke(mapMapOf);
            }
        }
    }
}

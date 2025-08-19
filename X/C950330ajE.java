package X;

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

/* renamed from: X.0ajE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950330ajE {
    public static final void LIZ(Map<String, ? extends Object> params, Function1<? super Map<String, ? extends Object>, Unit> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            new C1500950p3K().realHandle(new C950350ajG(new C1508310pFC("rts:name", new JavaOnlyMap(), ""), null), C950500ajV.LIZ(C1500950p3K.class, params), new IdlCallbackKt$createCallback$1(callback));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sal1.br.OpenImplKt", "openImpl", "java/lang/Exception", ProfileManager.VERSION);
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("code", 0), TuplesKt.to("msg", e.getMessage()));
            if (mapMapOf != null) {
                callback.invoke(mapMapOf);
            }
        }
    }
}

package X;

import android.content.Context;
import android.content.res.Configuration;
import androidx.appcompat.view.ContextThemeWrapper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DiR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350840DiR {
    public static final AtomicInteger LIZ = new AtomicInteger(1);

    @JvmStatic
    public static final ContextThemeWrapper LIZ(Context context) throws IllegalAccessException, IllegalArgumentException {
        Object obj;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Intrinsics.checkNotNullParameter(context, "context");
        EventActionImpl eventActionImpl = new EventActionImpl(null, 1, null);
        try {
            C350860DiT c350860DiT = new C350860DiT(Configuration.class);
            C350850DiS c350850DiS = new C350850DiS(android.view.ContextThemeWrapper.class, new Class[0]);
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            Field field = (Field) c350860DiT.LIZJ.getValue();
            if (field != null) {
                obj = field.get(configuration);
            } else {
                obj = null;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            Integer numValueOf = Integer.valueOf(((Integer) obj).intValue() + LIZ.incrementAndGet());
            Field field2 = (Field) c350860DiT.LIZJ.getValue();
            if (field2 != null) {
                field2.set(configuration, numValueOf);
            }
            Context contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context, configuration);
            Object[] objArr = new Object[0];
            Method method = (Method) c350850DiS.LIZJ.getValue();
            if (method != null) {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, context, Arrays.copyOf(objArr, 0));
            } else {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            }
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
            eventActionImpl.doEventAction("ies_ecommerce_fe_custom_log", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "SHADOW_CONTEXT_COMPAT"), TuplesKt.to("desc", ProfileManager.VERSION)), new Pair[0]);
            return new ContextThemeWrapper(contextCom_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext, iIntValue);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.op.sha179", "gsha7con5", "java/lang/Exception", ProfileManager.VERSION);
            eventActionImpl.doEventAction("ies_ecommerce_fe_custom_log", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "SHADOW_CONTEXT_COMPAT"), TuplesKt.to("desc", "0"), TuplesKt.to("detail", String.valueOf(e.getMessage()))), new Pair[0]);
            return null;
        }
    }
}

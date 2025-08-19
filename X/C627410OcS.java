package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* renamed from: X.0OcS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C627410OcS {
    public AbstractC627160Oc3 LIZ;

    public final void LIZ(Context context, JSONObject jSONObject, C627370OcO c627370OcO) {
        AbstractC627160Oc3 abstractC627160Oc3;
        if (this.LIZ == null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(AbstractC627160Oc3.class.getPackage().getName());
                sb.append(".BmfVideoDenoiseFilterImpl");
                abstractC627160Oc3 = (AbstractC627160Oc3) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb)).getDeclaredConstructor(Context.class, JSONObject.class, InterfaceC627400OcR.class).newInstance(context, jSONObject, c627370OcO);
            } catch (InvocationTargetException e) {
                CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.nodes.bm.BmfVideoDenoiseFilter", "cre13", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                AbstractC627160Oc3.LIZIZ("create BmfVideoDenoiseFilterImpl failed. ", e.getTargetException());
                abstractC627160Oc3 = null;
                this.LIZ = abstractC627160Oc3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.nodes.bm.BmfVideoDenoiseFilter", "cre13", "java/lang/Throwable", ProfileManager.VERSION);
                AbstractC627160Oc3.LIZIZ("reflect BmfVideoDenoiseFilterImpl failed. ", th);
                abstractC627160Oc3 = null;
                this.LIZ = abstractC627160Oc3;
            }
            this.LIZ = abstractC627160Oc3;
        }
    }
}

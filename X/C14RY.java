package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.relax.RelaxEnv;
import com.relax.RelaxView;
import java.lang.ref.WeakReference;

/* renamed from: X.14RY, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14RY {
    public InterfaceC2380311Hzu LIZ;

    public C14RY(Context context, RelaxView relaxView) {
        if (RelaxEnv.inst().isRelaxDebugEnabled()) {
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.relaxdevtool.RelaxDevTool").getConstructor(Context.class, C14RY.class).newInstance(context, this);
                if (objNewInstance instanceof InterfaceC2380311Hzu) {
                    this.LIZ = (InterfaceC2380311Hzu) objNewInstance;
                }
                new WeakReference(relaxView);
            } catch (Throwable unused) {
            }
        }
    }
}

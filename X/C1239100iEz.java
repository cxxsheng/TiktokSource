package X;

import com.GlobalProxyLancet;
import kotlin.TypeCastException;

/* renamed from: X.0iEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239100iEz {
    public static final /* synthetic */ C1239100iEz LIZ = new C1239100iEz();

    public static InterfaceC1239090iEy LIZ() throws IllegalAccessException, IllegalArgumentException {
        Object obj = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.squirtle.security.MockConfigCenter").getField("INSTANCE").get(null);
        if (obj != null) {
            return (InterfaceC1239090iEy) obj;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.squirtle.security.config.IMockConfigCenter");
    }
}

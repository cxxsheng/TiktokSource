package X;

import android.R;
import androidx.appcompat.R;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.14R8, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14R8 {
    public final List<C14R9> LIZ;
    public final Map<String, String> LIZIZ;
    public boolean LIZJ;

    public C14R8(boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        this.LIZIZ = new ConcurrentHashMap();
        this.LIZJ = false;
        arrayList.add(new C14R9(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.android.internal.R$styleable"), R.attr.class));
        if (z) {
            if (z2) {
                arrayList.add(new C14R9(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.app.R$styleable"), GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.app.R$attr")));
            }
        } else {
            if (!z2) {
                return;
            }
            arrayList.add(new C14R9(R.styleable.class, R.attr.class));
        }
    }
}

package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.01dB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C418201dB {

    @SerializedName("behaviour_type")
    public int LIZ;

    @SerializedName("values")
    public String LIZIZ = "";

    public final List<Long> LIZ() {
        ArrayList arrayList = new ArrayList();
        Iterator it = StringsKt__StringsKt.split$default((CharSequence) this.LIZIZ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.mes.beh1", "gval4li", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return arrayList;
    }
}

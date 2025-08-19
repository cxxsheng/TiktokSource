package X;

import com.GlobalProxyLancet;
import com.amap.api.col.s.cj;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.01ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C550901ya {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String nativeSDKVersion, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(nativeSDKVersion, "nativeSDKVersion");
        if (jSONObject == null) {
            return "";
        }
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) nativeSDKVersion, new String[]{"."}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            }
            Iterator it2 = arrayList.iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                while (it2.hasNext()) {
                    next = Integer.valueOf((((Number) next).intValue() * 10) + ((Number) it2.next()).intValue());
                }
                double dFloor = Math.floor(((Number) next).intValue() / 10.0d) * 10;
                int iOptInt = jSONObject.optInt(cj.k);
                int iOptInt2 = jSONObject.optInt("b");
                int iOptInt3 = jSONObject.optInt("radix");
                double d = (iOptInt * dFloor) + iOptInt2;
                double d2 = iOptInt3;
                int i = (int) (d % d2);
                double d3 = d / d2;
                int iFloor = ((int) Math.floor(d3)) % iOptInt3;
                int iFloor2 = (int) Math.floor(d3 / d2);
                StringBuilder sb = new StringBuilder();
                sb.append(iFloor2);
                sb.append('.');
                sb.append(iFloor);
                sb.append('.');
                sb.append(i);
                return sb.toString();
            }
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.dat.bli2", "cal5mocappve", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            BdpLogger.e("BlindAdUtil", e.getMessage());
            return "";
        }
    }
}

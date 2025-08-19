package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.exp.PlayletSchemaKeyConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ujm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784830Ujm {
    public static final String LIZ(Collection<PlayletSchemaKeyConfig> collection, boolean z) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            PlayletSchemaKeyConfig playletSchemaKeyConfig = (PlayletSchemaKeyConfig) obj;
            if (!z || !playletSchemaKeyConfig.getDisableInnerPostSuggest()) {
                arrayList.add(obj);
            }
        }
        JSONObject jSONObject = new JSONObject();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            PlayletSchemaKeyConfig playletSchemaKeyConfig2 = (PlayletSchemaKeyConfig) it.next();
            jSONObject.put(playletSchemaKeyConfig2.getKeyName(), playletSchemaKeyConfig2.getValue());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}

package X;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Gny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430710Gny {
    public static final /* synthetic */ int LIZ = 0;

    public static SpannableStringBuilder LIZ(String str, Map map) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (str == null) {
            return new SpannableStringBuilder("");
        }
        try {
            TreeMap treeMap = new TreeMap(new Comparator() { // from class: X.02UG
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return Intrinsics.compare(((Number) obj).intValue(), ((Number) obj2).intValue());
                }
            });
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("{{");
                    sb.append((String) entry.getKey());
                    sb.append("}}");
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, StringBuilderCache.release(sb), 0, false, 6, (Object) null);
                    if (iIndexOf$default != -1) {
                        treeMap.put(Integer.valueOf(iIndexOf$default), entry);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = treeMap.entrySet().iterator();
            String strReplace$default = str;
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) ((Map.Entry) it.next()).getValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("{{");
                sb2.append((String) entry2.getKey());
                sb2.append("}}");
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strReplace$default, StringBuilderCache.release(sb2), 0, false, 6, (Object) null);
                if (iIndexOf$default2 != -1) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("{{");
                    sb3.append((String) entry2.getKey());
                    sb3.append("}}");
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, StringBuilderCache.release(sb3), ((C404790FnG) entry2.getValue()).LIZJ(), false, 4, (Object) null);
                    arrayList.add(new Triple(Integer.valueOf(iIndexOf$default2), Integer.valueOf(((C404790FnG) entry2.getValue()).LIZJ().length()), ((C404790FnG) entry2.getValue()).LIZ()));
                }
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strReplace$default);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Triple triple = (Triple) it2.next();
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) triple.getThird());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.tex27", "gspa1str", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = ViewCompat.MEASURED_STATE_MASK;
                }
                spannableStringBuilder.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), ((Number) triple.getFirst()).intValue(), ((Number) triple.getFirst()).intValue() + ((Number) triple.getSecond()).intValue(), 33);
            }
            arrayList.clear();
            return spannableStringBuilder;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ut.tex27", "gspa1str", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return new SpannableStringBuilder(str);
        }
    }
}

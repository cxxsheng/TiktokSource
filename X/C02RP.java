package X;

import android.text.TextUtils;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02RP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02RP {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C02RP(String raw) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(raw, "raw");
        if (!TextUtils.isEmpty(raw)) {
            List<String> listSplit = new Regex(";").split(raw, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            for (String str : (String[]) listEmptyList.toArray(new String[0])) {
                if (StringsKt__StringsJVMKt.startsWith$default(str, "resultStatus", false, 2, null)) {
                    this.LIZ = LIZ(str, "resultStatus");
                } else if (StringsKt__StringsJVMKt.startsWith$default(str, "result", false, 2, null)) {
                    this.LIZIZ = LIZ(str, "result");
                } else if (StringsKt__StringsJVMKt.startsWith$default(str, "memo", false, 2, null)) {
                    this.LIZJ = LIZ(str, "memo");
                }
            }
        }
    }

    public static String LIZ(String str, String str2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("={");
        String strRelease = StringBuilderCache.release(sb);
        try {
            String strSubstring = str.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str, strRelease, 0, false, 6, (Object) null) + strRelease.length(), StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "}", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay1.com.pay17", "gva", "java/lang/Exception", ProfileManager.VERSION);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushMessage.KEY_CONTENT, str);
            jSONObject.put("key", str2);
            ApmAgent.monitorEvent("pay_result_parse_exception", null, null, jSONObject);
            return "";
        }
    }
}

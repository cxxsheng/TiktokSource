package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.utils.actionrecord.EcomSearchDocDuplicateEmoval;
import com.ss.android.ugc.aweme.discover.utils.actionrecord.EcomSearchDocDuplicateEmovalConfig;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0cqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031810cqe {
    public static boolean LIZIZ(SearchAggregateCommodity searchAggregateCommodity) {
        Object obj;
        Map<String, Object> logInfo;
        if (searchAggregateCommodity != null && (logInfo = searchAggregateCommodity.getLogInfo()) != null) {
            obj = logInfo.get("enable_show_doc");
        } else {
            obj = null;
        }
        if (obj instanceof Double) {
            if (((int) ((Number) obj).doubleValue()) == 1) {
                return true;
            }
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return Intrinsics.areEqual(obj, (Object) 1);
    }

    public static boolean LIZJ(SearchAggregateCommodity searchAggregateCommodity) {
        String imprId;
        LogPbBean logPbBean;
        if (searchAggregateCommodity != null && (logPbBean = searchAggregateCommodity.getLogPbBean()) != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        if (!TextUtils.isEmpty(imprId) && searchAggregateCommodity != null && searchAggregateCommodity.getDocId() > 0) {
            return true;
        }
        return false;
    }

    public static String LIZ(List list) {
        int size;
        int iIntValue;
        int iIntValue2;
        SearchAggregateCommodity searchAggregateCommodity;
        String string;
        JSONArray jSONArray = new JSONArray();
        int size2 = 0;
        if (list == null) {
            size = 0;
        } else {
            try {
                size = list.size();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ut.act5.sea232", "galsdoc", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAllShowDoc error");
                sb.append(th.getMessage());
                StringBuilderCache.release(sb);
            }
        }
        Lazy lazy = EcomSearchDocDuplicateEmoval.LIZIZ;
        Integer switchLoadMore = ((EcomSearchDocDuplicateEmovalConfig) lazy.getValue()).getSwitchLoadMore();
        if (switchLoadMore != null) {
            iIntValue = switchLoadMore.intValue();
        } else {
            iIntValue = 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getAllShowDoc size:");
        sb2.append(size);
        sb2.append(", switchLoadMore: ");
        sb2.append(iIntValue);
        StringBuilderCache.release(sb2);
        if (size > 0 && iIntValue == 1) {
            Integer showDocs = ((EcomSearchDocDuplicateEmovalConfig) lazy.getValue()).getShowDocs();
            if (showDocs != null) {
                iIntValue2 = showDocs.intValue();
            } else {
                iIntValue2 = 20;
            }
            if (list != null) {
                size2 = list.size();
            }
            for (int i = size2 - 1; -1 < i; i--) {
                Integer numValueOf = null;
                if (list == null) {
                    searchAggregateCommodity = null;
                } else {
                    searchAggregateCommodity = (SearchAggregateCommodity) list.get(i);
                }
                if (LIZIZ(searchAggregateCommodity) && LIZJ(searchAggregateCommodity)) {
                    JSONObject jSONObject = new JSONObject();
                    if (searchAggregateCommodity != null) {
                        string = Long.valueOf(searchAggregateCommodity.getDocId()).toString();
                    } else {
                        string = null;
                    }
                    jSONObject.putOpt("doc_id", string);
                    if (searchAggregateCommodity != null) {
                        numValueOf = Integer.valueOf(searchAggregateCommodity.getDocType());
                    }
                    jSONObject.putOpt("doc_type", numValueOf);
                    jSONArray.put(jSONObject);
                    iIntValue2--;
                }
                if (iIntValue2 <= 0) {
                    break;
                }
            }
            String string2 = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        }
        String string3 = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }
}

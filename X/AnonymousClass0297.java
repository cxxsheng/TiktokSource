package X;

import android.net.Uri;
import com.bytedance.android.ec.opt.session.settings.ParamsExtractRule;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0297, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0297 {
    public static final String LIZLLL(Object obj) {
        String str;
        Uri uri;
        String string;
        if (!(obj instanceof String) || (str = (String) obj) == null || (uri = Uri.parse(str)) == null) {
            return null;
        }
        if (uri.isHierarchical()) {
            string = uri.getQueryParameter("url");
            if (string == null && (string = uri.getQueryParameter("anchor_url")) == null) {
                string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
        } else {
            string = uri.toString();
            Intrinsics.checkNotNull(string);
            if (string == null) {
                return null;
            }
        }
        return Uri.parse(string).buildUpon().clearQuery().build().toString();
    }

    public static final Object LIZ(ParamsExtractRule paramsExtractRule, Map<String, ? extends Object> data) {
        List listSplit$default;
        Intrinsics.checkNotNullParameter(paramsExtractRule, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        Object objLIZIZ = null;
        try {
            String keyPath = paramsExtractRule.getKeyPath();
            if (keyPath == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) keyPath, new String[]{"."}, false, 0, 6, (Object) null)) == null) {
                return null;
            }
            objLIZIZ = LIZIZ(data, listSplit$default);
            return objLIZIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.op.ses.set1.ParamsExtractRuleKt", "getOriginValueByPath", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return objLIZIZ;
        }
    }

    public static final Object LIZIZ(Object obj, List<String> list) {
        Object objFirstOrNull;
        if (list.isEmpty()) {
            return obj;
        }
        if (!(obj instanceof Map) || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list)) == null) {
            return null;
        }
        return LIZIZ(((Map) obj).get(objFirstOrNull), CollectionsKt___CollectionsKt.drop(list, 1));
    }

    public static final Object LIZJ(ParamsExtractRule paramsExtractRule, Object obj) {
        String str;
        Uri uri;
        Uri.Builder builderBuildUpon;
        Uri.Builder builderClearQuery;
        Uri uriBuild;
        Intrinsics.checkNotNullParameter(paramsExtractRule, "<this>");
        try {
            String strategy = paramsExtractRule.getStrategy();
            if (strategy != null) {
                int iHashCode = strategy.hashCode();
                if (iHashCode != -970671264) {
                    if (iHashCode != -868974455) {
                        if (iHashCode == 1544803905) {
                            strategy.equals("default");
                            return obj;
                        }
                    } else if (strategy.equals("url_pick_v1")) {
                        return LIZLLL(obj);
                    }
                } else if (strategy.equals("url_crop")) {
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    if (str == null || (uri = Uri.parse(str)) == null || (builderBuildUpon = uri.buildUpon()) == null || (builderClearQuery = builderBuildUpon.clearQuery()) == null || (uriBuild = builderClearQuery.build()) == null) {
                        return null;
                    }
                    return uriBuild.toString();
                }
            }
            return obj;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.op.ses.set1.ParamsExtractRuleKt", "getValueByStrategy", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}

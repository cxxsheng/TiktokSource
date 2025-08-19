package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01zD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C554801zD {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String... rawDatas) {
        Intrinsics.checkNotNullParameter(rawDatas, "rawDatas");
        JsonObject jsonObject = new JsonObject();
        for (String str : rawDatas) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    JsonObject asJsonObject = new JsonParser().parse(str).getAsJsonObject();
                    Set<String> setKeySet = asJsonObject.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                    for (String str2 : setKeySet) {
                        jsonObject.add(str2, asJsonObject.get(str2));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pre2.poi88", "merrad", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
            }
        }
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

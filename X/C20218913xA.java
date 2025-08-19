package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20218913xA {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(Collection data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (CollectionUtils.isEmpty(data)) {
            return "";
        }
        Iterator it = data.iterator();
        StringBuilder sb = null;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (sb == null) {
                sb = new StringBuilder();
            } else {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append(str);
        }
        return String.valueOf(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0213  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.LinkedHashMap LIZIZ(X.C20218813x9 r7, com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2 r8) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20218913xA.LIZIZ(X.13x9, com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2):java.util.LinkedHashMap");
    }

    public static void LIZ(HashMap map, String str, Object obj) {
        if (obj == null) {
            map.put(str, null);
        } else {
            map.put(str, obj.toString());
        }
    }

    public static void LIZLLL(int i, int i2, int i3, String str, String errorDesc) {
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("feed_r_type", Integer.valueOf(i2));
        eventJsonBuilderNewBuilder.addValuePair("feed_r_pull_type", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("origin_count", Integer.valueOf(i3));
        if (!TextUtils.isEmpty(str)) {
            eventJsonBuilderNewBuilder.addValuePair("request_id", str);
        }
        if (!TextUtils.isEmpty(errorDesc)) {
            eventJsonBuilderNewBuilder.addValuePair("error_desc", errorDesc);
        }
        C1271630j5S.monitorCommonLog("aweme_feed_fetch_abnormal_log", "", eventJsonBuilderNewBuilder.build());
    }
}

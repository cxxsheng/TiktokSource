package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.basic.experiment.GrouponCommonHalfPreRequestConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AoG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278010AoG {
    public static final /* synthetic */ int LIZ = 0;

    public static GrouponCommonHalfPreRequestConfig LIZ(Uri uri, List list) {
        if (uri != null && list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GrouponCommonHalfPreRequestConfig grouponCommonHalfPreRequestConfig = (GrouponCommonHalfPreRequestConfig) it.next();
                Map<String, String> matcher = grouponCommonHalfPreRequestConfig.getMatcher();
                if (matcher != null && !matcher.isEmpty()) {
                    for (String str : matcher.keySet()) {
                        if (!Intrinsics.areEqual(uri.getQueryParameter(str), matcher.get(str))) {
                            break;
                        }
                    }
                    return grouponCommonHalfPreRequestConfig;
                }
            }
            return null;
        }
        return null;
    }
}

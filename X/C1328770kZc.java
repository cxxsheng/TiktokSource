package X;

import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328770kZc {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, String str, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return AdOpenUtilsService.LIZ().openAdOpenUrl(context, str, z);
    }

    public static void LIZIZ(Context context, String str, String str2, Challenge challenge) {
        HashMap map;
        Intrinsics.checkNotNullParameter(context, "context");
        if (challenge != null) {
            map = new HashMap();
            map.put("enter_from", "non_ad");
            map.put("bundle_biz_id", challenge.getCid());
            map.put("compliance_data", challenge.getComplianceData());
        } else {
            map = null;
        }
        AdOpenUtilsService.LIZ().LJJIJ(context, str, str2, map);
    }
}

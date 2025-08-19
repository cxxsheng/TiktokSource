package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.07i6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1977507i6 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, Aweme aweme, String str, String str2) {
        String str3;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("group_id", String.valueOf(aweme.getAid()));
        pairArr[1] = TuplesKt.to("author_id", aweme.getAuthorUid());
        pairArr[2] = TuplesKt.to("enter_from", str2);
        if (context instanceof InterfaceC1977607i7) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[3] = TuplesKt.to("is_landscape_status", str3);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (aweme.isCopyRightLongVideo()) {
            ILongVideoPlusService.LIZ.getClass();
            mapMutableMapOf.putAll(ILongVideoPlusService.Companion.LIZ().LJIJJ(null, aweme, str2));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.feed.cocreate.mob.LongVideoCocreateMobUtil", "com.ss.android.ugc.aweme.feed.cocreate.mob.LongVideoCocreateMobUtil", "reportEvent", "(Ljava/lang/String;Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
    }
}

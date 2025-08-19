package X;

import android.net.Uri;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("feedback_conf")
/* renamed from: X.108U, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C108U {

    @Group(isDefault = true)
    public static final C192231102g LIZ = new C192231102g(null, null, null, null, null, new ArrayList(), null, null, null, null);

    public static C192231102g LIZ() {
        return (C192231102g) SettingsManager.getInstance().getValueSafely("feedback_conf", C192231102g.class, LIZ);
    }

    public static String LIZIZ() {
        String strLJFF;
        C192231102g c192231102gLIZ = LIZ();
        if (c192231102gLIZ == null || (strLJFF = c192231102gLIZ.LJFF()) == null) {
            strLJFF = "aweme://webview/?url=https%3A%2F%2Fapi.amemv.com%2Fucenter_web%2Fapp%2Faweme%2Ffaq%3Fhide_nav_bar%3D1%26aid%3D1128%26append_common_params%3D1%26hide_nav_bar%3D1";
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(strLJFF).buildUpon().appendQueryParameter("personalized_recommendation_entrance_v2", GsonProtectorUtils.toJson(new GsonHolder().LIZ, C964760b6V.LIZ()));
        C784940Ujx.LIZ.getClass();
        String string = builderAppendQueryParameter.appendQueryParameter("ad_recommendation_entrance", C784940Ujx.LIZ().LIZLLL()).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}

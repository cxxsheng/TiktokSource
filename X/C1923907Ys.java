package X;

import android.app.Activity;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.livesdk.config.LOCAL_LIFE_DURING_CARD_LIST;
import com.bytedance.android.livesdk.config.SSettingKey;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.07Ys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1923907Ys {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ() {
        String value = new SSettingKey<String>() { // from class: X.07Yt
        }.getValue();
        if (TextUtils.isEmpty(value)) {
            return "aweme://webview_popup/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Fpoi_live%2Fanchorman%2Fsite%2Fliving_home%3F_pia_%3D1&gravity=bottom&height_percent=75&width_percent=100&radius=8&popup_enter_type=bottom&disable_all_bounces=1&disable_bounces=1&web_over_scroll_mode=2&disable_outside_click_close=0&loader_name=forest&radius_use_dp=1&container_bg_color=%230000000&enable_preload=main";
        }
        Uri uri = Uri.parse(value);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Iterator<T> it = ((InterfaceC1923607Yp) Annie.LJIIIZ(InterfaceC1923607Yp.class, "host")).LJJLIIIJLJLI().entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if ((!StringsKt__StringsKt.isBlank((CharSequence) entry.getValue())) && !queryParameterNames.contains(entry.getKey())) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return builderBuildUpon.toString();
    }

    public static Uri LIZ() {
        int i;
        DisplayMetrics displayMetrics;
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if (activityLIZLLL instanceof FragmentActivity) {
            String value = LOCAL_LIFE_DURING_CARD_LIST.INSTANCE.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            String str = value;
            String strValueOf = String.valueOf((int) C1621630sBy.LJJIJ(C1621630sBy.LJJI()));
            Resources resources = activityLIZLLL.getResources();
            if (resources != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                i = (int) ((displayMetrics.heightPixels / displayMetrics.density) * 0.73d);
            } else {
                i = 484;
            }
            return AnnieHelper.createH5SchemeBuilderByUrl(str).appendQueryParameter("type", "popup").appendQueryParameter("width", strValueOf).appendQueryParameter("height", String.valueOf(i)).appendQueryParameter("radius", "8").appendQueryParameter("margin", "0").appendQueryParameter("gravity", "bottom").appendQueryParameter("mask_click_disable", "0").build();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(com.bytedance.android.livesdkapi.depend.model.live.Room r6) {
        /*
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IHostContext> r0 = com.bytedance.android.livehostapi.foundation.IHostContext.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.foundation.IHostContext r3 = (com.bytedance.android.livehostapi.foundation.IHostContext) r3
            r5 = 0
            if (r3 == 0) goto L1d
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.String r1 = "poi_local_living_room_close_rights"
            java.lang.String r0 = ""
            java.lang.Object r1 = r3.getHostABValue(r1, r0, r2, r2)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L31
        L1d:
            com.bytedance.android.livesdkapi.depend.model.live.RoomLifeGrouponInfo r0 = r6.lifeGrouponInfo
            if (r0 == 0) goto L32
            java.lang.Long r0 = r0.getPermissionStatus()
            if (r0 == 0) goto L32
            long r3 = r0.longValue()
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L32
        L31:
            r5 = 1
        L32:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1923907Ys.LIZJ(com.bytedance.android.livesdkapi.depend.model.live.Room):boolean");
    }
}

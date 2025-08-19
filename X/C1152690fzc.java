package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.core.monitor.BulletTracert;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

@ABKey("bullet_page_route_opt")
/* renamed from: X.0fzc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1152690fzc {

    @Group
    public static final C1153050g0C LIZ = new C1153050g0C();

    public static boolean LIZ(String schema, Map extraInfo, Context context) throws JSONException {
        C1153050g0C c1153050g0C;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        try {
            ABManager aBManager = ABManager.getInstance();
            c1153050g0C = LIZ;
            C1153050g0C c1153050g0C2 = (C1153050g0C) aBManager.getValueSafely(true, "bullet_page_route_opt", 31744, C1153050g0C.class, c1153050g0C);
            if (c1153050g0C2 != null) {
                c1153050g0C = c1153050g0C2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.ex.bul39", "g", "java/lang/Throwable", ProfileManager.VERSION);
            c1153050g0C = LIZ;
        }
        if (c1153050g0C.LIZIZ() && c1153050g0C.LIZJ() != null && context != null) {
            String[] strArrLIZJ = c1153050g0C.LIZJ();
            Intrinsics.checkNotNull(strArrLIZJ);
            for (String str : strArrLIZJ) {
                if (StringsKt__StringsKt.contains$default((CharSequence) schema, (CharSequence) str, false, 2, (Object) null)) {
                    BulletSdk.INSTANCE.ensureDefaultBidReady(context);
                    Uri uri = Uri.parse(schema);
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    String queryParameter = uri.getQueryParameter("sdk_type");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    String monitorId = BulletTracert.INSTANCE.initTimeline(schema, "", queryParameter);
                    Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                    C1546750qFC c1546750qFC = BulletTracert.LIZ.get(monitorId);
                    if (c1546750qFC != null) {
                        c1153050g0C.LIZ(c1546750qFC);
                    }
                    String string = builderBuildUpon.appendQueryParameter("__x_session_id", monitorId).appendQueryParameter("use_xbridge3", ProfileManager.VERSION).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
                    if (iBulletServiceCreateIBulletServicebyMonsterPlugin != null) {
                        iBulletServiceCreateIBulletServicebyMonsterPlugin.open(context, string);
                    }
                    BulletTracert.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, string, "open_schema_duration");
                    return true;
                }
            }
        }
        return false;
    }
}

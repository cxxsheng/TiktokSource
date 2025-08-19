package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.crash.Ensure;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0a0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC922670a0c extends AbstractC922680a0d {
    @Override // X.AbstractC922680a0d
    public Bundle LIZ(Bundle bundle) {
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String str = this.LIZLLL;
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = -1;
        }
        C04Y9.LIZ(this.LJIIIIZZ, "live.intent.extra.ENTER_LIVE_ORDER", bundle);
        C04Y9.LIZ(iIntValue, "live.intent.extra.BACK_TAB_INDEX", bundle);
        C04Y9.LIZIZ(bundle, "live.intent.extra.REQUEST_ID", this.LJI);
        String str2 = this.LJI;
        if (str2 == null || str2.length() == 0) {
            C1484260ocP.LIZLLL("live_enter_params", "mRequestId == null  end", false);
            Ensure.ensureNotReachHere(new RuntimeException("live enter requestid = null"), "live enter requestid = null", MapsKt__MapsKt.hashMapOf(TuplesKt.to("enterfrom", this.LJ), TuplesKt.to("enterMethod", this.LJFF), TuplesKt.to("requesId", this.LJI), TuplesKt.to("roomid", String.valueOf(this.LIZ))));
        }
        String uidStrFromBundle = UserIdCompat.Companion.readUidStrFromBundle(this.LJII, "anchor_id", "0");
        if (!C280530AsK.LIZIZ(uidStrFromBundle) && (uidStrFromBundle = LIZIZ()) == null) {
            uidStrFromBundle = "0";
        }
        C04Y9.LIZIZ(bundle, "anchor_id", uidStrFromBundle);
        C04Y9.LIZIZ(bundle, "share_user_id", this.LJIIL);
        C04Y9.LIZIZ(bundle, "previous_page", this.LJIIIZ);
        C04Y9.LIZ(this.LJIILIIL, "schema_type", bundle);
        for (Object obj : ((LinkedHashMap) this.LIZIZ).keySet()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            String str3 = (String) obj;
            C04Y9.LIZIZ(bundle, str3, (String) ((LinkedHashMap) this.LIZIZ).get(str3));
        }
        if (!TextUtils.isEmpty(this.LJFF)) {
            C04Y9.LIZIZ(bundle, "enter_method", this.LJFF);
        }
        bundle.containsKey("live.intent.extra.SOURCE_POSITION");
        String str4 = this.LJIIZILJ;
        if (str4 != null && str4.length() != 0) {
            bundle.putString("source_btm_token", this.LJIIZILJ);
        }
        String str5 = this.LJ;
        if (str5 == null) {
            str5 = "";
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr = this.LJIIJJI;
        if (jArr != null && jArr.length > 0) {
            for (long j : jArr) {
                arrayList.add(Long.valueOf(j));
            }
        } else {
            arrayList = null;
        }
        C274580Aij.LIZ(str5, arrayList, bundle);
        return bundle;
    }
}

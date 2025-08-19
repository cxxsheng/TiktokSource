package X;

import android.text.TextUtils;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.shopping.anchorv3.AnchorV3Starter;
import com.bytedance.android.shopping.api.anchorv3.ECAwemeItemInfo;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.ECLubanData;
import com.bytedance.android.shopping.api.anchorv3.ECProductDetailPageShowStyle;
import com.bytedance.android.shopping.api.anchorv3.ECProductInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335310CyU extends BaseMetricsEvent {
    public Integer a;
    public String b;
    public AnchorV3Starter c;

    public C335310CyU() {
        super("enter_product_detail_fail");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        String enterFrom;
        String enterFrom2;
        boolean z;
        String itemId;
        String userId;
        String productId;
        String string2;
        String str;
        String str2;
        String str3;
        String eComEntranceForm;
        ECLogExtraData eCLogExtraData;
        ECLogExtraData eCLogExtraData2;
        String v3EventsAdditions;
        JSONObject jSONObjectLJIJI;
        ECLubanData eCLubanData;
        ECProductDetailPageShowStyle eCProductDetailPageShowStyle;
        ECAwemeItemInfo eCAwemeItemInfo;
        Integer followStatus;
        ECProductInfo eCProductInfo;
        ECAwemeItemInfo eCAwemeItemInfo2;
        ECAwemeItemInfo eCAwemeItemInfo3;
        JSONObject jSONObject;
        String strOptString;
        ECLogExtraData eCLogExtraData3;
        ECLogExtraData eCLogExtraData4;
        Integer num = this.a;
        String str4 = null;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("statusCode", string, c330210CqG);
        appendParam("statusMsg", this.b, c330210CqG);
        appendParam("shop_id", null, c330210CqG);
        AnchorV3Starter anchorV3Starter = this.c;
        if (anchorV3Starter != null && (eCLogExtraData4 = anchorV3Starter.LJIIJJI) != null) {
            enterFrom = eCLogExtraData4.getEnterFrom();
        } else {
            enterFrom = null;
        }
        appendParam("source_page", enterFrom, c330210CqG);
        appendParam("page_name", "product_detail", c330210CqG);
        AnchorV3Starter anchorV3Starter2 = this.c;
        if (anchorV3Starter2 != null && (eCLogExtraData3 = anchorV3Starter2.LJIIJJI) != null) {
            enterFrom2 = eCLogExtraData3.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        String str5 = "live";
        boolean zEquals = TextUtils.equals(enterFrom2, "live");
        AnchorV3Starter anchorV3Starter3 = this.c;
        boolean z2 = false;
        if (anchorV3Starter3 != null && (jSONObject = anchorV3Starter3.LIZLLL) != null && (strOptString = jSONObject.optString("live_room_id")) != null && C337620D5h.LIZJ(strOptString)) {
            z = true;
        } else {
            z = false;
        }
        if (!zEquals && !z) {
            str5 = UGCMonitor.TYPE_VIDEO;
        }
        appendParam("ecom_group_type", str5, c330210CqG);
        AnchorV3Starter anchorV3Starter4 = this.c;
        if (anchorV3Starter4 != null && (eCAwemeItemInfo3 = anchorV3Starter4.LIZJ) != null) {
            itemId = eCAwemeItemInfo3.getItemId();
        } else {
            itemId = null;
        }
        appendParam("group_id", itemId, c330210CqG);
        AnchorV3Starter anchorV3Starter5 = this.c;
        if (anchorV3Starter5 != null && (eCAwemeItemInfo2 = anchorV3Starter5.LIZJ) != null) {
            userId = eCAwemeItemInfo2.getUserId();
        } else {
            userId = null;
        }
        appendParam("author_id", userId, c330210CqG);
        AnchorV3Starter anchorV3Starter6 = this.c;
        if (anchorV3Starter6 != null && (eCProductInfo = anchorV3Starter6.LIZIZ) != null) {
            productId = eCProductInfo.getProductId();
        } else {
            productId = null;
        }
        appendParam("product_id", productId, c330210CqG);
        AnchorV3Starter anchorV3Starter7 = this.c;
        if (anchorV3Starter7 != null && (eCAwemeItemInfo = anchorV3Starter7.LIZJ) != null && (followStatus = eCAwemeItemInfo.getFollowStatus()) != null) {
            string2 = followStatus.toString();
        } else {
            string2 = null;
        }
        appendParam("follow_status", string2, c330210CqG);
        AnchorV3Starter anchorV3Starter8 = this.c;
        if (anchorV3Starter8 != null) {
            str = anchorV3Starter8.LJIILL;
        } else {
            str = null;
        }
        appendParam("room_id", str, c330210CqG);
        AnchorV3Starter anchorV3Starter9 = this.c;
        if (anchorV3Starter9 != null && (eCProductDetailPageShowStyle = anchorV3Starter9.LJIIIZ) != null && eCProductDetailPageShowStyle.getFullMode()) {
            str2 = "full_screen";
        } else {
            str2 = "half_screen";
        }
        appendParam("page_type", str2, c330210CqG);
        AnchorV3Starter anchorV3Starter10 = this.c;
        if (anchorV3Starter10 != null && (eCLubanData = anchorV3Starter10.LJIIJ) != null && eCLubanData.isLuban()) {
            z2 = true;
        }
        if (z2) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        appendParam("is_ad", str3, c330210CqG);
        AnchorV3Starter anchorV3Starter11 = this.c;
        if (anchorV3Starter11 != null && (eCLogExtraData2 = anchorV3Starter11.LJIIJJI) != null && (v3EventsAdditions = eCLogExtraData2.getV3EventsAdditions()) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(v3EventsAdditions)) != null) {
            Iterator<String> itKeys = jSONObjectLJIJI.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
                    String str6 = next;
                    String strOptString2 = jSONObjectLJIJI.optString(str6);
                    if (!TextUtils.isEmpty(strOptString2) && !TextUtils.equals("null", strOptString2)) {
                        Intrinsics.checkNotNull(strOptString2);
                        InterfaceC330220CqH.LIZ.getClass();
                        appendParam(str6, strOptString2, C330200CqF.LIZIZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.eve1.ent87", "pafadd3", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
        AnchorV3Starter anchorV3Starter12 = this.c;
        if (anchorV3Starter12 != null && (eCLogExtraData = anchorV3Starter12.LJIIJJI) != null) {
            eComEntranceForm = eCLogExtraData.getEComEntranceForm();
        } else {
            eComEntranceForm = null;
        }
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG2 = C330200CqF.LIZIZ;
        appendParam("ecom_entrance_form", eComEntranceForm, c330210CqG2);
        AnchorV3Starter anchorV3Starter13 = this.c;
        if (anchorV3Starter13 != null) {
            str4 = anchorV3Starter13.LJIILL;
        }
        appendParam("room_id", str4, c330210CqG2);
    }
}

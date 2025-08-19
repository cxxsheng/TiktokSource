package X;

import android.text.TextUtils;
import com.bytedance.android.ec.core.event.BaseMetricsEvent;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaProcessor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CyC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335130CyC extends BaseMetricsEvent {
    public Integer a;
    public String b;
    public PdpSchemaProcessor c;

    public C335130CyC() {
        super("enter_product_detail_fail");
    }

    @Override // com.bytedance.android.ec.core.event.BaseMetricsEvent
    public final void buildParams() {
        String string;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String string2;
        String str6;
        String str7;
        String str8;
        C335160CyF c335160CyFLJI;
        C335450Cyi c335450CyiLJIIJ;
        JSONObject jSONObject;
        C335560Cyt c335560CytLJIIIIZZ;
        C335320CyV c335320CyVLJII;
        C335610Cyy c335610CyyLJFF;
        C335640Cz1 c335640Cz1LJIILJJIL;
        Integer num;
        C335170CyG c335170CyGLJIIL;
        C335610Cyy c335610CyyLJFF2;
        C335610Cyy c335610CyyLJFF3;
        C335160CyF c335160CyFLJI2;
        Integer num2 = this.a;
        String str9 = null;
        if (num2 != null) {
            string = num2.toString();
        } else {
            string = null;
        }
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("statusCode", string, c330210CqG);
        appendParam("statusMsg", this.b, c330210CqG);
        appendParam("shop_id", null, c330210CqG);
        PdpSchemaProcessor pdpSchemaProcessor = this.c;
        if (pdpSchemaProcessor != null && (c335160CyFLJI2 = pdpSchemaProcessor.LJI()) != null) {
            str = c335160CyFLJI2.LIZLLL;
        } else {
            str = null;
        }
        appendParam("source_page", str, c330210CqG);
        appendParam("page_name", "product_detail", c330210CqG);
        PdpSchemaProcessor pdpSchemaProcessor2 = this.c;
        boolean z = true;
        if (pdpSchemaProcessor2 != null && pdpSchemaProcessor2.LJIILL()) {
            str2 = "live";
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        appendParam("ecom_group_type", str2, c330210CqG);
        PdpSchemaProcessor pdpSchemaProcessor3 = this.c;
        if (pdpSchemaProcessor3 != null && (c335610CyyLJFF3 = pdpSchemaProcessor3.LJFF()) != null) {
            str3 = c335610CyyLJFF3.LIZLLL;
        } else {
            str3 = null;
        }
        appendParam("group_id", str3, c330210CqG);
        PdpSchemaProcessor pdpSchemaProcessor4 = this.c;
        if (pdpSchemaProcessor4 != null && (c335610CyyLJFF2 = pdpSchemaProcessor4.LJFF()) != null) {
            str4 = c335610CyyLJFF2.LJ;
        } else {
            str4 = null;
        }
        appendParam("author_id", str4, c330210CqG);
        PdpSchemaProcessor pdpSchemaProcessor5 = this.c;
        if (pdpSchemaProcessor5 != null && (c335170CyGLJIIL = pdpSchemaProcessor5.LJIIL()) != null) {
            str5 = c335170CyGLJIIL.LIZLLL;
        } else {
            str5 = null;
        }
        appendParam("product_id", str5, c330210CqG);
        PdpSchemaProcessor pdpSchemaProcessor6 = this.c;
        if (pdpSchemaProcessor6 != null && (c335640Cz1LJIILJJIL = pdpSchemaProcessor6.LJIILJJIL()) != null && (num = c335640Cz1LJIILJJIL.LIZLLL) != null) {
            string2 = num.toString();
        } else {
            string2 = null;
        }
        appendParam("follow_status", string2, c330210CqG);
        PdpSchemaProcessor pdpSchemaProcessor7 = this.c;
        if (pdpSchemaProcessor7 != null && (c335610CyyLJFF = pdpSchemaProcessor7.LJFF()) != null) {
            str6 = c335610CyyLJFF.LJFF;
        } else {
            str6 = null;
        }
        appendParam("room_id", str6, c330210CqG);
        PdpSchemaProcessor pdpSchemaProcessor8 = this.c;
        if (pdpSchemaProcessor8 != null && (c335320CyVLJII = pdpSchemaProcessor8.LJII()) != null && Intrinsics.areEqual(c335320CyVLJII.LIZLLL, Boolean.TRUE)) {
            str7 = "full_screen";
        } else {
            str7 = "half_screen";
        }
        appendParam("page_type", str7, c330210CqG);
        PdpSchemaProcessor pdpSchemaProcessor9 = this.c;
        if (pdpSchemaProcessor9 == null || (c335560CytLJIIIIZZ = pdpSchemaProcessor9.LJIIIIZZ()) == null || !c335560CytLJIIIIZZ.LJFF) {
            z = false;
        }
        if (z) {
            str8 = ProfileManager.VERSION;
        } else {
            str8 = "0";
        }
        appendParam("is_ad", str8, c330210CqG);
        PdpSchemaProcessor pdpSchemaProcessor10 = this.c;
        if (pdpSchemaProcessor10 != null && (c335450CyiLJIIJ = pdpSchemaProcessor10.LJIIJ()) != null && (jSONObject = c335450CyiLJIIJ.LIZJ) != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
                    String str10 = next;
                    String strOptString = jSONObject.optString(str10);
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.equals("null", strOptString)) {
                        Intrinsics.checkNotNull(strOptString);
                        InterfaceC330220CqH.LIZ.getClass();
                        appendParam(str10, strOptString, C330200CqF.LIZIZ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.sh.eve1.pdp12", "pafadd3", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
        }
        PdpSchemaProcessor pdpSchemaProcessor11 = this.c;
        if (pdpSchemaProcessor11 != null && (c335160CyFLJI = pdpSchemaProcessor11.LJI()) != null) {
            str9 = c335160CyFLJI.LJIILIIL;
        }
        InterfaceC330220CqH.LIZ.getClass();
        appendParam("ecom_entrance_form", str9, C330200CqF.LIZIZ);
    }
}

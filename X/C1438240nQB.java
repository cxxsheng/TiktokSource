package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0nQB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438240nQB {
    public final Map<String, ? extends Object> LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final long LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;
    public String LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;

    public C1438240nQB() {
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = "";
        this.LJII = "";
        this.LJIIIZ = "";
        this.LJIIJ = -1;
        this.LJIIJJI = "";
        this.LJIILJJIL = -1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1438240nQB(Map<String, ? extends Object> eventParams) throws NumberFormatException {
        int i;
        int i2;
        long j;
        boolean z;
        int i3;
        int i4;
        String string;
        String string2;
        Integer intOrNull;
        Object obj;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        this();
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Object obj2 = eventParams.get("change_to_plive");
        int i5 = 0;
        if (obj2 != null && (string14 = obj2.toString()) != null) {
            i = Integer.parseInt(string14);
        } else {
            i = 0;
        }
        this.LIZIZ = i;
        Object obj3 = eventParams.get("bring_product_switch_status");
        if (obj3 != null && (string13 = obj3.toString()) != null) {
            i2 = Integer.parseInt(string13);
        } else {
            i2 = 0;
        }
        this.LIZJ = i2;
        Object obj4 = eventParams.get("paid_live_img");
        String str = "";
        this.LIZLLL = (obj4 == null || (string12 = obj4.toString()) == null) ? "" : string12;
        Object obj5 = eventParams.get("paid_live_cover_uri");
        this.LJ = (obj5 == null || (string11 = obj5.toString()) == null) ? "" : string11;
        Object obj6 = eventParams.get("paid_live_title");
        this.LJFF = (obj6 == null || (string10 = obj6.toString()) == null) ? "" : string10;
        Object obj7 = eventParams.get("upload_time");
        if (obj7 != null) {
            obj7.toString();
        }
        Object obj8 = eventParams.get("ticket_id");
        if (obj8 != null && (string9 = obj8.toString()) != null) {
            j = Long.parseLong(string9);
        } else {
            j = 0;
        }
        this.LJI = j;
        Object obj9 = eventParams.get("ticket_type");
        this.LJII = (obj9 == null || (string8 = obj9.toString()) == null) ? "" : string8;
        Object obj10 = eventParams.get("is_replay");
        if (obj10 != null && (string7 = obj10.toString()) != null) {
            z = Boolean.parseBoolean(string7);
        } else {
            z = false;
        }
        this.LJIIIIZZ = z;
        Object obj11 = eventParams.get("toast_content");
        this.LJIIIZ = (obj11 == null || (string6 = obj11.toString()) == null) ? "" : string6;
        Object obj12 = eventParams.get("paid_live_status");
        int iIntValue = -1;
        if (obj12 != null && (string5 = obj12.toString()) != null) {
            i3 = Integer.parseInt(string5);
        } else {
            i3 = -1;
        }
        this.LJIIJ = i3;
        Object obj13 = eventParams.get("ticket_from");
        if (obj13 != null && (string4 = obj13.toString()) != null) {
            str = string4;
        }
        this.LJIIJJI = str;
        try {
            obj = eventParams.get("sold_count");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.mo.pai4", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (obj != null && (string3 = obj.toString()) != null) {
            i4 = Integer.parseInt(string3);
        } else {
            i4 = 0;
        }
        this.LJIIL = i4;
        Object obj14 = eventParams.get("duration");
        if (obj14 != null && (string2 = obj14.toString()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string2)) != null) {
            iIntValue = intOrNull.intValue();
        }
        this.LJIILJJIL = iIntValue;
        try {
            Object obj15 = eventParams.get("paid_live_visibility_range");
            if (obj15 != null && (string = obj15.toString()) != null) {
                i5 = Integer.parseInt(string);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.mo.pai4", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.LJIILIIL = i5;
        this.LIZ = eventParams;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1438240nQB(int i, String str, String str2, String str3, String str4, long j, boolean z, String str5, int i2, String str6, int i3, int i4) {
        this();
        String coverUri = str2;
        String coverUrl = str;
        String timeInfo = str4;
        String title = str3;
        long j2 = j;
        String toastContent = str5;
        boolean z2 = z;
        int i5 = i3;
        int i6 = i2;
        int i7 = (i4 & 1) != 0 ? 0 : i;
        coverUrl = (i4 & 2) != 0 ? "" : coverUrl;
        coverUri = (i4 & 4) != 0 ? "" : coverUri;
        title = (i4 & 8) != 0 ? "" : title;
        timeInfo = (i4 & 16) != 0 ? "" : timeInfo;
        j2 = (i4 & 32) != 0 ? 0L : j2;
        z2 = (i4 & 64) != 0 ? false : z2;
        toastContent = (i4 & 128) != 0 ? "" : toastContent;
        i6 = (i4 & 256) != 0 ? -1 : i6;
        String ticketFrom = (i4 & 512) == 0 ? str6 : "";
        i5 = (i4 & 2048) != 0 ? 0 : i5;
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(coverUri, "coverUri");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(timeInfo, "timeInfo");
        Intrinsics.checkNotNullParameter(toastContent, "toastContent");
        Intrinsics.checkNotNullParameter(ticketFrom, "ticketFrom");
        this.LIZIZ = i7;
        this.LIZLLL = coverUrl;
        this.LJ = coverUri;
        this.LJFF = title;
        this.LJI = j2;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = toastContent;
        this.LJIIJ = i6;
        this.LJIIJJI = ticketFrom;
        this.LJIIL = 0;
        this.LJIILIIL = i5;
        this.LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("change_to_plive", String.valueOf(i7)), TuplesKt.to("paid_live_img", coverUrl), TuplesKt.to("paid_live_cover_uri", coverUri), TuplesKt.to("paid_live_title", title), TuplesKt.to("change_to_plive", timeInfo), TuplesKt.to("upload_time", String.valueOf(j2)), TuplesKt.to("is_replay", String.valueOf(z2)), TuplesKt.to("toast_content", toastContent), TuplesKt.to("paid_live_status", String.valueOf(i6)), TuplesKt.to("ticket_from", ticketFrom), TuplesKt.to("sold_count", String.valueOf(0)), TuplesKt.to("paid_live_visibility_range", String.valueOf(i5)));
    }
}

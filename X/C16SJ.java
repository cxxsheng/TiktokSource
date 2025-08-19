package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.16SJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16SJ {
    public static final /* synthetic */ int LJII = 0;
    public final C16SN LIZ;
    public final InterfaceC20819416Sf LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final List<InterfaceC20819816Sj> LJ;
    public DuxPopover LJFF;
    public Function1<? super View, Unit> LJI;

    public final Map<String, String> LIZJ(C16SV c16sv) {
        String strOptString;
        C16ST c16stLIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c16sv == null) {
            return linkedHashMap;
        }
        C16ST c16stLIZIZ2 = c16sv.LIZIZ();
        if (c16stLIZIZ2 != null) {
            JSONObject jSONObjectLIZ = C785430Ukk.LIZ(c16stLIZIZ2.LIZ());
            String masterPlayShareId = jSONObjectLIZ.optString("play_share_id");
            JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("play_info");
            String strLIZ = null;
            if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("play_id")) == null) {
                strOptString = "";
            }
            Intrinsics.checkNotNullExpressionValue(masterPlayShareId, "masterPlayShareId");
            linkedHashMap.put("play_share_id", masterPlayShareId);
            linkedHashMap.put("play_id", strOptString);
            C16SV c16svLJII = this.LIZ.LJII();
            if (c16svLJII != null && (c16stLIZIZ = c16svLJII.LIZIZ()) != null) {
                strLIZ = c16stLIZIZ.LIZ();
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("share_task_fromuser_status", String.valueOf(C785430Ukk.LIZ(strLIZ).optInt("status"))), TuplesKt.to("play_share_id", masterPlayShareId))));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(\n            …\n            ).toString()");
            linkedHashMap.put("share_task_fromuser_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        C16ST c16stLIZ = c16sv.LIZ();
        if (c16stLIZ == null) {
            return linkedHashMap;
        }
        JSONObject jSONObjectLIZ2 = C785430Ukk.LIZ(c16stLIZ.LIZ());
        String strOptString2 = jSONObjectLIZ2.optString("play_share_id");
        String strValueOf = String.valueOf(jSONObjectLIZ2.optInt("status", -1));
        if (jSONObjectLIZ2.length() <= 0) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("status_code", Integer.valueOf(c16stLIZ.LIZIZ())), TuplesKt.to("status_message", c16stLIZ.LIZJ()))));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "JSONObject(\n            …\n            ).toString()");
            linkedHashMap.put("share_task_touser_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            return linkedHashMap;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("share_task_touser_status", strValueOf), TuplesKt.to("play_share_id", strOptString2), TuplesKt.to("status_code", Integer.valueOf(c16stLIZ.LIZIZ())))));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "JSONObject(\n            …   )\n        ).toString()");
        linkedHashMap.put("share_task_touser_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3);
        return linkedHashMap;
    }

    public C16SJ(C16SN data, InterfaceC20819416Sf trackResponder) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(trackResponder, "trackResponder");
        this.LIZ = data;
        this.LIZIZ = trackResponder;
        this.LJ = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZIZ(android.view.ViewGroup r8, final X.C16SN r9) {
        /*
            r7 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.16SX r0 = r9.LJ()
            r3 = 0
            if (r0 != 0) goto L12
            return r3
        L12:
            android.content.Context r0 = r8.getContext()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
            r1 = 2131569933(0x7f0d2d0d, float:1.8765506E38)
            r0 = 0
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r1, r8, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            r0 = 8
            r5.setVisibility(r0)
            r0 = 2131402534(0x7f0a9f26, float:1.842598E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            android.widget.TextView r4 = (android.widget.TextView) r4
            X.16SV r0 = r9.LJII()
            if (r0 == 0) goto Ld5
            X.16ST r0 = r0.LIZIZ()
            if (r0 == 0) goto Ld5
            java.lang.String r0 = r0.LIZ()
        L45:
            org.json.JSONObject r1 = X.C785430Ukk.LIZ(r0)
            java.lang.String r0 = "status"
            int r6 = r1.optInt(r0)
            X.16SX r0 = r9.LJ()
            if (r0 == 0) goto L59
            java.lang.String r3 = r0.LIZ()
        L59:
            org.json.JSONObject r2 = X.C785430Ukk.LIZ(r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "play_status_"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = r2.optString(r0)
            r1 = 1
            if (r3 == 0) goto La7
            int r0 = r3.length()
            if (r0 == 0) goto La7
            r0 = 2131402533(0x7f0a9f25, float:1.8425979E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            androidx.appcompat.widget.AppCompatImageView r2 = (androidx.appcompat.widget.AppCompatImageView) r2
            if (r6 == r1) goto Lc0
            r0 = 2
            if (r6 == r0) goto Lab
            r0 = 3
            if (r6 == r0) goto Lc0
        L8b:
            r1 = -1053818880(0xffffffffc1300000, float:-11.0)
            android.content.Context r0 = r5.getContext()
            float r0 = X.C1878450ysC.LIZ(r0, r1)
            r5.setTranslationY(r0)
            r4.setText(r3)
            java.util.List<X.16Sj> r1 = r7.LJ
            X.16SO r0 = new X.16SO
            r0.<init>()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
        La7:
            r8.addView(r5)
            return r5
        Lab:
            r0 = 2131233495(0x7f080ad7, float:1.808313E38)
            r2.setBackgroundResource(r0)
            android.content.Context r1 = r5.getContext()
            r0 = 1108344832(0x42100000, float:36.0)
            float r0 = X.C1878450ysC.LIZ(r1, r0)
            int r0 = (int) r0
            com.bytedance.dux.indicator.IndicatorExternalsKt.LIZ(r2, r0)
            goto L8b
        Lc0:
            r0 = 2131233494(0x7f080ad6, float:1.8083127E38)
            r2.setBackgroundResource(r0)
            android.content.Context r1 = r5.getContext()
            r0 = 1104150528(0x41d00000, float:26.0)
            float r0 = X.C1878450ysC.LIZ(r1, r0)
            int r0 = (int) r0
            com.bytedance.dux.indicator.IndicatorExternalsKt.LIZ(r2, r0)
            goto L8b
        Ld5:
            r0 = r3
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16SJ.LIZIZ(android.view.ViewGroup, X.16SN):android.view.View");
    }

    public final void LIZ(final ViewGroup anchor, final C16SN c16sn, final String str) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        if (c16sn == null || this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        TimonTransmit.android_view_View_post(anchor, new Runnable() { // from class: X.16SI
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00da  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x0114  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x01a8  */
            /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 580
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C16SI.run():void");
            }
        });
    }
}

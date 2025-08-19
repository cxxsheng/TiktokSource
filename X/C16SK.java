package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.keva.Keva;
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

/* renamed from: X.16SK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16SK {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final C16SM LIZ;
    public final InterfaceC20819516Sg LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final Keva LJ;
    public final List<InterfaceC20819916Sk> LJFF;
    public DuxPopover LJI;
    public Function1<? super View, Unit> LJII;

    public final Map<String, String> LIZJ(C16SW c16sw) {
        String strOptString;
        String strLIZ;
        C16SU c16suLIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c16sw == null) {
            return linkedHashMap;
        }
        C16SU c16suLIZIZ2 = c16sw.LIZIZ();
        if (c16suLIZIZ2 != null) {
            JSONObject jSONObjectLIZ = C785440Ukl.LIZ(c16suLIZIZ2.LIZ());
            String strOptString2 = jSONObjectLIZ.optString("play_share_id");
            JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("play_info");
            if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("play_id")) == null) {
                strOptString = "";
            }
            linkedHashMap.put("play_share_id", strOptString2);
            linkedHashMap.put("play_id", strOptString);
            C16SW c16swLJII = this.LIZ.LJII();
            if (c16swLJII != null && (c16suLIZIZ = c16swLJII.LIZIZ()) != null) {
                strLIZ = c16suLIZIZ.LIZ();
            } else {
                strLIZ = null;
            }
            linkedHashMap.put("share_task_fromuser_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("share_task_fromuser_status", String.valueOf(C785440Ukl.LIZ(strLIZ).optInt("status"))), TuplesKt.to("play_share_id", strOptString2)))));
        }
        C16SU c16suLIZ = c16sw.LIZ();
        if (c16suLIZ == null) {
            return linkedHashMap;
        }
        JSONObject jSONObjectLIZ2 = C785440Ukl.LIZ(c16suLIZ.LIZ());
        String strOptString3 = jSONObjectLIZ2.optString("play_share_id");
        String strValueOf = String.valueOf(jSONObjectLIZ2.optInt("status", -1));
        if (jSONObjectLIZ2.length() <= 0) {
            linkedHashMap.put("share_task_touser_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("status_code", Integer.valueOf(c16suLIZ.LIZIZ())), TuplesKt.to("status_message", c16suLIZ.LIZJ())))));
            return linkedHashMap;
        }
        linkedHashMap.put("share_task_touser_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("share_task_touser_status", strValueOf), TuplesKt.to("play_share_id", strOptString3), TuplesKt.to("status_code", Integer.valueOf(c16suLIZ.LIZIZ()))))));
        return linkedHashMap;
    }

    public C16SK(C16SM data, InterfaceC20819516Sg trackResponder) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(trackResponder, "trackResponder");
        this.LIZ = data;
        this.LIZIZ = trackResponder;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("marketing_coupon_share", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        this.LJ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        this.LJFF = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZIZ(android.view.ViewGroup r8, final X.C16SM r9) {
        /*
            r7 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.16SY r0 = r9.LJ()
            r3 = 0
            if (r0 != 0) goto L12
            return r3
        L12:
            android.content.Context r0 = r8.getContext()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r0)
            r1 = 2131568800(0x7f0d28a0, float:1.8763208E38)
            r0 = 0
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r2, r1, r8, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r0 = 8
            r5.setVisibility(r0)
            r0 = 2131402534(0x7f0a9f26, float:1.842598E38)
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            android.widget.TextView r4 = (android.widget.TextView) r4
            X.16SW r0 = r9.LJII()
            if (r0 == 0) goto Ld9
            X.16SU r0 = r0.LIZIZ()
            if (r0 == 0) goto Ld9
            java.lang.String r0 = r0.LIZ()
        L43:
            org.json.JSONObject r1 = X.C785440Ukl.LIZ(r0)
            java.lang.String r0 = "status"
            int r6 = r1.optInt(r0)
            X.16SY r0 = r9.LJ()
            if (r0 == 0) goto L57
            java.lang.String r3 = r0.LIZ()
        L57:
            org.json.JSONObject r2 = X.C785440Ukl.LIZ(r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "play_status_"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = r2.optString(r0)
            r1 = 1
            if (r3 == 0) goto La5
            int r0 = r3.length()
            if (r0 == 0) goto La5
            r0 = 2131402533(0x7f0a9f25, float:1.8425979E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
            androidx.appcompat.widget.AppCompatImageView r2 = (androidx.appcompat.widget.AppCompatImageView) r2
            if (r6 == r1) goto Lc1
            r0 = 2
            if (r6 == r0) goto La9
            r0 = 3
            if (r6 == r0) goto Lc1
        L89:
            r1 = -1053818880(0xffffffffc1300000, float:-11.0)
            android.content.Context r0 = r5.getContext()
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r0, r1)
            r5.setTranslationY(r0)
            r4.setText(r3)
            java.util.List<X.16Sk> r1 = r7.LJFF
            X.16SP r0 = new X.16SP
            r0.<init>()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
        La5:
            r8.addView(r5)
            return r5
        La9:
            r0 = 2131233495(0x7f080ad7, float:1.808313E38)
            r2.setBackgroundResource(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            android.content.Context r1 = r5.getContext()
            r0 = 1108344832(0x42100000, float:36.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            com.bytedance.dux.indicator.IndicatorExternalsKt.LIZ(r2, r0)
            goto L89
        Lc1:
            r0 = 2131233494(0x7f080ad6, float:1.8083127E38)
            r2.setBackgroundResource(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            android.content.Context r1 = r5.getContext()
            r0 = 1104150528(0x41d00000, float:26.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            int r0 = (int) r0
            com.bytedance.dux.indicator.IndicatorExternalsKt.LIZ(r2, r0)
            goto L89
        Ld9:
            r0 = r3
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16SK.LIZIZ(android.view.ViewGroup, X.16SM):android.view.View");
    }

    public final void LIZ(final ViewGroup anchor, final C16SM c16sm, final String str) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        if (c16sm == null || this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        TimonTransmit.android_view_View_post(anchor, new Runnable() { // from class: X.16SL
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x00aa  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00e2  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0172  */
            /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 526
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C16SL.run():void");
            }
        });
    }
}

package X;

import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.functions.Function0;

/* renamed from: X.18hD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21394018hD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, final Aweme aweme, final int i) {
        final String openUrl;
        AwemeRawAd awemeRawAdLIZIZ;
        final String str = "/summercharge/turnarounds/image/";
        if (context == null) {
            return;
        }
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            openUrl = awemeRawAdLIZIZ.getOpenUrl();
        } else {
            openUrl = null;
        }
        CommercializeGlueService.LJJIFFI().LJIJJ().LIZ(context, aweme, new Function0<String>() { // from class: com.ss.android.ugc.aweme.ad.feed.summercharge.AdSummerChargeOpenUtils$openSchemeWithParams$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00dc A[PHI: r9
              0x00dc: PHI (r9v1 int) = (r9v0 int), (r9v3 int), (r9v3 int), (r9v3 int) binds: [B:43:0x00d8, B:23:0x003d, B:25:0x0043, B:27:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:47:0x00e0  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.String invoke() throws org.json.JSONException {
                /*
                    r11 = this;
                    java.lang.String r0 = r2
                    r10 = 1
                    if (r0 == 0) goto Le9
                    int r0 = r0.length()
                    if (r0 == 0) goto Le9
                    r0 = 0
                Lc:
                    r6 = 0
                    if (r0 != 0) goto L83
                    java.lang.String r0 = r2
                    android.net.Uri r8 = android.net.Uri.parse(r0)
                    int r0 = r3
                    if (r0 != r10) goto Le6
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4
                    if (r0 == 0) goto Ld5
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
                    if (r0 == 0) goto Ld5
                    com.ss.android.ugc.aweme.feed.model.SummerCharge r1 = r0.getSummerCharge()
                    if (r1 == 0) goto Ld6
                    com.ss.android.ugc.aweme.feed.model.TransferInfo r0 = r1.getTransferInfo()
                    if (r0 == 0) goto Ld6
                    java.lang.Integer r0 = r0.getTransferEndFrame()
                    if (r0 == 0) goto Ld6
                    int r9 = r0.intValue()
                L39:
                    com.ss.android.ugc.aweme.feed.model.PreloadResources r0 = r1.getPreloadResources()
                    if (r0 == 0) goto Ldc
                    com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getTransitionImage()
                    if (r0 == 0) goto Ldc
                    java.lang.String r0 = r0.getUri()
                    if (r0 == 0) goto Ldc
                    r6 = r0
                L4c:
                    java.lang.String r1 = r8.getHost()
                    java.lang.String r0 = "challenge"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    java.lang.String r5 = "aweme_id"
                    java.lang.String r7 = "feed_turnarounds_path"
                    java.lang.String r3 = "feed_turnarounds_frame"
                    java.lang.String r2 = "feed_turnarounds"
                    if (r0 == 0) goto L84
                    android.net.Uri$Builder r1 = r8.buildUpon()
                    java.lang.String r0 = r5
                    android.net.Uri$Builder r1 = r1.appendQueryParameter(r7, r0)
                    java.lang.String r0 = "1"
                    android.net.Uri$Builder r1 = r1.appendQueryParameter(r2, r0)
                    java.lang.String r0 = java.lang.String.valueOf(r9)
                    android.net.Uri$Builder r0 = r1.appendQueryParameter(r3, r0)
                    android.net.Uri$Builder r0 = r0.appendQueryParameter(r5, r6)
                    java.lang.String r6 = r0.toString()
                L80:
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                L83:
                    return r6
                L84:
                    org.json.JSONObject r4 = new org.json.JSONObject
                    r4.<init>()
                    r4.put(r2, r10)
                    r4.put(r3, r9)
                    java.lang.String r1 = "feed_turnarounds_view_id"
                    r0 = 2131363042(0x7f0a04e2, float:1.8345882E38)
                    r4.put(r1, r0)
                    java.lang.String r0 = r5
                    r4.put(r7, r0)
                    r4.put(r5, r6)
                    java.lang.String r3 = "ad_ui_control_params"
                    java.lang.String r1 = r8.getQueryParameter(r3)
                    if (r1 == 0) goto Lcf
                    int r0 = r1.length()
                    if (r0 == 0) goto Lcf
                    org.json.JSONObject r2 = new org.json.JSONObject
                    r2.<init>(r1)
                Lb2:
                    java.lang.String r0 = "feed_turnarounds_params"
                    r2.put(r0, r4)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                    android.net.Uri r0 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.removeQueryParameterSafely(r8, r3)
                    android.net.Uri$Builder r1 = r0.buildUpon()
                    java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
                    android.net.Uri$Builder r0 = r1.appendQueryParameter(r3, r0)
                    java.lang.String r6 = r0.toString()
                    goto L80
                Lcf:
                    org.json.JSONObject r2 = new org.json.JSONObject
                    r2.<init>()
                    goto Lb2
                Ld5:
                    r1 = r6
                Ld6:
                    r9 = 82
                    if (r1 == 0) goto Ldc
                    goto L39
                Ldc:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4
                    if (r0 == 0) goto L4c
                    java.lang.String r6 = r0.getAid()
                    goto L4c
                Le6:
                    java.lang.String r6 = r2
                    goto L80
                Le9:
                    r0 = 1
                    goto Lc
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.summercharge.AdSummerChargeOpenUtils$openSchemeWithParams$1.invoke():java.lang.Object");
            }
        });
    }
}

package X;

import com.bytedance.android.ad.adtracker.AdTrackerSDK;
import com.bytedance.android.ad.adtracker.model.C2STrackEvent;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.track.TrackSDKHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12YV, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12YV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String trackLabel, List list) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        TrackSDKHelper.LIZ().onC2SEvent(new C2STrackEvent(0L, list, trackLabel, false, -1L, null, null, null));
    }

    public static void LIZLLL(String trackLabel, List list, Long l, String str) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        LJ(trackLabel, list, l, str, null);
    }

    public static void LIZJ(String trackLabel, UrlModel urlModel, Long l, String str) {
        List<String> urlList;
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        if (urlModel != null) {
            urlList = urlModel.getUrlList();
        } else {
            urlList = null;
        }
        LJ(trackLabel, urlList, l, str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZ(java.lang.Long r10, boolean r11, java.lang.String r12, java.lang.String r13) {
        /*
            kotlin.Lazy r9 = com.ss.android.ugc.aweme.commercialize.setting.SendTrackUnifyOptExp.LIZIZ
            java.lang.Object r0 = r9.getValue()
            X.087O r0 = (X.C087O) r0
            boolean r0 = r0.LIZ()
            r2 = 0
            if (r0 != 0) goto L17
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.<init>(r0, r2)
            return r1
        L17:
            r6 = 1
            if (r13 == 0) goto Lef
            int r0 = r13.length()
            if (r0 == 0) goto Lef
            if (r10 == 0) goto Lef
            java.lang.String r5 = "realtime_click"
            java.lang.String r3 = "click"
            java.lang.String r4 = "show"
            if (r12 == 0) goto Le7
            boolean r0 = android.text.TextUtils.equals(r4, r12)
            if (r0 != 0) goto L3c
            boolean r0 = android.text.TextUtils.equals(r3, r12)
            if (r0 != 0) goto L3c
            boolean r0 = android.text.TextUtils.equals(r5, r12)
            if (r0 == 0) goto Le7
        L3c:
            int r8 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJIIL(r13)
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r1 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            java.lang.String r0 = r10.toString()
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = r1.LJIIJJI(r0)
            if (r7 == 0) goto Ldf
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto Ldf
            int r0 = r0.getRit()
            if (r8 != r0) goto Ldf
            java.lang.Object r0 = r9.getValue()
            X.087O r0 = (X.C087O) r0
            java.lang.Integer[] r1 = r0.LIZIZ()
            if (r1 == 0) goto L7b
            int r0 = r1.length
            if (r0 == 0) goto L7b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 == r6) goto L7b
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.<init>(r0, r2)
            return r1
        L7b:
            if (r11 == 0) goto Ld7
            if (r12 == 0) goto L98
            int r1 = r12.hashCode()
            r0 = -1408181836(0xffffffffac10d9b4, float:-2.058448E-12)
            if (r1 == r0) goto Lb7
            r0 = 3529469(0x35dafd, float:4.94584E-39)
            if (r1 == r0) goto La0
            r0 = 94750088(0x5a5c588, float:1.5589087E-35)
            if (r1 != r0) goto L98
            boolean r0 = r12.equals(r3)
            if (r0 != 0) goto Lbe
        L98:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.<init>(r0, r2)
            return r1
        La0:
            boolean r0 = r12.equals(r4)
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getTrackUrlList()
            if (r0 == 0) goto L98
            java.util.List r1 = r0.getUrlList()
            goto Lce
        Lb7:
            boolean r0 = r12.equals(r5)
            if (r0 != 0) goto Lbe
            goto L98
        Lbe:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getClickTrackUrlList()
            if (r0 == 0) goto L98
            java.util.List r1 = r0.getUrlList()
        Lce:
            if (r1 == 0) goto L98
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L98
            r2 = r1
        Ld7:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.<init>(r0, r2)
            return r1
        Ldf:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.<init>(r0, r2)
            return r1
        Le7:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.<init>(r0, r2)
            return r1
        Lef:
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.<init>(r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12YV.LIZ(java.lang.Long, boolean, java.lang.String, java.lang.String):kotlin.Pair");
    }

    public static void LJ(String trackLabel, List list, Long l, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        if (((Boolean) LIZ(l, false, trackLabel, str).getFirst()).booleanValue()) {
            return;
        }
        LJFF(trackLabel, list, l, str, jSONObject);
    }

    public static void LJFF(String str, List list, Long l, String str2, JSONObject jSONObject) {
        long jLongValue;
        if (list != null && !list.isEmpty()) {
            AdTrackerSDK adTrackerSDKLIZ = TrackSDKHelper.LIZ();
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            adTrackerSDKLIZ.onC2SEvent(new C2STrackEvent(jLongValue, list, str, true, -1L, str2, jSONObject, null));
        }
    }
}

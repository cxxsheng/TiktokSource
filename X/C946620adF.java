package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.aweme.CommerceLabelStruct;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0adF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946620adF extends FeedKtAsyncPresenter {
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        String nickname;
        CommerceLabelStruct ecomTopStoreLabel;
        String strOptString;
        String strOptString2;
        String aid;
        String authorUid;
        String extra;
        Integer numValueOf;
        String requestId;
        String aid2;
        String authorUid2;
        String strOptString3;
        String strOptString4;
        String string;
        AwemeRawAd awemeRawAdLIZIZ;
        String string2;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId;
        AnchorInfo anchorInfo;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("asyncPageSelected, nickName: ");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(", thread: ");
        sb.append(ThreadMethodProxy.currentThread());
        ALog.d("EcomTagStorePresenter", StringBuilderCache.release(sb));
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            ecomTopStoreLabel = awemeLJJIJLIJ2.getEcomTopStoreLabel();
        } else {
            ecomTopStoreLabel = null;
        }
        if (getQuery().LJIIZILJ() && ecomTopStoreLabel != null) {
            JSONObject jSONObjectLIZ = C405390FoE.LIZ(ecomTopStoreLabel);
            String str = "";
            if (jSONObjectLIZ == null) {
                strOptString = "";
                strOptString2 = "";
            } else {
                strOptString2 = jSONObjectLIZ.optString("shop_id", "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                strOptString = jSONObjectLIZ.optString("entrance_location", "");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            }
            ALog.i("EcomTagStorePresenter", "mobShow, shopId: " + strOptString2 + ", entranceLocation: " + strOptString);
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
            pairArr[1] = TuplesKt.to("store_type", "shop");
            pairArr[2] = TuplesKt.to("shop_id", strOptString2);
            pairArr[3] = TuplesKt.to("entrance_location", strOptString);
            String str2 = this.h;
            if (str2 == null) {
                str2 = "";
            }
            pairArr[4] = TuplesKt.to("store_source_page", str2);
            pairArr[5] = TuplesKt.to("store_group_type", UGCMonitor.TYPE_VIDEO);
            Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null) {
                aid = awemeLJJIJLIJ3.getAid();
            } else {
                aid = null;
            }
            pairArr[6] = TuplesKt.to("pre_group_id", aid);
            Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
            if (awemeLJJIJLIJ4 != null) {
                authorUid = awemeLJJIJLIJ4.getAuthorUid();
            } else {
                authorUid = null;
            }
            pairArr[7] = TuplesKt.to("pre_group_user_id", authorUid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_store_entrance", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.ecom.store.EcomTagStorePresenter", "com.ss.android.ugc.aweme.feed.ecom.store.EcomTagStorePresenter", "mobShow", "()V", "0");
            Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
            if (awemeLJJIJLIJ5 != null && (anchorInfo = awemeLJJIJLIJ5.getAnchorInfo()) != null) {
                extra = anchorInfo.getExtra();
            } else {
                extra = null;
            }
            JSONObject jSONObjectLJJJJLI = LJJJJLI(extra);
            Pair[] pairArr2 = new Pair[12];
            pairArr2[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
            String str3 = this.h;
            if (str3 == null) {
                str3 = "";
            }
            pairArr2[1] = TuplesKt.to("enter_from", str3);
            pairArr2[2] = TuplesKt.to("shop_id", strOptString2);
            Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
            if (awemeLJJIJLIJ6 != null) {
                numValueOf = Integer.valueOf(awemeLJJIJLIJ6.getFollowStatus());
            } else {
                numValueOf = null;
            }
            pairArr2[3] = TuplesKt.to("follow_status", String.valueOf(numValueOf));
            Aweme awemeLJJIJLIJ7 = LJJIJLIJ();
            if (awemeLJJIJLIJ7 != null) {
                requestId = awemeLJJIJLIJ7.getRequestId();
            } else {
                requestId = null;
            }
            pairArr2[4] = TuplesKt.to("request_id", requestId);
            pairArr2[5] = TuplesKt.to("video_toshop_type", "up");
            Aweme awemeLJJIJLIJ8 = LJJIJLIJ();
            if (awemeLJJIJLIJ8 != null) {
                aid2 = awemeLJJIJLIJ8.getAid();
            } else {
                aid2 = null;
            }
            pairArr2[6] = TuplesKt.to("group_id", aid2);
            Aweme awemeLJJIJLIJ9 = LJJIJLIJ();
            if (awemeLJJIJLIJ9 != null) {
                authorUid2 = awemeLJJIJLIJ9.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            pairArr2[7] = TuplesKt.to("author_id", authorUid2);
            if (jSONObjectLJJJJLI == null || (strOptString3 = jSONObjectLJJJJLI.optString("promotion_id")) == null) {
                strOptString3 = "";
            }
            pairArr2[8] = TuplesKt.to("commodity_id", strOptString3);
            if (jSONObjectLJJJJLI == null || (strOptString4 = jSONObjectLJJJJLI.optString("promotion_source")) == null) {
                strOptString4 = "";
            }
            pairArr2[9] = TuplesKt.to("commodity_type", strOptString4);
            Aweme awemeLJJIJLIJ10 = LJJIJLIJ();
            if (awemeLJJIJLIJ10 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ10)) == null || (creativeId = awemeRawAdLIZIZ2.getCreativeId()) == null || (string = creativeId.toString()) == null) {
                string = "";
            }
            pairArr2[10] = TuplesKt.to("cid", string);
            Aweme awemeLJJIJLIJ11 = LJJIJLIJ();
            if (awemeLJJIJLIJ11 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJIJLIJ11)) != null && (string2 = Integer.valueOf(awemeRawAdLIZIZ.getAdType()).toString()) != null) {
                str = string2;
            }
            pairArr2[11] = TuplesKt.to("ad_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("product_entrance_show_toshop", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr2), "com.ss.android.ugc.aweme.feed.ecom.store.EcomTagStorePresenter", "com.ss.android.ugc.aweme.feed.ecom.store.EcomTagStorePresenter", "mobShow", "()V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJJJJLI(java.lang.String r6) {
        /*
            r5 = this;
            r1 = 0
            if (r6 == 0) goto Lb
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Exception -> L21
            if (r0 != 0) goto Lb
            r0 = 0
            goto Lc
        Lb:
            r0 = 1
        Lc:
            if (r0 == 0) goto L14
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L21
            r0.<init>()     // Catch: java.lang.Exception -> L21
            goto L1d
        L14:
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch: java.lang.Exception -> L21
            r0.<init>(r6)     // Catch: java.lang.Exception -> L21
            org.json.JSONObject r0 = r0.optJSONObject(r1)     // Catch: java.lang.Exception -> L21
        L1d:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L21
            return r0
        L21:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.eco.sto.eco45"
            java.lang.String r0 = "gjsonobj1fjsonar"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C946620adF.LJJJJLI(java.lang.String):org.json.JSONObject");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        CommerceLabelStruct ecomTopStoreLabel;
        Intrinsics.checkNotNullParameter(view, "view");
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (ecomTopStoreLabel = aweme.getEcomTopStoreLabel()) != null) {
            getQuery().LJJ(new ALambdaS544S0200000_19(this, ecomTopStoreLabel, 54));
        }
    }
}

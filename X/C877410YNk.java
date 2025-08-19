package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.model.AdLabelPosition;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.SingleColumnLabelPosition;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YNk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877410YNk {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJIILIIL(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null || awemeRawAd.getSystemOrigin() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIILJJIL(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null || awemeRawAd.getOriginalSystemOrigin() != 72) {
            return false;
        }
        return true;
    }

    public static String LIZIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdStyleType() == 13) {
            return "click_into_shop";
        }
        return "click_video_link";
    }

    @JvmStatic
    public static final String LJIIJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null) {
            if (aweme.isMultiImage()) {
                return "commodity_image_ad";
            }
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        return LJIIJJI(awemeRawAdLIZIZ);
    }

    @JvmStatic
    public static final long LIZJ(Aweme aweme) {
        AwemeStatistics statistics;
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || (statistics = aweme.getStatistics()) == null) {
            return 0L;
        }
        long commentCount = statistics.getCommentCount();
        if (AwemeRawAdExtensions.getAdCommentStruct(aweme) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isCommentAreaSwitch() && commentCount > 0) {
            return commentCount + 1;
        }
        return commentCount;
    }

    public static long LIZLLL(String str) {
        Object objCreateFailure;
        long jOptLong = 0;
        if (str != null) {
            try {
                jOptLong = new JSONObject(str).optLong("creative_id");
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.sea16", "gcre1id", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        return jOptLong;
    }

    public static String LJ(String str) {
        String strOptString;
        Object objCreateFailure;
        try {
            strOptString = new JSONObject(str).optString("creative_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            try {
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.sea16", "gcre1idstr2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
                return strOptString;
            }
        } catch (Throwable th2) {
            th = th2;
            strOptString = "";
        }
        Result.m1865boximpl(objCreateFailure);
        return strOptString;
    }

    public static String LJFF(String str) {
        String strOptString;
        Object objCreateFailure;
        try {
            strOptString = new JSONObject(str).optString("live_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            try {
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.sea16", "glivid", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
                return strOptString;
            }
        } catch (Throwable th2) {
            th = th2;
            strOptString = "";
        }
        Result.m1865boximpl(objCreateFailure);
        return strOptString;
    }

    @JvmStatic
    public static final String LJII(AwemeRawAd awemeRawAd) {
        String creativeIdStr;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(awemeRawAd, "<this>");
        AdEventData adEventData = awemeRawAd.getAdEventData();
        if (adEventData != null && adEventData.getDocId() > 0) {
            AdEventData adEventData2 = awemeRawAd.getAdEventData();
            if (adEventData2 != null) {
                lValueOf = Long.valueOf(adEventData2.getDocId());
            } else {
                lValueOf = null;
            }
            creativeIdStr = String.valueOf(lValueOf);
        } else {
            creativeIdStr = awemeRawAd.getCreativeIdStr();
        }
        if (creativeIdStr == null) {
            return "";
        }
        return creativeIdStr;
    }

    @JvmStatic
    public static final String LJIIIIZZ(Aweme aweme) {
        String requestId;
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme == null || aweme.getRequestId() == null) {
            requestId = "";
        } else {
            requestId = aweme.getRequestId();
        }
        String strLIZIZ = c882420Ycn.LIZIZ(requestId);
        if (TextUtils.isEmpty(strLIZIZ)) {
            return "";
        }
        String strOptString = new JSONObject(strLIZIZ).optString("impr_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    public static String LJIIIZ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null) {
            if (awemeRawAd.getAdStyleType() != 25) {
                if (awemeRawAd.getAdStyleType() == 3) {
                    return "brand_ad_video";
                }
                AdEventData adEventData = awemeRawAd.getAdEventData();
                if (adEventData != null && adEventData.getGroupType() == 102) {
                    return "video_text_ad";
                }
                return "product_card";
            }
            return "video_text_ad";
        }
        return "product_card";
    }

    @JvmStatic
    public static final String LJIIJJI(AwemeRawAd awemeRawAd) {
        String str;
        if (awemeRawAd != null && awemeRawAd.getAdStyleType() == 11) {
            str = "video_ad_303";
        } else {
            str = "video_ad_qianchuan";
        }
        if (LJIILJJIL(awemeRawAd)) {
            if (awemeRawAd != null) {
                if (awemeRawAd.isSearchFirstLocalLiveAd()) {
                    return AdEventUtil.INSTANCE.getAdEventTokenType(awemeRawAd, "live_ing_ad_local");
                }
                if (awemeRawAd.getAdStyleType() == 11) {
                    return "video_ad_303_local";
                }
                return "video_ad_local";
            }
            return "video_ad_local";
        }
        return str;
    }

    @JvmStatic
    public static final boolean LJIILL(AwemeRawAd awemeRawAd) {
        SearchData searchAdData;
        AdLabelPosition adLabelPosition;
        SingleColumnLabelPosition single;
        Integer outflow;
        if (awemeRawAd == null || (searchAdData = awemeRawAd.getSearchAdData()) == null || (adLabelPosition = searchAdData.getAdLabelPosition()) == null || (single = adLabelPosition.getSingle()) == null || (outflow = single.getOutflow()) == null || outflow.intValue() != 2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0018  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIILLIIL(com.ss.android.ugc.aweme.feed.model.AwemeRawAd r3) {
        /*
            r2 = 0
            if (r3 == 0) goto L17
            int r1 = r3.getAdStyleType()
            r0 = 17
            if (r1 != r0) goto L29
            r0 = 1
        Lc:
            if (r0 == 0) goto L18
            if (r3 == 0) goto L17
            com.ss.android.ugc.aweme.commercialize.model.Brand3dModel r0 = r3.getBrand3dModel()
            if (r0 == 0) goto L18
        L16:
            r2 = 1
        L17:
            return r2
        L18:
            if (r3 == 0) goto L17
            int r1 = r3.getAdStyleType()
            r0 = 18
            if (r1 != r0) goto L17
            com.ss.android.ugc.aweme.commercialize.model.Brand3dModel r0 = r3.getBrand3dModel()
            if (r0 == 0) goto L17
            goto L16
        L29:
            r0 = 0
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C877410YNk.LJIILLIIL(com.ss.android.ugc.aweme.feed.model.AwemeRawAd):boolean");
    }

    @JvmStatic
    public static final boolean LJIIZILJ(C0YOR c0yor) {
        Integer numLIZJ;
        Aweme awemeLIZLLL;
        AwemeRawAd awemeRawAdLIZIZ;
        if ((c0yor == null || (numLIZJ = c0yor.LIZJ()) == null || numLIZJ.intValue() != 17 || (awemeLIZLLL = c0yor.LIZLLL()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) == null || awemeRawAdLIZIZ.getBrand3dModel() == null) && !LJIJ(c0yor)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIJ(C0YOR c0yor) {
        Integer numLIZJ;
        Aweme awemeLIZLLL;
        AwemeRawAd awemeRawAdLIZIZ;
        if (c0yor != null && (numLIZJ = c0yor.LIZJ()) != null && numLIZJ.intValue() == 18 && (awemeLIZLLL = c0yor.LIZLLL()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null && awemeRawAdLIZIZ.getBrand3dModel() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final boolean LJIIL(AwemeRawAd awemeRawAd) {
        T displayType;
        String strOptString;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        T tValueOf = 0;
        tValueOf = 0;
        tValueOf = 0;
        if (awemeRawAd != null) {
            displayType = awemeRawAd.getDisplayType();
        } else {
            displayType = 0;
        }
        objectRef.element = displayType;
        if (displayType == 0) {
            if (awemeRawAd != null) {
                try {
                    String logExtra = awemeRawAd.getLogExtra();
                    if (logExtra != null && (strOptString = new JSONObject(logExtra).optString("display_type")) != null) {
                        tValueOf = Long.valueOf(Long.parseLong(strOptString));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.sea16", "isbraref4", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            objectRef.element = tValueOf;
            Result.m1866constructorimpl(Unit.INSTANCE);
        }
        Long l = (Long) objectRef.element;
        if (l != null && l.longValue() >= 64) {
            return true;
        }
        return false;
    }

    public static JSONObject LIZ(Aweme aweme) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        Object objCreateFailure;
        String enterFrom;
        String listResultType;
        String innerReRankSearchId;
        Object innerReRankSearchId2;
        JSONObject jSONObject = new JSONObject();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            try {
                String logExtra = awemeRawAdLIZIZ.getLogExtra();
                if (logExtra == null) {
                    logExtra = "";
                }
                objCreateFailure = new JSONObject(logExtra);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.sea16", "buseap", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            String enterFrom2 = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject2 = (JSONObject) objCreateFailure;
            if (jSONObject2 != null) {
                com.ss.android.ugc.aweme.feed.model.search.SearchData searchData = aweme.getSearchData();
                if (searchData != null) {
                    innerReRankSearchId = searchData.getInnerReRankSearchId();
                } else {
                    innerReRankSearchId = null;
                }
                if (TextUtils.isEmpty(innerReRankSearchId)) {
                    innerReRankSearchId2 = jSONObject2.opt("search_id");
                } else {
                    com.ss.android.ugc.aweme.feed.model.search.SearchData searchData2 = aweme.getSearchData();
                    if (searchData2 != null) {
                        innerReRankSearchId2 = searchData2.getInnerReRankSearchId();
                    } else {
                        innerReRankSearchId2 = null;
                    }
                }
                jSONObject.put("search_id", innerReRankSearchId2);
            }
            jSONObject.put("search_result_id", LJII(awemeRawAdLIZIZ));
            jSONObject.put("list_item_id", awemeRawAdLIZIZ.getCreativeIdStr());
            jSONObject.put("value", awemeRawAdLIZIZ.getCreativeIdStr());
            AdEventData adEventData = awemeRawAdLIZIZ.getAdEventData();
            if (adEventData != null) {
                enterFrom = adEventData.getEnterFrom();
            } else {
                enterFrom = null;
            }
            jSONObject.put("search_enter_from_merge", enterFrom);
            AdEventData adEventData2 = awemeRawAdLIZIZ.getAdEventData();
            if (adEventData2 != null) {
                listResultType = adEventData2.getListResultType();
            } else {
                listResultType = null;
            }
            jSONObject.put("list_result_type", listResultType);
            jSONObject.put("is_ad", "true");
            jSONObject.put("result_source", "ad");
            if (LJIILJJIL(awemeRawAdLIZIZ)) {
                jSONObject.put("is_other_channel", "effective_ad");
                AdEventData adEventData3 = awemeRawAdLIZIZ.getAdEventData();
                if (adEventData3 != null) {
                    enterFrom2 = adEventData3.getEnterFrom();
                }
                jSONObject.put("enter_from", enterFrom2);
            }
        }
        return jSONObject;
    }

    @JvmStatic
    public static final boolean LJIJI(AwemeRawAd awemeRawAd, String str) {
        if (!C193I.LJIIJJI(str) || awemeRawAd == null || awemeRawAd.isHardAd()) {
            return false;
        }
        if (LJIILJJIL(awemeRawAd) && C0G0D.LJI(Integer.valueOf(awemeRawAd.getLocalAssetType())) <= 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final SpannableString LJI(Context context, AwemeRawAd awemeRawAd, final Drawable drawable) {
        String strLJ;
        List<AdQpons> adQpons;
        AdQpons adQpons2;
        if (awemeRawAd != null && drawable != null && context != null) {
            SearchData searchAdData = awemeRawAd.getSearchAdData();
            if (searchAdData == null || (adQpons = searchAdData.getAdQpons()) == null || (adQpons2 = (AdQpons) CollectionsKt___CollectionsKt.firstOrNull((List) adQpons)) == null || (strLJ = adQpons2.LJ()) == null) {
                strLJ = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('x');
            sb.append(strLJ);
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            drawable.setBounds(0, 0, UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d));
            final int iDp2px = UnitUtils.dp2px(5.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan(drawable, iDp2px) { // from class: X.08b9
                public final int a;
                public final int b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(drawable);
                    Intrinsics.checkNotNullParameter(drawable, "drawable");
                    this.a = 0;
                    this.b = iDp2px;
                }

                @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    Intrinsics.checkNotNullParameter(text, "text");
                    return this.a + super.getSize(paint, text, i, i2, fontMetricsInt) + this.b;
                }

                @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    Drawable drawable2 = getDrawable();
                    Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                    int i6 = ((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable2.getBounds().bottom / 2);
                    canvas.save();
                    canvas.translate(f + this.a, i6);
                    drawable2.draw(canvas);
                    canvas.restore();
                }
            }, 0, 1, 1);
            return spannableString;
        }
        return null;
    }
}

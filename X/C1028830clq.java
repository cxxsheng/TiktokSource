package X;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.IVideoZoomController;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0clq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028830clq {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(Aweme aweme) {
        String extra;
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        try {
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
                if (extra.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    extra = null;
                }
                if (extra != null) {
                    JSONObject jSONObjectOptJSONObject = new JSONArray(extra).optJSONObject(0);
                    if (jSONObjectOptJSONObject != null) {
                        return jSONObjectOptJSONObject;
                    }
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.eca", "awextj", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static final boolean LIZLLL(Integer num) {
        if (num != null) {
            if (num.intValue() == 1 || num.intValue() == 2 || num.intValue() == 3 || num.intValue() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJ(JSONObject jSONObject) {
        String string;
        String string2;
        String string3;
        InterfaceC1384310m1C interfaceC1384310m1CLIZLLL = C19452010wl.LIZIZ.LIZLLL();
        if (jSONObject != null) {
            string = JSONObjectProtectorUtils.getString(jSONObject, "enter_from");
        } else {
            string = null;
        }
        if (!interfaceC1384310m1CLIZLLL.LIZLLL(string)) {
            return false;
        }
        if (jSONObject != null) {
            string2 = JSONObjectProtectorUtils.getString(jSONObject, "enter_method");
        } else {
            string2 = null;
        }
        if (!StringsKt__StringsJVMKt.equals$default(string2, "click_comment_icon", false, 2, null)) {
            if (jSONObject != null) {
                string3 = JSONObjectProtectorUtils.getString(jSONObject, "enter_method");
            } else {
                string3 = null;
            }
            if (!StringsKt__StringsJVMKt.equals$default(string3, "click_danmu", false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            java.lang.String r5 = "click"
            java.lang.String r8 = "draw_ad"
            if (r9 == 0) goto Lb5
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r9)
            if (r0 == 0) goto Lb5
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r9)
            if (r0 == 0) goto Lb5
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Lb5
            r0.longValue()
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r9.getAnchorInfo()
            java.lang.String r6 = "anchor_type"
            java.lang.String r3 = ""
            if (r0 == 0) goto L55
            java.lang.String r1 = r0.getLogExtra()
            if (r1 == 0) goto L55
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L38
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L38
            java.lang.String r7 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r6)     // Catch: java.lang.Throwable -> L38
            kotlin.Result.m1866constructorimpl(r7)     // Catch: java.lang.Throwable -> L38
            goto L4b
        L38:
            r7 = move-exception
            java.lang.String r4 = "c.s.a.u.aw.com2.sd.an.eca"
            java.lang.String r2 = "senade"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r4, r2, r1, r0)
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
            kotlin.Result.m1866constructorimpl(r7)
        L4b:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r7)
            if (r0 == 0) goto L53
            r7 = r3
            goto L56
        L53:
            if (r7 != 0) goto L56
        L55:
            r7 = r3
        L56:
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r1 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r9)
            r4 = 0
            X.12Zc r2 = r1.LJ(r8, r0, r5, r4)
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r9.getAnchorInfo()
            if (r0 == 0) goto L6f
            java.lang.String r1 = r0.getId()
            if (r1 != 0) goto L70
        L6f:
            r1 = r3
        L70:
            java.lang.String r0 = "anchor_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r9.getAnchorInfo()
            if (r0 == 0) goto L82
            java.lang.Integer r0 = r0.getType()
            if (r0 == 0) goto L82
            r3 = r0
        L82:
            java.lang.String r0 = "original_anchor_type"
            r2.LIZJ(r3, r0)
            r2.LIZJ(r7, r6)
            r2.LJIIIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r5)
            if (r0 == 0) goto Lb5
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r3 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r9)
            X.0aD4 r0 = com.ss.android.ugc.aweme.commercialize.service.ISendTrackService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.commercialize.service.ISendTrackService r2 = X.C930390aD4.LIZ()
            if (r3 == 0) goto Lb2
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r3.getClickTrackUrlList()
            java.lang.Long r0 = r3.getCreativeId()
            java.lang.String r4 = r3.getLogExtra()
        Lae:
            r2.LIZ(r5, r1, r0, r4)
            return
        Lb2:
            r1 = r4
            r0 = r4
            goto Lae
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1028830clq.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static String LIZJ(View view, String str) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createJumpSourceBtmToken(str, pageFinderVia, null);
    }

    public static void LJI(C964860b6f c964860b6f, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", c964860b6f.LIZ);
        jSONObject.put("id", "");
        jSONObject.put("source", 1);
        int i = c964860b6f.LIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        EventBusWrapper.post(new C16YH(new AnchorTransData("user_click", i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str, "", 1, "", c964860b6f.LIZIZ, null)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, X.0ck7, com.bytedance.android.shopping.api.IVideoZoomController] */
    public static void LIZIZ(int i, Aweme aweme, String str, Activity activity, View view, final OnShowHeightChangeListener onShowHeightChangeListener) throws JSONException {
        AnchorInfo anchorInfo;
        String openUrl;
        String string;
        Long creativeId;
        String string2;
        Long creativeId2;
        AnchorInfo anchorInfo2;
        String openUrl2;
        Long creativeId3;
        String string3;
        AnchorInfo anchorInfo3;
        String openUrl3;
        AnchorInfo anchorInfo4;
        String openUrl4;
        AnchorInfo anchorInfo5;
        String openUrl5;
        Long creativeId4;
        String string4;
        AnchorInfo anchorInfo6;
        Integer type;
        IECAnchorV3Service anchorV3Service;
        int iIntValue = i;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (onShowHeightChangeListener != null) {
            ?? r3 = new IVideoZoomController() { // from class: X.0ck7
                @Override // com.bytedance.android.shopping.api.IVideoZoomController
                public final void zoomVideo(int i2, int i3) {
                    onShowHeightChangeListener.onShowHeightChange(i2, i3);
                }
            };
            IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
            if (iEShoppingService != null && (anchorV3Service = iEShoppingService.getAnchorV3Service()) != 0) {
                anchorV3Service.addVideoZoomControllerImplWeak(r3);
            }
            objectRef.element = r3;
        }
        if (aweme != null && (anchorInfo6 = aweme.getAnchorInfo()) != null && (type = anchorInfo6.getType()) != null) {
            iIntValue = type.intValue();
        }
        if (iIntValue == AnchorBusinessType.EC_MALL_ANCHOR.getTYPE()) {
            if (activity != null) {
                C1027220cjF.LIZIZ().clickFeedMallAnchor(activity, aweme, str, view);
                return;
            }
            return;
        }
        String str2 = "";
        if (iIntValue == AnchorBusinessType.EC_BOOK_ANCHOR.getTYPE()) {
            if (aweme == null || (anchorInfo5 = aweme.getAnchorInfo()) == null || (openUrl5 = anchorInfo5.getOpenUrl()) == null) {
                return;
            }
            Uri.Builder builderBuildUpon = Uri.parse(openUrl5).buildUpon();
            String requestId = aweme.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            builderBuildUpon.appendQueryParameter("request_id", requestId);
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && (creativeId4 = awemeRawAdLIZIZ.getCreativeId()) != null && (string4 = creativeId4.toString()) != null) {
                str2 = string4;
            }
            builderBuildUpon.appendQueryParameter("cid", str2);
            builderBuildUpon.appendQueryParameter("carrier_source", str);
            builderBuildUpon.appendQueryParameter("book_entrance_location", "101");
            SmartRouter.buildRoute(activity, builderBuildUpon.build().toString()).open();
            return;
        }
        if (iIntValue == AnchorBusinessType.AR_ANCHOR.getTYPE()) {
            if (aweme == null || (anchorInfo4 = aweme.getAnchorInfo()) == null || (openUrl4 = anchorInfo4.getOpenUrl()) == null) {
                return;
            }
            SmartRouter.buildRoute(activity, openUrl4).open();
            return;
        }
        if (iIntValue == AnchorBusinessType.EC_SEARCH_ANCHOR.getTYPE()) {
            if (aweme == null || (anchorInfo3 = aweme.getAnchorInfo()) == null || (openUrl3 = anchorInfo3.getOpenUrl()) == null) {
                return;
            }
            SmartRouter.buildRoute(activity, openUrl3).open();
            return;
        }
        if (iIntValue == AnchorBusinessType.EC_SHOP_STORE_ANCHOR.getTYPE()) {
            if (aweme == null || (anchorInfo2 = aweme.getAnchorInfo()) == null || (openUrl2 = anchorInfo2.getOpenUrl()) == null) {
                return;
            }
            Uri.Builder builderBuildUpon2 = Uri.parse(openUrl2).buildUpon();
            String strLIZJ = LIZJ(view, "c70244.d5787");
            if (strLIZJ != null) {
                builderBuildUpon2.appendQueryParameter("source_btm_token", strLIZJ);
            }
            String requestId2 = aweme.getRequestId();
            if (requestId2 == null) {
                requestId2 = "";
            }
            builderBuildUpon2.appendQueryParameter("request_id", requestId2);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && (creativeId3 = awemeRawAdLIZIZ2.getCreativeId()) != null && (string3 = creativeId3.toString()) != null) {
                str2 = string3;
            }
            builderBuildUpon2.appendQueryParameter("cid", str2);
            builderBuildUpon2.appendQueryParameter("store_source_page", str);
            builderBuildUpon2.appendQueryParameter("split", String.valueOf(C2396821IlR.LIZIZ.LJ()));
            Intrinsics.checkNotNull(builderBuildUpon2);
            T t2 = objectRef.element;
            if (t2 != 0) {
                builderBuildUpon2.appendQueryParameter("video_zoom_controller_hash", String.valueOf(t2.hashCode()));
            }
            SmartRouter.buildRoute(activity, builderBuildUpon2.build().toString()).open();
            return;
        }
        if (iIntValue != AnchorBusinessType.EC_STORE_ANCHOR.getTYPE() || aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (openUrl = anchorInfo.getOpenUrl()) == null) {
            return;
        }
        Uri.Builder builderBuildUpon3 = Uri.parse(openUrl).buildUpon();
        String strLIZJ2 = LIZJ(view, "c70244.d5686");
        if (strLIZJ2 != null) {
            builderBuildUpon3.appendQueryParameter("source_btm_token", strLIZJ2);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("1002");
        builderBuildUpon3.appendQueryParameter("flag_wrap_in", ProfileManager.VERSION);
        String requestId3 = aweme.getRequestId();
        if (requestId3 == null) {
            requestId3 = "";
        }
        builderBuildUpon3.appendQueryParameter("request_id", requestId3);
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 == null || (creativeId2 = awemeRawAdLIZIZ3.getCreativeId()) == null || (string = creativeId2.toString()) == null) {
            string = "";
        }
        builderBuildUpon3.appendQueryParameter("cid", string);
        builderBuildUpon3.appendQueryParameter("store_source_page", str);
        builderBuildUpon3.appendQueryParameter("ecom_scene_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        Intrinsics.checkNotNull(builderBuildUpon3);
        T t3 = objectRef.element;
        if (t3 != 0) {
            builderBuildUpon3.appendQueryParameter("video_zoom_controller_hash", String.valueOf(t3.hashCode()));
        }
        String string5 = builderBuildUpon3.build().toString();
        Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ4 != null && (creativeId = awemeRawAdLIZIZ4.getCreativeId()) != null) {
            try {
                JSONObject jSONObjectPutOpt = C1027390cjW.LIZLLL(Uri.parse(openUrl).getQueryParameter("entrance_info")).putOpt("cid", String.valueOf(creativeId.longValue()));
                AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ5 == null || (string2 = Integer.valueOf(awemeRawAdLIZIZ5.getAdType()).toString()) == null) {
                    string2 = "";
                }
                JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("ad_type", string2);
                String requestId4 = aweme.getRequestId();
                if (requestId4 != null) {
                    str2 = requestId4;
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPutOpt2.putOpt("request_id", str2));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                string5 = C028W.LIZ(string5, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.eca", "clecvianc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        SmartRouter.buildRoute(activity, string5).open();
    }
}

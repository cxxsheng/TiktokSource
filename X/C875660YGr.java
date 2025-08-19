package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.shop.SearchShopViewHolder;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.TextTag;
import com.ss.android.ugc.aweme.discover.model.UrlStruct;
import com.ss.android.ugc.aweme.discover.model.UserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.common.impl.SearchBcmServiceDelegate;
import com.ss.android.ugc.aweme.search.ecommerce.api.SearchBcmService;
import com.ss.android.ugc.aweme.search.mob.ClickStoreEntranceMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.ShopListEntranceShowMobEvent;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.widget.DouzuanView;
import com.ss.android.ugc.aweme.widget.ImageListView;
import com.ss.android.ugc.aweme.widget.SearchFiveStarsView;
import com.ss.android.ugc.aweme.widget.SearchFiveStarsViewV2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YGr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875660YGr {
    public static final /* synthetic */ int LJJJJIZL = 0;
    public final View LIZ;
    public final RecyclerView.ViewHolder LIZIZ;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final DuxTextView LJFF;
    public final FrameLayout LJI;
    public final LinearLayout LJII;
    public final LinearLayout LJIIIIZZ;
    public final SmartImageView LJIIIZ;
    public final ImageListView LJIIJ;
    public final DuxTextView LJIIJJI;
    public final SearchFiveStarsView LJIIL;
    public final DuxTextView LJIILIIL;
    public final SearchFiveStarsViewV2 LJIILJJIL;
    public final FrameLayout LJIILL;
    public final LinearLayout LJIILLIIL;
    public final ViewGroup LJIIZILJ;
    public final SmartImageView LJIJ;
    public final SmartImageView LJIJI;
    public final DuxTextView LJIJJ;
    public final View LJIJJLI;
    public final DuxTextView LJIL;
    public final SmartImageView LJJ;
    public final DouzuanView LJJI;
    public final DuxTextView LJJIFFI;
    public final DuxTextView LJJII;
    public final DuxTextView LJJIII;
    public final ViewGroup LJJIIJ;
    public final DuxTextView LJJIIJZLJL;
    public final View LJJIIZ;
    public final Lazy LJJIIZI;
    public SearchUser LJJIJ;
    public final FrameLayout LJJIJIIJI;
    public final LottieAnimationView LJJIJIIJIL;
    public final DuxTextView LJJIJIL;
    public final SmartImageView LJJIJL;
    public SearchAggregateCommodity LJJIJLIJ;
    public final C875520YGd LJJIL;
    public final ViewGroup LJJIZ;
    public final SmartImageView LJJJ;
    public final DuxTextView LJJJI;
    public final SmartImageView LJJJIL;
    public final DuxTextView LJJJJ;
    public final ImageView LJJJJI;

    public final String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJJIL.LJJJIL().LJII);
        sb.append('_');
        sb.append(this.LJJIL.LJJJIL().LJJIIZI);
        return StringBuilderCache.release(sb);
    }

    public final JSONObject LIZIZ() throws JSONException {
        String shopId;
        Aweme liveInfo;
        AwemeRawAd awemeRawAdLIZIZ;
        EcomInfo eComInfo;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("search_id", this.LJJIL.LJJJIL().LJIIL);
            SearchUser searchUser = this.LJJIJ;
            if (searchUser == null || (eComInfo = searchUser.getEComInfo()) == null || (shopId = eComInfo.getShopId()) == null) {
                shopId = "";
            }
            jSONObject.put("search_result_id", shopId);
            jSONObject.putOpt("search_jump", 1);
            jSONObject.putOpt("previous_page", C0YNF.LJIIJJI(this.LIZ.getContext()));
            SearchUser searchUser2 = this.LJJIJ;
            if (searchUser2 != null && (liveInfo = searchUser2.getLiveInfo()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(liveInfo)) != null) {
                jSONObject.put("search_result_id", awemeRawAdLIZIZ.getCreativeIdStr());
                jSONObject.putOpt("value", awemeRawAdLIZIZ.getCreativeIdStr());
                jSONObject.putOpt("search_enter_from_merge", C0YNF.LJIIJJI(this.LIZ.getContext()));
                jSONObject.putOpt("is_ad", "true");
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.sho1.sea12", "buseap", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public static boolean LIZJ(JSONObject jSONObject) {
        if (jSONObject.has("width") && jSONObject.has("height") && jSONObject.has("url_list")) {
            return true;
        }
        return false;
    }

    public final Map<String, Object> LJ(String str) {
        PageFinder pageFinderVia;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (str == null) {
            str = "c70791.d0";
        }
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(this.LJ)) {
            pageFinderVia = PageFinder.via(this.LJ);
        } else {
            pageFinderVia = PageFinder.via(this.LIZ);
        }
        Intrinsics.checkNotNull(pageFinderVia);
        return btmSDK.createReportParams(str, pageFinderVia);
    }

    public final void LIZ(SearchUser searchUser) {
        String buttonType;
        TextTag textTag;
        TextTag textTag2;
        int iIntValue;
        int iIntValue2;
        String str;
        ConstraintLayout.LayoutParams layoutParams;
        String textContent;
        UrlStruct textLeftIcon;
        int iIntValue3;
        int iIntValue4;
        String str2;
        ConstraintLayout.LayoutParams layoutParams2;
        UserService userService;
        UserService userService2;
        Set<String> setKeySet;
        String strValueOf;
        Object obj;
        UserService userService3;
        if (searchUser.getUserServiceInfo() != null) {
            List<UserService> userServiceInfo = searchUser.getUserServiceInfo();
            Intrinsics.checkNotNull(userServiceInfo);
            if (userServiceInfo.size() > 1) {
                List<UserService> userServiceInfo2 = searchUser.getUserServiceInfo();
                if (userServiceInfo2 != null && (userService3 = userServiceInfo2.get(0)) != null) {
                    buttonType = userService3.getButtonType();
                } else {
                    buttonType = null;
                }
                if (buttonType != null) {
                    ShopListEntranceShowMobEvent shopListEntranceShowMobEvent = new ShopListEntranceShowMobEvent();
                    Map<String, Object> userServiceLogInfo = searchUser.getUserServiceLogInfo();
                    if (userServiceLogInfo != null && (setKeySet = userServiceLogInfo.keySet()) != null) {
                        for (String str3 : setKeySet) {
                            Intrinsics.checkNotNull(str3);
                            try {
                                Map<String, Object> userServiceLogInfo2 = searchUser.getUserServiceLogInfo();
                                if (userServiceLogInfo2 != null) {
                                    obj = userServiceLogInfo2.get(str3);
                                } else {
                                    obj = null;
                                }
                                strValueOf = String.valueOf(obj);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.sho1.sea12", "biusseri", "org/json/JSONException", ProfileManager.VERSION);
                                strValueOf = "";
                            }
                            shopListEntranceShowMobEvent.LJJI(str3, strValueOf);
                        }
                    }
                    shopListEntranceShowMobEvent.post();
                }
                List<UserService> userServiceInfo3 = searchUser.getUserServiceInfo();
                if (userServiceInfo3 != null && (userService2 = userServiceInfo3.get(0)) != null) {
                    textTag = userService2.getTextTag();
                } else {
                    textTag = null;
                }
                List<UserService> userServiceInfo4 = searchUser.getUserServiceInfo();
                if (userServiceInfo4 != null && (userService = userServiceInfo4.get(1)) != null) {
                    textTag2 = userService.getTextTag();
                } else {
                    textTag2 = null;
                }
                this.LJJJ.setVisibility(8);
                this.LJJJIL.setVisibility(8);
                this.LJJJJ.setVisibility(8);
                if (textTag != null && (textLeftIcon = textTag.getTextLeftIcon()) != null) {
                    Integer width = textLeftIcon.getWidth();
                    if (width != null) {
                        iIntValue3 = width.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    Integer height = textLeftIcon.getHeight();
                    if (height != null) {
                        iIntValue4 = height.intValue();
                    } else {
                        iIntValue4 = 0;
                    }
                    this.LJJJ.setVisibility(0);
                    SmartImageView smartImageView = this.LJJJ;
                    ViewGroup.LayoutParams layoutParams3 = smartImageView.getLayoutParams();
                    if (layoutParams3 != null) {
                        if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                            layoutParams2.dimensionRatio = String.valueOf(layoutParams3.width / layoutParams3.height);
                        }
                        layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        layoutParams3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams3);
                    List<String> urlList = textLeftIcon.getUrlList();
                    if (urlList != null) {
                        str2 = urlList.get(0);
                    } else {
                        str2 = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str2);
                    lightenImageRequestBuilderLoad.resize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    lightenImageRequestBuilderLoad.into(this.LJJJ);
                    lightenImageRequestBuilderLoad.display();
                }
                if (textTag != null && (textContent = textTag.getTextContent()) != null) {
                    this.LJJJI.setText(textContent);
                    String textColor = textTag.getTextColor();
                    if (textColor != null && textColor.length() != 0) {
                        try {
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textTag.getTextColor());
                            if (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor != 0) {
                                this.LJJJI.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.com5.hol.opt.us.sho1.sea12", "biusseri", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("invalid text color: ");
                            sb.append(textTag.getTextColor());
                            C1181120gjT.LIZJ("SearchShopHeaderV2", StringBuilderCache.release(sb), e2);
                        }
                    }
                }
                if (textTag2 != null) {
                    UrlStruct textLeftIcon2 = textTag2.getTextLeftIcon();
                    if (textLeftIcon2 != null) {
                        Integer width2 = textLeftIcon2.getWidth();
                        if (width2 != null) {
                            iIntValue = width2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Integer height2 = textLeftIcon2.getHeight();
                        if (height2 != null) {
                            iIntValue2 = height2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        this.LJJJIL.setVisibility(0);
                        SmartImageView smartImageView2 = this.LJJJIL;
                        ViewGroup.LayoutParams layoutParams4 = smartImageView2.getLayoutParams();
                        if (layoutParams4 != null) {
                            if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                                layoutParams.dimensionRatio = String.valueOf(layoutParams4.width / layoutParams4.height);
                            }
                            layoutParams4.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        } else {
                            layoutParams4 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView2, layoutParams4);
                        List<String> urlList2 = textLeftIcon2.getUrlList();
                        if (urlList2 != null) {
                            str = urlList2.get(0);
                        } else {
                            str = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) str);
                        lightenImageRequestBuilderLoad2.resize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        lightenImageRequestBuilderLoad2.into(this.LJJJIL);
                        lightenImageRequestBuilderLoad2.display();
                    }
                    String textContent2 = textTag2.getTextContent();
                    if (textContent2 != null) {
                        this.LJJJJ.setText(textContent2);
                        this.LJJJJ.setVisibility(0);
                        String textColor2 = textTag2.getTextColor();
                        if (textColor2 != null && textColor2.length() != 0) {
                            try {
                                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textTag2.getTextColor());
                                if (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 != 0) {
                                    this.LJJJJ.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                                    this.LJJJJI.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.com5.hol.opt.us.sho1.sea12", "biusseri", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("invalid text color: ");
                                sb2.append(textTag2.getTextColor());
                                C1181120gjT.LIZJ("SearchShopWindowHeaderV2", StringBuilderCache.release(sb2), e3);
                            }
                        }
                    }
                }
                this.LJJIZ.setVisibility(0);
                return;
            }
        }
        this.LJJIZ.setVisibility(8);
    }

    public final void LJIIIIZZ(String str, boolean z) {
        Aweme liveInfo;
        String str2;
        EcomInfo eComInfo;
        EcomInfo eComInfo2;
        SearchUser searchUser = this.LJJIJ;
        if (searchUser != null) {
            liveInfo = searchUser.getLiveInfo();
        } else {
            liveInfo = null;
        }
        Pair[] pairArr = new Pair[1];
        SearchUser searchUser2 = this.LJJIJ;
        if (searchUser2 != null && (eComInfo = searchUser2.getEComInfo()) != null && eComInfo.getShopType() == 4 && (eComInfo2 = searchUser2.getEComInfo()) != null && eComInfo2.getUserIdentity() == 1) {
            str2 = "shop_card";
        } else {
            str2 = "window_card";
        }
        pairArr[0] = TuplesKt.to("doc_type_nature", str2);
        C0YG4.LJIIJ(liveInfo, "click", str, z, 0L, MapsKt__MapsKt.mutableMapOf(pairArr), 80);
    }

    public final void LJFF(User user, String str, String str2) {
        String uid;
        User user2;
        Set<Map.Entry<String, Object>> setEntrySet;
        if (user == null) {
            return;
        }
        JSONObject jSONObjectLIZIZ = LIZIZ();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("search_params", jSONObjectLIZIZ);
        SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
        if (searchBcmServiceLIZJ != null) {
            searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObjectLIZIZ);
        }
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(str2, pageFinderVia, bcmParams);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getContext(), "//user/profile");
        smartRouteBuildRoute.withParam("uid", user.getUid());
        String secUid = user.getSecUid();
        String str3 = "";
        if (secUid == null) {
            secUid = "";
        }
        smartRouteBuildRoute.withParam("sec_user_id", secUid);
        smartRouteBuildRoute.withParam("enter_from", "search_for_you_list");
        smartRouteBuildRoute.withParam("profile_enterprise_type", user.getCommerceUserLevel());
        smartRouteBuildRoute.withParam("extra_previous_page_position", "main_head");
        smartRouteBuildRoute.withParam("silent_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YFS.LIZIZ(C0YNF.LJIIJJI(this.LIZ.getContext()))));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        smartRouteBuildRoute.withParam("event_map_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YFS.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)));
        smartRouteBuildRoute.withParam("source_btm_token", strCreateJumpSourceBtmToken);
        smartRouteBuildRoute.open();
        SearchResultClickMobEvent searchResultClickMobEventLJI = this.LJJIL.LJI(str);
        Map<String, Object> mapLJ = LJ(str2);
        if (mapLJ != null && (setEntrySet = mapLJ.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                searchResultClickMobEventLJI.LJJI((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        searchResultClickMobEventLJI.post();
        String str4 = this.LJJIL.LJJJIL().LJFF;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            iSearchBusinessServiceLIZIZ.LJIIIZ();
            C0YRF c0yrf = C0YRF.LIZ;
            View view = this.LIZ;
            int adapterPosition = this.LIZIZ.getAdapterPosition();
            String requestId = user.getRequestId();
            if (requestId != null) {
                str3 = requestId;
            }
            String uid2 = user.getUid();
            String strLIZ = c0yrf.LIZ(str4);
            int adapterPosition2 = this.LIZIZ.getAdapterPosition();
            SearchUser searchUser = this.LJJIJ;
            if (searchUser != null && (user2 = searchUser.getUser()) != null) {
                uid = user2.getUid();
            } else {
                uid = null;
            }
            c0yrf.LIZJ(view, adapterPosition, str4, str3, uid2, strLIZ, adapterPosition2, uid);
        }
    }

    public final void LJI(SearchUser searchUser, String str, String str2, String str3, String str4) {
        JSONObject jSONObject;
        String str5;
        Set<Map.Entry<String, Object>> setEntrySet;
        Set<Map.Entry<String, Object>> setEntrySet2;
        Aweme liveInfo;
        AwemeRawAd awemeRawAdLIZIZ;
        EcomInfo eComInfo;
        Map<String, String> shopAreaBcmParams;
        EcomInfo eComInfo2;
        String logExtra = null;
        if (!LoaderUtil.INSTANCE.isNotNullOrEmpty(str2)) {
            if (searchUser != null && (eComInfo2 = searchUser.getEComInfo()) != null) {
                str2 = eComInfo2.getSchema();
            } else {
                return;
            }
        }
        if (str2 != null) {
            try {
                Uri uri = Uri.parse(str2);
                Intrinsics.checkNotNull(uri);
                String string = SchemaUtilsKt.removeQueryParameterSafely(uri, "entrance_location").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                str2 = string;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.sho1.sea12", "ensho1", "java/lang/Exception", ProfileManager.VERSION);
            }
            JSONObject jSONObjectLIZIZ = LIZIZ();
            if (searchUser == null || (eComInfo = searchUser.getEComInfo()) == null || (shopAreaBcmParams = eComInfo.getShopAreaBcmParams()) == null || (jSONObject = FormatExtensionKtKt.toJSONObject(shopAreaBcmParams)) == null) {
                jSONObject = new JSONObject();
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            if (str4 == null) {
                str5 = "c0.d0";
            } else {
                str5 = str4;
            }
            PageFinder pageFinderVia = PageFinder.via(this.LIZ);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            BcmParams bcmParams = new BcmParams();
            bcmParams.put("search_params", jSONObjectLIZIZ);
            SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
            if (searchBcmServiceLIZJ != null) {
                searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObject);
            }
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(str5, pageFinderVia, bcmParams);
            Context context = this.LIZ.getContext();
            C1B0H c1b0h = new C1B0H(str2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJJIL.LJJJIL().LJII);
            sb.append("_shop_card");
            c1b0h.LIZIZ("entrance_location", StringBuilderCache.release(sb));
            c1b0h.LIZIZ("previous_page", C0YNF.LJIIJJI(this.LIZ.getContext()));
            c1b0h.LIZIZ("store_source_page", this.LJJIL.LJJJIL().LJII);
            c1b0h.LIZIZ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ));
            c1b0h.LIZIZ("recom_label_info", str3);
            JSONObject jSONObject2 = new JSONObject();
            if (searchUser != null && (liveInfo = searchUser.getLiveInfo()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(liveInfo)) != null) {
                logExtra = awemeRawAdLIZIZ.getLogExtra();
            }
            jSONObject2.putOpt("log_extra", logExtra);
            c1b0h.LIZIZ("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            c1b0h.LIZIZ("source_btm_token", strCreateJumpSourceBtmToken);
            SmartRouter.buildRoute(context, c1b0h.LIZJ()).open();
            SearchResultClickMobEvent searchResultClickMobEventLJI = this.LJJIL.LJI(str);
            Map<String, Object> mapLJ = LJ(str4);
            if (mapLJ != null && (setEntrySet2 = mapLJ.entrySet()) != null) {
                Iterator<T> it = setEntrySet2.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    searchResultClickMobEventLJI.LJJI((String) entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            searchResultClickMobEventLJI.post();
            ClickStoreEntranceMobEvent clickStoreEntranceMobEventLJFF = this.LJJIL.LJFF();
            clickStoreEntranceMobEventLJFF.LJJJJJL("shop");
            clickStoreEntranceMobEventLJFF.LJJJJI(LIZLLL());
            clickStoreEntranceMobEventLJFF.LJJJJJ(this.LJJIL.LJJJIL().LJII);
            Map<String, Object> mapLJ2 = LJ(str4);
            if (mapLJ2 != null && (setEntrySet = mapLJ2.entrySet()) != null) {
                Iterator<T> it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    clickStoreEntranceMobEventLJFF.LJJI((String) entry2.getKey(), String.valueOf(entry2.getValue()));
                }
            }
            clickStoreEntranceMobEventLJFF.post();
        }
    }

    public C875660YGr(View itemView, SearchShopViewHolder viewHolder, C875670YGs c875670YGs, Integer num, String str) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.LIZ = itemView;
        this.LIZIZ = viewHolder;
        this.LIZJ = c875670YGs;
        this.LIZLLL = num;
        this.LJ = str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x9k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJFF = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x8w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJI = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJII = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIIIZZ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zz__res_0x7f0aa937);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIIIZ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zz1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIIJ = (ImageListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.LJIIJJI = duxTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        SearchFiveStarsView searchFiveStarsView = (SearchFiveStarsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.LJIIL = searchFiveStarsView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r_d_res_0x7f0a78af);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        DuxTextView duxTextView3 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.LJIILIIL = duxTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.LJIILJJIL = (SearchFiveStarsViewV2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.LJIILL = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.LJIILLIIL = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v3i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.LJIIZILJ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v3h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.LJIJ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v3k);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.LJIJI = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v3l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.LJIJJ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.LJIJJLI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.LJIL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.LJJ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gc8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.LJJI = (DouzuanView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x8c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        DuxTextView duxTextView4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        this.LJJIFFI = duxTextView4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x8d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.LJJII = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hrr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "findViewById(...)");
        DuxTextView duxTextView5 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
        this.LJJIII = duxTextView5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vu__res_0x7f0a8f25);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24;
        this.LJJIIJ = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vu_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25, "findViewById(...)");
        DuxTextView duxTextView6 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25;
        this.LJJIIJZLJL = duxTextView6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fkv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26, "findViewById(...)");
        this.LJJIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26;
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(195));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27, "findViewById(...)");
        this.LJJIJIIJI = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bc6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28, "findViewById(...)");
        this.LJJIJIIJIL = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o1v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29, "findViewById(...)");
        this.LJJIJIL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.beo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30, "findViewById(...)");
        this.LJJIJL = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30;
        this.LJJIL = new C875520YGd(itemView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._322_res_0x7f0ac2ef);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31;
        this.LJJIZ = viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ufs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32, "findViewById(...)");
        this.LJJJ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uft);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33, "findViewById(...)");
        this.LJJJI = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zhu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34, "findViewById(...)");
        this.LJJJIL = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zhv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35, "findViewById(...)");
        this.LJJJJ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hrx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36, "findViewById(...)");
        this.LJJJJI = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36;
        if (num != null) {
            int iIntValue = num.intValue();
            try {
                Context context = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                duxTextView.setTextColor(C1184560gp1.LIZIZ(context, R.color.__res_0x7f061894, iIntValue, false));
                Context context2 = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                duxTextView2.setTextColor(C1184560gp1.LIZIZ(context2, R.color.__res_0x7f060156, iIntValue, false));
                Context context3 = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                duxTextView3.setTextColor(C1184560gp1.LIZIZ(context3, R.color.__res_0x7f061893, iIntValue, false));
                searchFiveStarsView.LIZIZ(R.drawable.__res_0x7f0856b9, R.drawable.__res_0x7f0856bc);
                Context context4 = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                int iLIZIZ = C1184560gp1.LIZIZ(context4, R.color.__res_0x7f060156, iIntValue, false);
                Context context5 = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                int iLIZIZ2 = C1184560gp1.LIZIZ(context5, R.color.__res_0x7f061895, iIntValue, false);
                searchFiveStarsView.b = iLIZIZ;
                searchFiveStarsView.c = iLIZIZ2;
                searchFiveStarsView.LIZ(searchFiveStarsView.h);
                Context context6 = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                duxTextView4.setTextColor(C1184560gp1.LIZIZ(context6, R.color.__res_0x7f061892, iIntValue, false));
                Context context7 = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                duxTextView5.setTextColor(C1184560gp1.LIZIZ(context7, R.color.ConstTextInverse, iIntValue, true));
                Context context8 = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                viewGroup2.setBackgroundColor(C1184560gp1.LIZIZ(context8, R.color.__res_0x7f06188f, iIntValue, false));
                Context context9 = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                viewGroup.setBackgroundColor(C1184560gp1.LIZIZ(context9, R.color.__res_0x7f06188f, iIntValue, false));
                Context context10 = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                duxTextView6.setTextColor(C1184560gp1.LIZIZ(context10, R.color.__res_0x7f061890, iIntValue, false));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.sho1.sea12", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C0YN2.LJIIJ(this.LJJIII, 6, true, true, true, true);
        C0YN2.LJIIJ(this.LJJIIJ, 6, true, true, true, true);
        C0YN2.LJIIJ(this.LJJIZ, 6, true, true, true, true);
        this.LJIIJ.setGap(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS42S0100000_4(this, 223));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJJIII, new ACListenerS42S0100000_4(this, 224));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJJIJIIJI, new ACListenerS42S0100000_4(this, 225));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJJIJIIJI, new ACListenerS58S0100000_21(this, 27));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJJIIJ, new ACListenerS42S0100000_4(this, 226));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJJIZ, new ACListenerS58S0100000_21(this, 28));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJI, new ACListenerS40S0100000_2(this, 1846));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJII, new ACListenerS40S0100000_2(this, 1847));
    }
}

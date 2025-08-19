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
import android.widget.TextView;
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
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.user.common.SearchCommodityUserViewHolder;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchShopNewArrival;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.TextTag;
import com.ss.android.ugc.aweme.discover.model.UrlStruct;
import com.ss.android.ugc.aweme.discover.model.UserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.profile.model.User;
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
import com.xiaomi.camera.sdk.BuildConfig;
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

/* renamed from: X.0YGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875650YGq {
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
    public final ImageListView LJIIIZ;
    public final SmartImageView LJIIJ;
    public final DuxTextView LJIIJJI;
    public final SearchFiveStarsView LJIIL;
    public final SearchFiveStarsViewV2 LJIILIIL;
    public final FrameLayout LJIILJJIL;
    public final LinearLayout LJIILL;
    public final View LJIILLIIL;
    public final ViewGroup LJIIZILJ;
    public final SmartImageView LJIJ;
    public final SmartImageView LJIJI;
    public final DuxTextView LJIJJ;
    public final DuxTextView LJIJJLI;
    public final SmartImageView LJIL;
    public final DouzuanView LJJ;
    public final DuxTextView LJJI;
    public final DuxTextView LJJIFFI;
    public final TextView LJJII;
    public final DuxTextView LJJIII;
    public final ViewGroup LJJIIJ;
    public final DuxTextView LJJIIJZLJL;
    public final View LJJIIZ;
    public final Lazy LJJIIZI;
    public SearchUser LJJIJ;
    public final FrameLayout LJJIJIIJI;
    public final ViewGroup LJJIJIIJIL;
    public final SmartImageView LJJIJIL;
    public final DuxTextView LJJIJL;
    public final SmartImageView LJJIJLIJ;
    public final DuxTextView LJJIL;
    public final ImageView LJJIZ;
    public final LottieAnimationView LJJJ;
    public final DuxTextView LJJJI;
    public final SmartImageView LJJJIL;
    public SearchAggregateCommodity LJJJJ;
    public final C875520YGd LJJJJI;

    /* JADX WARN: Removed duplicated region for block: B:118:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x050b A[Catch: Exception -> 0x0800, TryCatch #0 {Exception -> 0x0800, blocks: (B:195:0x0460, B:197:0x050b, B:198:0x050d), top: B:360:0x0460 }] */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0822  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0885  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0895  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x08c3  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x08de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r22, com.ss.android.ugc.aweme.discover.model.SearchUser r23, int r24, com.ss.android.ugc.aweme.search.mob.ItemMobParam r25) {
        /*
            Method dump skipped, instructions count: 2273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C875650YGq.LIZ(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, com.ss.android.ugc.aweme.discover.model.SearchUser, int, com.ss.android.ugc.aweme.search.mob.ItemMobParam):void");
    }

    public final String LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJJJJI.LJJJIL().LJII);
        sb.append('_');
        sb.append(this.LJJJJI.LJJJIL().LJJIIZI);
        return StringBuilderCache.release(sb);
    }

    public final JSONObject LIZJ() throws JSONException {
        String uid;
        AwemeRawAd awemeRawAd;
        User user;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("search_id", this.LJJJJI.LJJJIL().LJIIL);
            SearchUser searchUser = this.LJJIJ;
            String str = "";
            if (searchUser == null || (user = searchUser.getUser()) == null || (uid = user.getUid()) == null) {
                uid = "";
            }
            jSONObject.put("search_result_id", uid);
            SearchAggregateCommodity searchAggregateCommodity = this.LJJJJ;
            if (searchAggregateCommodity != null && (awemeRawAd = searchAggregateCommodity.getAwemeRawAd()) != null) {
                jSONObject.put("search_result_id", this.LJJJJI.LJJJIL().LJII);
                jSONObject.put("list_item_id", this.LJJJJI.LJJJIL().LJJJJLL);
                String creativeIdStr = awemeRawAd.getCreativeIdStr();
                if (creativeIdStr == null) {
                    creativeIdStr = "";
                }
                jSONObject.put("search_enter_from_merge", creativeIdStr);
                String creativeIdStr2 = awemeRawAd.getCreativeIdStr();
                if (creativeIdStr2 != null) {
                    str = creativeIdStr2;
                }
                jSONObject.put("value", str);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.sho13.sea15", "bulivavseap", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public final JSONObject LIZLLL() {
        Object obj;
        Double d;
        Integer numValueOf;
        Object obj2;
        boolean z;
        SearchUser searchUser;
        User user;
        String uid;
        SearchUser searchUser2;
        EcomInfo eComInfo;
        AwemeRawAd awemeRawAd;
        Map<String, Object> logInfo;
        Map<String, Object> logInfo2;
        EcomInfo eComInfo2;
        Map<String, Object> extra;
        JSONObject jSONObject = new JSONObject();
        SearchUser searchUser3 = this.LJJIJ;
        Object obj3 = null;
        if (searchUser3 != null && (eComInfo2 = searchUser3.getEComInfo()) != null && (extra = eComInfo2.getExtra()) != null) {
            obj = extra.get("is_search_supermarket");
        } else {
            obj = null;
        }
        if (obj instanceof Double) {
            d = (Double) obj;
        } else {
            d = null;
        }
        if (d != null) {
            numValueOf = Integer.valueOf((int) d.doubleValue());
        } else {
            numValueOf = null;
        }
        try {
            jSONObject.put("search_id", this.LJJJJI.LJJJIL().LJIIL);
            SearchAggregateCommodity searchAggregateCommodity = this.LJJJJ;
            if (searchAggregateCommodity != null && (logInfo2 = searchAggregateCommodity.getLogInfo()) != null) {
                obj2 = logInfo2.get("search_result_id");
            } else {
                obj2 = null;
            }
            boolean z2 = false;
            if (obj2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                SearchAggregateCommodity searchAggregateCommodity2 = this.LJJJJ;
                if (searchAggregateCommodity2 != null && searchAggregateCommodity2.getDocType() == 290) {
                    z2 = true;
                }
                if (!z2 ? (searchUser = this.LJJIJ) == null || (user = searchUser.getUser()) == null || (uid = user.getUid()) == null : (searchUser2 = this.LJJIJ) == null || (eComInfo = searchUser2.getEComInfo()) == null || (uid = eComInfo.getShopId()) == null) {
                    uid = "";
                }
            } else {
                SearchAggregateCommodity searchAggregateCommodity3 = this.LJJJJ;
                if (searchAggregateCommodity3 != null && (logInfo = searchAggregateCommodity3.getLogInfo()) != null) {
                    obj3 = logInfo.get("search_result_id");
                }
                uid = String.valueOf(obj3);
            }
            jSONObject.put("search_result_id", uid);
            if (numValueOf != null) {
                jSONObject.put("is_search_supermarket", numValueOf.intValue());
            }
            jSONObject.putOpt("search_jump", 1);
            jSONObject.putOpt("previous_page", C0YNF.LIZLLL(this.LIZ.getContext()));
            SearchAggregateCommodity searchAggregateCommodity4 = this.LJJJJ;
            if (searchAggregateCommodity4 != null && (awemeRawAd = searchAggregateCommodity4.getAwemeRawAd()) != null) {
                jSONObject.put("search_result_id", awemeRawAd.getCreativeIdStr());
                jSONObject.putOpt("value", awemeRawAd.getCreativeIdStr());
                jSONObject.putOpt("search_enter_from_merge", C0YNF.LIZLLL(this.LIZ.getContext()));
                jSONObject.putOpt("is_ad", "true");
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.sho13.sea15", "buseap", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    public static boolean LJ(JSONObject jSONObject) {
        if (jSONObject.has("width") && jSONObject.has("height") && jSONObject.has("url_list")) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ(SearchUser searchUser) {
        EcomInfo eComInfo;
        EcomInfo eComInfo2;
        if (searchUser != null && (eComInfo = searchUser.getEComInfo()) != null && eComInfo.getShopType() == 4 && (eComInfo2 = searchUser.getEComInfo()) != null && eComInfo2.getUserIdentity() == 1) {
            return true;
        }
        return false;
    }

    public final Map<String, Object> LJI(String str) {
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

    public final void LIZIZ(SearchUser searchUser) {
        String buttonType;
        TextTag textTag;
        TextTag textTag2;
        int iIntValue;
        int iIntValue2;
        Integer textStyle;
        String str;
        ConstraintLayout.LayoutParams layoutParams;
        UserService userService;
        TextTag textTag3;
        String textContent;
        UrlStruct textLeftIcon;
        int iIntValue3;
        int iIntValue4;
        String str2;
        ConstraintLayout.LayoutParams layoutParams2;
        UserService userService2;
        UserService userService3;
        Set<String> setKeySet;
        String strValueOf;
        Object obj;
        UserService userService4;
        if (searchUser.getUserServiceInfo() != null) {
            List<UserService> userServiceInfo = searchUser.getUserServiceInfo();
            Intrinsics.checkNotNull(userServiceInfo);
            if (userServiceInfo.size() > 1) {
                List<UserService> userServiceInfo2 = searchUser.getUserServiceInfo();
                if (userServiceInfo2 != null && (userService4 = userServiceInfo2.get(0)) != null) {
                    buttonType = userService4.getButtonType();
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.sho13.sea15", "biusseri", "org/json/JSONException", ProfileManager.VERSION);
                                strValueOf = "";
                            }
                            shopListEntranceShowMobEvent.LJJI(str3, strValueOf);
                        }
                    }
                    shopListEntranceShowMobEvent.post();
                }
                List<UserService> userServiceInfo3 = searchUser.getUserServiceInfo();
                if (userServiceInfo3 != null && (userService3 = userServiceInfo3.get(0)) != null) {
                    textTag = userService3.getTextTag();
                } else {
                    textTag = null;
                }
                List<UserService> userServiceInfo4 = searchUser.getUserServiceInfo();
                if (userServiceInfo4 != null && (userService2 = userServiceInfo4.get(1)) != null) {
                    textTag2 = userService2.getTextTag();
                } else {
                    textTag2 = null;
                }
                this.LJJIJIL.setVisibility(8);
                this.LJJIJLIJ.setVisibility(8);
                this.LJJIL.setVisibility(8);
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
                    this.LJJIJIL.setVisibility(0);
                    SmartImageView smartImageView = this.LJJIJIL;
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
                    lightenImageRequestBuilderLoad.into(this.LJJIJIL);
                    lightenImageRequestBuilderLoad.display();
                }
                if (textTag != null && (textContent = textTag.getTextContent()) != null) {
                    this.LJJIJL.setText(textContent);
                    String textColor = textTag.getTextColor();
                    if (textColor != null && textColor.length() != 0) {
                        try {
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textTag.getTextColor());
                            if (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor != 0) {
                                this.LJJIJL.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.com5.hol.opt.us.sho13.sea15", "biusseri", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("invalid text color: ");
                            sb.append(textTag.getTextColor());
                            C1181120gjT.LIZJ("SearchShopWindowHeaderV2", StringBuilderCache.release(sb), e2);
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
                        List<UserService> userServiceInfo5 = searchUser.getUserServiceInfo();
                        if (userServiceInfo5 != null && (userService = userServiceInfo5.get(1)) != null && (textTag3 = userService.getTextTag()) != null) {
                            textStyle = textTag3.getTextStyle();
                        } else {
                            textStyle = null;
                        }
                        if (textStyle == 1) {
                            SearchShopNewArrival.INSTANCE.getClass();
                            if (Intrinsics.areEqual(SearchShopNewArrival.LIZ().getValue(), Boolean.FALSE)) {
                                this.LJJIJLIJ.setVisibility(0);
                            }
                        } else {
                            this.LJJIJLIJ.setVisibility(0);
                        }
                        SmartImageView smartImageView2 = this.LJJIJLIJ;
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
                        lightenImageRequestBuilderLoad2.into(this.LJJIJLIJ);
                        lightenImageRequestBuilderLoad2.display();
                    }
                    String textContent2 = textTag2.getTextContent();
                    if (textContent2 != null) {
                        this.LJJIL.setText(textContent2);
                        this.LJJIL.setVisibility(0);
                        String textColor2 = textTag2.getTextColor();
                        if (textColor2 != null && textColor2.length() != 0) {
                            try {
                                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textTag2.getTextColor());
                                if (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 != 0) {
                                    this.LJJIL.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                                    this.LJJIZ.setColorFilter(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.com5.hol.opt.us.sho13.sea15", "biusseri", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("invalid text color: ");
                                sb2.append(textTag2.getTextColor());
                                C1181120gjT.LIZJ("SearchShopWindowHeaderV2", StringBuilderCache.release(sb2), e3);
                            }
                        }
                    }
                }
                this.LJJIJIIJIL.setVisibility(0);
                return;
            }
        }
        this.LJJIJIIJIL.setVisibility(8);
    }

    public final void LJIIJ(String refer, boolean z) {
        Aweme liveInfo;
        String str;
        Intrinsics.checkNotNullParameter(refer, "refer");
        SearchUser searchUser = this.LJJIJ;
        if (searchUser != null) {
            liveInfo = searchUser.getLiveInfo();
        } else {
            liveInfo = null;
        }
        Pair[] pairArr = new Pair[1];
        if (LJIIIZ(this.LJJIJ)) {
            str = "shop_card";
        } else {
            str = "window_card";
        }
        pairArr[0] = TuplesKt.to("doc_type_nature", str);
        C0YG4.LJIIJ(liveInfo, "click", refer, z, 0L, MapsKt__MapsKt.mutableMapOf(pairArr), 80);
    }

    public final void LJII(SearchUser searchUser, String str, String str2, String str3, String str4) {
        JSONObject jSONObject;
        String str5;
        String str6;
        Set<Map.Entry<String, Object>> setEntrySet;
        Set<Map.Entry<String, Object>> setEntrySet2;
        AwemeRawAd awemeRawAd;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.sho13.sea15", "ensho1", "java/lang/Exception", ProfileManager.VERSION);
            }
            JSONObject jSONObjectLIZLLL = LIZLLL();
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
            bcmParams.put("search_params", jSONObjectLIZLLL);
            SearchBcmService searchBcmServiceLIZJ = SearchBcmServiceDelegate.LIZJ();
            if (searchBcmServiceLIZJ != null) {
                searchBcmServiceLIZJ.appendStandardBcmParams(bcmParams, jSONObject);
            }
            String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(str5, pageFinderVia, bcmParams);
            Context context = this.LIZ.getContext();
            C1B0H c1b0h = new C1B0H(str2);
            c1b0h.LIZIZ("entrance_location", LJFF());
            c1b0h.LIZIZ("previous_page", C0YNF.LIZLLL(this.LIZ.getContext()));
            c1b0h.LIZIZ("source_btm_token", strCreateJumpSourceBtmToken);
            c1b0h.LIZIZ("store_source_page", this.LJJJJI.LJJJIL().LJII);
            c1b0h.LIZIZ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL));
            c1b0h.LIZIZ("recom_label_info", str3);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("enter_from_merge", "store_page");
            SearchAggregateCommodity searchAggregateCommodity = this.LJJJJ;
            if (searchAggregateCommodity != null && (awemeRawAd = searchAggregateCommodity.getAwemeRawAd()) != null) {
                logExtra = awemeRawAd.getLogExtra();
            }
            jSONObject2.putOpt("log_extra", logExtra);
            c1b0h.LIZIZ("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            SmartRouter.buildRoute(context, c1b0h.LIZJ()).open();
            SearchResultClickMobEvent searchResultClickMobEventLJI = this.LJJJJI.LJI(str);
            Map<String, Object> mapLJI = LJI(str4);
            if (mapLJI != null && (setEntrySet2 = mapLJI.entrySet()) != null) {
                Iterator<T> it = setEntrySet2.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    searchResultClickMobEventLJI.LJJI((String) entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            searchResultClickMobEventLJI.post();
            ClickStoreEntranceMobEvent clickStoreEntranceMobEventLJFF = this.LJJJJI.LJFF();
            if (LJIIIZ(searchUser)) {
                str6 = "shop";
            } else {
                str6 = "window";
            }
            clickStoreEntranceMobEventLJFF.LJJJJJL(str6);
            clickStoreEntranceMobEventLJFF.LJJJJI(LJFF());
            clickStoreEntranceMobEventLJFF.LJJJJJ(this.LJJJJI.LJJJIL().LJII);
            Map<String, Object> mapLJI2 = LJI(str4);
            if (mapLJI2 != null && (setEntrySet = mapLJI2.entrySet()) != null) {
                Iterator<T> it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    clickStoreEntranceMobEventLJFF.LJJI((String) entry2.getKey(), String.valueOf(entry2.getValue()));
                }
            }
            clickStoreEntranceMobEventLJFF.post();
        }
    }

    public C875650YGq(View itemView, SearchCommodityUserViewHolder viewHolder, C875680YGt c875680YGt, Integer num, String str) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.LIZ = itemView;
        this.LIZIZ = viewHolder;
        this.LIZJ = c875680YGt;
        this.LIZLLL = num;
        this.LJ = str;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hrs), "findViewById(...)");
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zz1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIIIZ = (ImageListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zz__res_0x7f0aa937);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIIJ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.LJIIJJI = duxTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        SearchFiveStarsView searchFiveStarsView = (SearchFiveStarsView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.LJIIL = searchFiveStarsView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.LJIILIIL = (SearchFiveStarsViewV2) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.LJIILJJIL = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.LJIILL = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.LJIILLIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.LJIJJLI = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wxp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.LJIL = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gc8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.LJJ = (DouzuanView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r_d_res_0x7f0a78af);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        DuxTextView duxTextView3 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        this.LJJI = duxTextView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x8c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        DuxTextView duxTextView4 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        this.LJJIFFI = duxTextView4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x8d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.LJJII = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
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
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(197));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27, "findViewById(...)");
        this.LJJIJIIJI = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._322_res_0x7f0ac2ef);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28;
        this.LJJIJIIJIL = viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ufs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29, "findViewById(...)");
        this.LJJIJIL = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uft);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30, "findViewById(...)");
        this.LJJIJL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zhu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31, "findViewById(...)");
        this.LJJIJLIJ = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zhv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32, "findViewById(...)");
        this.LJJIL = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hrx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33, "findViewById(...)");
        this.LJJIZ = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bc6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34, "findViewById(...)");
        this.LJJJ = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o1v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35, "findViewById(...)");
        this.LJJJI = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.beo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36, "findViewById(...)");
        this.LJJJIL = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36;
        this.LJJJJI = new C875520YGd(itemView);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.sho13.sea15", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C0YN2.LJIIJ(this.LJJIII, 6, true, true, true, true);
        C0YN2.LJIIJ(this.LJJIIJ, 6, true, true, true, true);
        C0YN2.LJIIJ(this.LJJIJIIJIL, 6, true, true, true, true);
        C0YN2.LJIIJ(this.LJJJIL, 8, true, true, true, true);
        C0YN2.LJIIJ(this.LJJJI, 12, true, true, true, true);
        this.LJIIIZ.setGap(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS42S0100000_4(this, 640));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJJIII, new ACListenerS42S0100000_4(this, 641));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJJIJIIJI, new ACListenerS58S0100000_21(this, 119));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJJIIJ, new ACListenerS58S0100000_21(this, 120));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJJIJIIJIL, new ACListenerS58S0100000_21(this, BuildConfig.VERSION_CODE));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJI, new ACListenerS40S0100000_2(this, 4699));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJII, new ACListenerS40S0100000_2(this, 4700));
    }
}

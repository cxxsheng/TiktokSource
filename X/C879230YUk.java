package X;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.SearchQualityOptimization;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.NewLiveRoomStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YUk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879230YUk {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(boolean z) {
        return z ? "single_column" : "double_column";
    }

    public static boolean LJFF(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getNativeCardType() == 7) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null) {
            if ((awemeRawAd.getOutFlowButtonStyle() == 2 || awemeRawAd.getOutFlowButtonStyle() == 1) && awemeRawAd.getNativeAnchorInfo() == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIJ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null) {
            if (awemeRawAd.getOutFlowButtonStyle() == 2 || awemeRawAd.getOutFlowButtonStyle() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIL(Aweme aweme) {
        NewLiveRoomStruct newRoomStruct;
        if (aweme != null && aweme.isAd()) {
            NewLiveRoomStruct newRoomStruct2 = aweme.getNewRoomStruct();
            if ((newRoomStruct2 != null && newRoomStruct2.dynamicLabel != null) || ((newRoomStruct = aweme.getNewRoomStruct()) != null && newRoomStruct.assistLabel != null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static Long LIZJ(Aweme aweme) {
        if (aweme != null) {
            if (aweme.getNewLiveRoomData() != null) {
                LiveRoomStruct newLiveRoomData = aweme.getNewLiveRoomData();
                if (newLiveRoomData == null) {
                    return null;
                }
                return Long.valueOf(newLiveRoomData.id);
            }
            if (aweme != null && aweme.getAuthor() != null) {
                User author = aweme.getAuthor();
                Intrinsics.checkNotNull(author);
                if (author.isLive()) {
                    User author2 = aweme.getAuthor();
                    Intrinsics.checkNotNull(author2);
                    return Long.valueOf(author2.roomId);
                }
            }
        }
        return 0L;
    }

    public static boolean LJI(AwemeRawAd awemeRawAd) {
        if (awemeRawAd != null) {
            if (awemeRawAd.getAdStyleType() == 3 || awemeRawAd.getAdStyleType() == 4 || awemeRawAd.getAdStyleType() == 13 || awemeRawAd.getAdStyleType() == 15 || awemeRawAd.getAdStyleType() == 28) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJII(AwemeRawAd awemeRawAd) {
        SearchData searchAdData;
        SearchQualityOptimization qualityOptimization;
        SearchData searchAdData2;
        SearchQualityOptimization qualityOptimization2;
        if (awemeRawAd == null || (searchAdData = awemeRawAd.getSearchAdData()) == null || (qualityOptimization = searchAdData.getQualityOptimization()) == null || !qualityOptimization.getEnable() || (searchAdData2 = awemeRawAd.getSearchAdData()) == null || (qualityOptimization2 = searchAdData2.getQualityOptimization()) == null || !qualityOptimization2.getShouldShowLongConvertButton()) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJJI(AwemeRawAd awemeRawAd) {
        List<AdLynxContainerModel> adLynxContainerModel;
        if (awemeRawAd != null) {
            if (awemeRawAd.getOutFlowButtonStyle() != 3) {
                if (awemeRawAd.getOutFlowButtonStyle() == 3 && (adLynxContainerModel = awemeRawAd.getAdLynxContainerModel()) != null) {
                    Iterator<T> it = adLynxContainerModel.iterator();
                    if (!it.hasNext() || ((AdLynxContainerModel) it.next()).getLynxType() != 2) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static String LIZIZ(Aweme aweme) {
        User user;
        if (aweme != null) {
            LiveRoomStruct newLiveRoomData = aweme.getNewLiveRoomData();
            if (newLiveRoomData != null) {
                if (newLiveRoomData.owner != null) {
                    LiveRoomStruct newLiveRoomData2 = aweme.getNewLiveRoomData();
                    if (newLiveRoomData2 == null || (user = newLiveRoomData2.owner) == null) {
                        return null;
                    }
                    return user.getUid();
                }
                if (aweme == null) {
                    return "";
                }
            }
            if (aweme.getAuthor() != null) {
                User author = aweme.getAuthor();
                Intrinsics.checkNotNull(author);
                if (author.isLive()) {
                    User author2 = aweme.getAuthor();
                    Intrinsics.checkNotNull(author2);
                    if (!TextUtils.isEmpty(author2.getUid())) {
                        User author3 = aweme.getAuthor();
                        Intrinsics.checkNotNull(author3);
                        return author3.getUid();
                    }
                    return "";
                }
                return "";
            }
            return "";
        }
        return "";
    }

    public static Map LIZLLL(AwemeRawAd awemeRawAd) {
        String creativeIdStr;
        String creativeIdStr2;
        JSONObject jSONObject = new JSONObject();
        if (awemeRawAd != null) {
            creativeIdStr = awemeRawAd.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        if (!TextUtils.isEmpty(creativeIdStr)) {
            if (awemeRawAd == null || (creativeIdStr2 = awemeRawAd.getCreativeIdStr()) == null) {
                creativeIdStr2 = "";
            }
            C21403418ij.LIZJ(creativeIdStr2, jSONObject);
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
                String str = next;
                map.put(str, jSONObject.get(str));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.sea.uti.sea8", "jsonToMap$c_search_impl_release", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return map;
    }

    public static boolean LJIIIIZZ(AwemeRawAd awemeRawAd) {
        boolean z;
        boolean zIsAnchorStyle;
        SearchQualityOptimization qualityOptimization;
        SearchQualityOptimization qualityOptimization2;
        SearchData searchAdData;
        SearchQualityOptimization qualityOptimization3;
        if (awemeRawAd == null) {
            return false;
        }
        SearchData searchAdData2 = awemeRawAd.getSearchAdData();
        if (searchAdData2 != null && (qualityOptimization2 = searchAdData2.getQualityOptimization()) != null && qualityOptimization2.getEnable() && (searchAdData = awemeRawAd.getSearchAdData()) != null && (qualityOptimization3 = searchAdData.getQualityOptimization()) != null && qualityOptimization3.getShouldShowLongConvertButton()) {
            z = true;
        } else {
            z = false;
        }
        SearchData searchAdData3 = awemeRawAd.getSearchAdData();
        if (searchAdData3 != null && (qualityOptimization = searchAdData3.getQualityOptimization()) != null) {
            zIsAnchorStyle = qualityOptimization.isAnchorStyle();
        } else {
            zIsAnchorStyle = false;
        }
        if (!z && !zIsAnchorStyle) {
            return false;
        }
        return true;
    }

    public static Uri.Builder LJ(Aweme aweme, String str) {
        String aid;
        String aid2;
        String authorUid;
        Long groupId;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long adId = null;
        if (str == null || str.length() <= 0) {
            return null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("report_type", "ad");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("object_id", aid);
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("item_id", aid2);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("owner_id", authorUid).appendQueryParameter("user_id", AccountProxyService.userService().getCurUserId());
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            groupId = awemeRawAdLIZIZ2.getGroupId();
        } else {
            groupId = null;
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("group_id", String.valueOf(groupId)).appendQueryParameter("report_from", "creative");
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("app_name", appContextManager.getAppName()).appendQueryParameter("device_id", DeviceRegisterManager.getDeviceId()).appendQueryParameter("version", appContextManager.getBussinessVersionName()).appendQueryParameter("install_id", DeviceRegisterManager.getInstallId()).appendQueryParameter("aid", String.valueOf(appContextManager.getAppId())).appendQueryParameter("app_language", "zh-Hans").appendQueryParameter("version_code", String.valueOf(appContextManager.getVersionCode())).appendQueryParameter("version_name", appContextManager.getVersionName());
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            adId = awemeRawAdLIZIZ.getAdId();
        }
        builderAppendQueryParameter6.appendQueryParameter("ad_id", String.valueOf(adId)).appendQueryParameter("update_version_code", String.valueOf(appContextManager.getUpdateVersionCode())).appendQueryParameter("device_type", Build.MODEL).appendQueryParameter("device_platform", "Android");
        return builderBuildUpon;
    }
}

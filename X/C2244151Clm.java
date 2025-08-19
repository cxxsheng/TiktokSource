package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.friends.model.Params;
import com.ss.android.ugc.aweme.friends.model.SugFriendsResponse;
import com.ss.android.ugc.aweme.friends.model.SugMonitorBean;
import com.ss.android.ugc.aweme.friends.model.SugTypeWords;
import com.ss.android.ugc.aweme.friends.model.SugTypeWordsParams;
import com.ss.android.ugc.aweme.friends.model.SugWord;
import com.ss.android.ugc.aweme.friends.model.SummonFriendItem;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Clm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244151Clm {
    @JvmStatic
    public static final String LIZJ(List<? extends SummonFriendItem> list) throws JSONException {
        String uid;
        User user;
        User user2;
        StringBuilder sb = new StringBuilder();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                SummonFriendItem summonFriendItem = list.get(i);
                String uid2 = null;
                if (summonFriendItem != null && (user2 = summonFriendItem.getUser()) != null) {
                    uid = user2.getUid();
                } else {
                    uid = null;
                }
                if (!TextUtils.isEmpty(uid)) {
                    if (summonFriendItem != null && (user = summonFriendItem.getUser()) != null) {
                        uid2 = user.getUid();
                    }
                    sb.append(uid2);
                    if (i != list.size() - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pre_query_ids", sb);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @JvmStatic
    public static final User LIZIZ(SugWord sugWord) {
        String info;
        String info2;
        int i;
        Params params;
        Params params2;
        String id = null;
        if (sugWord != null && (params2 = sugWord.getParams()) != null) {
            info = params2.getInfo();
        } else {
            info = null;
        }
        if (TextUtils.isEmpty(info)) {
            return null;
        }
        if (sugWord == null || (params = sugWord.getParams()) == null || (info2 = params.getInfo()) == null) {
            info2 = "{}";
        }
        JSONObject jSONObject = new JSONObject(info2);
        User user = new User();
        if (sugWord != null) {
            id = sugWord.getId();
        }
        user.setUid(id);
        user.setSecUid(jSONObject.optString("rich_sug_sec_uid", ""));
        user.setNickname(jSONObject.optString("rich_sug_nickname", ""));
        if (TextUtils.isEmpty(user.getNickname())) {
            user.setNickname(jSONObject.optString("rich_sug_short_id", ""));
        }
        user.setRemarkName(jSONObject.optString("rich_sug_remarkname", ""));
        UrlModel urlModel = new UrlModel();
        String strOptString = jSONObject.optString("rich_sug_avatar_uri", "");
        urlModel.setUri(strOptString);
        urlModel.setUrlList(new ArrayList());
        List<String> urlList = urlModel.getUrlList();
        if (urlList != null) {
            urlList.add(strOptString);
        }
        user.setAvatarThumb(urlModel);
        String strOptString2 = jSONObject.optString("rich_sug_follow_status", "");
        if (Intrinsics.areEqual(strOptString2, "follow")) {
            i = 1;
        } else if (Intrinsics.areEqual(strOptString2, "friends")) {
            i = 2;
        } else {
            i = 0;
        }
        user.setFollowStatus(i);
        int iOptInt = jSONObject.optInt("rich_sug_user_type", -1);
        String strOptString3 = jSONObject.optString("rich_sug_cert_name", "");
        String strOptString4 = jSONObject.optString("account_cert_info", "");
        user.accountCertInfo = strOptString4;
        user.setAccountCertInfoStruct(UserCertInfo.Companion.fromJsonString(strOptString4));
        if (iOptInt != 0) {
            if (iOptInt == 1) {
                user.setEnterpriseVerifyReason(strOptString3);
            }
            return user;
        }
        user.setWeiboVerify(strOptString3);
        return user;
    }

    @JvmStatic
    public static final SummonFriendList LIZ(String keyword, long j, int i, SugFriendsResponse sugFriendsResponse) {
        String strLIZIZ;
        String queryId;
        List<SugWord> listEmptyList;
        String info;
        List<SugTypeWords> listLIZ;
        SugTypeWords sugTypeWords;
        List<SugTypeWords> listLIZ2;
        SugTypeWords sugTypeWords2;
        SugTypeWordsParams sugTypeWordsParamsLIZ;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        List<SugTypeWords> listLIZ3 = null;
        SugMonitorBean sugMonitorBean = new SugMonitorBean(null, null, null, null, null, null, null, null, null);
        if (sugFriendsResponse != null) {
            strLIZIZ = sugFriendsResponse.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sugMonitorBean.setImprId(strLIZIZ);
        if (sugFriendsResponse != null && (listLIZ2 = sugFriendsResponse.LIZ()) != null && (sugTypeWords2 = (SugTypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2)) != null && (sugTypeWordsParamsLIZ = sugTypeWords2.LIZ()) != null) {
            queryId = sugTypeWordsParamsLIZ.getQueryId();
        } else {
            queryId = null;
        }
        sugMonitorBean.setQueryId(queryId);
        sugMonitorBean.setRawQuery(keyword);
        sugMonitorBean.setWordsNum(String.valueOf(0L));
        ArrayList arrayList = new ArrayList();
        if (sugFriendsResponse != null) {
            listLIZ3 = sugFriendsResponse.LIZ();
        }
        boolean z = true;
        if (listLIZ3 != null && !listLIZ3.isEmpty()) {
            if (sugFriendsResponse == null || (listLIZ = sugFriendsResponse.LIZ()) == null || (sugTypeWords = (SugTypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) == null || (listEmptyList = sugTypeWords.LIZIZ()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listEmptyList.isEmpty()) {
                sugMonitorBean.setWordsNum(String.valueOf(listEmptyList.size()));
                int size = listEmptyList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    try {
                        SugWord sugWord = listEmptyList.get(i2);
                        User userLIZIZ = LIZIZ(sugWord);
                        if (userLIZIZ != null) {
                            SummonFriendItem summonFriendItem = new SummonFriendItem();
                            summonFriendItem.setUser(userLIZIZ);
                            String id = sugWord.getId();
                            String word = sugWord.getWord();
                            String strValueOf = String.valueOf(i + i2);
                            Params params = sugWord.getParams();
                            if (params == null || (info = params.getInfo()) == null) {
                                info = "{}";
                            }
                            String strOptString = new JSONObject(info).optString("rich_sug_relation_type", "");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            try {
                                summonFriendItem.sugMonitorBean = sugMonitorBean.copy(sugMonitorBean.imprId, sugMonitorBean.queryId, sugMonitorBean.rawQuery, sugMonitorBean.sugSessionId, id, word, strValueOf, sugMonitorBean.wordsNum, strOptString);
                                arrayList.add(summonFriendItem);
                            } catch (JSONException e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.men2.api.sum3", "con1sugfritsum1fri1", "org/json/JSONException", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e);
                            }
                        }
                    } catch (JSONException e2) {
                        e = e2;
                    }
                }
            }
        }
        int size2 = i + arrayList.size();
        long j2 = size2;
        if (size2 >= 200 || arrayList.size() < j) {
            z = false;
        }
        SummonFriendList summonFriendList = new SummonFriendList(arrayList, j2, z, keyword);
        if (sugFriendsResponse != null) {
            String strLIZIZ2 = sugFriendsResponse.LIZIZ();
            if (!TextUtils.isEmpty(strLIZIZ2)) {
                summonFriendList.setRequestId(strLIZIZ2);
                LogPbBean logPbBean = new LogPbBean();
                logPbBean.setImprId(strLIZIZ2);
                summonFriendList.setLogPbBean(logPbBean);
            }
            summonFriendList.sugMonitorBean = sugMonitorBean;
        }
        return summonFriendList;
    }
}

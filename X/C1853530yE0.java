package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.PrivateMessageManagementFunction;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0yE0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853530yE0 {
    public static List<PrivateMessageManagementFunction> LIZ() {
        try {
            return (List) GsonUtil.LJFF(C1754050vdY.LJ().LIZ.getString("key_private_message_management_config_function_list", ""), new TypeToken<List<PrivateMessageManagementFunction>>() { // from class: X.0cro
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.mes6", "gprimeman3confun1li", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getPrivateMessageManagementConfigFunctionList:", e);
            return new ArrayList();
        }
    }

    public static ArrayList<C1857200yJv> LIZIZ() {
        ArrayList<C1857200yJv> arrayList = new ArrayList<>(8);
        for (String str : C1754050vdY.LJ().LIZ.getStringArray("im_search_history", new String[0])) {
            try {
                C1857200yJv c1857200yJv = (C1857200yJv) GsonUtil.LJ(C1857200yJv.class, str);
                if (c1857200yJv != null) {
                    arrayList.add(c1857200yJv);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.mes6", "gseahisli", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJ(e);
            }
        }
        return arrayList;
    }

    public static List<RecommendFriendsInfo> LIZJ() {
        try {
            return IMKevaConfig.get().readListByParcel("key_top_window_friend_list_cache", RecommendFriendsInfo.class, new TypeToken<List<RecommendFriendsInfo>>() { // from class: X.0yE1
            }.getType(), true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.com8.mes6", "gtopwicafri1li", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog.e("TopWindowCacheFriendList error:", th);
            return new ArrayList();
        }
    }

    public static void LIZLLL() {
        ArrayList<C1857200yJv> arrayListLIZIZ = LIZIZ();
        Iterator<C1857200yJv> it = arrayListLIZIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C1857200yJv next = it.next();
            if (next != null && "stranger_1".equals(next.LJ())) {
                it.remove();
                break;
            }
        }
        LJ(arrayListLIZIZ);
    }

    public static void LJFF(RecommendUserResponse recommendUserResponse) {
        try {
            IMKevaConfig.get().saveByParcel("key_top_window_all_cache", recommendUserResponse, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.mes6", "setopwicaal", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("visiableUidList error:", e);
        }
    }

    public static void LJI(List<RecommendFriendsInfo> list) {
        try {
            IMKevaConfig.get().saveByParcel("key_top_window_friend_list_cache", list, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.mes6", "setopwicafri1li", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("visiableUidList error:", e);
        }
    }

    public static void LJ(ArrayList<C1857200yJv> arrayList) {
        int size = arrayList.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            C1857200yJv c1857200yJv = arrayList.get(i);
            if (c1857200yJv == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("historyList[");
                sb.append(i);
                sb.append("] null");
                IMLog.LIZJ(StringBuilderCache.release(sb));
            } else {
                strArr[i] = GsonUtil.LJIIJJI(c1857200yJv);
            }
        }
        C1754050vdY.LJ().LIZ.storeStringArray("im_search_history", strArr);
    }
}

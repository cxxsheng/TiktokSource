package X;

import X.C19463010yX;
import X.InterfaceC19458910xs;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.services.FollowSourceService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.metrics.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.profile.model.FollowListInformationStruct;
import com.ss.android.ugc.aweme.profile.model.FollowerListSecondaryInformationStruct;
import com.ss.android.ugc.aweme.profile.model.FollowingListSecondaryInformationStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserInfoFollowLabel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10y7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19460410y7<T extends C19463010yX, M extends InterfaceC19458910xs> implements InterfaceC19460510y8<T> {
    public final View LIZ;
    public final M LIZIZ;
    public final InterfaceC19460610y9 LIZJ;
    public LifecycleOwner LIZLLL;
    public C19461010yD LJ;
    public C19460210y5 LJFF;
    public final Map<String, AbstractC19460410y7<T, ? extends InterfaceC19458910xs>> LJI;
    public T LJII;
    public InterfaceC716150RwI LJIIIIZZ;

    public void LJ() {
    }

    public void LJI() {
    }

    public ArrayList<String> LIZJ() {
        return new ArrayList<>();
    }

    public void LIZIZ(T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJII = data;
        Iterator it = ((LinkedHashMap) this.LJI).values().iterator();
        while (it.hasNext()) {
            ((AbstractC19460410y7) it.next()).LIZIZ(data);
        }
    }

    public final void LJII(User user, List<Long> list) {
        Object obj;
        LogPbBean logPbBean;
        Map<String, ? extends Object> map;
        T t2 = this.LJII;
        String str = null;
        if (t2 != null && (map = t2.LIZJ) != null) {
            obj = map.get("logPb");
        } else {
            obj = null;
        }
        if (obj instanceof LogPbBean) {
            logPbBean = (LogPbBean) obj;
        } else {
            logPbBean = null;
        }
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C19460210y5 c19460210y5 = this.LJFF;
        if (c19460210y5 != null) {
            str = c19460210y5.LIZ;
        }
        C928750aAQ.LJFF(context, user, logPbBean, str, list);
    }

    public static String LIZLLL(User user, Map map) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (map != null) {
            String strLJJIIJ = C19391710n2.LIZIZ.LJJIIJ(user);
            if (map.containsKey(user.getUid())) {
                CharSequence charSequence = (CharSequence) map.get(user.getUid());
                if ((charSequence == null || charSequence.length() == 0) && strLJJIIJ != null && strLJJIIJ.length() != 0) {
                    String uid = user.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    map.put(uid, strLJJIIJ);
                }
                strLJJIIJ = (String) map.get(user.getUid());
            } else {
                String uid2 = user.getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                map.put(uid2, strLJJIIJ);
            }
            if (strLJJIIJ != null) {
                return strLJJIIJ;
            }
        }
        return "";
    }

    public /* synthetic */ AbstractC19460410y7(View view, InterfaceC19458910xs interfaceC19458910xs, int i) {
        this(view, (i & 2) != 0 ? null : interfaceC19458910xs, (InterfaceC19460610y9) null);
    }

    public AbstractC19460410y7(View rootView, M m2, InterfaceC19460610y9 interfaceC19460610y9) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        this.LIZIZ = m2;
        this.LIZJ = interfaceC19460610y9;
        this.LJI = new LinkedHashMap();
    }

    public final void LJIIIIZZ(User item, String enterMethod, Map<String, String> map) {
        Object obj;
        int iIntValue;
        Object obj2;
        String str;
        Object obj3;
        String str2;
        String str3;
        String str4;
        int i;
        String str5;
        String str6;
        Pair<Boolean, String> pair;
        String str7;
        String str8;
        C19460910yC c19460910yCLIZ;
        List<UserInfoFollowLabel> followLabelList;
        String str9;
        Map<String, ? extends Object> map2;
        Map<String, ? extends Object> map3;
        Integer num;
        Map<String, ? extends Object> map4;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        IAwemeHotsoonService iAwemeHotsoonService = (IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class);
        item.getRegisterFrom();
        item.getAwemeHotsoonAuth();
        iAwemeHotsoonService.LJFF();
        FollowingListSecondaryInformationStruct followingListSecondaryInfoStruct = item.getFollowingListSecondaryInfoStruct();
        if (followingListSecondaryInfoStruct != null && followingListSecondaryInfoStruct.getInformationPriority() == 16) {
            DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11321d);
            return;
        }
        InterfaceC19460610y9 interfaceC19460610y9 = this.LIZJ;
        if (interfaceC19460610y9 != null) {
            interfaceC19460610y9.LIZ();
        }
        T t2 = this.LJII;
        String strLIZIZ = null;
        if (t2 != null && (map4 = t2.LIZJ) != null) {
            obj = map4.get("is_recent_update_order");
        } else {
            obj = null;
        }
        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        T t3 = this.LJII;
        if (t3 != null && (map3 = t3.LIZJ) != null) {
            obj2 = map3.get("self_follower_tab_name");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str = (String) obj2;
        } else {
            str = null;
        }
        T t4 = this.LJII;
        if (t4 != null && (map2 = t4.LIZJ) != null) {
            obj3 = map2.get("following_filter_subpage");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof String) {
            str2 = (String) obj3;
        } else {
            str2 = null;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.LIZ.getContext(), "//user/profile");
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("uid", item.getUid());
        c0vss.LIZ.putString("sec_user_id", item.getSecUid());
        C19460210y5 c19460210y5 = this.LJFF;
        if (c19460210y5 != null) {
            str3 = c19460210y5.LIZ;
        } else {
            str3 = null;
        }
        c0vss.LIZ.putString("enter_from", str3);
        FollowSourceService followSourceService = FollowSourceService.INSTANCE;
        C19460210y5 c19460210y52 = this.LJFF;
        if (c19460210y52 != null) {
            str4 = c19460210y52.LIZ;
        } else {
            str4 = null;
        }
        c0vss.LIZ.putInt("from_pre", followSourceService.getFollowFromType(str4));
        c0vss.LIZ.putInt("following_list_sort_type", iIntValue);
        c0vss.LIZ.putInt("need_track_compare_recommend_reason", 1);
        c0vss.LIZ.putInt("profile_enterprise_type", item.getCommerceUserLevel());
        c0vss.LIZ.putString("previous_recommend_reason", LIZLLL(item, map));
        c0vss.LIZ.putString("recommend_from_type", "list");
        c0vss.LIZ.putString("enter_from_merge", str2);
        C19460210y5 c19460210y53 = this.LJFF;
        if (c19460210y53 != null && c19460210y53.LIZJ) {
            i = 3;
        } else {
            i = 1;
        }
        c0vss.LIZ.putInt("extra_follow_from_familiar_path", i);
        smartRouteBuildRoute.withParam(c0vss.LIZ);
        smartRouteBuildRoute.open();
        Map<Integer, String> map5 = C19460310y6.LIZ;
        C19460210y5 c19460210y54 = this.LJFF;
        if (c19460210y54 != null) {
            str5 = c19460210y54.LIZ;
            str6 = c19460210y54.LIZIZ;
        } else {
            str5 = null;
            str6 = null;
        }
        StringBuilder sb = new StringBuilder();
        FollowListInformationStruct followListInfoStruct = item.getFollowListInfoStruct();
        String str10 = "";
        if (followListInfoStruct != null && (followLabelList = followListInfoStruct.getFollowLabelList()) != null) {
            Iterator<T> it = followLabelList.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                switch (((UserInfoFollowLabel) it.next()).getLabelType()) {
                    case 16:
                        str9 = "loyal_fans";
                        break;
                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                        str9 = "live_fans";
                        break;
                    case 18:
                        str9 = "live_member";
                        break;
                    case 19:
                        str9 = "shopping_member";
                        break;
                    default:
                        str9 = "";
                        break;
                }
                if (str9.length() > 0) {
                    if (i2 != 0) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    i2++;
                    sb.append(str9);
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C19461010yD c19461010yD = this.LJ;
        if (c19461010yD != null && (c19460910yCLIZ = c19461010yD.LIZ()) != null) {
            pair = c19460910yCLIZ.LJ;
        } else {
            pair = null;
        }
        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent();
        List<FollowerListSecondaryInformationStruct> followerListSecondaryInfoStruct = item.getFollowerListSecondaryInfoStruct();
        if (followerListSecondaryInfoStruct != null) {
            strLIZIZ = C19460310y6.LIZIZ(followerListSecondaryInfoStruct);
        }
        boolean zEquals = TextUtils.equals(str5, "following");
        boolean zEquals2 = TextUtils.equals(str5, "following");
        String str11 = ProfileManager.VERSION;
        if (zEquals2 || TextUtils.equals(str5, "other_following")) {
            enterPersonalDetailEvent.LJLLLLLL = C19453210wx.LIZ(item, pair, zEquals);
            int i3 = C19453210wx.LIZLLL(item, pair, zEquals).LIZ;
            if (i3 != 1) {
                if (i3 != 2) {
                    str7 = "others";
                } else {
                    str7 = "online";
                }
            } else {
                str7 = "live";
            }
            enterPersonalDetailEvent.LJLZ = str7;
            if (!item.getIsTop()) {
                str8 = "0";
            } else {
                str8 = ProfileManager.VERSION;
            }
            enterPersonalDetailEvent.LJZ = str8;
        }
        if (TextUtils.equals(str5, "following")) {
            if (item.specialFollowStatus != 1) {
                str11 = "0";
            }
            enterPersonalDetailEvent.LLIILII = str11;
        }
        enterPersonalDetailEvent.LJJLI = item.getUid();
        if (str5 == null) {
            str5 = "";
        }
        enterPersonalDetailEvent.LIZJ = str5;
        enterPersonalDetailEvent.LLIIJI = str5;
        enterPersonalDetailEvent.LLIIL = string;
        enterPersonalDetailEvent.LJLJJLL = C2245708kG.LIZ(Integer.valueOf(item.getFollowStatus()));
        if (str6 == null) {
            str6 = "";
        }
        enterPersonalDetailEvent.LJJLIIIJLLLLLLLZ = str6;
        enterPersonalDetailEvent.LJJLIIIJLJLI = "1044";
        enterPersonalDetailEvent.LJLJJLL = C2245708kG.LIZ(Integer.valueOf(item.getFollowStatus()));
        enterPersonalDetailEvent.LJIJJLI = str;
        if (strLIZIZ != null) {
            str10 = strLIZIZ;
        }
        enterPersonalDetailEvent.LLILL = str10;
        enterPersonalDetailEvent.LJJJJIZL(enterMethod);
        enterPersonalDetailEvent.post();
    }

    public final void LJFF(LifecycleOwner lifecycleOwner, C19461010yD msgCenter, C19460210y5 pageParams, InterfaceC716150RwI cellContext) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(msgCenter, "msgCenter");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        Intrinsics.checkNotNullParameter(cellContext, "cellContext");
        this.LIZLLL = lifecycleOwner;
        this.LJ = msgCenter;
        this.LJFF = pageParams;
        this.LJIIIIZZ = cellContext;
        LJ();
        Iterator it = ((LinkedHashMap) this.LJI).values().iterator();
        while (it.hasNext()) {
            ((AbstractC19460410y7) it.next()).LJFF(lifecycleOwner, msgCenter, pageParams, cellContext);
        }
    }
}

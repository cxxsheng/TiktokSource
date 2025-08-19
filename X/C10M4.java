package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.tabimpl.AwemePublicTab;
import com.ss.android.ugc.aweme.profile.tab.tabimpl.FireFoxFavTab;
import com.ss.android.ugc.aweme.profile.tab.tabimpl.LynxTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10M4, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10M4 implements IProfileTabManager {
    public final Map<Integer, IProfileTab> LIZ = new LinkedHashMap();

    static {
        new Object() { // from class: X.10M5
        };
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager
    public final List<Integer> tabsFromSetting(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
            return new ArrayList(C818910Vxe.LIZ.LJIIJJI().getCache());
        }
        return new ArrayList(C818910Vxe.LIZ.LJIIIZ().getCache());
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager
    public final IProfileTab getProfileTab(int i) {
        int size;
        if (i == 0) {
            if (!this.LIZ.containsKey(Integer.valueOf(i))) {
                this.LIZ.put(Integer.valueOf(i), new AwemePublicTab());
            }
        } else if (i == 2) {
            if (!this.LIZ.containsKey(Integer.valueOf(i))) {
                this.LIZ.put(Integer.valueOf(i), new FireFoxFavTab());
            }
        } else if (!this.LIZ.containsKey(Integer.valueOf(i))) {
            ServiceManager.get();
            Set<IProfileTab> setCom_ss_android_ugc_aweme_profile_ui_tab_IProfileTab = MonsterSingleTon.com_ss_android_ugc_aweme_profile_ui_tab_IProfileTab(true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tabs:");
            sb.append(setCom_ss_android_ugc_aweme_profile_ui_tab_IProfileTab);
            sb.append(" size:");
            if (setCom_ss_android_ugc_aweme_profile_ui_tab_IProfileTab != null) {
                size = setCom_ss_android_ugc_aweme_profile_ui_tab_IProfileTab.size();
            } else {
                size = 0;
            }
            sb.append(size);
            ALog.i("ProfileTabContainer", StringBuilderCache.release(sb));
            if (setCom_ss_android_ugc_aweme_profile_ui_tab_IProfileTab != null) {
                for (IProfileTab iProfileTab : setCom_ss_android_ugc_aweme_profile_ui_tab_IProfileTab) {
                    this.LIZ.put(Integer.valueOf(iProfileTab.tabType()), iProfileTab);
                }
            }
        }
        return (IProfileTab) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager
    public final IProfileTab getProfileTab(User user, int i) {
        ProfileTabInfoStruct profileTabInfoStruct;
        List<ProfileTabItem> profileTabList;
        IProfileTab profileTab;
        if (user != null && (profileTabInfoStruct = user.getProfileTabInfoStruct()) != null && (profileTabList = profileTabInfoStruct.getProfileTabList()) != null) {
            Iterator<T> it = profileTabList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ProfileTabItem profileTabItem = (ProfileTabItem) it.next();
                if (profileTabItem.getId() == i) {
                    if (TextUtils.isEmpty(profileTabItem.getUrl())) {
                        profileTab = getProfileTab(i);
                    } else {
                        if (!this.LIZ.containsKey(Integer.valueOf(i))) {
                            this.LIZ.put(Integer.valueOf(i), new LynxTab(profileTabItem.getUrl()));
                        }
                        profileTab = (IProfileTab) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(i));
                    }
                    if (profileTab != null) {
                        return profileTab;
                    }
                }
            }
        }
        return getProfileTab(i);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager
    public final boolean shouldAddWhenInit(User user, int i) {
        Boolean boolValueOf;
        List<ProfileTabItem> profileTabList;
        boolean z;
        IProfileTab profileTab = getProfileTab(user, i);
        if (user == null) {
            return false;
        }
        if (TextUtils.equals(user.getUid(), AccountProxyService.userService().getCurUserId())) {
            if (profileTab == null) {
                return false;
            }
            boolValueOf = Boolean.valueOf(profileTab.shouldAddWhenInit(user, this));
        } else {
            ProfileTabInfoStruct profileTabInfoStruct = user.getProfileTabInfoStruct();
            if (profileTabInfoStruct != null && (profileTabList = profileTabInfoStruct.getProfileTabList()) != null) {
                Iterator<T> it = profileTabList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((ProfileTabItem) it.next()).getId() == i) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                if (profileTab == null) {
                    return false;
                }
                boolValueOf = Boolean.valueOf(profileTab.shouldAddWhenInit(user, this));
            }
        }
        if (boolValueOf == null) {
            return false;
        }
        return boolValueOf.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabManager
    public final int tabCountExcept(User user, List<Integer> list) {
        List<ProfileTabItem> profileTabList;
        Intrinsics.checkNotNullParameter(user, "user");
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        List<Integer> listTabsFromSetting = tabsFromSetting(uid);
        ProfileTabInfoStruct profileTabInfoStruct = user.getProfileTabInfoStruct();
        if (profileTabInfoStruct != null && (profileTabList = profileTabInfoStruct.getProfileTabList()) != null) {
            listTabsFromSetting.clear();
            Iterator<T> it = profileTabList.iterator();
            while (it.hasNext()) {
                listTabsFromSetting.add(Integer.valueOf(((ProfileTabItem) it.next()).getId()));
            }
        }
        int i = 0;
        if (list != null && !list.isEmpty()) {
            Iterator<Integer> it2 = listTabsFromSetting.iterator();
            while (it2.hasNext()) {
                int iIntValue = it2.next().intValue();
                if (!list.contains(Integer.valueOf(iIntValue)) && shouldAddWhenInit(user, iIntValue)) {
                    i++;
                }
            }
        }
        return i;
    }
}

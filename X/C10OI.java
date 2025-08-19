package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTab;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10OI, reason: invalid class name */
/* loaded from: classes33.dex */
public class C10OI extends LazyFragmentPagerAdapter {
    public final ProfileTabManager a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.LJIILL.size();
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
    public final long getItemId(int i) {
        return this.a.LJIILL(i);
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void finishUpdate(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        try {
            super.finishUpdate(container);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.ProfileTabLazyFragmentAdapter", "fin1u", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "ProfileTabLazyFragmentAdapter");
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        ProfileTabManager profileTabManager = this.a;
        profileTabManager.getClass();
        List<AbstractC19287710Rc> list = profileTabManager.LJIILL;
        if (!(object instanceof AbstractC19287710Rc)) {
            object = null;
        }
        int iIndexOf = ((ArrayList) list).indexOf(object);
        if (iIndexOf < 0) {
            return -2;
        }
        return iIndexOf;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        String tabShowName;
        String strTabName;
        List<ProfileTabItem> profileTabList;
        ProfileTabManager profileTabManager = this.a;
        if (profileTabManager.LJJIFFI(i)) {
            User user = profileTabManager.LJII;
            if (user == null) {
                user = (User) profileTabManager.LJIIZILJ.getValue();
            }
            int iIntValue = ((Number) ((ArrayList) profileTabManager.LJIILLIIL).get(i)).intValue();
            ProfileTabInfoStruct profileTabInfoStruct = user.getProfileTabInfoStruct();
            String name = null;
            if (profileTabInfoStruct != null && (profileTabList = profileTabInfoStruct.getProfileTabList()) != null) {
                for (ProfileTabItem profileTabItem : profileTabList) {
                    if (profileTabItem.getId() == iIntValue) {
                        tabShowName = profileTabItem.getTabShowName();
                        break;
                    }
                }
                profileTabItem = null;
                tabShowName = null;
            } else {
                profileTabItem = null;
                tabShowName = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(tabShowName)) {
                if (profileTabItem != null) {
                    strTabName = profileTabItem.getTabShowName();
                } else {
                    return "";
                }
            } else {
                if (profileTabItem != null) {
                    name = profileTabItem.getName();
                }
                if (StringUtilsKt.isNonNullOrEmpty(name)) {
                    if (profileTabItem != null) {
                        strTabName = profileTabItem.getName();
                    } else {
                        return "";
                    }
                } else {
                    IProfileTab profileTab = profileTabManager.getProfileTab(iIntValue);
                    if (profileTab != null) {
                        strTabName = profileTab.tabName(user);
                    } else {
                        return "";
                    }
                }
            }
            if (strTabName != null) {
                return strTabName;
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10OI(FragmentManager fm, ProfileTabManager profileTabManager) {
        super(fm);
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(profileTabManager, "profileTabManager");
        this.a = profileTabManager;
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment getItem(ViewGroup viewGroup, int i) {
        AbstractC19287710Rc abstractC19287710RcLJIIJ = this.a.LJIIJ(i);
        if (!(abstractC19287710RcLJIIJ instanceof Fragment) || abstractC19287710RcLJIIJ == null) {
            return new Fragment();
        }
        return abstractC19287710RcLJIIJ;
    }
}

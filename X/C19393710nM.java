package X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.friends.enums.FragmentType;
import com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment;
import com.ss.android.ugc.aweme.friends.ui.RawFindFriendsFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.10nM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19393710nM extends AbstractC19394110nQ {
    public static final String d;
    public final List<FragmentType> b;
    public FragmentType c;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.a).size();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(R.id.viewpager);
        sb.append(Constants.COLON_SEPARATOR);
        d = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
    public static List LJJ() {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        boolean z = true;
        if (C108M.LIZ()) {
            arrayList2.add(FragmentType.FIND_FRIEND.getTabName());
            arrayList = arrayList2;
        } else {
            ABManager aBManager = ABManager.getInstance();
            String[] strArr = C19394210nR.LIZ;
            ?? r0 = (Object[]) aBManager.getValueSafely(true, "default_friends_relation_tab_list", 31744, strArr);
            if (r0 != 0) {
                strArr = r0;
            }
            ?? mutableList = ArraysKt___ArraysKt.toMutableList(strArr);
            arrayList = mutableList;
            if (!C108K.LIZ.LIZ()) {
                mutableList.remove(FragmentType.MESSAGE_FANS.getTabName());
                arrayList = mutableList;
            }
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || !curUser.isBusinessAccount()) {
            z = false;
        }
        if (!C108M.LIZ() && C019C.LIZ() && z) {
            arrayList.remove(FragmentType.FRIEND_LIST.getTabName());
        }
        return C19393510nK.LIZIZ(arrayList);
    }

    public final FragmentType LJJI(int i) {
        if (i >= 0 && i < ((ArrayList) this.b).size()) {
            return (FragmentType) ((ArrayList) this.b).get(i);
        }
        return null;
    }

    public final int LJJIFFI(FragmentType fragmentType) {
        List<FragmentType> list = this.b;
        if (CollectionUtils.isEmpty(list)) {
            return -1;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return -1;
            }
            if (arrayList.get(i) == fragmentType) {
                return i;
            }
            i++;
        }
    }

    public final String LJJII(int i) {
        if (i >= 0 && i < ((ArrayList) this.b).size()) {
            return ((FragmentType) ((ArrayList) this.b).get(i)).getTabName();
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            return (Fragment) ((ArrayList) this.a).get(i);
        }
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        if (i >= 0 && i < ((ArrayList) this.b).size()) {
            if (((ArrayList) this.b).size() < 3) {
                return ((FragmentType) ((ArrayList) this.b).get(i)).getLongTitle();
            }
            return ((FragmentType) ((ArrayList) this.b).get(i)).getShortTitle();
        }
        return "";
    }

    public C19393710nM(FragmentManager fragmentManager, Bundle bundle, FragmentType fragmentType) {
        super(fragmentManager);
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = fragmentType;
        String string = bundle.getString("tab_list", null);
        if (SettingsManager.getInstance().getBooleanValue("relation_friends_tab_use_tab_list_argument", true) && !TextUtils.isEmpty(string)) {
            try {
                arrayList.addAll(C19393510nK.LIZIZ(Arrays.asList(string.split(Constants.ACCEPT_TIME_SEPARATOR_SP))));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ada.raw11", "fil1frtyli", "java/lang/Exception", ProfileManager.VERSION);
                ((ArrayList) this.b).addAll(LJJ());
            }
        } else {
            arrayList.addAll(LJJ());
        }
        C20224513y4.LIZ(fragmentType, this.b);
        for (int i = 0; i < ((ArrayList) this.b).size(); i++) {
            int i2 = C19393610nL.LIZ[((FragmentType) ((ArrayList) this.b).get(i)).ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(d);
                        sb.append(((ArrayList) this.b).indexOf(FragmentType.FRIEND_LIST));
                        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(StringBuilderCache.release(sb));
                        if (fragmentFindFragmentByTag == null) {
                            bundle.putInt("familiar_friends_page_type", 1);
                            RawFamiliarFriendsFragment.f10259Y.getClass();
                            fragmentFindFragmentByTag = new RawFamiliarFriendsFragment();
                            fragmentFindFragmentByTag.setArguments(bundle);
                        }
                        ((ArrayList) this.a).add(fragmentFindFragmentByTag);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(d);
                    sb2.append(((ArrayList) this.b).indexOf(FragmentType.FIND_FRIEND));
                    Fragment fragmentFindFragmentByTag2 = fragmentManager.findFragmentByTag(StringBuilderCache.release(sb2));
                    ((ArrayList) this.a).add(fragmentFindFragmentByTag2 == null ? new RawFindFriendsFragment() : fragmentFindFragmentByTag2);
                }
            } else {
                bundle.putBoolean("unsupport_new_msg_bubble", true);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(d);
                sb3.append(((ArrayList) this.b).indexOf(FragmentType.MESSAGE_FANS));
                Fragment fragmentFindFragmentByTag3 = fragmentManager.findFragmentByTag(StringBuilderCache.release(sb3));
                ((ArrayList) this.a).add(fragmentFindFragmentByTag3 == null ? C205139158s.LIZIZ.LJIIL(bundle) : fragmentFindFragmentByTag3);
            }
        }
    }
}

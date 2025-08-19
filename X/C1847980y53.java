package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActivePrivacyHintDialogFragment;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y53, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847980y53 {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061 A[RETURN] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ() {
        /*
            boolean r0 = X.C568800MCl.LJ()
            r3 = 0
            if (r0 == 0) goto L62
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0xp5 r0 = r0.getSecurityCompliance()
            boolean r0 = r0.isTeenModeON()
            if (r0 != 0) goto L62
            java.lang.String r1 = X.C0FQE.LIZ()
            if (r1 == 0) goto L62
            java.lang.String r0 = "USER_ACTIVE_PRIVACY_HINT"
            com.bytedance.keva.Keva r0 = com.bytedance.keva.Keva.getRepo(r0)
            int r0 = r0.getInt(r1, r3)
            if (r0 == 0) goto L26
            return r3
        L26:
            java.lang.Boolean r0 = X.C1748300vUH.LIZ
            r2 = 1
            if (r0 == 0) goto L32
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L61
        L31:
            return r3
        L32:
            X.0FbH r0 = X.C397360FbH.LJFF()
            r0.getClass()
            java.lang.String r0 = "UserActivePrivacyHintDialogFragment-hasDoubleFollowedFriends"
            java.util.List r1 = X.C397360FbH.LJ(r0)
            if (r1 == 0) goto L31
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L31
            int r0 = r1.size()
            if (r0 != r2) goto L61
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r1)
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r0
            java.lang.String r1 = r0.getUid()
            java.lang.String r0 = X.C0FQE.LIZ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L31
        L61:
            return r2
        L62:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1847980y53.LIZJ():boolean");
    }

    public static boolean LIZ(List list) {
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        int i = 0;
        for (AbstractC1859050yMu abstractC1859050yMu : list) {
            int i2 = i + 1;
            if (i >= 8) {
                break;
            }
            if ((abstractC1859050yMu instanceof IMBaseSession) && ((IMBaseSession) abstractC1859050yMu).LJJLIIIJILLIZJL()) {
                return true;
            }
            i = i2;
        }
        return false;
    }

    public static boolean LIZIZ(List list) {
        IMUser iMUserLJJLJLI;
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        for (AbstractC1859050yMu abstractC1859050yMu : list) {
            if ((abstractC1859050yMu instanceof ChatSession) && (iMUserLJJLJLI = ((ChatSession) abstractC1859050yMu).LJJLJLI("UserActivePrivacyHintDialogFragment")) != null) {
                IMUser.Companion companion = IMUser.Companion;
                String uid = iMUserLJJLJLI.getUid();
                companion.getClass();
                if (!IMUser.Companion.LIZJ(uid) && iMUserLJJLJLI.getFollowStatus() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    @JvmStatic
    public static void LJ(FragmentManager fragmentManager, String enterFrom, Function1 function1) {
        UserActivePrivacyHintDialogFragment userActivePrivacyHintDialogFragment;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("UserActivePrivacyHintDialogFragment");
        if (!(fragmentFindFragmentByTag instanceof UserActivePrivacyHintDialogFragment) || (userActivePrivacyHintDialogFragment = (UserActivePrivacyHintDialogFragment) fragmentFindFragmentByTag) == null) {
            userActivePrivacyHintDialogFragment = new UserActivePrivacyHintDialogFragment();
            UserActivePrivacyHintDialogFragment.mSelectCallback = null;
        }
        if (!userActivePrivacyHintDialogFragment.isAdded()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", enterFrom);
            userActivePrivacyHintDialogFragment.setArguments(bundle);
            userActivePrivacyHintDialogFragment.registerSuccessCallback(function1);
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(userActivePrivacyHintDialogFragment, "UserActivePrivacyHintDialogFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @JvmStatic
    public static UserActivePrivacyHintDialogFragment LIZLLL(FragmentManager fragmentManager, String enterFrom, Function1 function1, Function3 function3) {
        UserActivePrivacyHintDialogFragment userActivePrivacyHintDialogFragment;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("UserActivePrivacyHintDialogFragment");
        String str = null;
        if (!(fragmentFindFragmentByTag instanceof UserActivePrivacyHintDialogFragment) || (userActivePrivacyHintDialogFragment = (UserActivePrivacyHintDialogFragment) fragmentFindFragmentByTag) == null) {
            userActivePrivacyHintDialogFragment = new UserActivePrivacyHintDialogFragment();
            if (function1 != null) {
                UserActivePrivacyHintDialogFragment.mCallback = function1;
            }
            UserActivePrivacyHintDialogFragment.mSelectCallback = function3;
        }
        if (!userActivePrivacyHintDialogFragment.isAdded()) {
            Bundle bundle = new Bundle();
            Keva repo = Keva.getRepo("USER_ACTIVE_PRIVACY_HINT");
            StringBuilder sb = StringBuilderCache.get();
            String strLIZ = C0FQE.LIZ();
            if (strLIZ != null) {
                str = strLIZ;
            }
            sb.append(str);
            sb.append("showTimes");
            if (repo.getInt(StringBuilderCache.release(sb), 0) < 1) {
                new Bundle().putString("enter_from", "new_user");
            } else {
                bundle.putString("enter_from", enterFrom);
            }
            userActivePrivacyHintDialogFragment.setArguments(bundle);
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(userActivePrivacyHintDialogFragment, "UserActivePrivacyHintDialogFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return userActivePrivacyHintDialogFragment;
    }
}

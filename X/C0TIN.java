package X;

import Y.ACListenerS55S0100000_18;
import android.app.Activity;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.privacy.exp.PrivacyUserSelectListOptDowngrade;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPermissionUtilsKt;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TIN, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TIN {
    public final Activity LIZ;
    public final PermissionSettingItem LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final BaseShortVideoContext LJ;
    public final C0TAY LJFF;
    public final Boolean LJI;
    public final String LJII;
    public final Function0<Boolean> LJIIIIZZ;
    public final Function0<Boolean> LJIIIZ;
    public final Boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public C0TID LJIILJJIL;

    public final void LIZ() {
        int size;
        PermissionSettingItem permissionSettingItem = this.LIZIZ;
        int i = permissionSettingItem.k;
        if (i != -1) {
            TextView textView = permissionSettingItem.c;
            String strLIZJ = PublishPermissionUtilsKt.LIZJ(permissionSettingItem.n);
            List<String> list = permissionSettingItem.n;
            if (list == null) {
                size = 0;
            } else {
                size = list.size();
            }
            permissionSettingItem.LIZLLL(i, size, textView, strLIZJ);
        }
    }

    public final void LIZJ(int i, PermissionWrapper permissionWrapper, int i2) {
        Intrinsics.checkNotNullParameter(permissionWrapper, "permissionWrapper");
        if (this.LJIIJJI) {
            this.LIZIZ.LJIIJ(i, i2, permissionWrapper.getDontShareUidList());
        } else if (i == 4) {
            this.LIZIZ.LJIIIZ(i, permissionWrapper.getPartSeeUserList(), i2);
        } else {
            this.LIZIZ.LJIIIZ(i, permissionWrapper.getExcludeUserList(), i2);
        }
    }

    public final void LIZIZ(int i, int i2, List list, List list2) {
        List<User> listLJFF;
        PermissionSettingItem permissionSettingItem = this.LIZIZ;
        if (i == 3) {
            permissionSettingItem.getClass();
            listLJFF = PermissionSettingItem.LJFF(list);
        } else if (i == 4) {
            permissionSettingItem.getClass();
            listLJFF = PermissionSettingItem.LJFF(list2);
        } else {
            permissionSettingItem.getClass();
            listLJFF = PermissionSettingItem.LJFF(null);
        }
        permissionSettingItem.LJIIIZ(i, listLJFF, i2);
        if (!PrivacyUserSelectListOptDowngrade.isDowngrade()) {
            List<User> listLJFF2 = PermissionSettingItem.LJFF(list2);
            List<User> listLJFF3 = PermissionSettingItem.LJFF(list);
            if (i == 3) {
                permissionSettingItem.f12572m = listLJFF2;
            } else if (i == 4) {
                permissionSettingItem.l = listLJFF3;
            } else {
                permissionSettingItem.f12572m = listLJFF2;
                permissionSettingItem.l = listLJFF3;
            }
        }
    }

    public C0TIN(FragmentActivity mParentActivity, PermissionSettingItem mWidget, int i, String str, BaseShortVideoContext shortVideoContext, C746580TAf mDescriptions, Boolean bool, String str2, Function0 function0, Function0 function02, Boolean bool2, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(mParentActivity, "mParentActivity");
        Intrinsics.checkNotNullParameter(mWidget, "mWidget");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(mDescriptions, "mDescriptions");
        this.LIZ = mParentActivity;
        this.LIZIZ = mWidget;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = shortVideoContext;
        this.LJFF = mDescriptions;
        this.LJI = bool;
        this.LJII = str2;
        this.LJIIIIZZ = function0;
        this.LJIIIZ = function02;
        this.LJIIJ = bool2;
        this.LJIIJJI = z;
        this.LJIIL = z2;
        this.LJIILIIL = z3;
        mWidget.LIZ(new ACListenerS55S0100000_18(this, 19));
    }
}

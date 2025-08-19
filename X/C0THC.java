package X;

import Y.ACListenerS31S0200000_18;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.photo.publish.PermissionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem;
import java.io.Serializable;
import java.util.List;

/* renamed from: X.0THC, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0THC {
    public final Fragment LIZ;
    public final Activity LIZIZ;
    public final PermissionSettingItem LIZJ;
    public final String LIZLLL;
    public C0TID LJ;
    public int LJFF;
    public final VideoPublishEditModel LJI;
    public final boolean LJII;
    public int LJIIIIZZ = -1;
    public boolean LJIIIZ;
    public String LJIIJ;

    public final int LIZ() {
        return this.LIZJ.getPermission();
    }

    public final boolean LIZIZ() {
        if (this.LJII) {
            return true;
        }
        VideoPublishEditModel videoPublishEditModel = this.LJI;
        if (videoPublishEditModel != null && videoPublishEditModel.getPublishModel().getChargeInfo() != null) {
            return !this.LJI.getPublishModel().getChargeInfo().getProductTitle().isEmpty();
        }
        return false;
    }

    public final void LIZJ(Bundle bundle) {
        bundle.putInt("permission", this.LIZJ.getPermission());
        bundle.putSerializable("excludeUserList", (Serializable) this.LIZJ.getExcludeUserList());
    }

    public C0THC(Fragment fragment, PermissionSettingItem permissionSettingItem) {
        this.LIZ = fragment;
        this.LIZJ = permissionSettingItem;
    }

    public final void LJFF(int i, C0TAY c0tay) {
        this.LJFF = i;
        this.LIZJ.LIZ(new ACListenerS31S0200000_18(this, c0tay, 0));
    }

    public C0THC(Activity activity, PermissionSettingItem permissionSettingItem) {
        this.LIZIZ = activity;
        this.LIZJ = permissionSettingItem;
    }

    public final void LIZLLL(int i, PermissionWrapper permissionWrapper, int i2) {
        if (i == 4) {
            this.LIZJ.LJIIIZ(i, permissionWrapper.getPartSeeUserList(), i2);
        } else {
            this.LIZJ.LJIIIZ(i, permissionWrapper.getExcludeUserList(), i2);
        }
    }

    public final void LJ(int i, PermissionWrapper permissionWrapper, int i2) {
        if (i == 4) {
            PermissionSettingItem permissionSettingItem = this.LIZJ;
            List<User> partSeeUserList = permissionWrapper.getPartSeeUserList();
            permissionSettingItem.p = "";
            permissionSettingItem.o = i2;
            permissionSettingItem.LJIIIZ(i, partSeeUserList, i2);
            return;
        }
        PermissionSettingItem permissionSettingItem2 = this.LIZJ;
        List<User> excludeUserList = permissionWrapper.getExcludeUserList();
        permissionSettingItem2.p = "";
        permissionSettingItem2.o = i2;
        permissionSettingItem2.LJIIIZ(i, excludeUserList, i2);
    }

    public C0THC(Fragment fragment, PermissionSettingItem permissionSettingItem, String str, boolean z) {
        this.LIZ = fragment;
        this.LIZJ = permissionSettingItem;
        this.LIZLLL = str;
        this.LJII = z;
    }

    public C0THC(Fragment fragment, PermissionSettingItem permissionSettingItem, String str, VideoPublishEditModel videoPublishEditModel) {
        this.LIZ = fragment;
        this.LIZJ = permissionSettingItem;
        this.LIZLLL = str;
        this.LJI = videoPublishEditModel;
    }
}

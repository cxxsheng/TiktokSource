package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.refactor.blocks.UserTextLabelCellBlock;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel;
import com.ss.android.ugc.aweme.profile.model.FollowingListEntranceInfoStruct;
import com.ss.android.ugc.aweme.profile.model.FollowingListSecondaryInformationStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10yH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19461410yH extends UserTextLabelCellBlock {
    public final TextView LJIIJ;
    public final View LJIIJJI;
    public final AppCompatImageView LJIIL;
    public SelfFollowingRelationViewModel LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;

    @Override // com.ss.android.ugc.aweme.following.refactor.blocks.UserTextLabelCellBlock
    public final void LJIIJ() {
    }

    @Override // com.ss.android.ugc.aweme.following.refactor.blocks.UserTextLabelCellBlock, X.AbstractC19460410y7
    public final void LJ() {
        LifecycleOwner lifecycleOwner = this.LIZLLL;
        if (lifecycleOwner != null) {
            this.LJIILIIL = (SelfFollowingRelationViewModel) ViewModelProviders.of((Fragment) lifecycleOwner).get(SelfFollowingRelationViewModel.class);
        }
        super.LJ();
    }

    @Override // X.AbstractC19460410y7
    public final ArrayList<String> LIZJ() {
        ArrayList<String> arrayList = new ArrayList<>();
        if (UIUtils.isViewVisible(this.LIZ)) {
            if (UIUtils.isViewVisible(this.LJIIIZ) && !TextUtils.isEmpty(this.LJIIIZ.getText())) {
                arrayList.add(this.LJIILJJIL);
            }
            if (UIUtils.isViewVisible(this.LJIIJ) && !TextUtils.isEmpty(this.LJIIJ.getText())) {
                arrayList.add(this.LJIILL);
            }
        }
        return arrayList;
    }

    public final void LJIIJJI(String str) {
        String str2;
        Long lValueOf;
        C19460910yC c19460910yCLIZ;
        T t2 = this.LJII;
        if (t2 != 0) {
            Map<Integer, String> map = C19460310y6.LIZ;
            User user = t2.LIZ;
            C19460210y5 c19460210y5 = this.LJFF;
            Pair<Boolean, String> pair = null;
            if (c19460210y5 != null) {
                str2 = c19460210y5.LIZ;
            } else {
                str2 = null;
            }
            Integer numValueOf = Integer.valueOf(t2.LIZIZ + 1);
            long j = t2.LIZ.roomId;
            if (j > 0) {
                lValueOf = Long.valueOf(j);
            } else {
                lValueOf = null;
            }
            C19461010yD c19461010yD = this.LJ;
            if (c19461010yD != null && (c19460910yCLIZ = c19461010yD.LIZ()) != null) {
                pair = c19460910yCLIZ.LJ;
            }
            C19460310y6.LJIJ(user, str2, numValueOf, lValueOf, str, pair);
        }
    }

    @Override // com.ss.android.ugc.aweme.following.refactor.blocks.UserTextLabelCellBlock, X.AbstractC19460410y7
    public final void LIZIZ(C19463010yX data) {
        boolean z;
        FollowingListSecondaryInformationStruct followingListSecondaryInfoStruct;
        Pair<Boolean, String> pair;
        Integer value;
        MutableLiveData<Integer> mutableLiveData;
        C19460910yC c19460910yCLIZ;
        String entranceText;
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        User user = data.LIZ;
        FollowingListEntranceInfoStruct followingListEntranceInfoStruct = user.getFollowingListEntranceInfoStruct();
        if (followingListEntranceInfoStruct != null && (entranceText = followingListEntranceInfoStruct.getEntranceText()) != null && entranceText.length() > 0 && !user.isCache) {
            z = true;
        } else {
            z = false;
        }
        String str = null;
        if (z) {
            Map<Integer, String> map = C19460310y6.LIZ;
            User user2 = data.LIZ;
            C19461010yD c19461010yD = this.LJ;
            if (c19461010yD != null && (c19460910yCLIZ = c19461010yD.LIZ()) != null) {
                pair = c19460910yCLIZ.LJ;
            } else {
                pair = null;
            }
            SelfFollowingRelationViewModel selfFollowingRelationViewModel = this.LJIILIIL;
            if (selfFollowingRelationViewModel != null && (mutableLiveData = selfFollowingRelationViewModel.B) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            C19460310y6.LJIJJLI(user2, 0, pair, value);
        }
        User user3 = data.LIZ;
        List<Long> notSeenItemIdList = user3.getNotSeenItemIdList();
        if (notSeenItemIdList != null && !notSeenItemIdList.isEmpty() && (followingListSecondaryInfoStruct = user3.getFollowingListSecondaryInfoStruct()) != null && followingListSecondaryInfoStruct.getInformationPriority() == 6 && !C3192015n.LIZ && !user3.isCache) {
            Map<Integer, String> map2 = C19460310y6.LIZ;
            C19460210y5 c19460210y5 = this.LJFF;
            if (c19460210y5 != null) {
                str = c19460210y5.LIZ;
            }
            C19460310y6.LJJ(data.LIZ, str, "show");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0286  */
    @Override // com.ss.android.ugc.aweme.following.refactor.blocks.UserTextLabelCellBlock
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.C19463010yX r11) {
        /*
            Method dump skipped, instructions count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19461410yH.LJIIIZ(X.10yX):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19461410yH(View view, C19461610yJ config) {
        super(view, config);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJIIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id._0ay_res_0x7f0aab88);
        this.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.n6v);
        this.LJIIL = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.n6s);
        this.LJIILJJIL = "second_info_front";
        this.LJIILL = "second_info_back";
    }
}

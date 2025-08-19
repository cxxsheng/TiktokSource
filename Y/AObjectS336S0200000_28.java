package Y;

import X.C19442610vF;
import X.C2262271DZu;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.PrivateAdapter;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class AObjectS336S0200000_28 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$0(AObjectS336S0200000_28 aObjectS336S0200000_28) {
        return ((AmeActivity) aObjectS336S0200000_28.l0).lambda$onConfigurationChanged$0((Configuration) aObjectS336S0200000_28.l1);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS336S0200000_28 aObjectS336S0200000_28) {
        int iLJIJ;
        C2262271DZu c2262271DZu = (C2262271DZu) aObjectS336S0200000_28.l0;
        Aweme aweme = (Aweme) aObjectS336S0200000_28.l1;
        PrivateAdapter privateAdapter = c2262271DZu.s;
        if (privateAdapter != null) {
            String aid = aweme.getAid();
            if (!TextUtils.isEmpty(aid) && (iLJIJ = privateAdapter.LJIJ(aid)) >= 0 && iLJIJ < privateAdapter.getBasicItemCount()) {
                List<T> list = privateAdapter.mItems;
                if (list != 0) {
                    list.remove(iLJIJ);
                }
                privateAdapter.notifyItemRemoved(iLJIJ);
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object invoke$2(AObjectS336S0200000_28 aObjectS336S0200000_28) {
        int i;
        C19442610vF c19442610vF = (C19442610vF) aObjectS336S0200000_28.l0;
        User user = (User) aObjectS336S0200000_28.l1;
        c19442610vF.getClass();
        if (user.getFollowStatus() != 0) {
            i = 0;
        } else if (user.isSecret()) {
            i = 4;
        } else if (user.getFollowerStatus() == 1) {
            i = 2;
        } else {
            i = 1;
        }
        if (user.getFollowStatus() == 4) {
            c19442610vF.LJII(i, user);
            return null;
        }
        if (i == 4) {
            FragmentActivity fragmentActivity = c19442610vF.b;
            if (!c19442610vF.i && c19442610vF.j) {
                SharePrefCacheItem<Integer> privacyAccountFollowCount = SharePrefCache.inst().getPrivacyAccountFollowCount();
                int iIntValue = privacyAccountFollowCount.getCache().intValue();
                if (iIntValue == 0) {
                    DmtDialog.Builder builder = new DmtDialog.Builder(fragmentActivity);
                    builder.setMessage(R.string.__res_0x7f116c86);
                    builder.setPositiveButton(R.string.__res_0x7f113a6c, (DialogInterface.OnClickListener) null);
                    builder.create().showDefaultDialog();
                } else if (iIntValue >= 1 && iIntValue < 4) {
                    DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f116c87).show();
                }
                privacyAccountFollowCount.LIZLLL(Integer.valueOf(iIntValue + 1), false);
            }
            c19442610vF.LJII(i, user);
            return null;
        }
        c19442610vF.LJII(i, user);
        return null;
    }

    public AObjectS336S0200000_28(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}

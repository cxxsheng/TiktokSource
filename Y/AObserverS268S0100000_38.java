package Y;

import X.C1016980cSj;
import X.C10JY;
import X.C10S3;
import X.C19332910dY;
import X.C816770VuC;
import android.content.res.Resources;
import androidx.lifecycle.Observer;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.poi.newdetail.component.PoiQuickPageNavigationBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.contact.synccontactnames.view.SyncContactFriendNamesDialogFragment;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSpecialFollowActionPresenter;
import com.ss.android.ugc.aweme.profile.panda.PandaAdBottomContainer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class AObserverS268S0100000_38 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
        }
    }

    public static final void onChanged$2(AObserverS268S0100000_38 aObserverS268S0100000_38, Object obj) {
        ((C19332910dY) aObserverS268S0100000_38.l0).getClass();
    }

    public AObserverS268S0100000_38(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObserverS268S0100000_38 aObserverS268S0100000_38, Object obj) {
        ((Number) obj).intValue();
        PoiQuickPageNavigationBar poiQuickPageNavigationBar = (PoiQuickPageNavigationBar) aObserverS268S0100000_38.l0;
        if (poiQuickPageNavigationBar.H) {
            poiQuickPageNavigationBar.LJJJLIIL(false, true);
        }
    }

    public static final void onChanged$3(AObserverS268S0100000_38 aObserverS268S0100000_38, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedSpecialFollowActionPresenter feedSpecialFollowActionPresenter = (FeedSpecialFollowActionPresenter) aObserverS268S0100000_38.l0;
        C816770VuC.LIZLLL(feedSpecialFollowActionPresenter, feedSpecialFollowActionPresenter.LJJIZ());
    }

    public static final void onChanged$4(AObserverS268S0100000_38 aObserverS268S0100000_38, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedSpecialFollowActionPresenter feedSpecialFollowActionPresenter = (FeedSpecialFollowActionPresenter) aObserverS268S0100000_38.l0;
        C816770VuC.LIZLLL(feedSpecialFollowActionPresenter, feedSpecialFollowActionPresenter.LJJIZ());
    }

    public static final void onChanged$5(AObserverS268S0100000_38 aObserverS268S0100000_38, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        FeedSpecialFollowActionPresenter feedSpecialFollowActionPresenter = (FeedSpecialFollowActionPresenter) aObserverS268S0100000_38.l0;
        feedSpecialFollowActionPresenter.v = zBooleanValue;
        feedSpecialFollowActionPresenter.LJJJJZ(true);
        if (!zBooleanValue) {
            ((FeedSpecialFollowActionPresenter) aObserverS268S0100000_38.l0).LJJJJLL();
        }
    }

    public static final void onChanged$1(AObserverS268S0100000_38 aObserverS268S0100000_38, Object obj) throws Resources.NotFoundException {
        String stringById;
        SyncContactFriendNamesDialogFragment syncContactFriendNamesDialogFragment = (SyncContactFriendNamesDialogFragment) aObserverS268S0100000_38.l0;
        DuxTextView duxTextView = syncContactFriendNamesDialogFragment.selectStateTv;
        if (duxTextView != null) {
            C10JY c10jy = syncContactFriendNamesDialogFragment.selectHelper;
            if (c10jy.LIZIZ.size() == c10jy.LIZJ) {
                stringById = ((SyncContactFriendNamesDialogFragment) aObserverS268S0100000_38.l0).getStringById(R.string.__res_0x7f111ea8);
            } else {
                stringById = ((SyncContactFriendNamesDialogFragment) aObserverS268S0100000_38.l0).getStringById(R.string.__res_0x7f111ec5);
            }
            duxTextView.setText(stringById);
        }
        ((SyncContactFriendNamesDialogFragment) aObserverS268S0100000_38.l0).setSyncButtonStyle();
    }

    public static final void onChanged$6(AObserverS268S0100000_38 aObserverS268S0100000_38, Object obj) {
        C1016980cSj node = (C1016980cSj) obj;
        Intrinsics.checkNotNullParameter(node, "node");
        if (Intrinsics.areEqual(node.LIZ, "USER") && !Intrinsics.areEqual(node.LIZIZ, "USER")) {
            C10S3 c10s3 = (C10S3) aObserverS268S0100000_38.l0;
            c10s3.LIZIZ = -1;
            c10s3.LIZJ = 0;
        }
    }

    public static final void onChanged$7(AObserverS268S0100000_38 aObserverS268S0100000_38, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue == 1) {
            PandaAdBottomContainer pandaAdBottomContainer = (PandaAdBottomContainer) aObserverS268S0100000_38.l0;
            pandaAdBottomContainer.y = true;
            pandaAdBottomContainer.z = false;
        } else if (iIntValue == 2) {
            ((PandaAdBottomContainer) aObserverS268S0100000_38.l0).z = true;
        } else {
            if (iIntValue != 0) {
                return;
            }
            ((PandaAdBottomContainer) aObserverS268S0100000_38.l0).z = true;
        }
    }
}

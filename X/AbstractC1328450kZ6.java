package X;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import java.util.List;

/* renamed from: X.0kZ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1328450kZ6 extends AbstractC1331840keZ<Aweme> {
    public AbstractC1328450kZ6() {
    }

    public AbstractC1328450kZ6(boolean z) {
        super(z);
    }

    public boolean LLLZI(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder.getItemViewType() == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (LLLZI(viewHolder)) {
            ((InterfaceC1332560kfj) viewHolder).setAttached(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (LLLZI(viewHolder)) {
            InterfaceC1332560kfj interfaceC1332560kfj = (InterfaceC1332560kfj) viewHolder;
            interfaceC1332560kfj.setAttached(false);
            interfaceC1332560kfj.LJJLJ();
        }
    }

    public final int LJIJ(String str) {
        List<T> list = this.mItems;
        if (list != 0 && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            int size = this.mItems.size();
            for (int i = 0; i < size; i++) {
                Aweme aweme = (Aweme) this.mItems.get(i);
                if (aweme != null && StringUtils.equal(str, aweme.getAid())) {
                    if (this.x != null) {
                        return i + 1;
                    }
                    return i;
                }
            }
        }
        return -1;
    }

    public final void LLLZIIL(FollowStatus followStatus) {
        List<CoCreatorStruct> list;
        List<T> list2 = this.mItems;
        if (list2 != 0 && !list2.isEmpty() && followStatus != null && !TextUtils.isEmpty(followStatus.getUserId())) {
            for (T t2 : this.mItems) {
                if (t2 != null) {
                    User author = t2.getAuthor();
                    if (author != null && followStatus.getUserId().equals(author.getUid())) {
                        author.setFollowStatus(followStatus.getFollowStatus());
                    }
                    CooperationInfoStruct cooperationInfoStruct = t2.cooperationInfo;
                    if (cooperationInfoStruct != null && (list = cooperationInfoStruct.coCreators) != null) {
                        for (CoCreatorStruct coCreatorStruct : list) {
                            if (TextUtils.equals(coCreatorStruct.uid, followStatus.getUserId())) {
                                coCreatorStruct.followStatus = followStatus.getFollowStatus();
                            }
                        }
                    }
                }
            }
        }
    }
}

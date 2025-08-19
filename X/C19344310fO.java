package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.bigcard.mate.multiuser.MateMultiUserItemView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10fO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19344310fO extends BaseAdapter<User> {
    public final Function1<String, Unit> A;
    public final Function0<Aweme> B;
    public final Context x;
    public final RelationItemViewMobParams y;
    public final String z;

    public final int LLLLZIL(String str) {
        List<T> list;
        if (str == null || (list = this.mItems) == 0) {
            return -1;
        }
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(str, ((User) it.next()).getUid())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        MateMultiUserItemView mateMultiUserItemView;
        View view = null;
        if (viewHolder != null) {
            view = viewHolder.itemView;
        }
        if ((view instanceof MateMultiUserItemView) && (mateMultiUserItemView = (MateMultiUserItemView) view) != null) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            mateMultiUserItemView.LIZ((User) obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        final MateMultiUserItemView mateMultiUserItemView = new MateMultiUserItemView(this.x, this.y, this.B);
        mateMultiUserItemView.setFollowSwapListener(this.A);
        return new RecyclerView.ViewHolder(mateMultiUserItemView) { // from class: X.10fS
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19344310fO(Context mContext, RelationItemViewMobParams mobParams, String awemeUniqueKey, Function1<? super String, Unit> followSwapListener, Function0<? extends Aweme> awemeGetter) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(awemeUniqueKey, "awemeUniqueKey");
        Intrinsics.checkNotNullParameter(followSwapListener, "followSwapListener");
        Intrinsics.checkNotNullParameter(awemeGetter, "awemeGetter");
        this.x = mContext;
        this.y = mobParams;
        this.z = awemeUniqueKey;
        this.A = followSwapListener;
        this.B = awemeGetter;
    }
}

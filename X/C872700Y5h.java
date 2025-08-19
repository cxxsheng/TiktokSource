package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C872700Y5h extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<MixStruct> a = new ArrayList();
    public SearchUser b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        String str;
        String uid;
        User user;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C872690Y5g) {
            C872690Y5g c872690Y5g = (C872690Y5g) holder;
            SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(c872690Y5g.LJJJIL());
            searchResultShowMobEventLIZJ.LJZ(C0Y95.LIZ(c872690Y5g.f2500m));
            searchResultShowMobEventLIZJ.LJLLJ("compilation");
            MixStruct mixStruct = c872690Y5g.l;
            String str2 = null;
            if (mixStruct != null) {
                str = mixStruct.mixId;
            } else {
                str = null;
            }
            searchResultShowMobEventLIZJ.LJLLILLLL(str);
            searchResultShowMobEventLIZJ.LJJIJIIJI(c872690Y5g.LJJJIL().LJII);
            searchResultShowMobEventLIZJ.LJJLIIIJ(c872690Y5g.LJJJIL().LJIILJJIL);
            searchResultShowMobEventLIZJ.LJJLIIIJL(c872690Y5g.LJJJIL().LJIILLIIL);
            searchResultShowMobEventLIZJ.LJJLL(c872690Y5g.LJJJIL().LJIIL);
            searchResultShowMobEventLIZJ.LJJZ(c872690Y5g.LJJJIL().LJFF);
            SearchUser searchUser = c872690Y5g.f2500m;
            if (searchUser != null && (user = searchUser.getUser()) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            searchResultShowMobEventLIZJ.LJLI(uid);
            searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(c872690Y5g.getAdapterPosition()));
            MixStruct mixStruct2 = c872690Y5g.l;
            if (mixStruct2 != null) {
                str2 = mixStruct2.mixName;
            }
            searchResultShowMobEventLIZJ.LJLJLJ(str2);
            searchResultShowMobEventLIZJ.LJLLI(ProfileManager.VERSION);
            searchResultShowMobEventLIZJ.post();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i3 = C872690Y5g.n;
        int itemCount = getItemCount();
        if (itemCount == 1) {
            i2 = R.layout.__res_0x7f0d30a1;
        } else {
            i2 = R.layout.__res_0x7f0d30a2;
        }
        return new C872690Y5g(SearchPerformanceHelper.LIZJ(i2, parent), itemCount);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Long lValueOf;
        long j;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof C872690Y5g) {
            C872690Y5g c872690Y5g = (C872690Y5g) viewHolder;
            MixStruct mixStruct = (MixStruct) ((ArrayList) this.a).get(i);
            SearchUser searchUser = this.b;
            if (mixStruct == null) {
                c872690Y5g.getClass();
                return;
            }
            c872690Y5g.l = mixStruct;
            c872690Y5g.f2500m = searchUser;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(mixStruct.cover));
            lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(102));
            lightenImageRequestBuilderLoad.callerId("ComplianceCardViewHolder");
            lightenImageRequestBuilderLoad.into(c872690Y5g.k);
            lightenImageRequestBuilderLoad.display();
            c872690Y5g.h.setText(mixStruct.mixName);
            TextView textView = c872690Y5g.i;
            Context context = c872690Y5g.itemView.getContext();
            Object[] objArr = new Object[1];
            MixStatisStruct mixStatisStruct = mixStruct.statis;
            if (mixStatisStruct != null) {
                lValueOf = Long.valueOf(mixStatisStruct.updatedToEpisode);
            } else {
                lValueOf = null;
            }
            objArr[0] = lValueOf;
            textView.setText(context.getString(R.string.__res_0x7f115d94, objArr));
            TextView textView2 = c872690Y5g.j;
            Context context2 = c872690Y5g.itemView.getContext();
            Object[] objArr2 = new Object[1];
            MixStatisStruct mixStatisStruct2 = mixStruct.statis;
            if (mixStatisStruct2 != null) {
                j = mixStatisStruct2.playVV;
            } else {
                j = 0;
            }
            objArr2[0] = C865630Xqo.LIZ(j);
            textView2.setText(context2.getString(R.string.__res_0x7f11674c, objArr2));
        }
    }
}

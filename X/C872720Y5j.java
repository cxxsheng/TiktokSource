package X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C872720Y5j extends RecyclerView.ViewHolder implements C0YIS {
    public static final /* synthetic */ int b = 0;
    public final C872700Y5h a;

    @Override // X.C0YIS
    public final boolean LLLIIIL(SearchUser searchUser) {
        boolean z;
        List<MixStruct> mixStructList = searchUser.getMixStructList();
        if (mixStructList != null && !mixStructList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C872720Y5j(View itemView, SearchUser searchUser) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(searchUser, "searchUser");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d7m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        recyclerView.setLayoutManager(new LinearLayoutManager(itemView.getContext(), 0, false));
        C872700Y5h c872700Y5h = new C872700Y5h();
        this.a = c872700Y5h;
        recyclerView.setAdapter(c872700Y5h);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Su
                public final int a = UnitUtils.dp2px(16.0d);
                public final int b = UnitUtils.dp2px(2.0d);

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (childAdapterPosition == 0) {
                        outRect.left = this.a;
                        outRect.right = this.b;
                    } else if (childAdapterPosition == state.getItemCount() - 1) {
                        outRect.left = this.b;
                        outRect.right = this.a;
                    } else {
                        int i = this.b;
                        outRect.left = i;
                        outRect.right = i;
                    }
                }
            });
        }
    }

    @Override // X.C0YIS
    public final void H0(SearchUser searchUser, SearchAdData searchAdData, ItemMobParam itemMobParam) {
        List<MixStruct> mixStructList;
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        C872700Y5h c872700Y5h = this.a;
        c872700Y5h.b = searchUser;
        ((ArrayList) c872700Y5h.a).clear();
        if (searchUser != null && (mixStructList = searchUser.getMixStructList()) != null && !mixStructList.isEmpty()) {
            ((ArrayList) c872700Y5h.a).addAll(C0G0D.LIZ(searchUser.getMixStructList()));
        }
        c872700Y5h.notifyDataSetChanged();
    }
}

package X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendOnlineAdapter;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Wzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845780Wzt {
    public final List<IMUser> LIZ;
    public final View LIZIZ;
    public RecyclerView LIZJ;
    public FriendOnlineAdapter LIZLLL;

    public C845780Wzt(final List userList, View rootLayout, C837350WmI onClickGoToSeeListener) {
        Intrinsics.checkNotNullParameter(userList, "userList");
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        Intrinsics.checkNotNullParameter(onClickGoToSeeListener, "onClickGoToSeeListener");
        this.LIZ = userList;
        this.LIZIZ = rootLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootLayout, R.id.imz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZLLL = new FriendOnlineAdapter(onClickGoToSeeListener);
        RecyclerView recyclerView = this.LIZJ;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        FriendOnlineAdapter friendOnlineAdapter = this.LIZLLL;
        if (friendOnlineAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            friendOnlineAdapter = null;
        }
        recyclerView.setAdapter(friendOnlineAdapter);
        RecyclerView recyclerView3 = this.LIZJ;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(rootLayout.getContext(), 1, false));
        TimonTransmit.android_view_View_post(rootLayout, new Runnable() { // from class: X.0Wzu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                List<IMUser> list = userList;
                if (list != null && !list.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                FriendOnlineAdapter friendOnlineAdapter2 = null;
                if (z) {
                    FriendOnlineAdapter friendOnlineAdapter3 = this.LIZLLL;
                    if (friendOnlineAdapter3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        friendOnlineAdapter3 = null;
                    }
                    List<IMUser> list2 = this.LIZ;
                    if (list2 != null) {
                        ((List) friendOnlineAdapter3.b.getValue()).clear();
                        ((List) friendOnlineAdapter3.b.getValue()).addAll(list2);
                        friendOnlineAdapter3.notifyDataSetChanged();
                    } else {
                        friendOnlineAdapter3.getClass();
                    }
                    FriendOnlineAdapter friendOnlineAdapter4 = this.LIZLLL;
                    if (friendOnlineAdapter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        friendOnlineAdapter2 = friendOnlineAdapter4;
                    }
                    friendOnlineAdapter2.notifyDataSetChanged();
                    return;
                }
                FriendOnlineAdapter friendOnlineAdapter5 = this.LIZLLL;
                if (friendOnlineAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    friendOnlineAdapter5 = null;
                }
                List<IMUser> list3 = userList;
                if (list3 != null) {
                    ((List) friendOnlineAdapter5.b.getValue()).clear();
                    ((List) friendOnlineAdapter5.b.getValue()).addAll(list3);
                    friendOnlineAdapter5.notifyDataSetChanged();
                } else {
                    friendOnlineAdapter5.getClass();
                }
                FriendOnlineAdapter friendOnlineAdapter6 = this.LIZLLL;
                if (friendOnlineAdapter6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    friendOnlineAdapter2 = friendOnlineAdapter6;
                }
                friendOnlineAdapter2.notifyDataSetChanged();
            }
        });
    }
}

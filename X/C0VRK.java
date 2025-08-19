package X;

import Y.ACListenerS56S0100000_19;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VRK, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRK extends RecyclerView.ViewHolder {
    public final View a;
    public final C849740XEz b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0VRK(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        final int iLIZIZ = C1641050shI.LIZIZ(12);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iLIZIZ) { // from class: X.08lR
            public final int a;

            {
                this.a = iLIZIZ;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int i = this.a / 2;
                outRect.left = i;
                outRect.right = i;
                if (parent.getAdapter() == null) {
                    return;
                }
                if (parent.getChildAdapterPosition(view) == 0) {
                    outRect.left = 0;
                }
                if (parent.getChildAdapterPosition(view) == r3.getItemCount() - 1) {
                    outRect.right = 0;
                }
            }
        });
        C849740XEz c849740XEz = new C849740XEz();
        c849740XEz.LLLLJI(C783310UhK.class, new C0XF0<C783310UhK, C791670Uuo>() { // from class: X.0Uun
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d37ac, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C791670Uuo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C783310UhK c783310UhK) {
                C791670Uuo holder = (C791670Uuo) viewHolder;
                C783310UhK item = c783310UhK;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.c = Integer.valueOf(item.LIZ);
                holder.a.setText(item.LIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS56S0100000_19(holder, 90));
                MutableLiveData<Integer> mutableLiveData = item.LIZJ;
                holder.d = mutableLiveData;
                Intrinsics.checkNotNull(mutableLiveData);
                C20964416u7.LJII(mutableLiveData, holder.b);
            }
        });
        this.b = c849740XEz;
        recyclerView.setAdapter(c849740XEz);
    }
}

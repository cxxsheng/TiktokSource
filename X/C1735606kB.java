package X;

import Y.ACListenerS17S0200000_3;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.view.actionsheet.ReplayActionSheet;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06kB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1735606kB extends RecyclerView.Adapter<C1736006kF> {
    public final ReplayActionSheet a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.getMItems().size();
    }

    public C1735606kB(ReplayActionSheet actionSheet) {
        Intrinsics.checkNotNullParameter(actionSheet, "actionSheet");
        this.a = actionSheet;
    }

    public C1736006kF LLLLJI(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TextView textView = new TextView(context);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        ReplayRoomFragmentScopeUtil.LIZ(C1735706kC.class).getClass();
        textView.setTextSize(16.0f);
        ReplayRoomFragmentScopeUtil.LIZ(C1735706kC.class).getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, UtilityKotlinExtentionsKt.LIZJ(60)));
        C1669806Yz.LIZ(textView, 1);
        textView.setGravity(17);
        return new C1736006kF(textView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return LLLLJI(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C1736006kF viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C1734306jy c1734306jy = this.a.getMItems().get(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.a, new ACListenerS17S0200000_3(this, c1734306jy, 35));
        View view = viewHolder.a;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) view;
        textView.setText(c1734306jy.LIZ);
        if (c1734306jy.LIZJ) {
            textView.setTextColor(C1621630sBy.LJ(this.a.getMSelectedItemColor()));
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            int i2 = C1736806kN.LIZ[((C1737206kR) ReplayRoomFragmentScopeUtil.LIZ(C1735706kC.class)).LJIILLIIL().ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                }
                Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f0864c7);
                if (numValueOf != null) {
                    view.setBackgroundDrawable(AppCompatResources.getDrawable(textView.getContext(), numValueOf.intValue()));
                    return;
                }
                return;
            }
            return;
        }
        textView.setTextColor(C1621630sBy.LJ(this.a.getMCommonItemColor()));
        view.setBackgroundDrawable(null);
    }
}

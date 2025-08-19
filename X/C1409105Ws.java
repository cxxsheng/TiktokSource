package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.BaseActionSheet;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1409105Ws extends RecyclerView.Adapter<C1409205Wt> {
    public final BaseActionSheet a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.getMItems().size();
    }

    public C1409105Ws(BaseActionSheet actionSheet) {
        Intrinsics.checkNotNullParameter(actionSheet, "actionSheet");
        this.a = actionSheet;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        TextView textView;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (!this.a.isVertical()) {
            if (PadConfigUtils.LIZJ()) {
                PadConfigUtils.LIZJ();
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView = new TextView(context);
                textView.setTextSize(14.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, (int) C1621630sBy.LIZIZ(56.0f)));
                LayoutParamExtensionsKt.LJIIIZ(textView, 1);
                textView.setGravity(17);
            } else {
                Context context2 = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView = new TextView(context2);
                textView.setTextSize(15.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, (int) C1621630sBy.LIZIZ(45.0f)));
                LayoutParamExtensionsKt.LJIIIZ(textView, 1);
                textView.setGravity(17);
            }
        } else {
            Context context3 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView = new TextView(context3);
            textView.setTextSize(14.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, (int) C1621630sBy.LIZIZ(56.0f)));
            LayoutParamExtensionsKt.LJIIIZ(textView, 1);
            textView.setGravity(17);
        }
        return new C1409205Wt(textView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1409205Wt viewHolder2 = (C1409205Wt) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        C1409505Ww c1409505Ww = this.a.getMItems().get(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder2.a, new ACListenerS16S0200000_2(this, c1409505Ww, 126));
        if (!this.a.isVertical()) {
            if (PadConfigUtils.LIZJ()) {
                PadConfigUtils.LIZJ();
            } else {
                View view = viewHolder2.a;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) view;
                textView.setText(c1409505Ww.LIZ);
                if (c1409505Ww.LIZJ) {
                    textView.setTextColor(C1621630sBy.LJ(this.a.getMSelectedItemColor()));
                    view.setBackgroundDrawable(AppCompatResources.getDrawable(textView.getContext(), R.drawable.__res_0x7f08659a));
                    return;
                } else {
                    textView.setTextColor(C1621630sBy.LJ(this.a.getMCommonItemColor()));
                    view.setBackgroundDrawable(null);
                    return;
                }
            }
        }
        View view2 = viewHolder2.a;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) view2;
        textView2.setText(c1409505Ww.LIZ);
        if (c1409505Ww.LIZJ) {
            textView2.setTextColor(C1621630sBy.LJ(this.a.getMSelectedItemColor()));
        } else {
            textView2.setTextColor(C1621630sBy.LJ(this.a.getMCommonItemColor()));
        }
    }
}

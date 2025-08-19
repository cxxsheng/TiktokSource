package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.castscreen.views.actionsheet.CastScreenActionSheet;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Wi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1408105Wi extends RecyclerView.Adapter<C1408405Wl> {
    public final CastScreenActionSheet a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.getMItems().size();
    }

    public C1408105Wi(CastScreenActionSheet actionSheet) {
        Intrinsics.checkNotNullParameter(actionSheet, "actionSheet");
        this.a = actionSheet;
    }

    public int LLLLIL(boolean z) {
        float fLIZIZ;
        if (z) {
            fLIZIZ = C1621630sBy.LIZIZ(45.0f);
        } else {
            fLIZIZ = C1621630sBy.LIZIZ(56.0f);
        }
        return (int) fLIZIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLJI, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C1408405Wl viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C1408805Wp c1408805Wp = this.a.getMItems().get(i);
        c1408805Wp.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.a, new ACListenerS40S0100000_2(this, c1408805Wp, 544));
        if (!this.a.isVertical()) {
            if (PadConfigUtils.LIZJ()) {
                PadConfigUtils.LIZJ();
            } else {
                View view = viewHolder.a;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView = (TextView) view;
                textView.setText((CharSequence) null);
                textView.setTextColor(C1621630sBy.LJ(this.a.getMCommonItemColor()));
                view.setBackgroundDrawable(null);
                return;
            }
        }
        View view2 = viewHolder.a;
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) view2;
        textView2.setText((CharSequence) null);
        textView2.setTextColor(C1621630sBy.LJ(this.a.getMCommonItemColor()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLL, reason: merged with bridge method [inline-methods] */
    public C1408405Wl onCreateViewHolder(int i, ViewGroup viewGroup) {
        TextView textView;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (!this.a.isVertical()) {
            if (PadConfigUtils.LIZJ()) {
                PadConfigUtils.LIZJ();
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView = new TextView(context);
                textView.setTextSize(14.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, LLLLIL(false)));
                LayoutParamExtensionsKt.LJIIIZ(textView, 1);
                textView.setGravity(17);
            } else {
                Context context2 = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView = new TextView(context2);
                textView.setTextSize(15.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, LLLLIL(true)));
                LayoutParamExtensionsKt.LJIIIZ(textView, 1);
                textView.setGravity(17);
            }
        } else {
            Context context3 = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            textView = new TextView(context3);
            textView.setTextSize(14.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-1, LLLLIL(false)));
            LayoutParamExtensionsKt.LJIIIZ(textView, 1);
            textView.setGravity(17);
        }
        return new C1408405Wl(textView);
    }
}

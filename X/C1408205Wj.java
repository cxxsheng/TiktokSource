package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.castscreen.views.actionsheet.CastScreenActionSheet;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Wj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1408205Wj extends C1408105Wi {
    public final CastScreenActionSheet b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1408205Wj(CastScreenActionSheet actionSheet) {
        super(actionSheet);
        Intrinsics.checkNotNullParameter(actionSheet, "actionSheet");
        this.b = actionSheet;
    }

    @Override // X.C1408105Wi
    public final int LLLLIL(boolean z) {
        if (z) {
            return (int) C1621630sBy.LIZIZ(60.0f);
        }
        return super.LLLLIL(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        this.b.getMItems().get(i).getClass();
        AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is HDR resolution:");
        sb.append((String) null);
        ALogger.d("audience_resolution", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual((Object) null, "hdr") && !Intrinsics.areEqual((Object) null, AudienceVideoResolutionManager.LJIL.get("hdr"))) {
            return 0;
        }
        return 1;
    }

    @Override // X.C1408105Wi, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((C1408405Wl) viewHolder, i);
    }

    @Override // X.C1408105Wi, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(i, viewGroup);
    }

    @Override // X.C1408105Wi
    /* renamed from: LLLLL */
    public final C1408405Wl onCreateViewHolder(int i, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (i == 1) {
            boolean z = false;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3d5f, viewGroup, false);
            if (!this.b.isVertical()) {
                if (PadConfigUtils.LIZJ()) {
                    PadConfigUtils.LIZJ();
                    z = true;
                }
            } else {
                z = true;
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1408305Wk(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, true ^ z);
        }
        return super.onCreateViewHolder(i, viewGroup);
    }

    @Override // X.C1408105Wi
    /* renamed from: LLLLJI */
    public final void onBindViewHolder(C1408405Wl viewHolder, int i) {
        TextView textView;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof C1408305Wk) {
            C1408805Wp c1408805Wp = this.b.getMItems().get(i);
            c1408805Wp.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewHolder.a, new ACListenerS40S0100000_2(this, c1408805Wp, 548));
            C1408305Wk c1408305Wk = (C1408305Wk) viewHolder;
            c1408305Wk.getClass();
            if (c1408305Wk.b) {
                c1408305Wk.a.setBackgroundDrawable(null);
            }
            TextView textView2 = c1408305Wk.c;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
            }
            View view = c1408305Wk.d;
            if (view != null) {
                view.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0865a8));
            }
            View view2 = c1408305Wk.e;
            if (view2 != null) {
                view2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086c2c));
                return;
            }
            return;
        }
        super.onBindViewHolder(viewHolder, i);
        View view3 = viewHolder.a;
        if (!(view3 instanceof TextView) || (textView = (TextView) view3) == null) {
            return;
        }
        textView.setTypeface(Typeface.DEFAULT_BOLD);
    }
}

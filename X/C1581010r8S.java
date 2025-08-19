package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581010r8S extends C0XF0<FusionEmoji, C1581020r8T> {
    public final AbstractC1582200rAN b;
    public final C1581080r8Z c;
    public final long d;

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bf7, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1581020r8T(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, FusionEmoji fusionEmoji) {
        C1581020r8T holder = (C1581020r8T) viewHolder;
        FusionEmoji emoji = fusionEmoji;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        boolean z = true;
        if (holder.getAdapterPosition() != this.a.getItemCount() - 1) {
            z = false;
        }
        ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(this, emoji, 193);
        if (z) {
            UtilityKotlinExtentionsKt.LJIJI(holder.b);
        }
        IImageModel iImageModel = emoji.f;
        if (iImageModel != null) {
            ImageUtil.LJ(holder.a, iImageModel, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, C05F3.LIZ(500L, new ALambdaS505S0200000_32((Function1) aLambdaS505S0200000_32, (Function1<? super FusionEmoji, Unit>) emoji, (FusionEmoji) 194)));
        }
        LiveAccessibilityHelper.LIZ(holder.itemView, emoji.e);
    }

    public C1581010r8S(AbstractC1582200rAN abstractC1582200rAN, C1581080r8Z item, long j) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.b = abstractC1582200rAN;
        this.c = item;
        this.d = j;
    }
}

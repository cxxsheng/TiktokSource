package com.bytedance.android.livesdk.announcement.viewholder;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AnnouncementFanGroupViewHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final Function1<? super Integer, Boolean> b;
    public final Function2<? super Integer, ? super AnnouncementFanGroupViewHolder, Unit> c;
    public final boolean d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    public final void h2() {
        int i;
        if (this.b.invoke(Integer.valueOf(getAdapterPosition())).booleanValue()) {
            i = R.drawable.__res_0x7f086c50;
        } else {
            i = R.drawable.__res_0x7f086c51;
        }
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((SimpleDraweeView) value).setActualImageResource(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnouncementFanGroupViewHolder(View rootView, Function1<? super Integer, Boolean> isSelectedJudgement, Function2<? super Integer, ? super AnnouncementFanGroupViewHolder, Unit> clickActionListener, boolean z) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(isSelectedJudgement, "isSelectedJudgement");
        Intrinsics.checkNotNullParameter(clickActionListener, "clickActionListener");
        this.a = rootView;
        this.b = isSelectedJudgement;
        this.c = clickActionListener;
        this.d = z;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 54));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 55));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 56));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(125));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new ACListenerS40S0100000_2(this, 530));
    }
}

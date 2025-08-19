package X;

import Y.ACListenerS53S0100000_16;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qe1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679340Qe1 extends RecyclerView.ViewHolder {
    public final C1361800lQt a;
    public final Function2<FilterBean, FilterState, Unit> b;
    public final ImageView c;
    public final C1827820xYX d;
    public ObjectAnimator e;
    public FilterBean f;
    public FilterState g;

    public final void h2() {
        int iIntValue;
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            objectAnimator.cancel();
        }
        this.c.setRotation(0.0f);
        Integer numValueOf = Integer.valueOf(this.a.LJFF);
        if (numValueOf.intValue() != 0) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = R.drawable.__res_0x7f080652;
        }
        this.c.setImageResource(iIntValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C679340Qe1(View itemView, C1361800lQt listViewConfigure, Function2<? super FilterBean, ? super FilterState, Unit> clickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listViewConfigure, "listViewConfigure");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.a = listViewConfigure;
        this.b = clickListener;
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mxl);
        this.d = (C1827820xYX) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l___res_0x7f0a530e);
        this.g = FilterState.FILTER_STATE_UNKNOWN;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS53S0100000_16(this, 72));
    }
}

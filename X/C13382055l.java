package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.055l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13382055l extends RecyclerView.ViewHolder {
    public final Function3<? super Integer, ? super Integer, ? super View, Unit> a;
    public final SimpleDraweeView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13382055l(ViewGroup parent, Function3<? super Integer, ? super Integer, ? super View, Unit> function3) {
        SimpleDraweeView simpleDraweeView;
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d02b2, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = function3;
        View view = this.itemView;
        if (view instanceof SimpleDraweeView) {
            simpleDraweeView = (SimpleDraweeView) view;
        } else {
            simpleDraweeView = null;
        }
        this.b = simpleDraweeView;
        if (simpleDraweeView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS40S0100000_2(this, 3929));
        }
    }
}

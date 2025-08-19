package X;

import Y.ACListenerS34S0200000_21;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.LiveReservationUser;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875380YFp extends RecyclerView.ViewHolder {
    public LiveReservationUser a;
    public Integer b;
    public ItemMobParam c;
    public final Lazy d;
    public final Lazy e;

    public final void h2(LiveReservationUser liveReservationUser) {
        if (liveReservationUser.isReserve()) {
            ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v4s)).setBackgroundResource(R.drawable.__res_0x7f08565a);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v4s)).setText(R.string.__res_0x7f11790e);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v4s)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f061220));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v4s), null);
            return;
        }
        ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v4s)).setBackgroundResource(R.drawable.__res_0x7f08565b);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v4s)).setText(R.string.__res_0x7f11790f);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v4s)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f061221));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v4s), new ACListenerS34S0200000_21(this, liveReservationUser, 33));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C875380YFp(int i, int i2, int i3, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 460));
        this.d = lazy;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 459));
        if (itemView.getLayoutParams() != null) {
            itemView.getLayoutParams().width = i;
            itemView.getLayoutParams().height = i2;
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(itemView, new ViewGroup.LayoutParams(i, i2));
        }
        ((C0YGL) lazy.getValue()).LIZIZ(R.id._31x_res_0x7f0ac2c2);
        ((C0YGL) lazy.getValue()).LIZJ(R.id._3z6_res_0x7f0ac27b);
        ((C0YGL) lazy.getValue()).LIZLLL = i3;
    }
}

package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1388705Ow extends RecyclerView.ViewHolder {
    public final Fragment a;
    public final Map<String, Boolean> b;
    public final Function3<Integer, C097Q, Boolean, Unit> c;
    public InterfaceC1082820eAv d;
    public C097Q e;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1388705Ow(Fragment fragment, ViewGroup viewGroup, boolean z, Map<String, Boolean> map, Function3<? super Integer, ? super C097Q, ? super Boolean, Unit> function3) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (z) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragment.getContext()), R.layout.__res_0x7f0d103d, viewGroup, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragment.getContext()), R.layout.__res_0x7f0d103e, viewGroup, false);
        }
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.a = fragment;
        this.b = map;
        this.c = function3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS40S0100000_2(this, 3460));
    }
}

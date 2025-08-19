package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.model.UserSelectSceneConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04sE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1275904sE extends RecyclerView.ViewHolder {
    public final Function3<Integer, C01IZ, Boolean, Unit> a;
    public C01IZ b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1275904sE(Fragment fragment, ViewGroup viewGroup, UserSelectSceneConfig userSelectSceneConfig, Function3<? super Integer, ? super C01IZ, ? super Boolean, Unit> function3) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragment.getContext()), R.layout.__res_0x7f0d1025, viewGroup, false));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = function3;
        Fragment parentFragment = fragment.getParentFragment();
        if (parentFragment != null) {
            ViewModelProviders.of(parentFragment).get(C1DC4.class);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS40S0100000_2(this, 3450));
        if (C1276004sF.LIZ(userSelectSceneConfig)) {
            C1068980dob.LIZJ(this.itemView);
        }
    }
}

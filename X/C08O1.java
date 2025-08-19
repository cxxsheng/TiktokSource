package X;

import Y.ACListenerS42S0100000_4;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08O1, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08O1 {
    public final ProfileEditFragmentV2 LIZ;
    public final C192355107a LIZIZ;

    public C08O1(ProfileEditFragmentV2 fragment, C095A titleBarView) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(titleBarView, "titleBarView");
        this.LIZ = fragment;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(titleBarView.getBackBtn(), new ACListenerS42S0100000_4(this, 477));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(titleBarView.getChangeCoverBtn(), new ACListenerS42S0100000_4(this, 478));
        this.LIZIZ = (C192355107a) ViewModelProviders.of(fragment.requireActivity()).get(C192355107a.class);
    }
}

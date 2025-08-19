package com.bytedance.android.format.live;

import X.C04YA;
import X.C1708080uRP;
import X.C1728470uyI;
import X.C1E64;
import X.InterfaceC1297250jkm;
import X.InterfaceC1297260jkn;
import X.InterfaceC1721500un3;
import X.InterfaceC1728110uxi;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.rips.FormatLiveRoomRootLogic;
import com.bytedance.android.format.live.rips.FormatLiveRoomRootUI;
import com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveVideoApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveXplayApi;
import com.bytedance.android.format.live.rips.api.IFormatRtcStreamAudioApi;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class FormatLiveFragment extends C04YA implements InterfaceC1297250jkm, InterfaceC1297260jkn, C1E64, InterfaceC1721500un3 {
    public static boolean e;
    public boolean c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(18));

    @Override // X.C1E64
    public final boolean enableContextProvider() {
        return true;
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/format/live/FormatLiveFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "FormatLiveFragment";
    }

    @Override // X.InterfaceC1297250jkm
    public final Fragment self() {
        return this;
    }

    @Override // X.InterfaceC1721500un3
    public final RipsScene getScene() {
        return RipsScene.FamiliarList;
    }

    @Override // X.InterfaceC1721500un3
    public final InterfaceC1728110uxi getRipsContext() {
        return (InterfaceC1728110uxi) this.d.getValue();
    }

    @Override // X.C1E64
    public final FragmentActivity provideActivity() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // X.C1E64
    public final Application provideApplication() {
        Application application = requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return application;
    }

    @Override // X.C1E64
    public final Context provideContext() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return contextRequireContext;
    }

    public void bindRipsUI() {
        C1728470uyI.LIZ(this, new FormatLiveRoomRootUI(getRipsContext(), getArguments()), R.id.jhf, FormatLiveRoomRootUI.class, FormatLiveRoomRootLogic.class, C1708080uRP.class);
    }

    public boolean onBackPressed() {
        if (!isAdded()) {
            return false;
        }
        EventBusWrapper.post(new FormatLiveEvent$FormatCommonEvent(FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_SWIPE));
        return true;
    }

    @Override // X.C1E64
    public final Context provideApplicationContext() {
        Context applicationContext = requireActivity().getApplication().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    @Override // X.InterfaceC1297250jkm
    public final void mute() {
        IFormatLiveConvContentPlayerApi iFormatLiveConvContentPlayerApi;
        IFormatRtcStreamAudioApi iFormatRtcStreamAudioApi;
        IFormatLiveXplayApi iFormatLiveXplayApi;
        IFormatLiveVideoApi iFormatLiveVideoApi;
        Context context = getContext();
        if (context != null && (iFormatLiveVideoApi = (IFormatLiveVideoApi) RipsDslKt.getRipsService(context, IFormatLiveVideoApi.class, RipsScene.FamiliarList)) != null) {
            iFormatLiveVideoApi.mute();
        }
        Context context2 = getContext();
        if (context2 != null && (iFormatLiveXplayApi = (IFormatLiveXplayApi) RipsDslKt.getRipsService(context2, IFormatLiveXplayApi.class, RipsScene.FamiliarList)) != null) {
            iFormatLiveXplayApi.mute();
        }
        Context context3 = getContext();
        if (context3 != null && (iFormatRtcStreamAudioApi = (IFormatRtcStreamAudioApi) RipsDslKt.getRipsService(context3, IFormatRtcStreamAudioApi.class, RipsScene.FamiliarList)) != null) {
            iFormatRtcStreamAudioApi.mute();
        }
        Context context4 = getContext();
        if (context4 != null && (iFormatLiveConvContentPlayerApi = (IFormatLiveConvContentPlayerApi) RipsDslKt.getRipsService(context4, IFormatLiveConvContentPlayerApi.class, RipsScene.FamiliarList)) != null) {
            iFormatLiveConvContentPlayerApi.mute();
        }
    }

    @Override // X.InterfaceC1297250jkm
    public final void unMute() {
        IFormatLiveConvContentPlayerApi iFormatLiveConvContentPlayerApi;
        IFormatRtcStreamAudioApi iFormatRtcStreamAudioApi;
        IFormatLiveXplayApi iFormatLiveXplayApi;
        IFormatLiveVideoApi iFormatLiveVideoApi;
        Context context = getContext();
        if (context != null && (iFormatLiveVideoApi = (IFormatLiveVideoApi) RipsDslKt.getRipsService(context, IFormatLiveVideoApi.class, RipsScene.FamiliarList)) != null) {
            iFormatLiveVideoApi.unMute();
        }
        Context context2 = getContext();
        if (context2 != null && (iFormatLiveXplayApi = (IFormatLiveXplayApi) RipsDslKt.getRipsService(context2, IFormatLiveXplayApi.class, RipsScene.FamiliarList)) != null) {
            iFormatLiveXplayApi.unMute();
        }
        Context context3 = getContext();
        if (context3 != null && (iFormatRtcStreamAudioApi = (IFormatRtcStreamAudioApi) RipsDslKt.getRipsService(context3, IFormatRtcStreamAudioApi.class, RipsScene.FamiliarList)) != null) {
            iFormatRtcStreamAudioApi.unMute();
        }
        Context context4 = getContext();
        if (context4 != null && (iFormatLiveConvContentPlayerApi = (IFormatLiveConvContentPlayerApi) RipsDslKt.getRipsService(context4, IFormatLiveConvContentPlayerApi.class, RipsScene.FamiliarList)) != null) {
            iFormatLiveConvContentPlayerApi.unMute();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        e = true;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 128, 128);
        }
        getRipsContext().clean();
        getRipsContext().LJI().LJFF(this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            RipsDslKt.scopedData(this, null, new ALambdaS521S0200000_49(arguments, this, 1));
        }
        RipsDslKt.attach(this, null, new ALambdaS880S0100000_49(this, 29));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1245, viewGroup, false);
    }

    @Override // X.InterfaceC1721500un3
    public final <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindInternal(T t2, int i, Class<T> cls, Class<L> cls2, Class<S> cls3) {
        C1728470uyI.LIZ(this, t2, i, cls, cls2, cls3);
    }
}

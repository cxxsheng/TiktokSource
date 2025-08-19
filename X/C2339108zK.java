package X;

import Y.ACListenerS16S0200000_2;
import Y.AObserverS15S0310000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.LandscapeDanmakuModuleKt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08zK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2339108zK extends QPresenter {
    public final Fragment a;

    public C2339108zK(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if ((qModel instanceof LandscapeFeedItem) && qModel != null) {
            View view = getQuery().view();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 754));
            boolean z = !C1693090u3E.LJIILL(((LandscapeFeedItem) qModel).getAweme());
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            InterfaceC831630Wd4 interfaceC831630Wd4B0 = iDanmakuServiceLIZ.b0((String) LandscapeDanmakuModuleKt.LIZ.getValue());
            if (interfaceC831630Wd4B0 != null) {
                interfaceC831630Wd4B0.LJIIIZ(getQContext().lifecycleOwner(), new AObserverS15S0310000_4(interfaceC831630Wd4B0, qModel, z, this, 0), true);
            } else {
                getQuery().gone();
            }
            C0HHR.LIZ(getView(), "弹幕设置");
        }
    }
}

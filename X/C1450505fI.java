package X;

import Y.ACListenerS1S0400000_2;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.panel.more.modulesv2.AddWatchLaterPresenter$upsertWatchLater$1;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.ugc.aweme.WatchLaterInfoStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.05fI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1450505fI extends QPresenter {
    public C1450505fI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem");
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) qModel;
        if (landscapeFeedItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedModel");
            landscapeFeedItem = null;
        }
        Aweme aweme = landscapeFeedItem.getAweme();
        if (aweme == null) {
            return;
        }
        LandscapeActivityVM landscapeActivityVM = (LandscapeActivityVM) getQContext().vmOfActivity(LandscapeActivityVM.class);
        Context context = getQContext().context();
        View viewViewNullable = getQuery().viewNullable();
        if (viewViewNullable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS1S0400000_2(aweme, landscapeActivityVM, this, context, 26));
        }
        String str = landscapeActivityVM.g1;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        C1450605fJ.LIZ(str, "long_press", aid, null);
    }

    public final void T(Context context, Aweme aweme) {
        LandscapeActivityVM landscapeActivityVM = (LandscapeActivityVM) getQContext().vmOfActivity(LandscapeActivityVM.class);
        WatchLaterInfoStruct watchLaterInfoStruct = aweme.watchLaterInfo;
        if (watchLaterInfoStruct != null) {
            watchLaterInfoStruct.addTimestamp = System.currentTimeMillis() * 1000;
            DuxToast.showText(context, "你已添加过该视频");
        } else {
            BuildersKt__Builders_commonKt.launch$default(QPresenterKt.LIZ(this), null, null, new AddWatchLaterPresenter$upsertWatchLater$1(context, aweme, landscapeActivityVM, null), 3, null);
        }
    }
}

package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelGestureOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelSmallWindowExp;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.PlayableCardPlayPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.ControlWeakenPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.MLChannelVideoGesturePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.PlayableCardControlModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.PlayableCardMultiSpeedModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.control.PlayableCardSmallWindowPendantModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.cover.PlayableCoverViewModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.danmaku.PlayableCardDanmakuModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.seekbar.PlayableCardSeekbarBGModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.seekbar.PlayableCardSeekbarModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.seekbar.PlayableCardSeekbarPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.status.PlayableCardFailModule;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.status.PlayableCardLoadingModule;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.control.PadPlayableControlModule;
import com.ss.android.ugc.aweme.o.experiment.LaunchOptimizationExperiment;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684950tq6 {
    public static final DVideoContainerModule LIZ(C0M4N c0m4n, View itemView) {
        int i;
        QUIModule playableCardControlModule;
        PlayableCardPlayPresenter playableCardPlayPresenter;
        RenderType renderType;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        C1683830toI c1683830toI = new C1683830toI(DPlayerScene.ML_VIDEO_CHANNEL);
        QUIModule[] qUIModuleArr = new QUIModule[8];
        if (((Boolean) LaunchOptimizationExperiment.LIZIZ.getValue()).booleanValue()) {
            i = R.id.sm6;
        } else {
            i = R.id.smr;
        }
        qUIModuleArr[0] = new PlayableCoverViewModule(i, false, !((Boolean) r2.getValue()).booleanValue());
        qUIModuleArr[1] = new PlayableCardSeekbarBGModule();
        qUIModuleArr[2] = new PlayableCardSeekbarModule();
        C2384211IEu c2384211IEu = C2384211IEu.LIZIZ;
        if (c2384211IEu.LJIJI()) {
            playableCardControlModule = new PadPlayableControlModule(c0m4n);
        } else {
            playableCardControlModule = new PlayableCardControlModule(c0m4n);
        }
        qUIModuleArr[3] = playableCardControlModule;
        qUIModuleArr[4] = new PlayableCardMultiSpeedModule();
        qUIModuleArr[5] = new PlayableCardLoadingModule();
        qUIModuleArr[6] = new PlayableCardFailModule();
        qUIModuleArr[7] = new PlayableCardDanmakuModule();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(qUIModuleArr);
        if (((Boolean) MLChannelSmallWindowExp.LIZ.getValue()).booleanValue()) {
            listMutableListOf.add(new PlayableCardSmallWindowPendantModule(itemView));
        }
        c1683830toI.LIZJ(listMutableListOf);
        QPresenter[] qPresenterArr = new QPresenter[5];
        qPresenterArr[0] = new PlayableCardSeekbarPresenter();
        if (c2384211IEu.LJIJI()) {
            playableCardPlayPresenter = new PlayableCardPlayPresenter() { // from class: X.0tq7
                @Override // com.ss.android.ugc.aweme.ml.video.channel.card.playable.PlayableCardPlayPresenter
                public final void b0() {
                    getQuery().find(R.id.m_5).visible();
                    getQuery().find(R.id._3jp_res_0x7f0abfe1).gone();
                    getQuery().find(R.id.tjs).gone();
                    Y();
                    getQuery().find(R.id.tjt).gone();
                    getQuery().find(R.id.srd).gone();
                }

                @Override // com.ss.android.ugc.aweme.ml.video.channel.card.playable.PlayableCardPlayPresenter
                public final void c0() {
                    QArchLiveData<Boolean> qArchLiveData;
                    C0YXE c0yxeZ = Z();
                    if (c0yxeZ != null && (qArchLiveData = c0yxeZ.c) != null) {
                        qArchLiveData.setValue(Boolean.TRUE);
                    }
                    getQuery().find(R.id.m_5).visible();
                    getQuery().find(R.id._3jp_res_0x7f0abfe1).gone();
                    getQuery().find(R.id.tjs).visible();
                    getQuery().find(R.id.tjt).visible();
                    getQuery().find(R.id.srd).visible();
                    a0();
                }

                @Override // com.ss.android.ugc.aweme.ml.video.channel.card.playable.PlayableCardPlayPresenter, com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelBaseQPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                public final void onBind(QModel qModel) {
                    super.onBind(qModel);
                    getQuery().find(R.id.m76).gone();
                    getQuery().find(R.id.m_5).visible();
                }
            };
        } else {
            playableCardPlayPresenter = new PlayableCardPlayPresenter();
        }
        qPresenterArr[1] = playableCardPlayPresenter;
        qPresenterArr[2] = new C0Y4W();
        qPresenterArr[3] = new C0Y4X();
        qPresenterArr[4] = new MLChannelVideoGesturePresenter();
        List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(qPresenterArr);
        listMutableListOf2.add(new ControlWeakenPresenter());
        c1683830toI.LJ(listMutableListOf2);
        if (!MLChannelGestureOpt.LIZ()) {
            c1683830toI.LIZ.LJIIJJI = new C1683980toX();
        }
        C1683920toR c1683920toR = new C1683920toR();
        c1683920toR.LIZ = false;
        c1683920toR.LIZIZ = true;
        c1683830toI.LIZ.LJIILIIL = c1683920toR;
        if (c2384211IEu.LJIJI()) {
            renderType = RenderType.FIT_XY;
        } else {
            renderType = RenderType.FIT_CROP;
        }
        c1683830toI.LJI(renderType);
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() || IPadCommonServiceDelegate.INSTANCE.LJII()) {
            c1683830toI.LIZ.LJIILJJIL.LIZLLL = true;
        }
        C1690690tzM.LIZJ().getClass();
        ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
        Intrinsics.checkNotNullExpressionValue(iSimPlayerLJI, "getSimPlayer(...)");
        c1683830toI.LJII(iSimPlayerLJI);
        DClientConfig dClientConfig = c1683830toI.LIZ;
        dClientConfig.LJIILL.LIZ = false;
        return new DVideoContainerModule(dClientConfig, dClientConfig.LJ, dClientConfig.LJFF);
    }
}

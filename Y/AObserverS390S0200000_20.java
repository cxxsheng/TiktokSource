package Y;

import X.AbstractC850240XGx;
import X.C0X8O;
import X.C0X9Z;
import X.C0XAI;
import X.C409450Fum;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSCloseDanmakuModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSFontSizeModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSShowLineCountModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSSpeedModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSTransparencyModule;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DanmakuSettingPanelVM;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule$Presenter$onActiveInitBlock$6$7$1;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lvideo.MetaInfo2;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.BaseEzListPresenter;
import com.ss.android.ugc.aweme.ml.video.panel.presenter.PanelTitlePresenter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class AObserverS390S0200000_20 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObserverS390S0200000_20 aObserverS390S0200000_20, Object obj) {
        ((Number) obj).intValue();
        ((DQSFontSizeModule) aObserverS390S0200000_20.l0).LJJIII((DanmakuSettingPanelVM) aObserverS390S0200000_20.l1, false);
    }

    public static final void onChanged$1(AObserverS390S0200000_20 aObserverS390S0200000_20, Object obj) {
        ((Number) obj).intValue();
        ((DQSShowLineCountModule) aObserverS390S0200000_20.l0).LJJIII((DanmakuSettingPanelVM) aObserverS390S0200000_20.l1, false);
    }

    public static final void onChanged$2(AObserverS390S0200000_20 aObserverS390S0200000_20, Object obj) {
        ((Number) obj).intValue();
        ((DQSSpeedModule) aObserverS390S0200000_20.l0).LJJIII((DanmakuSettingPanelVM) aObserverS390S0200000_20.l1, false);
    }

    public static final void onChanged$3(AObserverS390S0200000_20 aObserverS390S0200000_20, Object obj) {
        ((Number) obj).intValue();
        ((DQSTransparencyModule) aObserverS390S0200000_20.l0).LJJIII((DanmakuSettingPanelVM) aObserverS390S0200000_20.l1, false);
    }

    public static final void onChanged$8(AObserverS390S0200000_20 aObserverS390S0200000_20, Object obj) {
        MetaInfo2 it = (MetaInfo2) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((PanelTitlePresenter) aObserverS390S0200000_20.l0).LLJJL(it, (EpisodePanelEnterParams) ((QModel) aObserverS390S0200000_20.l1));
    }

    public static final void onChanged$4(AObserverS390S0200000_20 aObserverS390S0200000_20, Object it) {
        String aid;
        Intrinsics.checkNotNullParameter(it, "it");
        DanmakuConfig danmakuConfigYk1 = ((DanmakuSettingPanelVM) aObserverS390S0200000_20.l0).Yk1();
        Aweme aweme = ((DQSCloseDanmakuModule) aObserverS390S0200000_20.l1).LJIIZILJ().a;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!danmakuConfigYk1.LJFF(aid)) {
            ((DQSCloseDanmakuModule) aObserverS390S0200000_20.l1).LJIL(false);
        }
    }

    public static final void onChanged$5(AObserverS390S0200000_20 aObserverS390S0200000_20, Object obj) {
        C0X8O it = (C0X8O) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        DanmakuModule.Presenter presenter = (DanmakuModule.Presenter) aObserverS390S0200000_20.l0;
        C0XAI c0xai = presenter.q;
        if (c0xai != null) {
            IDanmakuPlayer iDanmakuPlayer = (IDanmakuPlayer) aObserverS390S0200000_20.l1;
            iDanmakuPlayer.tryUpdatePlayTime(presenter.V(c0xai.LLIIJLIL()));
            new C0X9Z(presenter.T(), iDanmakuPlayer.currentDataSource(), c0xai, presenter.f, presenter.o).LIZ(it, presenter.h, iDanmakuPlayer.danmakuTime().getVideoTime());
        }
    }

    public static final void onChanged$6(AObserverS390S0200000_20 aObserverS390S0200000_20, Object obj) {
        String aid;
        long currentPosition;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        Aweme aweme;
        C409450Fum it = (C409450Fum) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = it.LIZ;
        C0XAI c0xai = ((DanmakuModule.Presenter) aObserverS390S0200000_20.l0).q;
        if (c0xai != null && (aweme = c0xai.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            boolean z = it.LIZIZ;
            C0XAI c0xai2 = ((DanmakuModule.Presenter) aObserverS390S0200000_20.l0).q;
            if (c0xai2 != null && (iSimPlayerLLIIJLIL = c0xai2.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                currentPosition = videoInfoProvider.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            ((IDanmakuPlayer) aObserverS390S0200000_20.l1).playback(new DanmakuModule$Presenter$onActiveInitBlock$6$7$1(z, currentPosition, null));
        }
    }

    public static final void onChanged$7(AObserverS390S0200000_20 aObserverS390S0200000_20, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (((AbstractC850240XGx) aObserverS390S0200000_20.l0).bl1(iIntValue)) {
            BaseEzListPresenter baseEzListPresenter = (BaseEzListPresenter) aObserverS390S0200000_20.l1;
            RecyclerView recyclerView = baseEzListPresenter.b;
            if (recyclerView != null) {
                baseEzListPresenter.LLL(recyclerView, iIntValue);
                return;
            }
            return;
        }
        ((BaseEzListPresenter) aObserverS390S0200000_20.l1).e = iIntValue;
        ((AbstractC850240XGx) aObserverS390S0200000_20.l0).f = Math.max(0, iIntValue - 1);
        ((AbstractC850240XGx) aObserverS390S0200000_20.l0).cl1(((BaseEzListPresenter) aObserverS390S0200000_20.l1).getQContext().activity(), true);
    }

    public AObserverS390S0200000_20(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}

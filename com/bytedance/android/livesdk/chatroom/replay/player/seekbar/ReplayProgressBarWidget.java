package com.bytedance.android.livesdk.chatroom.replay.player.seekbar;

import X.AbstractC1711206gF;
import X.C06YM;
import X.C1621630sBy;
import X.C1669806Yz;
import X.C1678306aw;
import X.C1701206ed;
import X.C1702906eu;
import X.C1704406f9;
import X.C1704906fE;
import X.C1719606hb;
import X.C1720006hf;
import X.InterfaceC1162704Zy;
import X.InterfaceC1669606Yx;
import X.InterfaceC1702406ep;
import X.InterfaceC1717506hG;
import X.InterfaceC1718806hT;
import X.InterfaceC1828206z7;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplaySeekBar;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayInteractionFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.PlayerProgressBarSkin;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ShowExperienceInfo;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

@PlayerViewControl(key = PlayerViewControl.KEY.ProgressBar, type = PlayerViewControl.Type.BOTTOM)
/* loaded from: classes34.dex */
public class ReplayProgressBarWidget extends LiveRecyclableWidget implements InterfaceC1717506hG {
    public ReplayDataContext f;
    public C06YM g;
    public ReplayProgressBarHelper h;
    public boolean j;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 152));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 153));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 154));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 151));
    public CompositeDisposable e = new CompositeDisposable();
    public long i = -1;

    @Override // X.InterfaceC1717506hG
    public final void O7() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    static {
        UtilityKotlinExtentionsKt.LIZIZ(2.5f);
    }

    public final View Ig() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final ReplayProgressBarHelper Jg() {
        ReplayProgressBarHelper replayProgressBarHelper = this.h;
        if (replayProgressBarHelper != null) {
            return replayProgressBarHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vsProgressBarHelper");
        return null;
    }

    public final TextView Kg() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final ReplaySeekBar Lg() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ReplaySeekBar) value;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class).LJII()) {
            return R.layout.__res_0x7f0d4112;
        }
        return R.layout.__res_0x7f0d40bb;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        Jg().LJI();
        this.e.dispose();
        this.e.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        super.onResume();
        if (!this.j) {
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = this.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (interfaceC1702406epBl1 = replayDataContextLIZIZ.bl1()) != null) {
                interfaceC1702406epBl1.LIZ(new ALambdaS887S0100000_3(this, 339));
            }
        }
    }

    @Override // X.InterfaceC1717506hG
    public final void L7(long j) {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null && viewGroup.getAlpha() > 0.0f) {
            Kg().setText(C1719606hb.LIZIZ(j));
        }
    }

    @Override // X.InterfaceC1717506hG
    public final void y6(long j) {
        boolean z;
        int iLIZJ;
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((TextView) value).setText(C1719606hb.LIZIZ(j));
        if (j > 0 && this.i != j) {
            if (j >= 3600000) {
                z = true;
            } else {
                z = false;
            }
            ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
            if (ReplayRoomFragmentScopeUtil.LIZ(C1720006hf.class).LJII()) {
                if (z) {
                    iLIZJ = UtilityKotlinExtentionsKt.LIZJ(65);
                } else {
                    iLIZJ = UtilityKotlinExtentionsKt.LIZJ(50);
                }
            } else if (z) {
                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(50);
            } else {
                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(40);
            }
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
                C1669806Yz.LJFF(Kg(), iLIZJ);
            } else {
                C1669806Yz.LJFF(Kg(), iLIZJ);
                C1669806Yz.LJFF(Ig(), iLIZJ);
                TextView textViewKg = Kg();
                ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class).getClass();
                C1669806Yz.LIZLLL(textViewKg, UtilityKotlinExtentionsKt.LIZJ(8));
                View viewIg = Ig();
                ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class).getClass();
                C1669806Yz.LJ(viewIg, UtilityKotlinExtentionsKt.LIZJ(8));
            }
            this.i = j;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        Integer numValueOf;
        boolean z;
        int iLIZJ;
        InterfaceC1162704Zy<Episode> episode;
        Episode value;
        ShowExperienceInfo showExperienceInfo;
        PlayerProgressBarSkin playerProgressBarSkin;
        List<String> urls;
        String str;
        List<String> urls2;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to Load, dataCenter:");
        DataCenter dataCenter = this.dataCenter;
        C06YM c06ymProvideVSPlayerViewControlService = null;
        if (dataCenter != null) {
            numValueOf = Integer.valueOf(dataCenter.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        ALogger.d("VSProgressBarWidget", StringBuilderCache.release(sb));
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null) {
            c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter);
        }
        this.g = c06ymProvideVSPlayerViewControlService;
        this.j = false;
        this.i = -1L;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter2 = this.dataCenter;
        c1704406f9.getClass();
        this.f = C1704406f9.LIZIZ(dataCenter2);
        this.h = new ReplayProgressBarHelper(Lg(), this.dataCenter, this.context, false, this);
        this.e = new CompositeDisposable();
        ReplaySeekBar replaySeekBarLg = Lg();
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null && !DataCenterExtensionsKt.LIZLLL(dataCenter3, true)) {
            z = true;
        } else {
            z = false;
        }
        replaySeekBarLg.setMIsFullScreen(z);
        ReplaySeekBar replaySeekBarLg2 = Lg();
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class);
        if (abstractC1711206gFLIZ.LJII()) {
            iLIZJ = C1621630sBy.LIZJ(8.0f);
        } else if (abstractC1711206gFLIZ.LJIIIZ()) {
            iLIZJ = C1621630sBy.LIZJ(4.0f);
        } else {
            iLIZJ = C1621630sBy.LIZJ(7.0f);
        }
        ReplaySeekBar.LJIILIIL(replaySeekBarLg2, iLIZJ);
        ReplayDataContext replayDataContext = this.f;
        if (replayDataContext != null && (episode = replayDataContext.getEpisode()) != null && (value = episode.getValue()) != null && (showExperienceInfo = value.showExperienceInfo) != null && (playerProgressBarSkin = showExperienceInfo.playerProgressBarSkin) != null) {
            if (!TextUtils.isEmpty(playerProgressBarSkin.barColor)) {
                Lg().setProgressColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(playerProgressBarSkin.barColor));
                Lg().setProgressEndColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(playerProgressBarSkin.barColor));
            }
            IImageModel iImageModel = playerProgressBarSkin.sliderDynamicIcon;
            if (iImageModel != null && (urls2 = iImageModel.getUrls()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls2)) != null) {
                Lg().setProgressWebpUrl(str2);
            }
            IImageModel iImageModel2 = playerProgressBarSkin.sliderStaticIcon;
            if (iImageModel2 != null && (urls = iImageModel2.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) != null) {
                ImageLoader.LJIJ(str, new BaseBitmapDataSubscriber() { // from class: X.06zC
                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    }

                    @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                    public final void onNewResultImpl(Bitmap bitmap) {
                        Bitmap bitmapCopy;
                        if (bitmap != null && (bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_4444, false)) != null) {
                            this.LIZ.Lg().setThumbBitmap(bitmapCopy);
                        }
                    }
                });
            }
        }
        Lg().setOnSSSeekBarChangeListener(new InterfaceC1828206z7() { // from class: X.06hC
            @Override // X.InterfaceC1828206z7
            public final void LLLIIII() {
            }

            @Override // X.InterfaceC1828206z7
            public final void LIZLLL(ReplaySeekBar seekBar) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                this.LIZ.Jg().LJFF();
            }

            @Override // X.InterfaceC1828206z7
            public final void LJ(ReplaySeekBar seekBar) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                this.LIZ.Jg().LJ(true);
            }

            @Override // X.InterfaceC1828206z7
            public final void LJFF(ReplaySeekBar seekBar) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                this.LIZ.Jg().LIZLLL(true);
            }

            @Override // X.InterfaceC1828206z7
            public final void LIZIZ(ReplaySeekBar seekBar, C1827406yz vsSeekBarMark) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                Intrinsics.checkNotNullParameter(vsSeekBarMark, "vsSeekBarMark");
                this.LIZ.Jg().LIZ(vsSeekBarMark);
            }

            @Override // X.InterfaceC1828206z7
            public final void LIZ(ReplaySeekBar seekBar, boolean z2, C1827406yz c1827406yz) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                this.LIZ.Jg().LIZIZ(seekBar, z2, c1827406yz);
            }

            @Override // X.InterfaceC1828206z7
            public final void LIZJ(ReplaySeekBar seekBar, float f, boolean z2, float f2) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                this.LIZ.Jg().LIZJ(f, f2, z2);
            }
        });
        ReplayInteractionFragmentScope replayInteractionFragmentScope = C1702906eu.LIZ;
        if (replayInteractionFragmentScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1718806hT interfaceC1718806hT = (InterfaceC1718806hT) ScopeManager.LJFF(replayInteractionFragmentScope, InterfaceC1718806hT.class);
            if (interfaceC1718806hT != null) {
                interfaceC1718806hT.LIZ(new ALambdaS834S0100000_3(this, 150));
            }
        }
        Object value2 = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(0);
        UtilityKotlinExtentionsKt.LJIIIZ(Ig());
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null && DataCenterExtensionsKt.LIZLLL(dataCenter4, true)) {
            C1669806Yz.LJ(Ig(), 0);
        }
        this.contentView.setVisibility(0);
    }

    @Override // X.InterfaceC1717506hG
    public final void Df(long j, long j2, ReplaySeekBar progressBar) {
        boolean z;
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        ViewGroup viewGroup = this.containerView;
        if (viewGroup == null) {
            return;
        }
        if (viewGroup.getAlpha() > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        ReplaySeekBar.LJIIJJI(progressBar, j, j2, false, z, 16);
    }
}

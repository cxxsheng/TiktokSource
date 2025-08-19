package X;

import android.content.Context;
import android.util.Range;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.vh.NearbyDualFeedViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.play.CardPlayStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2CoverCropExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyVideoPresent;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.ugc.aweme.NearbyVideoAttribute;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0bxL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C997520bxL extends AbstractC992160boh implements InterfaceC997150bwk {
    public final C985910bec n;
    public SmartImageView o;
    public FrameLayout p;
    public NearbyDualFeedViewModel q;
    public int r;
    public final QUIManager s;

    /* renamed from: t, reason: collision with root package name */
    public final NearbyVideoPresent f2776t;

    @Override // X.AbstractC992160boh, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.InterfaceC990540bm5
    public final boolean LJIL() {
        return this.f2776t.hasBind();
    }

    @Override // X.InterfaceC990540bm5
    public final void stop() {
        this.f2776t.stop();
    }

    @Override // X.InterfaceC990540bm5
    public final int LJ() {
        C988120biB c988120biB = this.e;
        if (c988120biB != null) {
            return c988120biB.d;
        }
        return 0;
    }

    @Override // X.AbstractC992160boh
    public final void LJIJ() throws JSONException {
        super.LJIJ();
        this.s.unbind(DVideoContainerModule.class);
    }

    @Override // X.InterfaceC997150bwk
    public final Aweme getCurrentAweme() {
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null) {
            return nearbyC2CardData.getAweme();
        }
        return null;
    }

    @Override // X.InterfaceC997150bwk
    public final void tryStop() {
        NearbyVideoPresent nearbyVideoPresent = this.f2776t;
        FrameLayout frameLayout = nearbyVideoPresent.g;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            nearbyVideoPresent.stop();
        }
    }

    @Override // X.InterfaceC990540bm5
    public final String getUniqueId() {
        Aweme aweme;
        String aid;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData == null || (aweme = nearbyC2CardData.getAweme()) == null || (aid = aweme.getAid()) == null) {
            return "";
        }
        return aid;
    }

    @Override // X.InterfaceC990540bm5
    public final boolean isPlaying() {
        C09DR player;
        DPlayerState playerState;
        InterfaceC1684230tow interfaceC1684230tow = this.f2776t.a;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (playerState = player.getPlayerState()) != null && playerState == DPlayerState.STATE_PLAYING) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC990540bm5
    public final int priority() {
        if (C986890bgC.LIZJ(this.f)) {
            return 997;
        }
        if (C997120bwh.LIZJ(getCurrentAweme())) {
            return 998;
        }
        return 1000;
    }

    public int LJJ() {
        Context contextRequireContext;
        Fragment fragment;
        C988120biB c988120biB = this.e;
        if (c988120biB != null && (fragment = c988120biB.a) != null) {
            contextRequireContext = fragment.requireContext();
        } else {
            contextRequireContext = null;
        }
        return (int) Math.ceil((UIUtils.getScreenWidth(contextRequireContext) - ExtKt.LJ(this.n.LJ.LJII)) / 2.0f);
    }

    @Override // X.InterfaceC990540bm5
    public final boolean LJIIL() {
        Aweme currentAweme;
        NearbyC2CardData nearbyC2CardData = this.f;
        if (nearbyC2CardData != null && nearbyC2CardData.isCache()) {
            return false;
        }
        CardPlayStrategy cardPlayStrategy = C997530bxM.LIZ;
        Intrinsics.checkNotNullParameter(cardPlayStrategy, "<this>");
        if ((cardPlayStrategy == CardPlayStrategy.ALL || cardPlayStrategy == CardPlayStrategy.ONLY_VIDEO || this.n.LIZ.getPageType() != NearbyPageType.TAB_GROUP_BUY) && (currentAweme = getCurrentAweme()) != null && !currentAweme.isMultiImage() && !currentAweme.isLive() && currentAweme.isCanPlay()) {
            NearbyVideoAttribute nearbyVideoAttribute = currentAweme.nearbyVideoAttribute;
            if (nearbyVideoAttribute == null || nearbyVideoAttribute.enableFeedDualPlay) {
                return true;
            }
            return false;
        }
        return false;
    }

    public int LJIJJ() {
        int width;
        Aweme aweme;
        Video video;
        Aweme aweme2;
        Video video2;
        int width2;
        Aweme aweme3;
        Video video3;
        int height;
        Aweme aweme4;
        Video video4;
        Aweme aweme5;
        Video video5;
        UrlModel cover;
        Integer height2;
        Aweme aweme6;
        Video video6;
        UrlModel cover2;
        Integer width3;
        int width4;
        Aweme aweme7;
        Video video7;
        Aweme aweme8;
        Video video8;
        int height3 = 0;
        if (((Boolean) NearbyC2CoverCropExp.LIZ.getValue()).booleanValue()) {
            int i = this.r;
            NearbyC2CardData nearbyC2CardData = this.f;
            if (nearbyC2CardData != null && (aweme8 = nearbyC2CardData.getAweme()) != null && (video8 = aweme8.getVideo()) != null) {
                width4 = video8.getWidth();
            } else {
                width4 = 0;
            }
            NearbyC2CardData nearbyC2CardData2 = this.f;
            if (nearbyC2CardData2 != null && (aweme7 = nearbyC2CardData2.getAweme()) != null && (video7 = aweme7.getVideo()) != null) {
                height3 = video7.getHeight();
            }
            return C994190bry.LJ(i, width4, height3);
        }
        C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(this.c.getPageType());
        if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJ()) {
            int i2 = this.r;
            NearbyC2CardData nearbyC2CardData3 = this.f;
            if (nearbyC2CardData3 != null && (aweme6 = nearbyC2CardData3.getAweme()) != null && (video6 = aweme6.getVideo()) != null && (cover2 = video6.getCover()) != null && (width3 = cover2.getWidth()) != null) {
                width2 = width3.intValue();
            } else {
                NearbyC2CardData nearbyC2CardData4 = this.f;
                if (nearbyC2CardData4 != null && (aweme3 = nearbyC2CardData4.getAweme()) != null && (video3 = aweme3.getVideo()) != null) {
                    width2 = video3.getWidth();
                } else {
                    width2 = 0;
                }
            }
            NearbyC2CardData nearbyC2CardData5 = this.f;
            if (nearbyC2CardData5 != null && (aweme5 = nearbyC2CardData5.getAweme()) != null && (video5 = aweme5.getVideo()) != null && (cover = video5.getCover()) != null && (height2 = cover.getHeight()) != null) {
                height = height2.intValue();
            } else {
                NearbyC2CardData nearbyC2CardData6 = this.f;
                if (nearbyC2CardData6 != null && (aweme4 = nearbyC2CardData6.getAweme()) != null && (video4 = aweme4.getVideo()) != null) {
                    height = video4.getHeight();
                } else {
                    height = 0;
                }
            }
            C994190bry.LIZLLL(i2, width2, height);
        }
        int i3 = this.r;
        NearbyC2CardData nearbyC2CardData7 = this.f;
        if (nearbyC2CardData7 != null && (aweme2 = nearbyC2CardData7.getAweme()) != null && (video2 = aweme2.getVideo()) != null) {
            width = video2.getWidth();
        } else {
            width = 0;
        }
        NearbyC2CardData nearbyC2CardData8 = this.f;
        if (nearbyC2CardData8 != null && (aweme = nearbyC2CardData8.getAweme()) != null && (video = aweme.getVideo()) != null) {
            height3 = video.getHeight();
        }
        return C994190bry.LIZIZ(i3, width, height3);
    }

    @Override // X.InterfaceC990540bm5
    public final void play(boolean z) {
        MutableLiveData<Aweme> mutableLiveData;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            this.f2776t.U(currentAweme, z, this.f);
            NearbyDualFeedViewModel nearbyDualFeedViewModel = this.q;
            if (nearbyDualFeedViewModel != null && (mutableLiveData = nearbyDualFeedViewModel.f) != null) {
                mutableLiveData.setValue(currentAweme);
            }
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJIIJJI(View itemView) {
        C988120biB c988120biB;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.o = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r02);
        this.p = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r1h);
        this.r = LJJ();
        FrameLayout frameLayout = this.p;
        if (frameLayout != null && (c988120biB = this.e) != null && (fragment = c988120biB.a) != null) {
            this.f2776t.T(this.s, frameLayout, fragment);
        }
    }

    @Override // X.AbstractC992160boh
    public final void LJII(C988120biB model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.f2776t.k = this.j;
        this.r = LJJ();
        int iLJIJJ = LJIJJ();
        FrameLayout frameLayout = this.p;
        if (frameLayout != null) {
            C1044620dBJ.LJJJLZIJ(this.r, iLJIJJ, frameLayout);
        }
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            QUIManager qUIManager = this.s;
            C1687570tuK c1687570tuK = new C1687570tuK(currentAweme);
            c1687570tuK.b = TuplesKt.to(Float.valueOf(this.r), Float.valueOf(iLJIJJ));
            qUIManager.bind(DVideoContainerModule.class, c1687570tuK);
        }
    }

    public Range<Float> LJIJJLI(Range<Float> curRange) {
        int height;
        Intrinsics.checkNotNullParameter(curRange, "curRange");
        int[] iArrLIZIZ = C1227770hwi.LIZIZ(this.o, LJIIJ());
        if (LJIIJ().getHeight() <= 0) {
            return new Range<>(Float.valueOf(-1.0f), Float.valueOf(1.0f));
        }
        float height2 = iArrLIZIZ[1] / LJIIJ().getHeight();
        int i = iArrLIZIZ[1];
        SmartImageView smartImageView = this.o;
        if (smartImageView != null) {
            height = smartImageView.getHeight();
        } else {
            height = 0;
        }
        float height3 = (i + height) / LJIIJ().getHeight();
        Float f = C992110boc.LIZ;
        if (f != null) {
            float fFloatValue = f.floatValue();
            if (curRange.contains((Range<Float>) Float.valueOf(height3))) {
                return new Range<>(Float.valueOf(height2 + ((height3 - height2) * (1 - fFloatValue))), Float.valueOf(height3));
            }
            return new Range<>(Float.valueOf(height2), Float.valueOf(height2 + (fFloatValue * height3)));
        }
        Range<Float> range = new Range<>(Float.valueOf(height2), Float.valueOf(height3));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needPlayRange : ");
        sb.append(range);
        sb.append(" ; position: ");
        sb.append(LJ());
        CrashlyticsWrapper.log("NearbyC2Video", StringBuilderCache.release(sb));
        return range;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C997520bxL(InterfaceC997190bwo nearbyC2VideoContext, C985910bec vhContext) {
        super(nearbyC2VideoContext);
        Intrinsics.checkNotNullParameter(nearbyC2VideoContext, "nearbyC2VideoContext");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.n = vhContext;
        this.s = new QUIManager();
        this.f2776t = new NearbyVideoPresent(this, nearbyC2VideoContext.getPageType(), vhContext);
    }

    @Override // X.AbstractC992160boh
    public final void LJIILL(Fragment fragment, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        super.LJIILL(fragment, lifecycleOwner);
        NearbyDualFeedViewModel nearbyDualFeedViewModel = (NearbyDualFeedViewModel) ViewModelProviders.of(fragment).get(NearbyDualFeedViewModel.class);
        NearbyPageType pageType = this.c.getPageType();
        nearbyDualFeedViewModel.getClass();
        Intrinsics.checkNotNullParameter(pageType, "<set-?>");
        nearbyDualFeedViewModel.c = pageType;
        this.q = nearbyDualFeedViewModel;
    }
}

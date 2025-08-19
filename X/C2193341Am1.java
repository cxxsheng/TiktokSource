package X;

import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRouter;
import com.facebook.imagepipeline.image.ImageInfo;
import com.luna.biz.entitlement.bean.SubsInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.LunaChorusModeAB;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaClickArea;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaGuideUseLunaUtil;
import com.ss.android.ugc.aweme.miniluna.idl.base.NetColour;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackAnchor;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackColors;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.util.VipRefresher;
import com.ss.android.ugc.aweme.miniluna.vip.ILunaVipPopupTrigger;
import com.ss.android.ugc.aweme.miniluna.vip.LunaCommercializationAB;
import com.ss.android.ugc.aweme.miniluna.vip.MiniLunaCommerceConfig;
import com.ss.android.ugc.aweme.miniluna.vip.view.CommonSnackBar;
import com.ss.android.ugc.aweme.minilunaplayer.views.cover.CoverImageView;
import com.ss.android.ugc.aweme.minilunaplayer.views.cover.TrackAnchorType;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricExtKt;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricTextView;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.SingleLineShortLyricsView;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.UpdateLyricsMethod;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.IndicatorAlignPositionWithLyric;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.shortlyrics.ShortLyricViewController;
import com.ss.android.ugc.aweme.minilunaplayer.views.seek.SeekBar;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.1Am1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2193341Am1 extends AbstractC1363300lTJ implements InterfaceC2199061AvF, InterfaceC2193811Amm, InterfaceC2200151Ax0, C1AO2, InterfaceC2195121Aot {
    public final ViewStub e;
    public final View f;
    public final SeekBar g;
    public final Function0<AbstractC2194381Anh> h;
    public final Function0<FragmentManager> i;
    public final Function0<InterfaceC2193831Amo> j;
    public CoverImageView k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public SingleLineShortLyricsView f4588m;
    public ImageView n;
    public CommonSnackBar o;
    public Disposable p;
    public final ShortLyricViewController q;
    public final C2193111Ale r;
    public final C2193561AmN s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS182S0100000_46 f4589t;
    public final AObjectS182S0100000_46 u;

    @Override // X.InterfaceC2195121Aot
    public final void HI0() {
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LIZ() {
    }

    @Override // X.AbstractC1363300lTJ, X.InterfaceC1384620m1h
    public final void LIZJ() {
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LIZLLL(float f, long j, boolean z, C2200131Awy c2200131Awy) {
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJIIIIZZ(boolean z) {
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJIIIZ(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC2193811Amm
    public final boolean LJFF() {
        return LJIILL();
    }

    @Override // X.C1AO2
    public final int LJIILJJIL() {
        return LJJI();
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() throws JSONException {
        ShortLyricViewController shortLyricViewController = this.q;
        shortLyricViewController.LIZ(shortLyricViewController.LIZIZ);
    }

    @Override // X.InterfaceC2193811Amm
    public final Integer LJIIJJI() {
        Long lLJIIIIZZ;
        AbstractC2194381Anh abstractC2194381AnhInvoke = this.h.invoke();
        if (abstractC2194381AnhInvoke != null && (lLJIIIIZZ = abstractC2194381AnhInvoke.LJIIIIZZ()) != null) {
            return Integer.valueOf((int) lLJIIIIZZ.longValue());
        }
        return null;
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIJJ() {
        this.q.LJII.removeObserver(this.u);
        SingleLineShortLyricsView singleLineShortLyricsView = this.f4588m;
        if (singleLineShortLyricsView != null) {
            singleLineShortLyricsView.setVisibility(4);
        }
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIJJLI() {
        SingleLineShortLyricsView singleLineShortLyricsView = this.f4588m;
        if (singleLineShortLyricsView != null) {
            singleLineShortLyricsView.setVisibility(0);
        }
        this.q.LJII.observeForever(this.u);
    }

    @Override // X.InterfaceC2195121Aot
    public final void oP() {
        TrackPlayable trackPlayable;
        MDLunaDataSource mDLunaDataSource;
        C2194521Anv c2194521Anv = this.c;
        IPlayable lunaOriginData = null;
        if ((c2194521Anv instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        }
        if ((lunaOriginData instanceof TrackPlayable) && (trackPlayable = (TrackPlayable) lunaOriginData) != null) {
            LJJIIJZLJL(trackPlayable.getTrack());
        }
    }

    @Override // X.InterfaceC2195121Aot
    public final void tZ0() {
        TrackPlayable trackPlayable;
        MDLunaDataSource mDLunaDataSource;
        C2194521Anv c2194521Anv = this.c;
        IPlayable lunaOriginData = null;
        if ((c2194521Anv instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        }
        if ((lunaOriginData instanceof TrackPlayable) && (trackPlayable = (TrackPlayable) lunaOriginData) != null) {
            LJJIIJZLJL(trackPlayable.getTrack());
        }
    }

    @Override // X.AbstractC1363300lTJ
    public final ViewGroup LJIJI() {
        LJJIIJ();
        View viewInflate = this.e.inflate();
        CoverImageView coverImageView = (CoverImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tlh);
        this.k = coverImageView;
        if (coverImageView != null) {
            coverImageView.setCoverProvider(this);
        }
        this.l = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tlg);
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tk__res_0x7f0a80e1);
        TimonTransmit.android_view_View_post(viewInflate, new Runnable() { // from class: X.1Amh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIL();
            }
        });
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewInflate;
    }

    public final int LJJI() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int screenHeight = UIUtils.getScreenHeight(appContextManager.getApplicationContext());
        int statusBarHeight = UIUtils.getStatusBarHeight(appContextManager.getApplicationContext()) + C1098904Bk.LIZ(44.0f);
        return (int) RangesKt___RangesKt.coerceAtMost(UIUtils.getScreenWidth(appContextManager.getApplicationContext()) * 0.8933333f, ((screenHeight - statusBarHeight) - this.f.getHeight()) - C1900440zRf.LIZLLL(R.dimen.__res_0x7f07092c));
    }

    public final Map<String, String> LJJIII() {
        C2194581Ao1 current;
        IPlayable lunaOriginData;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        MDLunaDataSource mDLunaDataSource;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        MiniLunaPlayParams miniLunaPlayParamsLJIIJJI = null;
        if (interfaceC2193541AmL != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
            current = abstractC2194381AnhLJLLLL2.getCurrent();
        } else {
            current = null;
        }
        if ((current instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) current) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        InterfaceC2193541AmL interfaceC2193541AmL2 = this.a;
        if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null) {
            miniLunaPlayParamsLJIIJJI = abstractC2194381AnhLJLLLL.LJIIJJI();
        }
        return C2194531Anw.LJIILLIIL(lunaOriginData, miniLunaPlayParamsLJIIJJI);
    }

    @Override // X.AbstractC1363300lTJ, X.InterfaceC1384620m1h
    public final void onAttach() {
        EventBusWrapper.register(this);
        Lazy<VipRefresher> lazy = VipRefresher.f;
        C2191661AjJ.LIZ().LIZJ(this);
        AbstractC2194381Anh abstractC2194381AnhInvoke = this.h.invoke();
        if (abstractC2194381AnhInvoke != null) {
            abstractC2194381AnhInvoke.LJIJ(this);
        }
        SeekBar seekBar = this.g;
        if (seekBar != null) {
            seekBar.LIZJ(this);
        }
        this.q.LJFF.observeForever(this.f4589t);
        this.q.LJII.observeForever(this.u);
        CoverImageView coverImageView = this.k;
        if (coverImageView != null) {
            coverImageView.setCoverProvider(this);
        }
    }

    @Override // X.AbstractC1363300lTJ, X.InterfaceC1384620m1h
    public final void onDetach() {
        hide();
        EventBusWrapper.unregister(this);
        Lazy<VipRefresher> lazy = VipRefresher.f;
        C2191661AjJ.LIZ().LJIIJ(this);
        AbstractC2194381Anh abstractC2194381AnhInvoke = this.h.invoke();
        if (abstractC2194381AnhInvoke != null) {
            abstractC2194381AnhInvoke.LJII(this);
        }
        SeekBar seekBar = this.g;
        if (seekBar != null) {
            seekBar.LJFF(this);
        }
        this.q.LJFF.removeObserver(this.f4589t);
        this.q.LJII.removeObserver(this.u);
        CoverImageView coverImageView = this.k;
        if (coverImageView != null) {
            coverImageView.setCoverProvider(null);
        }
    }

    public final void LJIL() {
        C1AQS c1aqs;
        C1AQR c1aqr;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        int statusBarHeight = UIUtils.getStatusBarHeight(appContextManager.getApplicationContext()) + C1098904Bk.LIZ(44.0f);
        int iLIZLLL = C1900440zRf.LIZLLL(R.dimen.__res_0x7f07092c);
        int iLJJI = LJJI();
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((UIUtils.getScreenWidth(appContextManager.getApplicationContext()) - iLJJI) / 2, C1900440zRf.LIZLLL(R.dimen.__res_0x7f07092b));
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = statusBarHeight + iLIZLLL;
                marginLayoutParams.leftMargin = iCoerceAtLeast;
                marginLayoutParams.rightMargin = iCoerceAtLeast;
                marginLayoutParams.height = iLJJI;
                marginLayoutParams.width = iLJJI;
                marginLayoutParams2 = marginLayoutParams;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams2);
            CoverImageView coverImageView = this.k;
            if (coverImageView != null && (c1aqs = coverImageView.h) != null && (c1aqr = coverImageView.f) != null) {
                c1aqr.LIZ(c1aqs);
            }
        }
    }

    public final void LJJIIJ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SingleLineShortLyricsView singleLineShortLyricsView = (SingleLineShortLyricsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.tma);
        Integer numValueOf = null;
        if (singleLineShortLyricsView != null) {
            C2193561AmN lyricsTheme = this.s;
            C2193111Ale c2193111Ale = this.r;
            Intrinsics.checkNotNullParameter(lyricsTheme, "lyricsTheme");
            ViewGroup.LayoutParams layoutParams = singleLineShortLyricsView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.height = lyricsTheme.LIZLLL;
                }
            } else {
                marginLayoutParams = null;
            }
            int paddingLeft = singleLineShortLyricsView.getPaddingLeft();
            lyricsTheme.getClass();
            singleLineShortLyricsView.setPadding(paddingLeft, 0, singleLineShortLyricsView.getPaddingRight(), 0);
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = 0;
                if (c2193111Ale != null) {
                    numValueOf = Integer.valueOf(c2193111Ale.LIZ());
                }
                Intrinsics.checkNotNull(numValueOf);
                marginLayoutParams.bottomMargin = numValueOf.intValue();
                marginLayoutParams.setMarginStart(lyricsTheme.LJ);
                marginLayoutParams.setMarginEnd(lyricsTheme.LJFF);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(singleLineShortLyricsView, marginLayoutParams);
            LyricTextView lyricTextView = singleLineShortLyricsView.g;
            if (lyricTextView != null) {
                lyricTextView.setPadding(lyricTextView.getPaddingLeft(), lyricsTheme.LIZIZ, lyricTextView.getPaddingRight(), lyricsTheme.LIZJ);
            }
            LyricTextView lyricTextView2 = singleLineShortLyricsView.g;
            if (lyricTextView2 != null) {
                lyricTextView2.setTextSize(0, lyricsTheme.LIZ);
            }
            LyricTextView lyricTextView3 = singleLineShortLyricsView.g;
            if (lyricTextView3 != null) {
                lyricTextView3.setGravity(8388659);
            }
            singleLineShortLyricsView.setListener(new C0BE0() { // from class: X.1Am4
                @Override // X.C0BE0
                public final void LIZ() {
                }

                @Override // X.C0BE0
                public final void LIZIZ(MotionEvent event) {
                    PageContext pageContextLJIILIIL;
                    MiniLunaPlayParams miniLunaPlayParams;
                    MDLunaDataSource mDLunaDataSource;
                    String playableId;
                    String strLJ;
                    MDLunaDataSource mDLunaDataSource2;
                    IPlayable lunaOriginData;
                    String requestId;
                    MDLunaDataSource mDLunaDataSource3;
                    IPlayable lunaOriginData2;
                    IPlayable lunaOriginData3;
                    AbstractC2194381Anh abstractC2194381AnhLJLLLL;
                    TrackPlayable trackPlayableLIZIZ;
                    FragmentTransaction fragmentTransactionBeginTransaction;
                    PageContext pageContextLIZ;
                    PageContext pageContextLJIILIIL2;
                    Intrinsics.checkNotNullParameter(event, "event");
                    final C2193341Am1 c2193341Am1 = this.LIZ;
                    C2194521Anv c2194521Anv = c2193341Am1.c;
                    if (c2194521Anv != null && (trackPlayableLIZIZ = C2194621Ao5.LIZIZ(c2194521Anv)) != null) {
                        int iLIZIZ = C2194571Ao0.LIZIZ(trackPlayableLIZIZ.getTrack());
                        int iLIZ = C2194571Ao0.LIZ(trackPlayableLIZIZ.getTrack());
                        LongLyricsTheme longLyricsTheme = new LongLyricsTheme(UIUtils.getStatusBarHeight(AppContextManager.INSTANCE.getApplicationContext()) + C1900440zRf.LIZLLL(R.dimen.__res_0x7f070909), C1098904Bk.LIZIZ(0), C1098904Bk.LIZIZ(64), iLIZIZ, iLIZIZ, iLIZ, iLIZ, Integer.valueOf(iLIZIZ), C2194571Ao0.LIZJ(trackPlayableLIZIZ.getTrack()), C1098904Bk.LIZIZ(4), C1098904Bk.LIZIZ(4), 0.42f, IndicatorAlignPositionWithLyric.CENTER_VERTICAL, 0.1f, 0.4f, -1034555336, 5);
                        FragmentManager fragmentManagerInvoke = c2193341Am1.i.invoke();
                        if (fragmentManagerInvoke != null && (fragmentTransactionBeginTransaction = fragmentManagerInvoke.beginTransaction()) != null) {
                            InterfaceC2193541AmL interfaceC2193541AmL = c2193341Am1.a;
                            if (interfaceC2193541AmL != null && (pageContextLJIILIIL2 = interfaceC2193541AmL.LJIILIIL()) != null) {
                                PageContext.CREATOR.getClass();
                                pageContextLIZ = C2191591AjC.LIZ(pageContextLJIILIIL2);
                            } else {
                                pageContextLIZ = null;
                            }
                            C2193661AmX c2193661AmX = new C2193661AmX(new InterfaceC1363350lTO() { // from class: X.1Amf
                                @Override // X.InterfaceC1363350lTO
                                public final AbstractC2194381Anh LJLLLL() {
                                    return c2193341Am1.h.invoke();
                                }
                            }, c2193341Am1.j.invoke());
                            Bundle bundle = new Bundle();
                            bundle.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContextLIZ);
                            bundle.putParcelable("key_long_lyrics_data", longLyricsTheme);
                            bundle.putString("enter_method", null);
                            c2193661AmX.setArguments(bundle);
                            if (!c2193661AmX.isAdded()) {
                                fragmentTransactionBeginTransaction.replace(R.id.tlq, c2193661AmX);
                                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                            }
                        }
                    }
                    InterfaceC2193541AmL interfaceC2193541AmL2 = this.LIZ.a;
                    if (interfaceC2193541AmL2 != null) {
                        pageContextLJIILIIL = interfaceC2193541AmL2.LJIILIIL();
                    } else {
                        pageContextLJIILIIL = null;
                    }
                    MiniLunaCommonParams commonParams = C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI);
                    InterfaceC2193541AmL interfaceC2193541AmL3 = this.LIZ.a;
                    if (interfaceC2193541AmL3 == null || (abstractC2194381AnhLJLLLL = interfaceC2193541AmL3.LJLLLL()) == null || (miniLunaPlayParams = abstractC2194381AnhLJLLLL.LJIIJJI()) == null) {
                        miniLunaPlayParams = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
                    }
                    Pair[] pairArr = new Pair[5];
                    pairArr[0] = TuplesKt.to("type", "lyric");
                    pairArr[1] = TuplesKt.to("status", "success");
                    C2194521Anv c2194521Anv2 = this.LIZ.c;
                    if (c2194521Anv2 instanceof MDLunaDataSource) {
                        mDLunaDataSource = (MDLunaDataSource) c2194521Anv2;
                    } else {
                        mDLunaDataSource = null;
                    }
                    String str = "";
                    if (mDLunaDataSource == null || (lunaOriginData3 = mDLunaDataSource.getLunaOriginData()) == null || (playableId = lunaOriginData3.getPlayableId()) == null) {
                        playableId = "";
                    }
                    pairArr[2] = TuplesKt.to("group_id", playableId);
                    C2194521Anv c2194521Anv3 = this.LIZ.c;
                    if (!(c2194521Anv3 instanceof MDLunaDataSource) || (mDLunaDataSource3 = (MDLunaDataSource) c2194521Anv3) == null || (lunaOriginData2 = mDLunaDataSource3.getLunaOriginData()) == null) {
                        strLJ = "";
                    } else {
                        strLJ = C2194531Anw.LJ(lunaOriginData2);
                    }
                    pairArr[3] = TuplesKt.to("group_type", strLJ);
                    C2194521Anv c2194521Anv4 = this.LIZ.c;
                    if ((c2194521Anv4 instanceof MDLunaDataSource) && (mDLunaDataSource2 = (MDLunaDataSource) c2194521Anv4) != null && (lunaOriginData = mDLunaDataSource2.getLunaOriginData()) != null && (requestId = lunaOriginData.getRequestId()) != null) {
                        str = requestId;
                    }
                    pairArr[4] = TuplesKt.to("request_id", str);
                    HashMap<? extends String, ? extends String> eventParams = MapsKt__MapsKt.hashMapOf(pairArr);
                    Intrinsics.checkNotNullParameter(commonParams, "commonParams");
                    Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    MiniLunaLoggerUtil.LIZ(eventMapBuilder, commonParams);
                    MiniLunaLoggerUtil.LJFF(eventMapBuilder, miniLunaPlayParams);
                    eventMapBuilder.appendParam(eventParams);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("view_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logLyricsClick", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaPlayParams;Ljava/util/HashMap;)V", "0");
                }
            });
        } else {
            singleLineShortLyricsView = null;
        }
        this.f4588m = singleLineShortLyricsView;
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIJ(C2194521Anv c2194521Anv) {
        LJIIZILJ(c2194521Anv);
    }

    @Override // X.AbstractC1363300lTJ, X.InterfaceC1384620m1h
    public final void onConfigurationChanged(Configuration configuration) {
        LJIL();
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
        TrackPlayable trackPlayable;
        ShortLyricViewController shortLyricViewController = this.q;
        if (!shortLyricViewController.LJIIIIZZ && !shortLyricViewController.LJIIIZ && (trackPlayable = shortLyricViewController.LIZIZ) != null) {
            shortLyricViewController.LJIIIZ(trackPlayable, (int) j, UpdateLyricsMethod.PLAYER);
        }
    }

    public static GuideUseLunaScene LJJII(C1AQS c1aqs) {
        String str = c1aqs.LIZJ;
        if (!Intrinsics.areEqual(str, TrackAnchorType.MINI_LUNA_IS_VIP.getType()) && !Intrinsics.areEqual(str, TrackAnchorType.MINI_LUNA_IS_NOT_VIP.getType())) {
            if (Intrinsics.areEqual(str, TrackAnchorType.MINI_ANNUAL_ACTIVITY.getType())) {
                return C2199171AvQ.LIZ(GuideUseLunaScene.MINI_ANNUAL_ACTIVITY_ANCHOR);
            }
            return C2199171AvQ.LIZ(GuideUseLunaScene.MINI_LUNA_PLAYER_COVER_ANCHOR);
        }
        return C2199171AvQ.LIZ(GuideUseLunaScene.MINI_LUNA_VIP_COVER_ANCHOR);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAnchorInfoChange(C2193611AmS event) {
        IPlayable lunaOriginData;
        TrackPlayable trackPlayable;
        Track track;
        MDLunaDataSource mDLunaDataSource;
        Intrinsics.checkNotNullParameter(event, "event");
        Track track2 = event.LIZ;
        String id = track2.getId();
        C2194521Anv c2194521Anv = this.c;
        String id2 = null;
        if ((c2194521Anv instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        if ((lunaOriginData instanceof TrackPlayable) && (trackPlayable = (TrackPlayable) lunaOriginData) != null && (track = trackPlayable.getTrack()) != null) {
            id2 = track.getId();
        }
        if (Intrinsics.areEqual(id, id2)) {
            LJJIIJZLJL(track2);
        }
    }

    public static DiversionFromAction LJJIFFI(C1AQS c1aqs) {
        String str;
        if (c1aqs != null) {
            str = c1aqs.LIZJ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, TrackAnchorType.MINI_LUNA_IS_VIP.getType()) && !Intrinsics.areEqual(str, TrackAnchorType.MINI_LUNA_IS_NOT_VIP.getType())) {
            if (Intrinsics.areEqual(str, TrackAnchorType.MINI_ANNUAL_ACTIVITY.getType())) {
                return DiversionFromAction.MINI_ANNUAL_ACTIVITY;
            }
            if (!Intrinsics.areEqual(str, TrackAnchorType.BI_RELATION_FOLLOW_LIKE.getType()) && !Intrinsics.areEqual(str, TrackAnchorType.HIGHVALUE_FOLLOW_LIKE.getType())) {
                return DiversionFromAction.MINI_REGULAR_ANCHOR;
            }
            return DiversionFromAction.MINI_FRIEND_ANCHOR;
        }
        return DiversionFromAction.MINI_VIP_REGULAR_ANCHOR;
    }

    @Override // X.InterfaceC2193811Amm
    public final Integer LJIIL(TrackPlayable playable) {
        C2198471AuI c2198471AuILIZJ;
        Intrinsics.checkNotNullParameter(playable, "playable");
        AbstractC2194381Anh abstractC2194381AnhInvoke = this.h.invoke();
        if (abstractC2194381AnhInvoke == null) {
            return null;
        }
        ServiceCenter serviceCenter = ServiceCenter.LIZ;
        String str = abstractC2194381AnhInvoke.a;
        serviceCenter.getClass();
        if (ServiceCenter.LIZLLL(InterfaceC2192051Ajw.class, str) == null || !((Boolean) LunaChorusModeAB.LIZ.getValue()).booleanValue() || !C2194531Anw.LJIJ(playable) || (c2198471AuILIZJ = C2194531Anw.LIZJ(playable)) == null) {
            return null;
        }
        return Integer.valueOf((int) c2198471AuILIZJ.LIZLLL);
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIIZILJ(C2194521Anv c2194521Anv) throws JSONException {
        Object lunaOriginData;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData2;
        final TrackPlayable trackPlayable;
        List<Integer> listLIZLLL;
        ImageView imageView;
        MDLunaDataSource mDLunaDataSource2;
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        CommonSnackBar commonSnackBar = this.o;
        if (commonSnackBar != null) {
            commonSnackBar.LJIILJJIL(C1B01.LJII);
        }
        TrackPlayable trackPlayable2 = null;
        this.o = null;
        final C2194521Anv c2194521Anv2 = this.c;
        if (c2194521Anv2 != null) {
            if ((c2194521Anv2 instanceof MDLunaDataSource) && (mDLunaDataSource2 = (MDLunaDataSource) c2194521Anv2) != null) {
                lunaOriginData2 = mDLunaDataSource2.getLunaOriginData();
            } else {
                lunaOriginData2 = null;
            }
            if ((lunaOriginData2 instanceof TrackPlayable) && (trackPlayable = (TrackPlayable) lunaOriginData2) != null) {
                Track track = trackPlayable.getTrack();
                CoverImageView coverImageView = this.k;
                if (coverImageView != null) {
                    coverImageView.setListener(new C0QS6() { // from class: X.1Ala
                        @Override // X.C0QS6
                        public final void LIZIZ() {
                        }

                        @Override // X.InterfaceC1885610z3k
                        public final void LIZLLL(ImageInfo imageInfo) {
                        }

                        @Override // X.InterfaceC1885610z3k
                        public final void LJ() {
                        }

                        @Override // X.InterfaceC1885610z3k
                        public final void onSubmit(String str, Object obj) {
                        }

                        @Override // X.C0QS6
                        public final void LIZ(C1AQS c1aqs) {
                            if (this.LIZ.LJIILL() && c1aqs != null) {
                                PageContext pageContextLJIILIIL = null;
                                String str = "";
                                if (Intrinsics.areEqual(c1aqs.LIZ, MiniLunaCommerceConfig.LIZ().LIZ().LIZ())) {
                                    C2193341Am1 c2193341Am1 = this.LIZ;
                                    String str2 = c1aqs.LJIIIIZZ;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    TrackPlayable trackPlayable3 = trackPlayable;
                                    c2193341Am1.getClass();
                                    InterfaceC2193541AmL interfaceC2193541AmL = c2193341Am1.a;
                                    if (interfaceC2193541AmL != null) {
                                        pageContextLJIILIIL = interfaceC2193541AmL.LJIILIIL();
                                    }
                                    MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI);
                                    Pair[] pairArr = new Pair[6];
                                    pairArr[0] = TuplesKt.to("group_id", trackPlayable3.getPlayableId());
                                    pairArr[1] = TuplesKt.to("group_type", C2194531Anw.LJ(trackPlayable3));
                                    String groupPaymentLevel = trackPlayable3.getGroupPaymentLevel();
                                    if (groupPaymentLevel == null) {
                                        groupPaymentLevel = "";
                                    }
                                    pairArr[2] = TuplesKt.to("group_payment_level", groupPaymentLevel);
                                    pairArr[3] = TuplesKt.to("purchase_id", str2);
                                    String requestId = trackPlayable3.getRequestId();
                                    if (requestId != null) {
                                        str = requestId;
                                    }
                                    pairArr[4] = TuplesKt.to("request_id", str);
                                    pairArr[5] = TuplesKt.to("type", "sell");
                                    MiniLunaLoggerUtil.LJJIIJZLJL(miniLunaCommonParamsLIZ, MapsKt__MapsKt.hashMapOf(pairArr));
                                    return;
                                }
                                C2193341Am1 c2193341Am12 = this.LIZ;
                                c2193341Am12.getClass();
                                DiversionFromAction diversionFromActionLJJIFFI = C2193341Am1.LJJIFFI(c1aqs);
                                TrackPlayable trackPlayable4 = trackPlayable;
                                this.LIZ.getClass();
                                HashMap map = new HashMap();
                                String str3 = c1aqs.LIZJ;
                                if (str3 != null) {
                                    if (Intrinsics.areEqual(str3, TrackAnchorType.BI_RELATION_FOLLOW_LIKE.getType())) {
                                        str = "mutual_friend";
                                    } else if (Intrinsics.areEqual(str3, TrackAnchorType.HIGHVALUE_FOLLOW_LIKE.getType())) {
                                        str = "high_value_relation";
                                    }
                                    map.put("relation_type", str);
                                }
                                C2193121Alf c2193121AlfLJJ = C2193341Am1.LJJ(diversionFromActionLJJIFFI, trackPlayable4, false);
                                InterfaceC2193541AmL interfaceC2193541AmL2 = c2193341Am12.a;
                                if (interfaceC2193541AmL2 != null) {
                                    pageContextLJIILIIL = interfaceC2193541AmL2.LJIILIIL();
                                }
                                MiniLunaLoggerUtil.LJIJJ(C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI), c2193121AlfLJJ, map);
                            }
                        }

                        @Override // X.C0QS6
                        public final void LIZJ(C1AQS data) {
                            String str;
                            String strLIZJ;
                            PageContext pageContextLJIILIIL;
                            DiversionFromAction diversionFromAction;
                            PageContext pageContextLJIILIIL2;
                            Context applicationContext;
                            PageContext pageContextLJIILIIL3;
                            PageContext pageContextLJIILIIL4;
                            DiversionEntranceParam diversionEntranceParam;
                            PageContext pageContextLJIILIIL5;
                            MobParam mobParam;
                            MiniLunaEnterData miniLunaEnterData;
                            ILunaVipPopupTrigger iLunaVipPopupTrigger;
                            Intrinsics.checkNotNullParameter(data, "data");
                            String str2 = "";
                            Context context = null;
                            PageContext pageContextLJIILIIL6 = null;
                            if (Intrinsics.areEqual(data.LIZ, MiniLunaCommerceConfig.LIZ().LIZ().LIZ())) {
                                C2193341Am1 c2193341Am1 = this.LIZ;
                                InterfaceC2193541AmL interfaceC2193541AmL = c2193341Am1.a;
                                if (interfaceC2193541AmL instanceof ILunaVipPopupTrigger) {
                                    iLunaVipPopupTrigger = (ILunaVipPopupTrigger) interfaceC2193541AmL;
                                } else {
                                    iLunaVipPopupTrigger = null;
                                }
                                if (iLunaVipPopupTrigger != null) {
                                    iLunaVipPopupTrigger.ho(ILunaVipPopupTrigger.Type.POP_UP, data.LJIIIIZZ, "sell", c2193341Am1.LJJIII());
                                }
                                C2193341Am1 c2193341Am12 = this.LIZ;
                                String str3 = data.LJIIIIZZ;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                TrackPlayable trackPlayable3 = trackPlayable;
                                c2193341Am12.getClass();
                                InterfaceC2193541AmL interfaceC2193541AmL2 = c2193341Am12.a;
                                if (interfaceC2193541AmL2 != null) {
                                    pageContextLJIILIIL6 = interfaceC2193541AmL2.LJIILIIL();
                                }
                                MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContextLJIILIIL6, DspType.MINI);
                                Pair[] pairArr = new Pair[6];
                                pairArr[0] = TuplesKt.to("group_id", trackPlayable3.getPlayableId());
                                pairArr[1] = TuplesKt.to("group_type", C2194531Anw.LJ(trackPlayable3));
                                String groupPaymentLevel = trackPlayable3.getGroupPaymentLevel();
                                if (groupPaymentLevel == null) {
                                    groupPaymentLevel = "";
                                }
                                pairArr[2] = TuplesKt.to("group_payment_level", groupPaymentLevel);
                                pairArr[3] = TuplesKt.to("purchase_id", str3);
                                String requestId = trackPlayable3.getRequestId();
                                if (requestId != null) {
                                    str2 = requestId;
                                }
                                pairArr[4] = TuplesKt.to("request_id", str2);
                                pairArr[5] = TuplesKt.to("type", "sell");
                                MiniLunaLoggerUtil.LJJIIJ(miniLunaCommonParamsLIZ, MapsKt__MapsKt.hashMapOf(pairArr));
                                return;
                            }
                            if (!Intrinsics.areEqual(data.LIZJ, TrackAnchorType.BI_RELATION_FOLLOW_LIKE.getType()) && !Intrinsics.areEqual(data.LIZJ, TrackAnchorType.HIGHVALUE_FOLLOW_LIKE.getType())) {
                                C2193341Am1 c2193341Am13 = this.LIZ;
                                C2194521Anv c2194521Anv3 = c2194521Anv2;
                                TrackPlayable trackPlayable4 = trackPlayable;
                                c2193341Am13.getClass();
                                DiversionFromAction diversionFromActionLJJIFFI = C2193341Am1.LJJIFFI(data);
                                InterfaceC2193541AmL interfaceC2193541AmL3 = c2193341Am13.a;
                                if (interfaceC2193541AmL3 != null && (pageContextLJIILIIL5 = interfaceC2193541AmL3.LJIILIIL()) != null && (mobParam = pageContextLJIILIIL5.c) != null && (miniLunaEnterData = mobParam.getMiniLunaEnterData()) != null) {
                                    str = miniLunaEnterData.d;
                                } else {
                                    str = null;
                                }
                                InterfaceC2193541AmL interfaceC2193541AmL4 = c2193341Am13.a;
                                if (interfaceC2193541AmL4 != null && (pageContextLJIILIIL4 = interfaceC2193541AmL4.LJIILIIL()) != null && (diversionEntranceParam = pageContextLJIILIIL4.e) != null) {
                                    strLIZJ = diversionEntranceParam.LIZJ(c2194521Anv3.getId());
                                } else {
                                    strLIZJ = null;
                                }
                                if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMiniLunaDiversionRoadOpt()) {
                                    if (c2193341Am13.c != null) {
                                        MiniLunaGuideUseLunaUtil miniLunaGuideUseLunaUtil = MiniLunaGuideUseLunaUtil.LIZ;
                                        GuideUseLunaScene guideUseLunaSceneLJJII = C2193341Am1.LJJII(data);
                                        GuideUseLunaDialogScene.Companion.getClass();
                                        GuideUseLunaDialogScene guideUseLunaDialogScene = GuideUseLunaDialogScene.MINI_COVER_ANCHOR;
                                        CoverImageView coverImageView2 = c2193341Am13.k;
                                        if (coverImageView2 == null || (applicationContext = coverImageView2.getContext()) == null) {
                                            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                                        }
                                        InterfaceC2193541AmL interfaceC2193541AmL5 = c2193341Am13.a;
                                        if (interfaceC2193541AmL5 != null) {
                                            pageContextLJIILIIL3 = interfaceC2193541AmL5.LJIILIIL();
                                        } else {
                                            pageContextLJIILIIL3 = null;
                                        }
                                        diversionFromAction = diversionFromActionLJJIFFI;
                                        miniLunaGuideUseLunaUtil.getClass();
                                        MiniLunaGuideUseLunaUtil.LIZLLL(diversionFromActionLJJIFFI, guideUseLunaSceneLJJII, guideUseLunaDialogScene, applicationContext, trackPlayable4, pageContextLJIILIIL3, null, false, false, null, null);
                                    } else {
                                        diversionFromAction = diversionFromActionLJJIFFI;
                                    }
                                    C2193121Alf diversionParams = C2193341Am1.LJJ(diversionFromAction, trackPlayable4, false);
                                    InterfaceC2193541AmL interfaceC2193541AmL6 = c2193341Am13.a;
                                    if (interfaceC2193541AmL6 != null) {
                                        pageContextLJIILIIL2 = interfaceC2193541AmL6.LJIILIIL();
                                    } else {
                                        pageContextLJIILIIL2 = null;
                                    }
                                    MiniLunaCommonParams commonParams = C2189291AfU.LIZ(pageContextLJIILIIL2, DspType.MINI);
                                    Intrinsics.checkNotNullParameter(diversionParams, "diversionParams");
                                    Intrinsics.checkNotNullParameter(commonParams, "commonParams");
                                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                    MiniLunaLoggerUtil.LIZLLL(eventMapBuilder, diversionParams);
                                    MiniLunaLoggerUtil.LIZ(eventMapBuilder, commonParams);
                                    eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) null);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("mini_to_luna_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logMiniToLunaAnchorClickEvent", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaDiversionParams;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Ljava/util/HashMap;)V", "0");
                                    return;
                                }
                                MiniLunaGuideUseLunaUtil miniLunaGuideUseLunaUtil2 = MiniLunaGuideUseLunaUtil.LIZ;
                                String id = c2194521Anv3.getId();
                                GuideUseLunaScene guideUseLunaSceneLJJII2 = C2193341Am1.LJJII(data);
                                String id2 = c2194521Anv3.getId();
                                if (str != null) {
                                    str2 = str;
                                }
                                MiniLunaGuideUseLunaUtil.LIZ(miniLunaGuideUseLunaUtil2, id, null, guideUseLunaSceneLJJII2, new C2196381Aqv(id2, str2, null, null, null, c2194521Anv3.getId(), diversionFromActionLJJIFFI.getFrom(), null, strLIZJ, null, 668), null, false, null, null, data.LJFF, null, 6128);
                                C2193121Alf c2193121AlfLJJ = C2193341Am1.LJJ(diversionFromActionLJJIFFI, trackPlayable4, true);
                                InterfaceC2193541AmL interfaceC2193541AmL7 = c2193341Am13.a;
                                if (interfaceC2193541AmL7 != null) {
                                    pageContextLJIILIIL = interfaceC2193541AmL7.LJIILIIL();
                                } else {
                                    pageContextLJIILIIL = null;
                                }
                                MiniLunaLoggerUtil.LJIJI(C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI), c2193121AlfLJJ, null);
                                return;
                            }
                            CoverImageView coverImageView3 = this.LIZ.k;
                            if (coverImageView3 != null) {
                                context = coverImageView3.getContext();
                            }
                            SmartRouter.buildRoute(context, data.LJFF).open();
                        }
                    });
                }
                LJJIIJZLJL(track);
                if (track != null && (listLIZLLL = C2194571Ao0.LIZLLL(track)) != null && (imageView = this.n) != null) {
                    imageView.setImageDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, CollectionsKt___CollectionsKt.toIntArray(listLIZLLL)));
                }
            } else {
                return;
            }
        }
        ShortLyricViewController shortLyricViewController = this.q;
        shortLyricViewController.getClass();
        if ((c2194521Anv instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        } else {
            lunaOriginData = null;
        }
        if (lunaOriginData instanceof TrackPlayable) {
            trackPlayable2 = (TrackPlayable) lunaOriginData;
        }
        shortLyricViewController.LIZ(trackPlayable2);
        shortLyricViewController.LJIIJJI = true;
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        int i = C1364580lVN.LIZ[seekState.ordinal()];
        if (i != 1) {
            int iIntValue = 0;
            if (i != 2) {
                if (i == 3) {
                    this.q.LJIIIIZZ = false;
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            ShortLyricViewController shortLyricViewController = this.q;
            shortLyricViewController.LJIIIIZZ = false;
            TrackPlayable trackPlayable = shortLyricViewController.LIZIZ;
            if (trackPlayable == null) {
                return;
            }
            Integer numLJIIJJI = shortLyricViewController.LIZ.LJIIJJI();
            if (numLJIIJJI != null) {
                iIntValue = numLJIIJJI.intValue();
            }
            shortLyricViewController.LJIIIZ(trackPlayable, iIntValue, UpdateLyricsMethod.SEEK_COMPLETE);
            return;
        }
        this.q.LJIIIIZZ = true;
    }

    public final void LJJIIJZLJL(Track track) {
        String text;
        NetColour recommendReasonBackgroundColor;
        UrlInfo image;
        String link;
        String type;
        List<String> textList;
        String colorHexString;
        CoverImageView coverImageView = this.k;
        if (coverImageView != null) {
            String id = track.getId();
            String strLJ = C2194571Ao0.LJ(track.getAlbum().getUrlCover());
            NetTrackAnchor miniLunaAnchor = track.getMiniLunaAnchor();
            Integer truncPos = null;
            if (miniLunaAnchor != null) {
                if (!Intrinsics.areEqual(miniLunaAnchor.getType(), TrackAnchorType.MINI_LUNA_PUSH.getType()) && !Intrinsics.areEqual(miniLunaAnchor.getType(), TrackAnchorType.MINI_ANNUAL_ACTIVITY.getType()) && LunaCommercializationAB.LIZ() && CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{TrackAnchorType.MINI_LUNA_IS_VIP.getType(), TrackAnchorType.MINI_LUNA_IS_NOT_VIP.getType()}), miniLunaAnchor.getType())) {
                    text = (String) C2192401AkV.LIZ(new ALambdaS877S0100000_46(track, 870), null);
                    if (text == null) {
                        Lazy<VipRefresher> lazy = VipRefresher.f;
                        if (C2191661AjJ.LIZ().LJIIIIZZ()) {
                            text = MiniLunaCommerceConfig.LIZ().LIZ().LIZIZ();
                        } else {
                            text = MiniLunaCommerceConfig.LIZ().LIZ().LIZ();
                        }
                    }
                } else {
                    text = miniLunaAnchor.getText();
                }
            } else {
                text = null;
            }
            NetTrackColors colors = track.getColors();
            if (colors != null) {
                recommendReasonBackgroundColor = colors.getRecommendReasonBackgroundColor();
            } else {
                recommendReasonBackgroundColor = null;
            }
            int iLIZ = C1900440zRf.LIZ(R.color.transparent, null);
            if (recommendReasonBackgroundColor != null && (colorHexString = recommendReasonBackgroundColor.getColorHexString()) != null) {
                iLIZ = C1900440zRf.LIZIZ(colorHexString, iLIZ);
            }
            NetTrackAnchor miniLunaAnchor2 = track.getMiniLunaAnchor();
            if (miniLunaAnchor2 != null) {
                image = miniLunaAnchor2.getImage();
            } else {
                image = null;
            }
            NetTrackAnchor miniLunaAnchor3 = track.getMiniLunaAnchor();
            if (miniLunaAnchor3 != null) {
                link = miniLunaAnchor3.getLink();
            } else {
                link = null;
            }
            NetTrackAnchor miniLunaAnchor4 = track.getMiniLunaAnchor();
            if (miniLunaAnchor4 != null) {
                type = miniLunaAnchor4.getType();
            } else {
                type = null;
            }
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            NetTrackAnchor miniLunaAnchor5 = track.getMiniLunaAnchor();
            if (miniLunaAnchor5 != null) {
                textList = miniLunaAnchor5.getTextList();
            } else {
                textList = null;
            }
            NetTrackAnchor miniLunaAnchor6 = track.getMiniLunaAnchor();
            if (miniLunaAnchor6 != null) {
                truncPos = miniLunaAnchor6.getTruncPos();
            }
            coverImageView.LIZ(id, new C1AQK(strLJ, new C1AQS(text, Integer.valueOf(iLIZ), type, image, Boolean.TRUE, link, Boolean.FALSE, string, textList, truncPos)));
        }
    }

    @Override // X.InterfaceC2195121Aot
    public final void cW(SubsInfo oldState, SubsInfo newState) {
        TrackPlayable trackPlayable;
        MDLunaDataSource mDLunaDataSource;
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        C2194521Anv c2194521Anv = this.c;
        IPlayable lunaOriginData = null;
        if ((c2194521Anv instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) != null) {
            lunaOriginData = mDLunaDataSource.getLunaOriginData();
        }
        if ((lunaOriginData instanceof TrackPlayable) && (trackPlayable = (TrackPlayable) lunaOriginData) != null) {
            LJJIIJZLJL(trackPlayable.getTrack());
        }
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJ(float f, float f2, long j) {
        this.q.LJIIIZ = true;
    }

    public static C2193121Alf LJJ(DiversionFromAction diversionFromAction, TrackPlayable trackPlayable, boolean z) {
        DirectToLunaClickArea directToLunaClickArea;
        DirectToLunaType directToLunaType = DirectToLunaType.ANCHOR;
        if (z) {
            directToLunaClickArea = DirectToLunaClickArea.CONFIRM;
        } else {
            directToLunaClickArea = null;
        }
        return new C2193121Alf(diversionFromAction, directToLunaType, directToLunaClickArea, C2190521AhT.LIZ(trackPlayable), 8);
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJII(float f, float f2, long j) {
        int playDuration;
        Integer numLJ;
        ShortLyricViewController shortLyricViewController = this.q;
        TrackPlayable trackPlayable = shortLyricViewController.LIZIZ;
        if (trackPlayable != null && shortLyricViewController.LIZLLL != null && !LyricExtKt.LJ(trackPlayable.getTrack()) && (numLJ = shortLyricViewController.LJ((playDuration = (int) (f2 * trackPlayable.getPlayDuration())), trackPlayable)) != null) {
            int iIntValue = numLJ.intValue();
            Integer num = shortLyricViewController.LIZJ;
            if (num != null && iIntValue == num.intValue()) {
                return;
            }
            shortLyricViewController.LJIIIIZZ(playDuration);
            shortLyricViewController.LJII(new C2193971An2(LyricExtKt.LIZIZ(trackPlayable), shortLyricViewController.LIZLLL, Integer.valueOf(iIntValue), UpdateLyricsMethod.SEEKING));
        }
    }

    @Override // X.InterfaceC2200151Ax0
    public final void LJI(float f, float f2, long j, boolean z, C2200131Awy c2200131Awy) {
        this.q.LJIIIZ = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2193341Am1(ViewStub mVsFullSong, View bottomParentView, SeekBar seekBar, Function0<? extends AbstractC2194381Anh> playerController, Function0<? extends FragmentManager> fragmentManager, Function0<? extends InterfaceC2193831Amo> fullScreenPageEnterListener) {
        C2193561AmN c2193561AmN;
        Intrinsics.checkNotNullParameter(mVsFullSong, "mVsFullSong");
        Intrinsics.checkNotNullParameter(bottomParentView, "bottomParentView");
        Intrinsics.checkNotNullParameter(playerController, "playerController");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(fullScreenPageEnterListener, "fullScreenPageEnterListener");
        this.e = mVsFullSong;
        this.f = bottomParentView;
        this.g = seekBar;
        this.h = playerController;
        this.i = fragmentManager;
        this.j = fullScreenPageEnterListener;
        this.q = new ShortLyricViewController(this);
        this.r = new C2193111Ale(this);
        if (LunaCommercializationAB.LIZ()) {
            c2193561AmN = C2193561AmN.LJII;
        } else {
            c2193561AmN = C2193561AmN.LJI;
        }
        this.s = c2193561AmN;
        this.f4589t = new AObjectS182S0100000_46(this, 175);
        this.u = new AObjectS182S0100000_46(this, 174);
        EventBusWrapper.register(this);
    }
}

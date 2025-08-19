package X;

import Y.ACListenerS66S0100000_29;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.shortl.MDShortLyricsView;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import com.ss.android.ugc.aweme.musicdsp.HSVStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0lTG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363270lTG extends AbstractC1363300lTJ implements InterfaceC2199061AvF, InterfaceC1362590lSA {
    public final ViewStub e;
    public final View f;
    public final Context g;
    public final C1362630lSE h;
    public MDShortLyricsView i;
    public SmartImageView j;
    public CardView k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public C2194521Anv f3269m;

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
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.AbstractC1363300lTJ, X.InterfaceC1384620m1h
    public final void onDetach() {
        MDShortLyricsView mDShortLyricsView = this.i;
        if (mDShortLyricsView != null) {
            mDShortLyricsView.u = null;
        }
        hide();
    }

    public final void LJJ() {
        MDShortLyricsView mDShortLyricsView = this.i;
        if (mDShortLyricsView != null) {
            int iLIZ = C1362890lSe.LIZ(new C1362470lRy(), "Hello");
            C1362470lRy c1362470lRy = new C1362470lRy();
            c1362470lRy.LJIIJJI = 0;
            c1362470lRy.LJIIJ = iLIZ;
            c1362470lRy.LJIIL = iLIZ;
            c1362470lRy.LJIILIIL = iLIZ;
            mDShortLyricsView.getLayoutParams().height = iLIZ * 2;
            mDShortLyricsView.setConfig(c1362470lRy);
            this.h.LJ = c1362470lRy;
        }
    }

    @Override // X.AbstractC1363300lTJ
    public final ViewGroup LJIJI() {
        View viewInflate = this.e.inflate();
        viewInflate.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(viewInflate.getResources(), R.color.__res_0x7f0612d5));
        viewInflate.setVisibility(0);
        this.j = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ygg);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ujh);
        MDShortLyricsView mDShortLyricsView = (MDShortLyricsView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_0_res_0x7f0a9e9c);
        this.i = mDShortLyricsView;
        if (mDShortLyricsView != null) {
            mDShortLyricsView.setPageIndex(this.b);
        }
        MDShortLyricsView mDShortLyricsView2 = this.i;
        if (mDShortLyricsView2 != null) {
            mDShortLyricsView2.u = this;
        }
        this.k = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.e5__res_0x7f0a257a);
        C1362630lSE c1362630lSE = this.h;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_z_res_0x7f0a9e9b);
        c1362630lSE.LJI = mDShortLyricsView;
        c1362630lSE.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (mDShortLyricsView != null) {
            mDShortLyricsView.setItemClickListener(new ACListenerS66S0100000_29(c1362630lSE, 22));
        }
        InterfaceC2193541AmL interfaceC2193541AmL = this.a;
        if (interfaceC2193541AmL != null) {
            c1362630lSE.LIZJ = interfaceC2193541AmL;
            AbstractC1363220lTB abstractC1363220lTB = c1362630lSE.LJI;
            if (abstractC1363220lTB != null) {
                abstractC1363220lTB.setPlayPage(interfaceC2193541AmL);
            }
            C1362570lS8 c1362570lS8 = c1362630lSE.LJII;
            if (c1362570lS8 != null) {
                c1362570lS8.setPlayPage(interfaceC2193541AmL);
            }
        }
        LJJ();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewInflate;
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIJ(C2194521Anv c2194521Anv) {
        LJIIZILJ(c2194521Anv);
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
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
    }

    @Override // X.AbstractC1363300lTJ, X.InterfaceC1384620m1h
    public final void setPageIndex(int i) {
        this.b = i;
        MDShortLyricsView mDShortLyricsView = this.i;
        if (mDShortLyricsView != null) {
            mDShortLyricsView.setPageIndex(i);
        }
    }

    @Override // X.AbstractC1363300lTJ, X.InterfaceC1384620m1h
    public final void onConfigurationChanged(Configuration configuration) {
        String str;
        C2194521Anv c2194521Anv = this.f3269m;
        if (c2194521Anv != null) {
            str = c2194521Anv.LIZLLL;
        } else {
            str = null;
        }
        LJIL(Intrinsics.areEqual(str, "4"));
    }

    @Override // X.InterfaceC1362590lSA
    public final void LJIIJ(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        if (z) {
            LJJ();
            if (C2193281Alv.LIZJ(this.f3269m)) {
                View view = this.l;
                if (view != null) {
                    view.setVisibility(0);
                    return;
                }
                return;
            }
            View view2 = this.l;
            if (view2 == null) {
                return;
            }
            view2.setVisibility(4);
            return;
        }
        if (C2193281Alv.LIZJ(this.f3269m)) {
            MDShortLyricsView mDShortLyricsView = this.i;
            if (mDShortLyricsView != null && (layoutParams = mDShortLyricsView.getLayoutParams()) != null) {
                layoutParams.height = -2;
            }
        } else {
            LJJ();
        }
        View view3 = this.l;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(4);
    }

    public final void LJIL(boolean z) {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int screenHeight = UIUtils.getScreenHeight(this.g);
        float statusBarHeight = UIUtils.getStatusBarHeight(this.g) + UIUtils.dip2Px(this.g, 44.0f);
        float fDip2Px = UIUtils.dip2Px(this.g, 145.0f);
        float fDip2Px2 = UIUtils.dip2Px(this.g, 74.0f);
        float f = screenHeight;
        float f2 = 0.037f * f;
        float fDip2Px3 = UIUtils.dip2Px(this.g, 4.0f);
        if (z) {
            i = 4;
        } else {
            i = 3;
        }
        float f3 = ((f - statusBarHeight) - fDip2Px2) - f2;
        float f4 = i;
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(UIUtils.getScreenWidth(this.g) * 0.78666663f, (f3 - (fDip2Px3 * f4)) - fDip2Px);
        float f5 = ((f3 - fCoerceAtMost) - fDip2Px) / f4;
        CardView cardView = this.k;
        if (cardView != null) {
            ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.topMargin = (int) (statusBarHeight + f5);
                int i2 = (int) fCoerceAtMost;
                marginLayoutParams2.height = i2;
                marginLayoutParams2.width = i2;
            }
        }
        MDShortLyricsView mDShortLyricsView = this.i;
        if (mDShortLyricsView != null) {
            ViewGroup.LayoutParams layoutParams2 = mDShortLyricsView.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.topMargin = (int) f2;
            }
        }
    }

    @Override // X.AbstractC1363300lTJ
    public final void LJIIZILJ(C2194521Anv c2194521Anv) {
        String str;
        ViewParent parent;
        ViewGroup viewGroup;
        MDMediaStruct mDMediaStruct;
        MDMusic music;
        HSVStruct coverColorHsv;
        float[] floatArray;
        String str2;
        MDMusic music2;
        UrlModel coverLarge;
        List<String> urlList;
        String str3;
        MDMusic music3;
        UrlModel coverMedium;
        List<String> urlList2;
        UrlModel coverThumb;
        List<String> urlList3;
        TextView textView;
        long jLongValue;
        MusicPreviewInfoStruct previewInfoStruct;
        Long durationMs;
        this.f3269m = c2194521Anv;
        View view = this.l;
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ujk)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("仅试听");
            C2194521Anv c2194521Anv2 = this.f3269m;
            if (c2194521Anv2 != null && (previewInfoStruct = c2194521Anv2.getPreviewInfoStruct()) != null && (durationMs = previewInfoStruct.getDurationMs()) != null) {
                jLongValue = durationMs.longValue();
            } else {
                jLongValue = 30000;
            }
            sb.append(jLongValue / 1000);
            sb.append("秒，听全曲请至“汽水音乐”");
            textView.setText(StringBuilderCache.release(sb));
        }
        View view2 = this.l;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        C2194521Anv c2194521Anv3 = this.f3269m;
        String string = null;
        if (c2194521Anv3 != null) {
            str = c2194521Anv3.LIZLLL;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "4")) {
            LJIL(true);
        } else {
            LJIL(false);
            C1362630lSE c1362630lSE = this.h;
            c1362630lSE.LIZIZ = c2194521Anv;
            AbstractC1363220lTB abstractC1363220lTB = c1362630lSE.LJI;
            if (abstractC1363220lTB != null) {
                abstractC1363220lTB.setDataSource(c2194521Anv);
            }
            View view3 = c1362630lSE.LIZLLL;
            if (view3 != null) {
                view3.setAlpha(1.0f);
            }
            AbstractC1363220lTB abstractC1363220lTB2 = c1362630lSE.LJI;
            if (abstractC1363220lTB2 != null) {
                abstractC1363220lTB2.LJIIIIZZ();
            }
            C1362570lS8 c1362570lS8 = c1362630lSE.LJII;
            if (c1362570lS8 != null) {
                parent = c1362570lS8.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1362630lSE.LJII);
            }
            C1362570lS8 c1362570lS82 = c1362630lSE.LJII;
            if (c1362570lS82 != null) {
                c1362570lS82.f = false;
                c1362570lS82.g = -1;
                c1362570lS82.h = -1;
                c1362570lS82.i = null;
                c1362570lS82.LJII();
                c1362570lS82.LJFF();
            }
        }
        if (c2194521Anv != null) {
            String str4 = "";
            try {
                if (c2194521Anv instanceof MDLunaDataSource) {
                    String strFetchCoverUrl = ((MDLunaDataSource) c2194521Anv).getLunaOriginData().fetchCoverUrl(0, 0);
                    if (strFetchCoverUrl == null) {
                        EnsureManager.ensureNotReachHere("Src is luna, but luna src is null");
                    } else {
                        str4 = strFetchCoverUrl;
                    }
                } else {
                    MDMediaStruct mDMediaStruct2 = c2194521Anv.LIZ;
                    if (mDMediaStruct2 != null) {
                        MDMusic music4 = mDMediaStruct2.getMusic();
                        if (music4 == null || (coverThumb = music4.getCoverThumb()) == null || (urlList3 = coverThumb.getUrlList()) == null || (string = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList3)) == null) {
                            string = "";
                        }
                        MDMediaStruct mDMediaStruct3 = c2194521Anv.LIZ;
                        if (mDMediaStruct3 == null || (music3 = mDMediaStruct3.getMusic()) == null || (coverMedium = music3.getCoverMedium()) == null || (urlList2 = coverMedium.getUrlList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) == null) {
                            str2 = "";
                        }
                        MDMediaStruct mDMediaStruct4 = c2194521Anv.LIZ;
                        if (mDMediaStruct4 != null && (music2 = mDMediaStruct4.getMusic()) != null && (coverLarge = music2.getCoverLarge()) != null && (urlList = coverLarge.getUrlList()) != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                            str4 = str3;
                        }
                        if (str4.length() <= 0) {
                            if (str2.length() > 0) {
                                string = str2;
                            }
                        }
                        string = Uri.parse(string).buildUpon().appendQueryParameter("from", "dsp_player_cover").build().toString();
                    } else if (c2194521Anv.getReallyPlayable()) {
                        EnsureManager.ensureNotReachHere("Src is Dsp, but Dsp original src is null");
                    }
                }
                string = Uri.parse(string).buildUpon().appendQueryParameter("from", "dsp_player_cover").build().toString();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.pla9.pla140.ful3.ful21", "obice", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere("biz_tag addition to dsp player cover url failed");
            }
            string = str4;
        }
        SmartImageView smartImageView = this.j;
        if (smartImageView != null) {
            smartImageView.setImageURI(string);
        }
        if (c2194521Anv != null && (mDMediaStruct = c2194521Anv.LIZ) != null && (music = mDMediaStruct.getMusic()) != null && (coverColorHsv = music.getCoverColorHsv()) != null && (floatArray = coverColorHsv.getFloatArray()) != null) {
            ViewGroup viewGroupLJIJI = this.d;
            if (viewGroupLJIJI == null) {
                viewGroupLJIJI = LJIJI();
                this.d = viewGroupLJIJI;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
            floatArray[2] = 0.4f;
            int iHSVToColor = Color.HSVToColor(floatArray);
            floatArray[2] = 0.65f;
            gradientDrawable.setColors(new int[]{iHSVToColor, Color.HSVToColor(floatArray)});
            viewGroupLJIJI.setBackground(gradientDrawable);
            SmartImageView smartImageView2 = this.j;
            if (smartImageView2 != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
                floatArray[2] = 0.6f;
                int iHSVToColor2 = Color.HSVToColor(floatArray);
                floatArray[2] = 0.8f;
                gradientDrawable2.setColors(new int[]{iHSVToColor2, Color.HSVToColor(floatArray)});
                gradientDrawable2.setCornerRadius(UIUtils.dip2Px(this.g, 26.0f));
                smartImageView2.setBackground(gradientDrawable2);
                return;
            }
            return;
        }
        ViewGroup viewGroupLJIJI2 = this.d;
        if (viewGroupLJIJI2 == null) {
            viewGroupLJIJI2 = LJIJI();
            this.d = viewGroupLJIJI2;
        }
        viewGroupLJIJI2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.g, R.color.__res_0x7f0612d5));
    }

    public C1363270lTG(ViewStub mVsFullSong, MDMusicInfoView mMusicInfoView) {
        Intrinsics.checkNotNullParameter(mVsFullSong, "mVsFullSong");
        Intrinsics.checkNotNullParameter(mMusicInfoView, "mMusicInfoView");
        this.e = mVsFullSong;
        this.f = mMusicInfoView;
        Context mContext = mVsFullSong.getContext();
        this.g = mContext;
        Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
        this.h = new C1362630lSE(mContext);
    }
}

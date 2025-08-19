package X;

import Y.AObserverS263S0100000_33;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.BackgroundBoardInfo;
import com.ss.android.ugc.aweme.feed.model.TitlePhrase;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.colouring.BitmapFetcher;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tXA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673210tXA extends BaseAdFeedComponent {
    public FrameLayout A;
    public final int B;
    public final int C;
    public int D;
    public View E;
    public DuxTextView F;
    public Group G;
    public DuxTextView H;
    public DuxTextView I;

    /* renamed from: J, reason: collision with root package name */
    public DuxTextView f3615J;
    public final AObserverS263S0100000_33 K;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_FEED_PLAYER_BG;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJLI() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.A);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<String> c1673830tYA;
        super.LJJJJL();
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.c) != null) {
            c1673830tYA.removeObserver(this.K);
        }
        this.D = 0;
        DuxTextView duxTextView = this.F;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
        }
        Group group = this.G;
        if (group != null) {
            group.setVisibility(8);
        }
        FrameLayout frameLayout = this.A;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        FrameLayout frameLayout2 = this.A;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
        }
        FrameLayout frameLayout3 = this.A;
        if (frameLayout3 != null) {
            frameLayout3.setBackground(null);
        }
        this.A = null;
    }

    public final void LJJLIIIJLLLLLLLZ() {
        IFeedViewHolder iFeedViewHolder;
        VideoItemParams videoItemParams;
        IFeedPlayerAbility feedPlayerAbility;
        View videoView;
        Object objLIZIZ = this.a.LIZIZ();
        if ((objLIZIZ instanceof IFeedViewHolder) && (iFeedViewHolder = (IFeedViewHolder) objLIZIZ) != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null && (feedPlayerAbility = videoItemParams.getFeedPlayerAbility()) != null && (videoView = feedPlayerAbility.getVideoView()) != null) {
            int top = videoView.getTop();
            if (this.D != top) {
                this.D = top;
                View view = this.E;
                if (view != null) {
                    PoolUtilKt.removeParent(view);
                }
                View view2 = this.E;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = this.E;
                if (view3 != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.D);
                    FrameLayout frameLayout = this.A;
                    if (frameLayout != null) {
                        frameLayout.addView(view3, layoutParams);
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setTitleAndTagView: top ");
            sb.append(this.D);
            sb.append(' ');
            StringBuilderCache.release(sb);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() throws Throwable {
        DuxTextView duxTextView;
        Group group;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        DuxTextView duxTextView4;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        BackgroundBoardInfo backgroundBoardInfo;
        UrlModel originCover;
        C1673830tYA<String> c1673830tYA;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.c) != null) {
            c1673830tYA.observe(fragment, this.K, false);
        }
        this.A = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.y_);
        AdALogHelper.LJIIIIZZ("AdFeedPlayerBgComponent", "AdFeedPlayerBgComponent.onBind()");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getContext()), R.layout.__res_0x7f0d01b8, this.A, false);
        this.E = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        String uri = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zw);
        } else {
            duxTextView = null;
        }
        this.F = duxTextView;
        View view = this.E;
        if (view != null) {
            group = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zv);
        } else {
            group = null;
        }
        this.G = group;
        View view2 = this.E;
        if (view2 != null) {
            duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ad_horizontal_video_tag_left);
        } else {
            duxTextView2 = null;
        }
        this.H = duxTextView2;
        View view3 = this.E;
        if (view3 != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ad_horizontal_video_tag_center);
        } else {
            duxTextView3 = null;
        }
        this.I = duxTextView3;
        View view4 = this.E;
        if (view4 != null) {
            duxTextView4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ad_horizontal_video_tag_right);
        } else {
            duxTextView4 = null;
        }
        this.f3615J = duxTextView4;
        FrameLayout frameLayout = this.A;
        Aweme aweme = this.a.getAweme();
        AdALogHelper.LJIIIIZZ("AdFeedPlayerBgComponent", "AdFeedPlayerBgComponent.bindPlayerBg()");
        if (frameLayout != null && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null && (backgroundBoardInfo = awemeAdData.getBackgroundBoardInfo()) != null) {
            int boardType = backgroundBoardInfo.getBoardType();
            if (boardType != 0) {
                if (boardType != 1) {
                    if (boardType == 2) {
                        Video video = aweme.getVideo();
                        if (video != null) {
                            originCover = video.getOriginCover();
                        } else {
                            originCover = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AdFeedPlayerBgComponent.bindPlayerBgColor(");
                        if (originCover != null) {
                            uri = originCover.getUri();
                        }
                        sb.append(uri);
                        sb.append(')');
                        AdALogHelper.LJIIIIZZ("AdFeedPlayerBgComponent", StringBuilderCache.release(sb));
                        if (originCover != null) {
                            BitmapFetcher.FetchColorApi fetchColorApi = BitmapFetcher.LIZ;
                            BitmapFetcher.LIZIZ(BitmapFetcher.LIZ(originCover), new ALambdaS256S0300000_33(frameLayout, this, backgroundBoardInfo, 4));
                            return;
                        }
                        return;
                    }
                    return;
                }
                String boardImageUrl = backgroundBoardInfo.getBoardImageUrl();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AdFeedPlayerBgComponent.bindPlayerBgImage(");
                sb2.append(boardImageUrl);
                sb2.append("})");
                AdALogHelper.LJIIIIZZ("AdFeedPlayerBgComponent", StringBuilderCache.release(sb2));
                if (boardImageUrl == null) {
                    return;
                }
                SmartImageView smartImageView = new SmartImageView(frameLayout.getContext());
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(boardImageUrl);
                lightenImageRequestBuilderLoad.callerId(AdFeedComponentEnum.AD_FEED_PLAYER_BG.toString());
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                frameLayout.addView(smartImageView);
                frameLayout.setVisibility(0);
                return;
            }
            frameLayout.setVisibility(0);
            frameLayout.setBackgroundColor(this.B);
            LJJLIIIJJIZ(Integer.valueOf(this.B), Integer.valueOf(this.C), backgroundBoardInfo);
            LJJLIIIJLLLLLLLZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1673210tXA(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#262626");
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6E6E6");
        this.K = new AObserverS263S0100000_33(this, 60);
    }

    public final void LJJLIIIJL(DuxTextView duxTextView) {
        try {
            Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(this.a.getContext(), "DouyinSansBold.otf", "dux_typeface");
            if (fontSync == null) {
                fontSync = Typeface.DEFAULT;
            }
            if (duxTextView != null) {
                duxTextView.setTypeface(fontSync);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.f.playerbg.AdFeedPlayerBgComponent", "setDouYinTypeface", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJJLIIIJJIZ(Integer num, Integer num2, BackgroundBoardInfo backgroundBoardInfo) {
        String phrase;
        String tag;
        String tag2;
        TitlePhrase titlePhrase;
        TitlePhrase titlePhrase2;
        TitlePhrase titlePhrase3;
        String phrase2;
        if (num != null && num2 != null && backgroundBoardInfo != null) {
            TitlePhrase titlePhrase4 = backgroundBoardInfo.getTitlePhrase();
            String tag3 = null;
            if (titlePhrase4 != null && (phrase = titlePhrase4.getPhrase()) != null && phrase.length() != 0) {
                TitlePhrase titlePhrase5 = backgroundBoardInfo.getTitlePhrase();
                if (titlePhrase5 != null && (phrase2 = titlePhrase5.getPhrase()) != null) {
                    DuxTextView duxTextView = this.F;
                    if (duxTextView != null) {
                        duxTextView.setText(phrase2);
                    }
                    DuxTextView duxTextView2 = this.F;
                    if (duxTextView2 != null) {
                        duxTextView2.setTextColor(num2.intValue());
                    }
                    LJJLIIIJL(this.F);
                    DuxTextView duxTextView3 = this.F;
                    if (duxTextView3 != null) {
                        duxTextView3.setVisibility(0);
                    }
                }
                List<TitlePhrase> titleTag = backgroundBoardInfo.getTitleTag();
                if (titleTag != null && titleTag.size() == 3) {
                    List<TitlePhrase> titleTag2 = backgroundBoardInfo.getTitleTag();
                    if (titleTag2 != null && (titlePhrase3 = titleTag2.get(0)) != null) {
                        tag = titlePhrase3.getTag();
                    } else {
                        tag = null;
                    }
                    LJJLIIIJLJLI(num.intValue(), num2.intValue(), this.H, tag);
                    List<TitlePhrase> titleTag3 = backgroundBoardInfo.getTitleTag();
                    if (titleTag3 != null && (titlePhrase2 = titleTag3.get(1)) != null) {
                        tag2 = titlePhrase2.getTag();
                    } else {
                        tag2 = null;
                    }
                    LJJLIIIJLJLI(num.intValue(), num2.intValue(), this.I, tag2);
                    List<TitlePhrase> titleTag4 = backgroundBoardInfo.getTitleTag();
                    if (titleTag4 != null && (titlePhrase = titleTag4.get(2)) != null) {
                        tag3 = titlePhrase.getTag();
                    }
                    LJJLIIIJLJLI(num.intValue(), num2.intValue(), this.f3615J, tag3);
                    Group group = this.G;
                    if (group != null) {
                        group.setVisibility(0);
                    }
                }
            }
        }
    }

    public final void LJJLIIIJLJLI(int i, int i2, DuxTextView duxTextView, String str) {
        if (str != null) {
            if (duxTextView != null) {
                duxTextView.setText(str);
                duxTextView.setTextColor(i);
            }
            LJJLIIIJL(duxTextView);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(8.0f));
            gradientDrawable.setAlpha(128);
            gradientDrawable.setColor(i2);
            if (duxTextView != null) {
                duxTextView.setBackground(gradientDrawable);
            }
        }
    }
}

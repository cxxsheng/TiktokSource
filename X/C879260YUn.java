package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.ad.AdRatingView;
import com.ss.android.ugc.aweme.commercialize.depend.CommercialFlowFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.SearchQualityOptimization;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.uikit.DescTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0YUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879260YUn implements InterfaceC2072407xP {
    public final Context a;
    public final View b;
    public final ICommercializeFlowFeedCallback c;
    public final C960403iR d;
    public LinearLayout e;
    public LinearLayout f;
    public DmtTextView g;
    public AdRatingView h;
    public View i;
    public DmtTextView j;
    public DmtTextView k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public DescTextView f2600m;
    public RemoteImageView n;
    public DmtTextView o;
    public RelativeLayout p;
    public DmtTextView q;
    public DmtTextView r;
    public Boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f2601t;
    public String u;
    public Long v;
    public String w;
    public boolean x;
    public Aweme y;
    public InterfaceC879330YUu z;

    public final boolean LJ() {
        Aweme aweme = this.y;
        String type = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            type = awemeRawAdLIZIZ.getType();
        }
        return Intrinsics.areEqual(type, "live_appoint");
    }

    public final boolean LIZ() {
        boolean zIsAdFake;
        Aweme aweme = this.y;
        Aweme aweme2 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        if (aweme == null) {
            zIsAdFake = false;
        } else {
            User author = aweme.getAuthor();
            if (author == null) {
                zIsAdFake = true;
            } else {
                zIsAdFake = author.isAdFake();
            }
        }
        Aweme aweme3 = this.y;
        if (aweme3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
        } else {
            aweme2 = aweme3;
        }
        if (!C193I.LJFF(aweme2) && zIsAdFake) {
            DmtToast.makeNegativeToast(this.a, R.string.__res_0x7f110287).show();
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        String uid;
        String secUid;
        if (this.z == null) {
            InterfaceC879330YUu interfaceC879330YUuLJII = CommercialFlowFeedDependImpl.LIZ().LJII();
            this.z = interfaceC879330YUuLJII;
            if (interfaceC879330YUuLJII != null) {
                interfaceC879330YUuLJII.LIZ(this);
            }
        }
        InterfaceC879330YUu interfaceC879330YUu = this.z;
        if (interfaceC879330YUu != null) {
            Aweme aweme = this.y;
            if (aweme == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme = null;
            }
            User author = aweme.getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            Aweme aweme2 = this.y;
            if (aweme2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme2 = null;
            }
            User author2 = aweme2.getAuthor();
            if (author2 != null) {
                secUid = author2.getSecUid();
            } else {
                secUid = null;
            }
            Aweme aweme3 = this.y;
            if (aweme3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme3 = null;
            }
            interfaceC879330YUu.LIZIZ(uid, secUid, 14, -1, "search", "bg_button", aweme3);
        }
    }

    public final boolean LJFF() {
        Aweme aweme = this.y;
        Aweme aweme2 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        if (aweme.getVideo() == null) {
            return false;
        }
        Aweme aweme3 = this.y;
        if (aweme3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme3 = null;
        }
        Video video = aweme3.getVideo();
        Intrinsics.checkNotNull(video);
        int height = 3 * video.getHeight();
        Aweme aweme4 = this.y;
        if (aweme4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
        } else {
            aweme2 = aweme4;
        }
        Video video2 = aweme2.getVideo();
        Intrinsics.checkNotNull(video2);
        if (height < 4 * video2.getWidth()) {
            return false;
        }
        return true;
    }

    public final void LJIIIIZZ() {
        Long lValueOf;
        Aweme aweme = this.y;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        Boolean bool = this.s;
        InterfaceC1565800qjv interfaceC1565800qjv = new InterfaceC1565800qjv() { // from class: X.0YUp
            @Override // X.InterfaceC1565800qjv
            public final void LIZ() throws NumberFormatException {
                String liveGroupId;
                String clickedButtonColor;
                C879260YUn c879260YUn = this.LIZ;
                DmtTextView dmtTextView = c879260YUn.o;
                if (dmtTextView != null) {
                    dmtTextView.setText(c879260YUn.f2601t);
                }
                C879260YUn c879260YUn2 = this.LIZ;
                DmtTextView dmtTextView2 = c879260YUn2.o;
                C0YUX c0yux = null;
                if (dmtTextView2 != null) {
                    Aweme aweme2 = c879260YUn2.y;
                    if (aweme2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                        aweme2 = null;
                    }
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                    if (awemeRawAdLIZIZ2 != null) {
                        clickedButtonColor = awemeRawAdLIZIZ2.getClickedButtonColor();
                    } else {
                        clickedButtonColor = null;
                    }
                    dmtTextView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(clickedButtonColor));
                }
                C879260YUn c879260YUn3 = this.LIZ;
                c879260YUn3.s = Boolean.TRUE;
                Aweme aweme3 = c879260YUn3.y;
                if (aweme3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme3 = null;
                }
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3);
                if (awemeRawAdLIZIZ3 != null) {
                    awemeRawAdLIZIZ3.setAppointmentStatus(true);
                }
                Long l = this.LIZ.v;
                Intrinsics.checkNotNull(l);
                if (l.longValue() >= 100) {
                    DmtTextView dmtTextView3 = this.LIZ.j;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setVisibility(0);
                    }
                    DmtTextView dmtTextView4 = this.LIZ.j;
                    if (dmtTextView4 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        Long l2 = this.LIZ.v;
                        Intrinsics.checkNotNull(l2);
                        sb.append(l2.longValue() + 1);
                        sb.append("人已预约");
                        dmtTextView4.setText(StringBuilderCache.release(sb));
                    }
                    C879260YUn c879260YUn4 = this.LIZ;
                    Long l3 = c879260YUn4.v;
                    Intrinsics.checkNotNull(l3);
                    c879260YUn4.v = Long.valueOf(l3.longValue() + 1);
                }
                Aweme aweme4 = this.LIZ.y;
                if (aweme4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme4 = null;
                }
                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme4);
                if (awemeRawAdLIZIZ4 != null && (liveGroupId = awemeRawAdLIZIZ4.getLiveGroupId()) != null) {
                    long j = Long.parseLong(liveGroupId);
                    Boolean bool2 = this.LIZ.s;
                    Intrinsics.checkNotNull(bool2);
                    c0yux = new C0YUX(bool2.booleanValue(), j);
                }
                EventBusWrapper.post(c0yux);
            }

            @Override // X.InterfaceC1565800qjv
            public final void onCancelClick() throws NumberFormatException {
                String liveGroupId;
                String learnMoreBgColor;
                C879260YUn c879260YUn = this.LIZ;
                DmtTextView dmtTextView = c879260YUn.o;
                if (dmtTextView != null) {
                    dmtTextView.setText(c879260YUn.u);
                }
                C879260YUn c879260YUn2 = this.LIZ;
                DmtTextView dmtTextView2 = c879260YUn2.o;
                C0YUX c0yux = null;
                if (dmtTextView2 != null) {
                    Aweme aweme2 = c879260YUn2.y;
                    if (aweme2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                        aweme2 = null;
                    }
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                    if (awemeRawAdLIZIZ2 != null) {
                        learnMoreBgColor = awemeRawAdLIZIZ2.getLearnMoreBgColor();
                    } else {
                        learnMoreBgColor = null;
                    }
                    dmtTextView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(learnMoreBgColor));
                }
                C879260YUn c879260YUn3 = this.LIZ;
                c879260YUn3.s = Boolean.FALSE;
                Aweme aweme3 = c879260YUn3.y;
                if (aweme3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme3 = null;
                }
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3);
                if (awemeRawAdLIZIZ3 != null) {
                    awemeRawAdLIZIZ3.setAppointmentStatus(false);
                }
                Long l = this.LIZ.v;
                Intrinsics.checkNotNull(l);
                if (l.longValue() - 1 >= 100) {
                    DmtTextView dmtTextView3 = this.LIZ.j;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setVisibility(0);
                    }
                    DmtTextView dmtTextView4 = this.LIZ.j;
                    if (dmtTextView4 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        Long l2 = this.LIZ.v;
                        Intrinsics.checkNotNull(l2);
                        sb.append(l2.longValue() - 1);
                        sb.append("人已预约");
                        dmtTextView4.setText(StringBuilderCache.release(sb));
                    }
                    C879260YUn c879260YUn4 = this.LIZ;
                    Long l3 = c879260YUn4.v;
                    Intrinsics.checkNotNull(l3);
                    c879260YUn4.v = Long.valueOf(l3.longValue() - 1);
                }
                Aweme aweme4 = this.LIZ.y;
                if (aweme4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                    aweme4 = null;
                }
                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme4);
                if (awemeRawAdLIZIZ4 != null && (liveGroupId = awemeRawAdLIZIZ4.getLiveGroupId()) != null) {
                    long j = Long.parseLong(liveGroupId);
                    Boolean bool2 = this.LIZ.s;
                    Intrinsics.checkNotNull(bool2);
                    c0yux = new C0YUX(bool2.booleanValue(), j);
                }
                EventBusWrapper.post(c0yux);
            }
        };
        if (awemeRawAdLIZIZ != null) {
            String liveGroupId = awemeRawAdLIZIZ.getLiveGroupId();
            if (liveGroupId != null && (lValueOf = Long.valueOf(Long.parseLong(liveGroupId))) != null) {
                C879300YUr.LIZIZ.LJIILJJIL(awemeRawAdLIZIZ, lValueOf.longValue(), bool, interfaceC1565800qjv);
            }
            C0YUT.LIZ(awemeRawAdLIZIZ.getCreativeIdStr(), "bt_live_appoint_button", awemeRawAdLIZIZ.getLogExtra());
            C875460YFx.LIZ(awemeRawAdLIZIZ);
        }
    }

    public final void LJIIIZ() {
        if (LIZ()) {
            return;
        }
        Aweme aweme = this.y;
        Aweme aweme2 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        if (C193I.LJFF(aweme)) {
            Aweme aweme3 = this.y;
            if (aweme3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme3 = null;
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ);
            String strValueOf = String.valueOf(awemeRawAdLIZIZ.getCreativeId());
            Aweme aweme4 = this.y;
            if (aweme4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme4 = null;
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ2);
            C0YUT.LIZIZ("replay", strValueOf, "background", awemeRawAdLIZIZ2.getLogExtra());
            Aweme aweme5 = this.y;
            if (aweme5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            } else {
                aweme2 = aweme5;
            }
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2);
            if (awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.getLocalAssetType() > 0) {
                EventBusWrapper.post(new C870250XyG("click_ad_bg_more_button"));
            }
        }
        LIZJ(true, false);
    }

    public final void LJIIJ() {
        boolean z = C151000bB.LIZ;
        if (C151000bB.LIZ) {
            Long l = this.v;
            Intrinsics.checkNotNull(l);
            if (l.longValue() >= 100) {
                DmtTextView dmtTextView = this.j;
                if (dmtTextView != null) {
                    dmtTextView.setVisibility(0);
                }
                DmtTextView dmtTextView2 = this.j;
                if (dmtTextView2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.v);
                    sb.append("人已预约");
                    dmtTextView2.setText(StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            return;
        }
        String str = this.w;
        if (str == null || str.length() == 0) {
            return;
        }
        DmtTextView dmtTextView3 = this.j;
        if (dmtTextView3 != null) {
            dmtTextView3.setVisibility(0);
        }
        DmtTextView dmtTextView4 = this.j;
        if (dmtTextView4 == null) {
            return;
        }
        dmtTextView4.setText(this.w);
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C879260YUn.LIZLLL():void");
    }

    public final boolean LJIIJJI() {
        String creativeIdStr;
        String logExtra;
        ImageView imageView;
        RemoteImageView remoteImageView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        String creativeIdStr2;
        String logExtra2;
        if (this.a != null && this.e != null && this.h != null && this.k != null && this.i != null) {
            Aweme aweme = this.y;
            RelativeLayout relativeLayout = null;
            if (aweme == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme = null;
            }
            if (C193I.LJFF(aweme)) {
                Context context = this.a;
                if (!(context instanceof Activity) || !C879300YUr.LIZIZ.LJIIL((Activity) context)) {
                    ITTDownloader iTTDownloaderLJIIJ = AppDownloadServiceDelegate.LJIIL().LJIIJ();
                    Aweme aweme2 = this.y;
                    if (aweme2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                        aweme2 = null;
                    }
                    if (iTTDownloaderLJIIJ.isStarted(C193I.LIZIZ(AwemeRawAdExtensions.LIZIZ(aweme2)))) {
                        return false;
                    }
                    this.x = true;
                    Aweme aweme3 = this.y;
                    if (aweme3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                        aweme3 = null;
                    }
                    if (C879230YUk.LJFF(aweme3)) {
                        Aweme aweme4 = this.y;
                        if (aweme4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme4 = null;
                        }
                        User author = aweme4.getAuthor();
                        if (author != null && author.getFollowStatus() == 1) {
                            return false;
                        }
                    }
                    Aweme aweme5 = this.y;
                    if (aweme5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                        aweme5 = null;
                    }
                    if (AwemeRawAdExtensions.LJII(aweme5)) {
                        Aweme aweme6 = this.y;
                        if (aweme6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme6 = null;
                        }
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme6);
                        if (awemeRawAdLIZIZ != null) {
                            creativeIdStr2 = awemeRawAdLIZIZ.getCreativeIdStr();
                        } else {
                            creativeIdStr2 = null;
                        }
                        Aweme aweme7 = this.y;
                        if (aweme7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme7 = null;
                        }
                        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme7);
                        if (awemeRawAdLIZIZ2 != null) {
                            logExtra2 = awemeRawAdLIZIZ2.getLogExtra();
                        } else {
                            logExtra2 = null;
                        }
                        C0YUT.LIZIZ("button_show", creativeIdStr2, "bg_download_button", logExtra2);
                    } else {
                        Aweme aweme8 = this.y;
                        if (aweme8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme8 = null;
                        }
                        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme8);
                        if (awemeRawAdLIZIZ3 != null) {
                            creativeIdStr = awemeRawAdLIZIZ3.getCreativeIdStr();
                        } else {
                            creativeIdStr = null;
                        }
                        Aweme aweme9 = this.y;
                        if (aweme9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                            aweme9 = null;
                        }
                        AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme9);
                        if (awemeRawAdLIZIZ4 != null) {
                            logExtra = awemeRawAdLIZIZ4.getLogExtra();
                        } else {
                            logExtra = null;
                        }
                        C0YUT.LIZIZ("button_show", creativeIdStr, "bg_more_button", logExtra);
                    }
                    Aweme aweme10 = this.y;
                    if (aweme10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                        aweme10 = null;
                    }
                    C1678590tfq.LIZIZ(aweme10, "show");
                    C21403518ik.LIZ.getClass();
                    C21403518ik.LIZJ = true;
                    View view = this.b;
                    if (view != null) {
                        relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jm);
                    }
                    this.p = relativeLayout;
                    LinearLayout linearLayout = this.e;
                    if (linearLayout != null) {
                        linearLayout.setAlpha(0.0f);
                    }
                    RelativeLayout relativeLayout2 = this.p;
                    if (relativeLayout2 != null) {
                        relativeLayout2.setAlpha(1.0f);
                    }
                    RelativeLayout relativeLayout3 = this.p;
                    if (relativeLayout3 != null && (viewPropertyAnimatorAnimate = relativeLayout3.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(150L)) != null && (viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: X.0YUo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws Resources.NotFoundException {
                            boolean z;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            String appInstall;
                            String appInstall2;
                            Boolean boolValueOf;
                            String learnMoreBgColor;
                            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                            ViewPropertyAnimator viewPropertyAnimatorAnimate2;
                            ViewPropertyAnimator viewPropertyAnimatorAlpha2;
                            ViewPropertyAnimator duration2;
                            String learnMoreBgColor2;
                            int i;
                            int i2;
                            ViewGroup.LayoutParams layoutParams;
                            SearchData searchAdData;
                            SearchQualityOptimization qualityOptimization;
                            final C879260YUn c879260YUn = this.a;
                            Context context2 = c879260YUn.a;
                            RelativeLayout relativeLayout4 = c879260YUn.p;
                            if (relativeLayout4 != null) {
                                relativeLayout4.setVisibility(4);
                            }
                            c879260YUn.c.pauseVideo();
                            LinearLayout linearLayout2 = c879260YUn.e;
                            if (linearLayout2 != null) {
                                linearLayout2.setVisibility(0);
                            }
                            LinearLayout linearLayout3 = c879260YUn.e;
                            View view2 = c879260YUn.b;
                            Aweme aweme11 = c879260YUn.y;
                            Aweme aweme12 = null;
                            String clickedButtonColor = null;
                            String learnMoreBgColor3 = null;
                            if (aweme11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                aweme11 = null;
                            }
                            AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme11);
                            if (C879230YUk.LJII(awemeRawAdLIZIZ5) || (awemeRawAdLIZIZ5 != null && (searchAdData = awemeRawAdLIZIZ5.getSearchAdData()) != null && (qualityOptimization = searchAdData.getQualityOptimization()) != null && qualityOptimization.isAnchorStyle())) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (view2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.lk0);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                            }
                            if (linearLayout3 != null) {
                                ViewGroup.LayoutParams layoutParams2 = linearLayout3.getLayoutParams();
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                                    i = layoutParams.height;
                                } else {
                                    i = -1;
                                }
                                layoutParams2.height = i;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, layoutParams2);
                                if (TiktokSkinHelper.isNightMode()) {
                                    i2 = R.dimen.__res_0x7f0709fc;
                                } else {
                                    i2 = R.dimen.__res_0x7f0709fb;
                                }
                                if (z) {
                                    linearLayout3.setOutlineProvider(new C10838045p(linearLayout3.getResources().getDimensionPixelOffset(i2)));
                                } else {
                                    linearLayout3.setOutlineProvider(new C869560Xx9(linearLayout3.getResources().getDimensionPixelOffset(i2)));
                                }
                                linearLayout3.setClipToOutline(true);
                            }
                            Aweme aweme13 = c879260YUn.y;
                            if (aweme13 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                aweme13 = null;
                            }
                            AwemeRawAd awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme13);
                            if (awemeRawAdLIZIZ6 != null) {
                                appInstall = awemeRawAdLIZIZ6.getAppInstall();
                            } else {
                                appInstall = null;
                            }
                            if (TextUtils.isEmpty(appInstall)) {
                                DmtTextView dmtTextView = c879260YUn.k;
                                if (dmtTextView != null) {
                                    dmtTextView.setVisibility(8);
                                }
                                View view3 = c879260YUn.i;
                                if (view3 != null) {
                                    view3.setVisibility(8);
                                }
                            } else {
                                AdRatingView adRatingView = c879260YUn.h;
                                if (adRatingView != null && adRatingView.getVisibility() == 0) {
                                    DmtTextView dmtTextView2 = c879260YUn.k;
                                    if (dmtTextView2 != null) {
                                        TimonTransmit.android_view_View_post(dmtTextView2, new Runnable() { // from class: X.0YUq
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int measuredWidth;
                                                int iDp2px;
                                                if (c879260YUn.LJFF()) {
                                                    LinearLayout linearLayout4 = c879260YUn.f;
                                                    Intrinsics.checkNotNull(linearLayout4);
                                                    int i3 = linearLayout4.getLayoutParams().width;
                                                    AdRatingView adRatingView2 = c879260YUn.h;
                                                    Intrinsics.checkNotNull(adRatingView2);
                                                    measuredWidth = i3 - adRatingView2.getMeasuredWidth();
                                                    iDp2px = UnitUtils.dp2px(16.5d);
                                                } else {
                                                    LinearLayout linearLayout5 = c879260YUn.f;
                                                    Intrinsics.checkNotNull(linearLayout5);
                                                    int i4 = linearLayout5.getLayoutParams().width;
                                                    AdRatingView adRatingView3 = c879260YUn.h;
                                                    Intrinsics.checkNotNull(adRatingView3);
                                                    measuredWidth = (i4 - adRatingView3.getMeasuredWidth()) - UnitUtils.dp2px(16.5d);
                                                    iDp2px = UnitUtils.dp2px(58.0d);
                                                }
                                                int i5 = measuredWidth - iDp2px;
                                                C879260YUn c879260YUn2 = c879260YUn;
                                                DmtTextView dmtTextView3 = c879260YUn2.k;
                                                Aweme aweme14 = c879260YUn2.y;
                                                String appInstall3 = null;
                                                if (aweme14 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                                    aweme14 = null;
                                                }
                                                AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme14);
                                                if (dmtTextView3 != null && awemeRawAdLIZIZ7 != null) {
                                                    String appInstall4 = awemeRawAdLIZIZ7.getAppInstall();
                                                    if (appInstall4 == null) {
                                                        appInstall4 = "";
                                                    }
                                                    if (new DynamicLayout(appInstall4, dmtTextView3.getPaint(), i5, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() > 1) {
                                                        DmtTextView dmtTextView4 = c879260YUn.k;
                                                        if (dmtTextView4 != null) {
                                                            dmtTextView4.setVisibility(8);
                                                        }
                                                        View view4 = c879260YUn.i;
                                                        if (view4 != null) {
                                                            view4.setVisibility(8);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                }
                                                C879260YUn c879260YUn3 = c879260YUn;
                                                DmtTextView dmtTextView5 = c879260YUn3.k;
                                                if (dmtTextView5 == null) {
                                                    return;
                                                }
                                                Aweme aweme15 = c879260YUn3.y;
                                                if (aweme15 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                                    aweme15 = null;
                                                }
                                                AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme15);
                                                if (awemeRawAdLIZIZ8 != null) {
                                                    appInstall3 = awemeRawAdLIZIZ8.getAppInstall();
                                                }
                                                dmtTextView5.setText(appInstall3);
                                            }
                                        });
                                    }
                                } else {
                                    DmtTextView dmtTextView3 = c879260YUn.k;
                                    if (dmtTextView3 != null) {
                                        Aweme aweme14 = c879260YUn.y;
                                        if (aweme14 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                            aweme14 = null;
                                        }
                                        AwemeRawAd awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme14);
                                        if (awemeRawAdLIZIZ7 != null) {
                                            appInstall2 = awemeRawAdLIZIZ7.getAppInstall();
                                        } else {
                                            appInstall2 = null;
                                        }
                                        dmtTextView3.setText(appInstall2);
                                    }
                                }
                            }
                            Aweme aweme15 = c879260YUn.y;
                            if (aweme15 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                aweme15 = null;
                            }
                            AwemeRawAd awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme15);
                            if (awemeRawAdLIZIZ8 != null) {
                                boolValueOf = Boolean.valueOf(awemeRawAdLIZIZ8.getAppointmentStatus());
                            } else {
                                boolValueOf = null;
                            }
                            c879260YUn.s = boolValueOf;
                            C10788043r.LIZ(c879260YUn.o);
                            Aweme aweme16 = c879260YUn.y;
                            if (aweme16 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                aweme16 = null;
                            }
                            AwemeRawAd awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(aweme16);
                            if (awemeRawAdLIZIZ9 != null) {
                                learnMoreBgColor = awemeRawAdLIZIZ9.getLearnMoreBgColor();
                            } else {
                                learnMoreBgColor = null;
                            }
                            if (!TextUtils.isEmpty(learnMoreBgColor)) {
                                Aweme aweme17 = c879260YUn.y;
                                if (aweme17 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                    aweme17 = null;
                                }
                                AwemeRawAd awemeRawAdLIZIZ10 = AwemeRawAdExtensions.LIZIZ(aweme17);
                                if (awemeRawAdLIZIZ10 != null) {
                                    learnMoreBgColor2 = awemeRawAdLIZIZ10.getLearnMoreBgColor();
                                } else {
                                    learnMoreBgColor2 = null;
                                }
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(learnMoreBgColor2);
                            } else {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context2.getResources(), R.color.__res_0x7f0601d8);
                            }
                            C879350YUw c879350YUw = new C879350YUw(UnitUtils.dp2px(4.0d), iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                            Aweme aweme18 = c879260YUn.y;
                            if (aweme18 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                aweme18 = null;
                            }
                            if (C879230YUk.LJFF(aweme18)) {
                                DmtTextView dmtTextView4 = c879260YUn.o;
                                if (dmtTextView4 != null) {
                                    Drawable drawableMutate = c879350YUw.mutate();
                                    C10788043r.LIZLLL(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060c28));
                                    dmtTextView4.setBackground(drawableMutate);
                                }
                            } else if (c879260YUn.LJ()) {
                                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f061728);
                                if (Intrinsics.areEqual(c879260YUn.s, Boolean.TRUE)) {
                                    Aweme aweme19 = c879260YUn.y;
                                    if (aweme19 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                        aweme19 = null;
                                    }
                                    AwemeRawAd awemeRawAdLIZIZ11 = AwemeRawAdExtensions.LIZIZ(aweme19);
                                    if (awemeRawAdLIZIZ11 != null) {
                                        clickedButtonColor = awemeRawAdLIZIZ11.getClickedButtonColor();
                                    }
                                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(clickedButtonColor);
                                } else {
                                    Aweme aweme20 = c879260YUn.y;
                                    if (aweme20 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                        aweme20 = null;
                                    }
                                    AwemeRawAd awemeRawAdLIZIZ12 = AwemeRawAdExtensions.LIZIZ(aweme20);
                                    if (awemeRawAdLIZIZ12 != null) {
                                        learnMoreBgColor3 = awemeRawAdLIZIZ12.getLearnMoreBgColor();
                                    }
                                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(learnMoreBgColor3);
                                }
                                C10788043r.LIZJ(c879260YUn.o, c879350YUw, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            } else {
                                Aweme aweme21 = c879260YUn.y;
                                if (aweme21 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                    aweme21 = null;
                                }
                                if (C193I.LJIILL(AwemeRawAdExtensions.LIZIZ(aweme21))) {
                                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060040);
                                    Aweme aweme22 = c879260YUn.y;
                                    if (aweme22 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                    } else {
                                        aweme12 = aweme22;
                                    }
                                    C10788043r.LIZJ(c879260YUn.o, c879350YUw, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(C193I.LIZ(AwemeRawAdExtensions.LIZIZ(aweme12))));
                                } else {
                                    DmtTextView dmtTextView5 = c879260YUn.o;
                                    if (dmtTextView5 != null) {
                                        dmtTextView5.setBackground(c879350YUw);
                                    }
                                }
                            }
                            LinearLayout linearLayout4 = c879260YUn.e;
                            if (linearLayout4 != null && (viewPropertyAnimatorAnimate2 = linearLayout4.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(1.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(150L)) != null) {
                                duration2.start();
                            }
                        }
                    })) != null) {
                        viewPropertyAnimatorWithEndAction.start();
                    }
                    this.c.LJFF();
                    if (C0HHR.LIZIZ(this.a)) {
                        try {
                            View view2 = this.b;
                            if (view2 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.naa)) != null && imageView.isAccessibilityFocused() && (remoteImageView = this.n) != null) {
                                TimonTransmit.android_view_View_postDelayed(remoteImageView, new Runnable() { // from class: X.0YUt
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        RemoteImageView remoteImageView2 = this.a.n;
                                        if (remoteImageView2 != null) {
                                            remoteImageView2.sendAccessibilityEvent(128);
                                        }
                                    }
                                }, 600L);
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.sea.v.sea392", "hacc", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    if (this.a != null) {
                        int iDip2Px = (int) (UIUtils.dip2Px(r1, 8.0f) + 0.5d);
                        UIUtils.expandClickRegion(this.o, 0, iDip2Px, 0, iDip2Px);
                        UIUtils.expandClickRegion(this.q, 0, iDip2Px, 0, iDip2Px);
                    }
                    C960403iR c960403iR = this.d;
                    if (c960403iR != null) {
                        C960403iR.LIZIZ(c960403iR, "mask_show");
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC2072407xP
    public final void onFollowFail(Exception exc) {
        DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f11316c).show();
    }

    @Subscribe
    public final void followStatusChange(FollowStatus status) {
        String secUid;
        Intrinsics.checkNotNullParameter(status, "status");
        String secUserId = status.getSecUserId();
        Aweme aweme = this.y;
        Aweme aweme2 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        User author = aweme.getAuthor();
        if (author != null) {
            secUid = author.getSecUid();
        } else {
            secUid = null;
        }
        if (Intrinsics.areEqual(secUserId, secUid)) {
            Aweme aweme3 = this.y;
            if (aweme3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            } else {
                aweme2 = aweme3;
            }
            User author2 = aweme2.getAuthor();
            if (author2 != null) {
                author2.setFollowStatus(status.getFollowStatus());
            }
        }
    }

    @Override // X.InterfaceC2072407xP
    public final void onFollowSuccess(FollowStatus followStatus) {
        DmtToast.makeNeutralToast(this.a, R.string.__res_0x7f113298).show();
        int followStatus2 = followStatus.getFollowStatus();
        Aweme aweme = this.y;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        User author = aweme.getAuthor();
        if (author != null) {
            author.setFollowStatus(followStatus2);
        }
    }

    public final void LIZJ(final boolean z, final boolean z2) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            int i = 8;
            if (linearLayout.getVisibility() != 8) {
                LinearLayout linearLayout2 = this.e;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(1.0f);
                }
                LinearLayout linearLayout3 = this.e;
                if (linearLayout3 != null && (viewPropertyAnimatorAnimate2 = linearLayout3.animate()) != null && (viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate2.alpha(0.0f)) != null && (duration2 = viewPropertyAnimatorAlpha2.setDuration(150L)) != null && (viewPropertyAnimatorWithEndAction = duration2.withEndAction(new Runnable() { // from class: X.0YOp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LinearLayout linearLayout4 = this.a.e;
                        if (linearLayout4 != null) {
                            linearLayout4.setVisibility(8);
                        }
                        Long lValueOf = null;
                        if (z) {
                            C879260YUn c879260YUn = this.a;
                            ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback = c879260YUn.c;
                            Aweme aweme = c879260YUn.y;
                            if (aweme == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                aweme = null;
                            }
                            iCommercializeFlowFeedCallback.LIZ(aweme);
                        }
                        if (z2) {
                            IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
                            Aweme aweme2 = this.a.y;
                            if (aweme2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                aweme2 = null;
                            }
                            C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", AwemeRawAdExtensions.LIZIZ(aweme2), "play", null);
                            Aweme aweme3 = this.a.y;
                            if (aweme3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                                aweme3 = null;
                            }
                            if (aweme3.getVideo() != null) {
                                lValueOf = Long.valueOf(r0.getVideoLength());
                            }
                            c19818112ZcLJ.LIZLLL(Long.valueOf(C0G0D.LJII(lValueOf)), "video_length");
                            c19818112ZcLJ.LJIIIZ();
                        }
                        this.a.x = false;
                    }
                })) != null) {
                    viewPropertyAnimatorWithEndAction.start();
                }
                RelativeLayout relativeLayout = this.p;
                if (relativeLayout != null) {
                    relativeLayout.setAlpha(0.0f);
                }
                RelativeLayout relativeLayout2 = this.p;
                if (relativeLayout2 != null) {
                    InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
                    if (interfaceC1572150quALIZ != null && !interfaceC1572150quALIZ.isTeenModeON()) {
                        i = 0;
                    }
                    relativeLayout2.setVisibility(i);
                }
                RelativeLayout relativeLayout3 = this.p;
                if (relativeLayout3 != null && (viewPropertyAnimatorAnimate = relativeLayout3.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(150L)) != null) {
                    duration.start();
                }
                C21403518ik.LIZ.getClass();
                C21403518ik.LIZJ = false;
                this.c.LLLLII();
                C960403iR c960403iR = this.d;
                if (c960403iR != null) {
                    C960403iR.LIZIZ(c960403iR, "mask_hide");
                }
            }
        }
    }

    public C879260YUn(Context context, View view, ICommercializeFlowFeedCallback callback, C960403iR c960403iR) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = context;
        this.b = view;
        this.c = callback;
        this.d = c960403iR;
        if (view != null) {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YUs
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    EventBusWrapper.register(this.a);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    EventBusWrapper.unregister(this.a);
                }
            });
        }
        this.s = Boolean.FALSE;
        this.f2601t = "已预约";
        this.u = "立即预约";
        this.v = 0L;
    }

    public final void LJII(AwemeRawAd awemeRawAd, String str, String str2, boolean z) {
        String uid;
        String secUid;
        if (awemeRawAd == null) {
            return;
        }
        Aweme aweme = this.y;
        Aweme aweme2 = null;
        Integer numValueOf = null;
        Aweme aweme3 = null;
        if (aweme == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            aweme = null;
        }
        if (C879230YUk.LJFF(aweme)) {
            if (C877410YNk.LJIILIIL(awemeRawAd)) {
                C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", awemeRawAd, "otherclick", null);
                c19818112ZcLJ.LIZLLL(str, "refer");
                c19818112ZcLJ.LJIIIZ();
            } else {
                C0YUT.LIZ(String.valueOf(awemeRawAd.getCreativeId()), str, awemeRawAd.getLogExtra());
                C875460YFx.LIZ(awemeRawAd);
            }
            Aweme aweme4 = this.y;
            if (aweme4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
                aweme4 = null;
            }
            User author = aweme4.getAuthor();
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.a, "//user/profile");
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            smartRouteBuildRoute.withParam("uid", uid);
            if (author != null) {
                secUid = author.getSecUid();
            } else {
                secUid = null;
            }
            smartRouteBuildRoute.withParam("sec_user_id", secUid);
            if (author != null) {
                numValueOf = Integer.valueOf(author.getCommerceUserLevel());
            }
            smartRouteBuildRoute.withParam("profile_enterprise_type", numValueOf);
            smartRouteBuildRoute.open();
            return;
        }
        if (LJ()) {
            Context context = this.a;
            Aweme aweme5 = this.y;
            if (aweme5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAweme");
            } else {
                aweme3 = aweme5;
            }
            LJI(context, aweme3, false, "bg_live_appoint_other", str2);
            return;
        }
        Context context2 = this.a;
        Aweme aweme6 = this.y;
        if (aweme6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAweme");
        } else {
            aweme2 = aweme6;
        }
        LJI(context2, aweme2, z, str, str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.content.Context r8, com.ss.android.ugc.aweme.feed.model.Aweme r9, boolean r10, java.lang.String r11, java.lang.String r12) {
        /*
            r7 = this;
            if (r8 != 0) goto L3
            return
        L3:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r9)
            r3 = 0
            if (r0 == 0) goto L1a
            int r1 = r0.getAdStyleType()
            r0 = 11
            if (r1 != r0) goto L1a
            X.0YUr r0 = X.C879300YUr.LIZIZ
            r0.LJIILLIIL(r9)
            r0.LJIIIZ(r9)
        L1a:
            X.0YUr r2 = X.C879300YUr.LIZIZ
            com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback r0 = r7.c
            boolean r0 = r2.LJIIJ(r8, r9, r0, r11)
            if (r0 != 0) goto La1
            X.C21400218iD.LIZJ()
            X.0qRS r1 = X.C1554350qRS.LIZ
            java.lang.String r0 = "result_ad"
            X.0qRj r1 = r1.LIZ(r9, r11, r0)
            if (r10 == 0) goto L35
            X.0qYi r0 = r1.LIZ
            r0.LJI = r3
        L35:
            int r0 = r11.hashCode()
            switch(r0) {
                case -1253268040: goto Ld0;
                case -1249539618: goto Ldc;
                case -345662878: goto Le8;
                case -179041723: goto Lf4;
                default: goto L3c;
            }
        L3c:
            java.lang.String r5 = ""
        L3e:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.EcomSearchAdCardBcmSupport.LIZ()
            r6 = 0
            if (r0 == 0) goto L77
            com.bytedance.android.bcm.api.model.BcmParams r4 = new com.bytedance.android.bcm.api.model.BcmParams
            r4.<init>()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r9)
            java.lang.String r3 = "search_id"
            if (r0 == 0) goto Lce
            org.json.JSONObject r0 = r0.getLogExtraJSONObject()
            if (r0 == 0) goto Lce
            java.lang.Object r0 = r0.opt(r3)
        L5c:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r4.put(r3, r0)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r9)
            if (r0 == 0) goto L6d
            java.lang.Long r6 = r0.getCreativeId()
        L6d:
            java.lang.String r3 = java.lang.String.valueOf(r6)
            java.lang.String r0 = "search_result_id"
            r4.put(r0, r3)
            r6 = r4
        L77:
            int r0 = r5.length()
            if (r0 == 0) goto L99
            com.bytedance.android.btm.api.BtmSDK r4 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            android.widget.LinearLayout r0 = r7.e
            com.bytedance.android.btm.api.model.PageFinder r3 = com.bytedance.android.btm.api.model.PageFinder.via(r0)
            java.lang.String r0 = "via(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.String r4 = r4.createJumpSourceBtmToken(r5, r3, r6)
            com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService r3 = com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService.LIZ()
            X.0qRr r0 = r1.LIZJ
            java.lang.String r0 = r0.LIZ
            r3.LJIILLIIL(r0, r4, r9, r1)
        L99:
            r2.LJIIJJI(r8, r1, r9)
            java.lang.String r0 = "click"
            X.C1678590tfq.LIZIZ(r9, r0)
        La1:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r2 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r9)
            if (r2 == 0) goto Lcd
            int r0 = r2.getLocalAssetType()
            if (r0 <= 0) goto Lbb
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r12)
            if (r0 == 0) goto Lbb
            X.0XyG r0 = new X.0XyG
            r0.<init>(r12)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
        Lbb:
            java.lang.Long r0 = r2.getCreativeId()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r2.getLogExtra()
            X.C0YUT.LIZ(r1, r11, r0)
            X.C875460YFx.LIZ(r2)
        Lcd:
            return
        Lce:
            r0 = r6
            goto L5c
        Ld0:
            java.lang.String r0 = "bg_photo"
            boolean r0 = r11.equals(r0)
            if (r0 == 0) goto L3c
            java.lang.String r5 = "c310721.d607539"
            goto L3e
        Ldc:
            java.lang.String r0 = "bg_title"
            boolean r0 = r11.equals(r0)
            if (r0 == 0) goto L3c
            java.lang.String r5 = "c310721.d308659"
            goto L3e
        Le8:
            java.lang.String r0 = "bg_more_button"
            boolean r0 = r11.equals(r0)
            if (r0 == 0) goto L3c
            java.lang.String r5 = "c310721.d628906"
            goto L3e
        Lf4:
            java.lang.String r0 = "bg_name"
            boolean r0 = r11.equals(r0)
            if (r0 == 0) goto L3c
            java.lang.String r5 = "c310721.d217018"
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C879260YUn.LJI(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, java.lang.String, java.lang.String):void");
    }
}

package X;

import Y.AObjectS144S0100000_4;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.PaymentUnPaid2BuyOptExperimentV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntFeedItemType;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09J4, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09J4 extends C09J5 {
    public final C1689230tx0 e;

    @Override // X.C09J5
    public final void U() {
        W();
        T(this.b.e, new AObjectS144S0100000_4(this, 201));
        T(this.e.p, new AObjectS144S0100000_4(this, 202));
    }

    public final DuxTextView V() {
        return (DuxTextView) getQuery().find(R.id.n6z).viewNullable();
    }

    public final void W() {
        Integer numValueOf;
        int i;
        EntItemStruct entItemStruct;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        C09K8 c09k8;
        EntItemStruct entItemStruct2;
        Aweme aweme2;
        C09K8 c09k82;
        EntItemStruct entItemStruct3;
        Aweme aweme3;
        EntItemStruct entItemStruct4;
        Aweme aweme4;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct;
        EntItemStruct entItemStruct5;
        Aweme aweme5;
        LVideoBriefStruct lVideoBriefStruct3;
        EpisodeInfoStructNew episodeInfoStructNew2;
        EntItemStruct entItemStruct6;
        Aweme aweme6;
        LVideoBriefStruct lVideoBriefStruct4;
        AlbumInfoStruct albumInfoStruct2;
        EntItemStruct entItemStruct7;
        Aweme aweme7;
        LVideoBriefStruct lVideoBriefStruct5;
        Integer numValueOf2;
        Integer numValueOf3;
        EntItemStruct entItemStruct8;
        EntBannerItemType entBannerItemTypeLIZJ;
        EntItemStruct entItemStruct9;
        EntBannerItemType entBannerItemTypeLIZJ2;
        EntItemStruct entItemStruct10;
        EntBannerItemType entBannerItemTypeLIZJ3;
        Integer numValueOf4 = Integer.valueOf(EntFeedItemType.LONG_VIDEO.getValue());
        C09K8 c09k83 = this.c;
        EpisodeInfoStructNew episodeInfoStructNew3 = null;
        if (c09k83 != null && (entItemStruct10 = c09k83.a) != null && (entBannerItemTypeLIZJ3 = C09IL.LIZJ(entItemStruct10)) != null) {
            numValueOf = Integer.valueOf(entBannerItemTypeLIZJ3.getValue());
        } else {
            numValueOf = null;
        }
        if (!numValueOf4.equals(numValueOf)) {
            Integer numValueOf5 = Integer.valueOf(EntFeedItemType.APPOINT.getValue());
            C09K8 c09k84 = this.c;
            if (c09k84 != null && (entItemStruct9 = c09k84.a) != null && (entBannerItemTypeLIZJ2 = C09IL.LIZJ(entItemStruct9)) != null) {
                numValueOf2 = Integer.valueOf(entBannerItemTypeLIZJ2.getValue());
            } else {
                numValueOf2 = null;
            }
            if (!numValueOf5.equals(numValueOf2)) {
                Integer numValueOf6 = Integer.valueOf(EntFeedItemType.SERIES.getValue());
                C09K8 c09k85 = this.c;
                if (c09k85 != null && (entItemStruct8 = c09k85.a) != null && (entBannerItemTypeLIZJ = C09IL.LIZJ(entItemStruct8)) != null) {
                    numValueOf3 = Integer.valueOf(entBannerItemTypeLIZJ.getValue());
                } else {
                    numValueOf3 = null;
                }
                if (!numValueOf6.equals(numValueOf3)) {
                    DuxTextView duxTextViewV = V();
                    if (duxTextViewV != null) {
                        ViewExtensionsKt.makeGone(duxTextViewV);
                        return;
                    }
                    return;
                }
            }
        }
        DuxTextView duxTextViewV2 = V();
        C09K8 c09k86 = this.c;
        if (c09k86 != null && (entItemStruct7 = c09k86.a) != null && (aweme7 = entItemStruct7.getAweme()) != null && (lVideoBriefStruct5 = aweme7.lvideoBrief) != null) {
            episodeInfoStructNew3 = lVideoBriefStruct5.episodeInfo;
        }
        C23613096y.LIZLLL(duxTextViewV2, episodeInfoStructNew3);
        C09K8 c09k87 = this.c;
        if (c09k87 != null && (entItemStruct6 = c09k87.a) != null && (aweme6 = entItemStruct6.getAweme()) != null && (lVideoBriefStruct4 = aweme6.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct4.albumInfo) != null) {
            i = albumInfoStruct2.labelV2;
        } else {
            C09K8 c09k88 = this.c;
            if (c09k88 != null && (entItemStruct = c09k88.a) != null && (aweme = entItemStruct.getAweme()) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                i = episodeInfoStructNew.cornerMarkV2;
            } else {
                i = 0;
            }
        }
        if (i == 0 && (c09k82 = this.c) != null && (entItemStruct3 = c09k82.a) != null && (aweme3 = entItemStruct3.getAweme()) != null && C1693080u3D.LJIIJ(aweme3)) {
            C09K8 c09k89 = this.c;
            if (c09k89 != null && (entItemStruct5 = c09k89.a) != null && (aweme5 = entItemStruct5.getAweme()) != null && (lVideoBriefStruct3 = aweme5.lvideoBrief) != null && (episodeInfoStructNew2 = lVideoBriefStruct3.episodeInfo) != null) {
                i = episodeInfoStructNew2.cornerMarkV2;
            } else {
                C09K8 c09k810 = this.c;
                if (c09k810 != null && (entItemStruct4 = c09k810.a) != null && (aweme4 = entItemStruct4.getAweme()) != null && (lVideoBriefStruct2 = aweme4.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct2.albumInfo) != null) {
                    i = albumInfoStruct.labelV2;
                } else {
                    i = 0;
                }
            }
        }
        Context context = getQContext().context();
        Aweme aweme8 = this.d;
        DuxTextView duxTextViewV3 = V();
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1693080u3D.LJIIIZ(aweme8)) {
            if (duxTextViewV3 != null) {
                duxTextViewV3.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0843fd));
                duxTextViewV3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                duxTextViewV3.setText(context.getString(R.string.__res_0x7f11561a));
                ViewExtensionsKt.LJIIIIZZ(duxTextViewV3);
            }
        } else if (!C23613096y.LJFF(aweme8) && !C1693080u3D.LJIIIZ(aweme8) && C1697760uAl.LIZIZ.LJIIL(aweme8)) {
            if (PaymentUnPaid2BuyOptExperimentV2.LIZ()) {
                if (duxTextViewV3 != null) {
                    ViewExtensionsKt.makeGone(duxTextViewV3);
                }
            } else if (duxTextViewV3 != null) {
                duxTextViewV3.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f084400));
                duxTextViewV3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#714A1C"));
                duxTextViewV3.setText(context.getString(R.string.__res_0x7f11561c));
                ViewExtensionsKt.LJIIIIZZ(duxTextViewV3);
            }
        } else if (C1697760uAl.LIZIZ.LJIIL(aweme8) && C23613096y.LJFF(aweme8)) {
            if (duxTextViewV3 != null) {
                duxTextViewV3.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0843fc));
                duxTextViewV3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                duxTextViewV3.setText(context.getString(R.string.__res_0x7f11561b));
                ViewExtensionsKt.LJIIIIZZ(duxTextViewV3);
            }
        } else if (1 <= i && i < 9) {
            if (duxTextViewV3 != null) {
                ViewExtensionsKt.LJIIIIZZ(duxTextViewV3);
            }
        } else if (duxTextViewV3 != null) {
            ViewExtensionsKt.makeGone(duxTextViewV3);
        }
        DuxTextView duxTextViewV4 = V();
        if (duxTextViewV4 == null || duxTextViewV4.getVisibility() != 8 || (c09k8 = this.c) == null || (entItemStruct2 = c09k8.a) == null || (aweme2 = entItemStruct2.getAweme()) == null || !C1693080u3D.LJIIJ(aweme2) || !Intrinsics.areEqual(this.e.p.getValue(), Boolean.TRUE)) {
            return;
        }
        C23613096y.LIZJ(8, V(), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C09J4(LVTPlayerViewModel playerVM, C1689230tx0 bannerVM) {
        super(playerVM);
        Intrinsics.checkNotNullParameter(playerVM, "playerVM");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        this.e = bannerVM;
    }
}

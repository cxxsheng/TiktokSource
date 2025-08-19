package X;

import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.detail_page_panel.preload.SingleColumnFeedPreloadOptAB;
import com.ss.android.ugc.aweme.feed.mensa.config.JxTailLayoutOpt;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaFunctionType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.relatedvideo.RelatedVideoSmartClientModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.19SE, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19SE extends C19TB {
    public static final C19SE LIZ = new C19SE();

    @Override // X.C19TB
    public final void LJIIJ(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        LJIIJJI(mContext);
    }

    @Override // X.C19TB
    public final void LIZLLL(final MensaContext mContext) {
        final ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ScrollMentionTextView scrollMentionTextView = C19RT.LJFF(mContext).LIZ;
        if (scrollMentionTextView == null || (viewGroup = C19RT.LJFF(mContext).LJIIJ) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(scrollMentionTextView, new Runnable() { // from class: X.19So
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19SE c19se = C19SE.LIZ;
                ViewGroup viewGroup2 = viewGroup;
                MensaContext mensaContext = mContext;
                c19se.getClass();
                C19SE.LJIILJJIL(viewGroup2, mensaContext, false);
            }
        });
    }

    @Override // X.C19TB
    public final void LJI(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ViewGroup viewGroup = C19RT.LJFF(mContext).LJIIJ;
        if (viewGroup == null) {
            return;
        }
        LJIILJJIL(viewGroup, mContext, false);
    }

    @Override // X.C19TB
    public final void LJII(MensaContext mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        ViewGroup viewGroup = C19RT.LJFF(mContext).LJIIJ;
        if (viewGroup == null) {
            return;
        }
        LJIILJJIL(viewGroup, mContext, true);
    }

    @Override // X.C19TB
    public final void LJIIJJI(final MensaContext mContext) {
        final ViewGroup viewGroup;
        final ViewGroup viewGroup2;
        int iRoundToInt;
        String eventType;
        C1025120cfr c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        VideoItemParams videoItemParams;
        Aweme aweme;
        RelatedVideoSmartClientModel relatedVideoSmartClientModel;
        ScrollMentionTextView scrollMentionTextView;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        final TextView textView = C19RT.LJFF(mContext).LIZJ;
        if (textView == null || (viewGroup = C19RT.LJFF(mContext).LIZLLL) == null || (viewGroup2 = C19RT.LJFF(mContext).LJIIJJI) == null) {
            return;
        }
        if (!mContext.getMParams().LJJI) {
            TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.0UZH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup2.setVisibility(8);
                }
            });
        } else {
            if (JxTailLayoutOpt.LIZ()) {
                viewGroup2.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                if (mContext.getMParams().LJIJJLI) {
                    LayoutParamExtensionsKt.setLayoutMarginLeft(viewGroup2, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    LayoutParamExtensionsKt.setLayoutMarginLeft(viewGroup2, 0);
                }
            } else {
                if (mContext.getMParams().LJIJJLI) {
                    iRoundToInt = 0;
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                viewGroup2.setPadding(iRoundToInt, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                if (mContext.getMParams().LJIJJLI) {
                    LayoutParamExtensionsKt.setLayoutMarginLeft(viewGroup2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    LayoutParamExtensionsKt.setLayoutMarginLeft(viewGroup2, 0);
                }
            }
            TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.0UZI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    viewGroup2.setVisibility(0);
                }
            });
        }
        if (!mContext.getMParams().LJIJJLI) {
            TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.07lv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    textView.setVisibility(8);
                    viewGroup.setVisibility(8);
                }
            });
        } else if (!Intrinsics.areEqual(C19RT.LJ(mContext), "related_video_page") || mContext.getMParams().LJIJ > mContext.getMParams().LJIJI) {
            if (C1975307hk.LIZ() && (videoItemParams = mContext.getMParams().LIZJ) != null && (aweme = videoItemParams.getAweme()) != null && (relatedVideoSmartClientModel = aweme.mRelatedVideoSmartClientModel) != null) {
                relatedVideoSmartClientModel.LJFF();
            }
            VideoItemParams videoItemParams2 = mContext.getMParams().LIZJ;
            if (videoItemParams2 != null) {
                eventType = videoItemParams2.getEventType();
            } else {
                eventType = null;
            }
            if (SingleColumnFeedPreloadOptAB.LIZ(eventType)) {
                VideoItemParams videoItemParams3 = mContext.getMParams().LIZJ;
                if (videoItemParams3 != null) {
                    c1025120cfr = videoItemParams3.feedItemFragment;
                } else {
                    c1025120cfr = null;
                }
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1025120cfr, null, true);
                if (viewModelProviderLIZ != null && (feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class)) != null && (qLiveData = feedItemFragmentVM.V) != null) {
                    qLiveData.setValue(Boolean.TRUE);
                }
            }
            textView.setVisibility(0);
            viewGroup.setVisibility(0);
            C20224513y4.LIZ(MensaFunctionType.MORE, mContext.getMParams().LJJJIL);
        }
        final ViewGroup viewGroup3 = C19RT.LJFF(mContext).LJIIJ;
        if (viewGroup3 != null && (scrollMentionTextView = C19RT.LJFF(mContext).LIZ) != null) {
            TimonTransmit.android_view_View_post(scrollMentionTextView, new Runnable() { // from class: X.19Sp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C19SE c19se = C19SE.LIZ;
                    ViewGroup viewGroup4 = viewGroup3;
                    MensaContext mensaContext = mContext;
                    c19se.getClass();
                    C19SE.LJIILJJIL(viewGroup4, mensaContext, false);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILJJIL(final android.view.ViewGroup r13, com.ss.android.ugc.aweme.feed.mensa.model.MensaContext r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19SE.LJIILJJIL(android.view.ViewGroup, com.ss.android.ugc.aweme.feed.mensa.model.MensaContext, boolean):void");
    }
}

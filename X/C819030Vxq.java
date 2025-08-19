package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.desc.config.DescExpandWidthManager;
import com.ss.android.ugc.aweme.feed.desc.ui.FeedDescFrameLayout;
import com.ss.android.ugc.aweme.feed.experiment.FeedDescExpandRangeExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FeedDescExpandWidthExp;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.utils.DescWidthChangeType;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS111S0201000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Vxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819030Vxq {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Code restructure failed: missing block: B:35:0x009b, code lost:
    
        if (r2 != false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.mensa.utils.DescWidthChangeType LIZIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r6) {
        /*
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            boolean r0 = X.C21621719cq.LJIILLIIL(r0)
            if (r0 == 0) goto Ld
            com.ss.android.ugc.aweme.feed.mensa.utils.DescWidthChangeType r0 = com.ss.android.ugc.aweme.feed.mensa.utils.DescWidthChangeType.NEW_STORY
            return r0
        Ld:
            java.lang.String r0 = com.ss.android.ugc.aweme.feed.desc.config.DescExpandWidthManager.LIZ
            X.0cfr r0 = r6.feedItemFragment
            r4 = 0
            if (r0 == 0) goto Lab
            androidx.fragment.app.FragmentActivity r1 = r0.getActivity()
        L18:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.getAweme()
            if (r0 == 0) goto La8
            java.lang.String r6 = r0.getAid()
        L22:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.desc.config.DescExpandWidthManager.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L9d
            if (r1 == 0) goto La6
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = X.C2002107m4.al1(r1)
        L36:
            java.lang.String r0 = com.ss.android.ugc.aweme.feed.desc.config.DescExpandWidthManager.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 != 0) goto L9d
            java.lang.String r0 = com.ss.android.ugc.aweme.feed.desc.config.DescExpandWidthManager.LIZ
            if (r0 != 0) goto Lae
            if (r5 == 0) goto La4
            java.lang.String r0 = r5.getAid()
        L48:
            com.ss.android.ugc.aweme.feed.desc.config.DescExpandWidthManager.LIZ = r0
            if (r5 == 0) goto La2
            java.lang.String r0 = r5.getAid()
        L50:
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            com.ss.android.ugc.aweme.mute.api.MuteModeService r0 = com.ss.android.ugc.aweme.mute.api.MuteModeService.LIZIZ
            boolean r2 = r0.LIZIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canChangeWidth: currentAwemeAid "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " name "
            r1.append(r0)
            if (r5 == 0) goto La0
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.getAuthor()
            if (r0 == 0) goto La0
            java.lang.String r0 = r0.getNickname()
        L77:
            r1.append(r0)
            java.lang.String r0 = " callBackAweme "
            r1.append(r0)
            if (r5 == 0) goto L85
            java.lang.String r4 = r5.getAid()
        L85:
            r1.append(r4)
            java.lang.String r0 = " isGlobalMute "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "logDescMargin"
            com.ss.android.agilelogger.ALog.d(r0, r1)
            if (r3 == 0) goto Lae
            if (r2 == 0) goto Lae
        L9d:
            com.ss.android.ugc.aweme.feed.mensa.utils.DescWidthChangeType r0 = com.ss.android.ugc.aweme.feed.mensa.utils.DescWidthChangeType.DEFAULT
            return r0
        La0:
            r0 = r4
            goto L77
        La2:
            r0 = r4
            goto L50
        La4:
            r0 = r4
            goto L48
        La6:
            r5 = r4
            goto L36
        La8:
            r6 = r4
            goto L22
        Lab:
            r1 = r4
            goto L18
        Lae:
            com.ss.android.ugc.aweme.feed.mensa.utils.DescWidthChangeType r0 = com.ss.android.ugc.aweme.feed.mensa.utils.DescWidthChangeType.EXPAND
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C819030Vxq.LIZIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams):com.ss.android.ugc.aweme.feed.mensa.utils.DescWidthChangeType");
    }

    public static int LIZJ(VideoItemParams videoItemParams, DescWidthChangeType descWidthChangeType) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        boolean z = FeedDescExpandRangeExperiment.LIZIZ;
        if ((!z && !FeedDescExpandRangeExperiment.LIZJ) || descWidthChangeType == null) {
            descWidthChangeType = LIZIZ(videoItemParams);
        }
        int i = C0ULQ.LIZ[descWidthChangeType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 103, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    throw new NoWhenBranchMatchedException();
                }
                String str = DescExpandWidthManager.LIZ;
                int iIntValue = 93;
                if (FeedDescExpandWidthExp.LIZIZ) {
                    iIntValue = 93 - ((Number) FeedDescExpandWidthExp.LIZ.getValue()).intValue();
                } else if (z) {
                    iIntValue = 69;
                } else if (FeedDescExpandRangeExperiment.LIZJ) {
                    iIntValue = 61;
                }
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static void LIZ(FeedDescFrameLayout rootContainer, VideoItemParams videoItemParams, MensaContext mensaContext, Function0 reRenderRef) {
        int marginEnd;
        int marginEnd2;
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(mensaContext, "mensaContext");
        Intrinsics.checkNotNullParameter(reRenderRef, "reRenderRef");
        DescWidthChangeType descWidthChangeTypeLIZIZ = LIZIZ(videoItemParams);
        int iLIZJ = LIZJ(videoItemParams, descWidthChangeTypeLIZIZ);
        ViewGroup.LayoutParams layoutParams = rootContainer.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginEnd = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams);
        } else {
            marginEnd = 0;
        }
        if (iLIZJ <= 0 && descWidthChangeTypeLIZIZ == DescWidthChangeType.EXPAND) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mensa error newMargin currentMargin ");
            sb.append(marginEnd);
            sb.append(" targetMargin ");
            sb.append(iLIZJ);
            C1241470iIo.LIZ(mensaContext, 4, "logDescMargin", StringBuilderCache.release(sb), false);
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = rootContainer.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginEnd2 = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams2);
        } else {
            marginEnd2 = 0;
        }
        if (marginEnd2 != iLIZJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mensa changeDescRightMargin cause by ");
            sb2.append(descWidthChangeTypeLIZIZ.name());
            sb2.append(": currentMargin ");
            sb2.append(marginEnd);
            sb2.append(" targetMargin ");
            sb2.append(iLIZJ);
            sb2.append(", isRender: ");
            sb2.append(mensaContext.isRendering());
            C1241470iIo.LIZ(mensaContext, 4, "logDescMargin", StringBuilderCache.release(sb2), false);
            mensaContext.runOnUi(new ALambdaS111S0201000_19((View) rootContainer, (View) iLIZJ, (int) reRenderRef, (Function0<Unit>) 6));
        }
    }
}

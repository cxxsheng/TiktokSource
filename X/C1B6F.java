package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.image.experiment.ABMLFirstFeedCacheCustomCache;
import com.ss.android.ugc.aweme.image.experiment.ABMLVideoImageCustomCache;
import com.ss.android.ugc.aweme.ml.video.ab.MLChannelCoverCommonOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCacheCategoryOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCoverImageHeicOpt;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.SRExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B6F, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B6F {
    public static final void LIZ(final LightenImageRequestBuilder lightenImageRequestBuilder, final View view, final View view2, final Map extra, final Aweme aweme, String str, final Function0 conditionFunc, final Function0 function0, final Function0 function02, final Function0 function03, final Integer num) {
        String aid;
        boolean z;
        Bitmap.Config config;
        final boolean z2;
        String aid2;
        String str2 = str;
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(conditionFunc, "conditionFunc");
        if (str2 == null) {
            str2 = "ml_video_channel";
        }
        lightenImageRequestBuilder.callerId(str2);
        if (((Boolean) SRExperiment.LIZ.getValue()).booleanValue()) {
            lightenImageRequestBuilder.LJJIII = new C1664810tJc(32768);
        }
        Set<String> set = C1B0L.LIZ;
        String str3 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        final boolean zLIZ = C1B0L.LIZ(aid);
        if (aweme != null && (aid2 = aweme.getAid()) != null) {
            str3 = aid2;
        }
        boolean zContains = C1B0L.LIZLLL.contains(str3);
        if (MLChannelCacheCategoryOpt.LIZ().LJFF() && MLChannelCacheCategoryOpt.LIZ().LJII() && MLChannelCacheCategoryOpt.LIZ().LJIL() == 4) {
            z = true;
        } else {
            z = false;
        }
        if (((C1893890zH6) ABMLFirstFeedCacheCustomCache.LIZIZ.getValue()).LJ() && (zLIZ || (z && zContains))) {
            lightenImageRequestBuilder.LJJIJ = CacheChoice.CUSTOM;
            lightenImageRequestBuilder.LJJJJI = "ml_first_feed_cache";
        } else if (((C1893940zHB) ABMLVideoImageCustomCache.LIZIZ.getValue()).LIZIZ()) {
            lightenImageRequestBuilder.LJJIJ = CacheChoice.CUSTOM;
            lightenImageRequestBuilder.LJJJJI = "ml_video_image_cache";
        }
        if (((C18FG) MLChannelCoverCommonOpt.LIZIZ.getValue()).LIZ()) {
            config = Bitmap.Config.ARGB_8888;
        } else {
            config = Bitmap.Config.RGB_565;
        }
        lightenImageRequestBuilder.bitmapConfig(config);
        if (((C20299514Og) MLChannelCoverImageHeicOpt.LIZIZ.getValue()).LIZ()) {
            lightenImageRequestBuilder.LJII = true;
            lightenImageRequestBuilder.LJIIIIZZ = true;
        }
        if (MLChannelPerfOpt1.LIZ().LIZJ() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        lightenImageRequestBuilder.display(new C1B6G(view, aweme, view2, function0, zLIZ, lightenImageRequestBuilder, conditionFunc, extra, num, function02, function03, z2) { // from class: X.1B6E
            public long LJ;
            public final /* synthetic */ Aweme LJFF;
            public final /* synthetic */ View LJI;
            public final /* synthetic */ Function0<Unit> LJII;
            public final /* synthetic */ boolean LJIIIIZZ;
            public final /* synthetic */ Function0<Boolean> LJIIIZ;
            public final /* synthetic */ Map<String, Object> LJIIJ;
            public final /* synthetic */ Integer LJIIJJI;
            public final /* synthetic */ Function0<Unit> LJIIL;
            public final /* synthetic */ Function0<Unit> LJIILIIL;

            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageFailed(Uri uri, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
            }

            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onRelease(Uri uri) {
            }

            /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
            @Override // X.C1B6G, com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view3) {
                String aid3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Lazy lazy = FirstScreenCoverDisplayManager.LIZ;
                FirstScreenCoverDisplayManager.LJI(this.LJFF, false);
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    super.onStart(uri, view3);
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                View view4 = this.LJI;
                if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.c5d)) != null) {
                    ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }
                this.LJ = System.currentTimeMillis();
                C10CT.LIZIZ.LIZ(this.LJFF, "homepage_mediumvideo");
                if (!PageMonitor.LJJLIL) {
                    Set<String> set2 = C1B0L.LIZ;
                    Aweme aweme2 = this.LJFF;
                    if (aweme2 == null || (aid3 = aweme2.getAid()) == null) {
                        aid3 = "";
                    }
                    Set<String> set3 = C1B0L.LIZIZ;
                    if (set3.size() < ((C1893890zH6) ABMLFirstFeedCacheCustomCache.LIZIZ.getValue()).LIZ()) {
                        if (PageMonitor.LJJLIIIJLJLI == -1) {
                            PageMonitor.LJJLIIIJLJLI = System.currentTimeMillis();
                        }
                        set3.add(aid3);
                    }
                }
                Function0<Unit> function04 = this.LJII;
                if (function04 != null) {
                    function04.invoke();
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view3, Throwable th) {
                String message;
                String str4;
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LJ;
                if (!this.LJIIIZ.invoke().booleanValue()) {
                    return;
                }
                Lazy lazy = FirstScreenCoverDisplayManager.LIZ;
                FirstScreenCoverDisplayManager.LJFF(this.LJFF, uri, jCurrentTimeMillis);
                C10CT c10ct = C10CT.LIZIZ;
                Aweme aweme2 = this.LJFF;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                c10ct.onCoverEvent(aweme2, uri, null, null, -1, false, message);
                if (this.LJIIIIZZ) {
                    str4 = ProfileManager.VERSION;
                } else {
                    str4 = "0";
                }
                C2203141B4j.LIZLLL(this.LJFF, uri, false, null, null, jCurrentTimeMillis, -1, -1L, 0.0f, 0.0f, th, str4, -1L, this.LJIIJ, null, 16384);
                Function0<Unit> function04 = this.LJIILIIL;
                if (function04 != null) {
                    function04.invoke();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:64:0x0172  */
            @Override // X.C1B6G, com.bytedance.lighten.core.listener.ImageDisplayListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onComplete(android.net.Uri r31, android.view.View r32, com.bytedance.lighten.core.ImageInfo r33, android.graphics.drawable.Animatable r34) {
                /*
                    Method dump skipped, instructions count: 384
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1B6E.onComplete(android.net.Uri, android.view.View, com.bytedance.lighten.core.ImageInfo, android.graphics.drawable.Animatable):void");
            }

            {
                this.LJFF = aweme;
                this.LJI = view2;
                this.LJII = function0;
                this.LJIIIIZZ = zLIZ;
                this.LJIIIZ = conditionFunc;
                this.LJIIJ = extra;
                this.LJIIJJI = num;
                this.LJIIL = function02;
                this.LJIILIIL = function03;
            }
        });
    }
}

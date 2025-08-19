package Y;

import X.C03O0;
import X.C1003703pQ;
import X.C1037403ur;
import X.C1107600eot;
import android.animation.ValueAnimator;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarSignalComponent;
import com.ss.android.ugc.aweme.legoImp.task.RheaTraceUploadTask;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWords;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class ACallableS101S0200000_1 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS101S0200000_1 aCallableS101S0200000_1) {
        SearchLongBarComponent searchLongBarComponent = (SearchLongBarComponent) aCallableS101S0200000_1.l0;
        searchLongBarComponent.LJL(new ALambdaS474S0200000_1((List) aCallableS101S0200000_1.l1, (List<? extends Aweme>) searchLongBarComponent, (SearchLongBarComponent) 22));
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS101S0200000_1 aCallableS101S0200000_1) {
        ViewGroup.LayoutParams layoutParams = ((RelativeLayout) aCallableS101S0200000_1.l0).getLayoutParams();
        Object animatedValue = ((ValueAnimator) aCallableS101S0200000_1.l1).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        layoutParams.height = (int) ((Float) animatedValue).floatValue();
        ((RelativeLayout) aCallableS101S0200000_1.l0).requestLayout();
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS101S0200000_1 aCallableS101S0200000_1) {
        try {
            RheaTraceUploadTask rheaTraceUploadTask = (RheaTraceUploadTask) aCallableS101S0200000_1.l0;
            File file = (File) aCallableS101S0200000_1.l1;
            rheaTraceUploadTask.getClass();
            RheaTraceUploadTask.LIZJ(file, "_fake_trace");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.RheaTraceUploadTask$uploadFakeTrace$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS101S0200000_1 aCallableS101S0200000_1) {
        try {
            RheaTraceUploadTask rheaTraceUploadTask = (RheaTraceUploadTask) aCallableS101S0200000_1.l0;
            File file = (File) aCallableS101S0200000_1.l1;
            rheaTraceUploadTask.getClass();
            RheaTraceUploadTask.LIZJ(file, "_atrace");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.RheaTraceUploadTask$uploadATrace$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS101S0200000_1 aCallableS101S0200000_1) {
        List<SuggestWord> list;
        JSONObject jSONObjectOptJSONObject;
        List list2 = (List) aCallableS101S0200000_1.l0;
        SearchLongBarSignalComponent searchLongBarSignalComponent = (SearchLongBarSignalComponent) aCallableS101S0200000_1.l1;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            SuggestWords suggestWords = ((Aweme) it.next()).getSuggestWords();
            if (suggestWords != null && (list = suggestWords.suggestWords) != null) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    SuggestWord suggestWord = (SuggestWord) obj;
                    if (Intrinsics.areEqual(suggestWord.scene, "feed_search_box")) {
                        Intrinsics.checkNotNull(suggestWord);
                        searchLongBarSignalComponent.getClass();
                        try {
                            String str = suggestWord.extraInfo;
                            if (str != null && (jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("crowd")) != null) {
                                C03O0.LIZIZ(SearchLongBarSignalComponent.LJJZ(jSONObjectOptJSONObject));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.sea.lon9.com3.sea266", "gsig1fsug1wo", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    i = i2;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS101S0200000_1 aCallableS101S0200000_1) {
        C1003703pQ c1003703pQ = (C1003703pQ) aCallableS101S0200000_1.l0;
        Context context = (Context) aCallableS101S0200000_1.l1;
        synchronized (C1003703pQ.class) {
            if (!c1003703pQ.LIZJ) {
                SoundPool soundPoolBuild = new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(3).build()).build();
                c1003703pQ.LIZ = soundPoolBuild;
                if (soundPoolBuild != null) {
                    try {
                        c1003703pQ.LIZIZ = soundPoolBuild.load(context, R.raw.coin_fly_to_count, 1);
                        c1003703pQ.LIZJ = true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ali1.nod2.NodeAnimationAudioPlayer$initSoundPool$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SoundPool load music failed.message: ");
                        sb.append(e.getMessage());
                        sb.append(' ');
                        campaignLogger.d("NodeAnimationAudioPlayer", StringBuilderCache.release(sb));
                    }
                } else {
                    c1003703pQ.LIZJ = true;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS101S0200000_1 aCallableS101S0200000_1) {
        String strLJIJ;
        C1107600eot c1107600eot = (C1107600eot) aCallableS101S0200000_1.l0;
        if (c1107600eot != null) {
            strLJIJ = c1107600eot.LJIJ();
        } else {
            strLJIJ = null;
        }
        if (!Intrinsics.areEqual(strLJIJ, "pendant") && C1037403ur.LIZ() != null) {
            CoinPendantManager coinPendantManager = (CoinPendantManager) aCallableS101S0200000_1.l1;
            CampaignLogger.INSTANCE.i("CoinPendantManager", "clear hide coin by coin speed experiment");
            coinPendantManager.w = true;
            coinPendantManager.LJJIII();
        }
        C1107600eot c1107600eot2 = (C1107600eot) aCallableS101S0200000_1.l0;
        if (c1107600eot2 == null || !c1107600eot2.LJJIIZ) {
            C1037403ur.LIZJ(c1107600eot2);
            CoinPendantConf coinPendantConf = CrowdIncentiveService.LIZ;
            if (CrowdIncentiveService.LJ) {
                CampaignLogger.INSTANCE.i("CoinPendantManager", "crowd incentive exit");
                ((CoinPendantManager) aCallableS101S0200000_1.l1).x = true;
                ((CoinPendantManager) aCallableS101S0200000_1.l1).LJJIII();
            } else {
                CrowdIncentiveService.LJI();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$5(Y.ACallableS101S0200000_1 r7) {
        /*
            java.lang.Object r6 = r7.l0
            X.04CX r6 = (X.C04CX) r6
            java.lang.Object r1 = r7.l1
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r1 = (com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf) r1
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterLottie r0 = r1.getCenterLottie()
            r7 = 0
            if (r0 == 0) goto L58
            java.lang.String r4 = r0.getZipUrl()
        L13:
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterLottie r0 = r1.getCenterLottie()
            if (r0 == 0) goto L1d
            java.lang.String r7 = r0.getZipMd5()
        L1d:
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r1 = "preloadAnimation zipUrl:"
            java.lang.String r0 = " zipMd5:"
            java.lang.String r0 = O.O.C(r1, r4, r0, r7)
            java.lang.String r5 = "NetAnimationHandler"
            r2.i(r5, r0)
            boolean r0 = X.C1020003s3.LIZIZ(r4)
            if (r0 != 0) goto L9c
            boolean r0 = X.C1020003s3.LIZIZ(r7)
            if (r0 != 0) goto L9c
            kotlin.Lazy r0 = r6.LJIIIZ
            java.lang.Object r0 = r0.getValue()
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r1 = r0.get(r4)
            java.io.File r1 = (java.io.File) r1
            kotlin.Lazy r0 = r6.LJIIJ
            java.lang.Object r0 = r0.getValue()
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r3 = r0.get(r4)
            java.io.File r3 = (java.io.File) r3
            r2 = 1
            if (r1 == 0) goto L61
            goto L5a
        L58:
            r4 = r7
            goto L13
        L5a:
            boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> La2
            if (r0 != r2) goto L61
            goto L63
        L61:
            r0 = 0
            goto L64
        L63:
            r0 = 1
        L64:
            java.lang.String r1 = ""
            if (r0 == 0) goto L92
            if (r3 == 0) goto L92
            boolean r0 = r3.exists()     // Catch: java.lang.Throwable -> La2
            if (r0 != r2) goto L92
            kotlin.Lazy r0 = r6.LJIIJJI     // Catch: java.lang.Throwable -> La2
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> La2
            java.util.HashMap r0 = (java.util.HashMap) r0     // Catch: java.lang.Throwable -> La2
            java.lang.Object r0 = r0.get(r4)     // Catch: java.lang.Throwable -> La2
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L88
            java.lang.Object r0 = r0.getFirst()     // Catch: java.lang.Throwable -> La2
            com.airbnb.lottie.ImageAssetDelegate r0 = (com.airbnb.lottie.ImageAssetDelegate) r0     // Catch: java.lang.Throwable -> La2
            if (r0 != 0) goto Lb5
        L88:
            if (r4 != 0) goto L8b
            r4 = r1
        L8b:
            if (r7 != 0) goto L8e
            r7 = r1
        L8e:
            r6.LIZLLL(r4, r7)     // Catch: java.lang.Throwable -> La2
            goto Lb5
        L92:
            if (r4 != 0) goto L95
            r4 = r1
        L95:
            if (r7 != 0) goto L98
            r7 = r1
        L98:
            r6.LIZLLL(r4, r7)     // Catch: java.lang.Throwable -> La2
            goto Lb5
        L9c:
            java.lang.String r0 = "preloadAnimation but value illegal"
            r2.e(r5, r0)
            goto Lb5
        La2:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.cam.coi.ali1.net23.net24"
            java.lang.String r2 = "predowaniz"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.campaign.log.CampaignLogger r1 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r0 = "preloadAnimation wrong "
            r1.e(r5, r0)
        Lb5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS101S0200000_1.call$5(Y.ACallableS101S0200000_1):java.lang.Object");
    }

    public ACallableS101S0200000_1(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}

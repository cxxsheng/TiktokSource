package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentAutoOpenSceneSetting;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u2u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692890u2u {
    public static final List<String> LJIIIZ;
    public static final List<String> LJIIJ;
    public static boolean LJIIJJI;
    public static int LJIIL;
    public static int LJIILIIL;
    public static String LJIILJJIL;
    public static String LJIILL;
    public static boolean LJIILLIIL;
    public static String LJIIZILJ;
    public static String LJIJ;
    public final InterfaceC1659530tB6 LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public Runnable LJ;
    public final Map<String, Boolean> LJFF;
    public final Map<String, Boolean> LJI;
    public final Map<String, Boolean> LJII;
    public final TransmitHandler LJIIIIZZ;

    static {
        Lazy lazy = FeedPaymentAutoOpenSceneSetting.LIZIZ;
        List<String> listListOf = (List) lazy.getValue();
        if (listListOf.isEmpty()) {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"playlet", "compilation_play", "others_homepage"});
        }
        LJIIIZ = listListOf;
        List<String> listListOf2 = (List) lazy.getValue();
        if (listListOf2.isEmpty()) {
            listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"playlet", "compilation_play", "others_homepage"});
        }
        LJIIJ = listListOf2;
    }

    public C1692890u2u(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.LIZ = feedContext;
        this.LIZIZ = "none_preview_auto";
        this.LIZJ = "preview_auto";
        this.LIZLLL = "trail_end";
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AutoOpenPayPageChecker_<init>_uiHandler");
        this.LJIIIIZZ = transmitHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final com.ss.android.ugc.aweme.feed.model.Aweme r31, android.app.Activity r32, com.ss.android.ugc.aweme.feed.param.FeedParam r33, final java.lang.String r34, final kotlin.jvm.functions.Function0 r35) {
        /*
            Method dump skipped, instructions count: 949
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1692890u2u.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme, android.app.Activity, com.ss.android.ugc.aweme.feed.param.FeedParam, java.lang.String, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x008f, code lost:
    
        if (kotlin.text.StringsKt__StringsKt.contains$default((java.lang.CharSequence) r11, (java.lang.CharSequence) "PinchDetailActivity", false, 2, (java.lang.Object) null) != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(final com.ss.android.ugc.aweme.feed.model.Aweme r19, final android.app.Activity r20, final com.ss.android.ugc.aweme.feed.param.FeedParam r21, boolean r22, final com.ss.android.ugc.aweme.payment.feedrefresh.preload.EntBillPreloadViewModel r23, com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockViewModel r24, final com.ss.android.ugc.aweme.feed.model.VideoItemParams r25, final kotlin.jvm.functions.Function0<kotlin.Unit> r26) {
        /*
            Method dump skipped, instructions count: 1427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1692890u2u.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, android.app.Activity, com.ss.android.ugc.aweme.feed.param.FeedParam, boolean, com.ss.android.ugc.aweme.payment.feedrefresh.preload.EntBillPreloadViewModel, com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockViewModel, com.ss.android.ugc.aweme.feed.model.VideoItemParams, kotlin.jvm.functions.Function0):boolean");
    }
}

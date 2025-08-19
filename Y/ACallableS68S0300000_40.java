package Y;

import X.C1257050ihw;
import X.C1281050jKe;
import X.C13FO;
import X.C13GW;
import X.C13GY;
import X.C13H0;
import X.C13H5;
import X.C14C9;
import X.C14CC;
import X.C14LT;
import X.C20063913Vq;
import X.C21621719cq;
import X.C2178221A6n;
import X.C427540Gir;
import X.C702002hr;
import X.C890590Ypy;
import X.C890640Yq3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.commercialize.ISearchRankService;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.CacheSetHandler;
import com.ss.android.ugc.aweme.rank.api.IRankDepend;
import com.ss.android.ugc.aweme.rank.impl.search.handler.SearchAsyncFetchAdRequestHandler;
import com.ss.android.ugc.aweme.rank.impl.search.handler.SearchFeedDataPrepareHandler;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import io.reactivex.internal.observers.LambdaObserver;
import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadFactory;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS314S0300000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ACallableS68S0300000_40 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            case 8:
                return call$8(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS68S0300000_40 aCallableS68S0300000_40) {
        ((CacheSetHandler) aCallableS68S0300000_40.l0).cacheDataIfNecessary((FollowFeedList) aCallableS68S0300000_40.l1, (FollowFeedModelV2) aCallableS68S0300000_40.l2);
        return null;
    }

    public static final Object call$7(ACallableS68S0300000_40 aCallableS68S0300000_40) {
        ((Function0) aCallableS68S0300000_40.l0).invoke();
        return Boolean.valueOf(((C14LT) aCallableS68S0300000_40.l1).d.remove((LambdaObserver) aCallableS68S0300000_40.l2));
    }

    public static final Object call$5(ACallableS68S0300000_40 aCallableS68S0300000_40) {
        ((SearchAsyncFetchAdRequestHandler) aCallableS68S0300000_40.l0).getClass();
        C13H5<C890590Ypy> searchAsyncFetchAdDepend = ((ISearchRankService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(ISearchRankService.class))).getSearchAsyncFetchAdDepend();
        String str = C890640Yq3.LIZ;
        if (str == null) {
            str = "";
        }
        searchAsyncFetchAdDepend.LIZIZ(str, new ALambdaS314S0300000_40((SearchAsyncFetchAdRequestHandler) aCallableS68S0300000_40.l0, (SearchAsyncFetchAdRequestHandler) aCallableS68S0300000_40.l2, (C13FO) aCallableS68S0300000_40.l1, (C13GW<C13H0>) 11), new ALambdaS924S0100000_40((C13GW) aCallableS68S0300000_40.l1, (C13GW<C13H0>) 211), new ALambdaS263S0300000_40((SearchAsyncFetchAdRequestHandler) aCallableS68S0300000_40.l0, (SearchAsyncFetchAdRequestHandler) aCallableS68S0300000_40.l2, (C13FO) aCallableS68S0300000_40.l1, (C13GW<C13H0>) 23));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$6(ACallableS68S0300000_40 aCallableS68S0300000_40) {
        List<C890590Ypy> listLJLLLL;
        int size;
        IRankDepend<C890590Ypy, double[]> iRankDepend = ((SearchFeedDataPrepareHandler) aCallableS68S0300000_40.l0).LIZ;
        if (iRankDepend != null && (listLJLLLL = iRankDepend.LJLLLL(UserPublishActiveness.INVALID_VALUE)) != null && !listLJLLLL.isEmpty()) {
            ((C13H0) ((C13GW) aCallableS68S0300000_40.l2).LIZ).LJFF = CollectionsKt___CollectionsKt.takeLast(listLJLLLL, ((Number) ((SearchFeedDataPrepareHandler) aCallableS68S0300000_40.l0).LIZIZ.getValue()).intValue());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchFeedDataPrepareHandler: task last gen originList size : ");
            List<C890590Ypy> list = ((C13H0) ((C13GW) aCallableS68S0300000_40.l2).LIZ).LJFF;
            int size2 = -1;
            if (list != null) {
                size = list.size();
            } else {
                size = -1;
            }
            sb.append(size);
            StringBuilderCache.release(sb);
            ((C13H0) ((C13GW) aCallableS68S0300000_40.l2).LIZ).LJ = listLJLLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SearchFeedDataPrepareHandler: fullList size: ");
            List<C890590Ypy> list2 = ((C13H0) ((C13GW) aCallableS68S0300000_40.l2).LIZ).LJ;
            if (list2 != null) {
                size2 = list2.size();
            }
            sb2.append(size2);
            StringBuilderCache.release(sb2);
            ((C13GW) aCallableS68S0300000_40.l2).LIZ((C13GY) aCallableS68S0300000_40.l1);
            return Unit.INSTANCE;
        }
        C13GY c13gy = (C13GY) aCallableS68S0300000_40.l1;
        if (c13gy == null) {
            return null;
        }
        c13gy.LIZ((C13GW) aCallableS68S0300000_40.l2, new Exception("currentItemList is NullOrEmpty"));
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS68S0300000_40 aCallableS68S0300000_40) throws JSONException {
        String string;
        Aweme aweme = (Aweme) aCallableS68S0300000_40.l0;
        Video video = (Video) aCallableS68S0300000_40.l1;
        PlayerEvent playerEvent = (PlayerEvent) aCallableS68S0300000_40.l2;
        if (C21621719cq.LJIIJ(aweme)) {
            JSONObject jSONObject = new JSONObject();
            try {
                C2178221A6n c2178221A6n = C14CC.LIZ;
                jSONObject.put("netWorkQuality", c2178221A6n.LIZIZ().toString());
                jSONObject.put("netWorkSpeed", (int) c2178221A6n.LIZJ());
                jSONObject.put("playUrl", JsonParseUtils.LIZLLL(video.getProperPlayAddr()));
                jSONObject.put("video_duration", video.getDuration());
                C702002hr.LIZ(jSONObject);
                File fileLJIIIIZZ = FileHelper.LJIIIIZZ(FileHelper.LJIIJJI());
                if (fileLJIIIIZZ == null) {
                    string = "";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(fileLJIIIIZZ.getPath());
                    sb.append("/");
                    sb.append(C20063913Vq.LIZ(video.getPlayAddr().getBitRatedRatioUri()));
                    string = new C14C9(StringBuilderCache.release(sb)).toString();
                }
                jSONObject.put("file", string);
                jSONObject.put("aweme_id", aweme.getAid());
                jSONObject.put("creative_id", AwemeRawAdExtensions.LIZIZ(aweme).getCreativeId());
                jSONObject.put("log_extra", AwemeRawAdExtensions.LIZIZ(aweme).getLogExtra());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.con2.re.im.fee39", "lambda$sendMonitorWithoutRedundantMonitor$23", "java/lang/Exception", ProfileManager.VERSION);
            }
            TerminalMonitor.monitorStatusRate("aweme_ad_media_play_error_rate", 0, jSONObject);
            if (C21621719cq.LJIIJJI(aweme)) {
                C427540Gir.LIZ(1, 0, aweme);
            }
        }
        if (C21621719cq.LJIIJJI(aweme) && playerEvent != null) {
            long j = playerEvent.LIZJ / 1000;
            if (j <= 60 && j >= 7) {
                C427540Gir.LIZ(4, 0, aweme);
                return null;
            }
            C427540Gir.LIZ(4, 1, aweme);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("alarm_reason", "duration_alarm");
                if (aweme != null) {
                    jSONObject2.put("group_id", aweme.getAid());
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.con2.re.im.fee39", "lambda$sendMonitorWithoutRedundantMonitor$23", "java/lang/Exception", ProfileManager.VERSION);
            }
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("ad_alarm");
            mobClickObtain.setLabelName("homepage_hot");
            mobClickObtain.setJsonObject(jSONObject2);
            MobClickHelper.onEvent(mobClickObtain);
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$3(Y.ACallableS68S0300000_40 r12) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS68S0300000_40.call$3(Y.ACallableS68S0300000_40):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$4(Y.ACallableS68S0300000_40 r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 903
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS68S0300000_40.call$4(Y.ACallableS68S0300000_40):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01bc  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS68S0300000_40 r17) {
        /*
            Method dump skipped, instructions count: 1288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS68S0300000_40.call$1(Y.ACallableS68S0300000_40):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(36:7|(1:9)|10|(1:12)|13|(1:15)|16|(5:18|(1:20)(1:97)|21|(4:23|(2:25|(1:27)(2:90|29))(2:91|(1:93))|28|29)(2:94|(1:96))|30)(1:98)|31|(33:33|(1:37)|38|(1:44)|45|(1:47)(11:53|(1:57)|58|(1:60)|61|(1:63)(2:85|(1:87))|64|(2:76|(2:78|(1:80)))|81|(1:83)|84)|48|(1:50)(1:52)|51|154|99|(1:103)|104|(1:106)|109|(1:111)|112|(1:114)(2:123|(1:125)(1:126))|115|(2:117|(1:121))|122|152|127|130|(1:132)|133|4c9|137|(1:139)|140|(1:142)|143|144)(1:88)|89|38|(3:40|42|44)|45|(0)(0)|48|(0)(0)|51|154|99|(2:101|103)|104|(0)|109|(0)|112|(0)(0)|115|(0)|122|152|127|130|(0)|133|4c9) */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x03fb, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x03fc, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.b.ie.u.aw.n.net52", "initTTNet", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x04b6, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x04b7, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, "c.b.ie.u.aw.n.net52", "initTTNet", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03f0 A[Catch: all -> 0x03fb, TRY_LEAVE, TryCatch #2 {all -> 0x03fb, blocks: (B:99:0x038f, B:101:0x03bc, B:103:0x03c2, B:104:0x03e4, B:106:0x03f0), top: B:154:0x038f }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0187  */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r3v30, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$8(Y.ACallableS68S0300000_40 r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS68S0300000_40.call$8(Y.ACallableS68S0300000_40):java.lang.Object");
    }

    public ACallableS68S0300000_40(C1281050jKe c1281050jKe, ThreadFactory threadFactory, int i) {
        this.$t = i;
        C1257050ihw c1257050ihw = C1257050ihw.LIZ;
        this.l0 = c1281050jKe;
        this.l1 = c1257050ihw;
        this.l2 = threadFactory;
    }

    public ACallableS68S0300000_40(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}

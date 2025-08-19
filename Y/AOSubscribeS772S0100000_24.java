package Y;

import X.C1055930dTY;
import X.C1074310dxC;
import X.C1074320dxD;
import X.C1075100dyT;
import X.C1075110dyU;
import X.C1075130dyW;
import X.C1075140dyX;
import android.text.TextUtils;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule;
import com.ss.android.ugc.aweme.comment.ui.FastEmojiCommentEditManager;
import com.ss.android.ugc.aweme.commerce.sdk.feed.followstore.FollowStoreVideoListModel;
import com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListModel;
import com.ss.android.ugc.aweme.feed.api.FeedActionApi;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class AOSubscribeS772S0100000_24 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C1075110dyU> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS772S0100000_24(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$1(AOSubscribeS772S0100000_24 aOSubscribeS772S0100000_24, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.onNext(C1055930dTY.LIZ().LIZ(((EmojiGifModule) aOSubscribeS772S0100000_24.l0).LJJIJIL()).LIZ);
        it.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS772S0100000_24 aOSubscribeS772S0100000_24, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.onNext(((FastEmojiCommentEditManager) aOSubscribeS772S0100000_24.l0).LJFF());
        it.onComplete();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$0(AOSubscribeS772S0100000_24 aOSubscribeS772S0100000_24, ObservableEmitter emitter) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C1075100dyT c1075100dyT = (C1075100dyT) aOSubscribeS772S0100000_24.l0;
        try {
            objCreateFailure = FeedActionApi.LIZJ(c1075100dyT.LIZIZ, c1075100dyT.LIZJ, c1075100dyT.LIZ, c1075100dyT.LJ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.rep3.CardActRepository$Companion$requestDigg$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            Pair pair = (Pair) objCreateFailure;
            F first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            S second = pair.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            emitter.onNext(new C1075110dyU((String) first, ((Number) second).intValue()));
            emitter.onComplete();
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            emitter.onError(thM1869exceptionOrNullimpl);
        }
    }

    public static final void subscribe$4(AOSubscribeS772S0100000_24 aOSubscribeS772S0100000_24, ObservableEmitter it) {
        String str;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            if (TextUtils.isEmpty(((ECKolVideoListModel) aOSubscribeS772S0100000_24.l0).a.LIZ)) {
                str = "";
            } else {
                str = "[" + ((ECKolVideoListModel) aOSubscribeS772S0100000_24.l0).a.LIZ + ']';
            }
            DetailFeedManager.LIZ.getClass();
            it.onNext(DetailFeedManager.LIZ().queryBatchAweme(str, "", "", ""));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.kolvideo.ECKolVideoListModel$doRequest$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            it.onError(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$5(AOSubscribeS772S0100000_24 aOSubscribeS772S0100000_24, ObservableEmitter emitter) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C1075130dyW c1075130dyW = (C1075130dyW) aOSubscribeS772S0100000_24.l0;
        try {
            objCreateFailure = FeedActionApi.LIZJ(c1075130dyW.LIZIZ, c1075130dyW.LIZJ, c1075130dyW.LIZ, c1075130dyW.LJ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.ai.specificbiz.bi.con4.rep.AiOriginalBottomBarActRepository$Companion$requestDigg$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            Pair pair = (Pair) objCreateFailure;
            F first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            S second = pair.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            emitter.onNext(new C1075140dyX((String) first, ((Number) second).intValue()));
            emitter.onComplete();
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            emitter.onError(thM1869exceptionOrNullimpl);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$6(AOSubscribeS772S0100000_24 aOSubscribeS772S0100000_24, ObservableEmitter emitter) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C1074310dxC c1074310dxC = (C1074310dxC) aOSubscribeS772S0100000_24.l0;
        try {
            objCreateFailure = FeedActionApi.LIZJ(c1074310dxC.LIZIZ, c1074310dxC.LIZJ, c1074310dxC.LIZ, c1074310dxC.LJ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.searcharticle.de.rep.ArticleBottomBarActRepository$Companion$requestDigg$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            Pair pair = (Pair) objCreateFailure;
            F first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            S second = pair.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            emitter.onNext(new C1074320dxD((String) first, ((Number) second).intValue()));
            emitter.onComplete();
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            emitter.onError(thM1869exceptionOrNullimpl);
        }
    }

    public static final void subscribe$3(AOSubscribeS772S0100000_24 aOSubscribeS772S0100000_24, ObservableEmitter it) {
        String str;
        String strOptString;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            if (TextUtils.isEmpty(((FollowStoreVideoListModel) aOSubscribeS772S0100000_24.l0).a.a)) {
                str = "";
            } else {
                str = "[" + ((FollowStoreVideoListModel) aOSubscribeS772S0100000_24.l0).a.a + ']';
            }
            String str2 = ((FollowStoreVideoListModel) aOSubscribeS772S0100000_24.l0).a.d;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            if (str2 != null) {
                try {
                    strOptString = new JSONObject(str2).optString("enter_from");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.fol26.FollowStoreVideoListModel$doRequest$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                strOptString = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(strOptString)) {
                try {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("enter_from", strOptString));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.f.fol26.FollowStoreVideoListModel$doRequest$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            DetailFeedManager.LIZ.getClass();
            it.onNext(DetailFeedManager.LIZ().queryBatchAwemeWithMetaParams(str, "", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "", ""));
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.f.fol26.FollowStoreVideoListModel$doRequest$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            it.onError(e3);
        }
    }
}

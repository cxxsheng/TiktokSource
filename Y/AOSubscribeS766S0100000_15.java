package Y;

import X.AbstractC650230PVq;
import X.C0PRG;
import X.C1766370vxQ;
import X.C650240PVr;
import X.C651190PZi;
import X.C651200PZj;
import X.C651210PZk;
import X.C653560PdX;
import X.C653900Pe5;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdk.ktvimpl.base.sei.KtvSeiProcessor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class AOSubscribeS766S0100000_15 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Bitmap> observableEmitter) {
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
        }
    }

    public AOSubscribeS766S0100000_15(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$0(AOSubscribeS766S0100000_15 aOSubscribeS766S0100000_15, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C653560PdX c653560PdX = C653560PdX.LIZ;
        C653900Pe5 c653900Pe5 = (C653900Pe5) aOSubscribeS766S0100000_15.l0;
        c653560PdX.getClass();
        Bitmap bitmapLIZJ = C653560PdX.LIZJ(c653900Pe5);
        if (bitmapLIZJ != null) {
            it.onNext(bitmapLIZJ);
        } else {
            it.onError(new Throwable());
        }
    }

    public static final void subscribe$1(AOSubscribeS766S0100000_15 aOSubscribeS766S0100000_15, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C653560PdX c653560PdX = C653560PdX.LIZ;
        C653900Pe5 c653900Pe5 = (C653900Pe5) aOSubscribeS766S0100000_15.l0;
        c653560PdX.getClass();
        Bitmap bitmapLIZJ = C653560PdX.LIZJ(c653900Pe5);
        if (bitmapLIZJ != null) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(CameraPositionSearchWaitTime.DEFAULT, (int) 355.55557f, Bitmap.Config.RGB_565);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            C1766370vxQ.LIZ(bitmapLIZJ, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 150);
            it.onNext(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            return;
        }
        it.onError(new Throwable());
    }

    public static final void subscribe$3(AOSubscribeS766S0100000_15 aOSubscribeS766S0100000_15, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C651210PZk c651210PZkPoll = ((KtvSeiProcessor) aOSubscribeS766S0100000_15.l0).g.poll();
        if (c651210PZkPoll == null) {
            return;
        }
        String str = c651210PZkPoll.LIZ;
        try {
            JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str);
            C651190PZi c651190PZi = ((KtvSeiProcessor) aOSubscribeS766S0100000_15.l0).a;
            c651190PZi.getClass();
            C651200PZj c651200PZj = new C651200PZj(c651190PZi);
            boolean z = false;
            while (c651200PZj.hasNext()) {
                Pair<? extends String, ? extends Class<? extends AbstractC650230PVq>> next = c651200PZj.next();
                String first = next.getFirst();
                Class<? extends AbstractC650230PVq> second = next.getSecond();
                String strOptString = rawSeiJsonObject.optString(first);
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    AbstractC650230PVq abstractC650230PVq = (AbstractC650230PVq) GsonProtectorUtils.fromJson(GsonHelper.get(), strOptString, (Class) second);
                    Intrinsics.checkNotNull(abstractC650230PVq);
                    it.onNext(new C650240PVr(strOptString, abstractC650230PVq));
                    z = true;
                }
            }
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No sei model available: ");
                sb.append(str);
                it.onError(new Exception(StringBuilderCache.release(sb)));
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.sei.KtvSeiProcessor$tryConsumeOne$1", "sub1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            C0PRG.LJJJJ(C0PRG.LIZIZ, "parse_fail", str, Long.valueOf(System.currentTimeMillis() - c651210PZkPoll.LIZIZ), ((KtvSeiProcessor) aOSubscribeS766S0100000_15.l0).g, 16);
            it.onError(e);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ktv.ba.sei.KtvSeiProcessor$tryConsumeOne$1", "sub1", "org/json/JSONException", ProfileManager.VERSION);
            C0PRG.LJJJJ(C0PRG.LIZIZ, "parse_fail", str, Long.valueOf(System.currentTimeMillis() - c651210PZkPoll.LIZIZ), ((KtvSeiProcessor) aOSubscribeS766S0100000_15.l0).g, 16);
            it.onError(e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0058 A[PHI: r14
      0x0058: PHI (r14v9 'file' java.lang.String) = (r14v3 'file' java.lang.String), (r14v1 'file' java.lang.String) binds: [B:25:0x0056, B:19:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void subscribe$2(Y.AOSubscribeS766S0100000_15 r19, io.reactivex.ObservableEmitter r20) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AOSubscribeS766S0100000_15.subscribe$2(Y.AOSubscribeS766S0100000_15, io.reactivex.ObservableEmitter):void");
    }
}

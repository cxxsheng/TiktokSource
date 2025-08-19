package X;

import Y.AConsumerS121S0100000_34;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.format.log.FormatMonitorData;
import com.ss.android.ugc.aweme.im.format.tts.StreamFetcherBackend;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0vZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1751660vZh {
    public final Message LIZ;
    public final InterfaceC1751710vZm LIZIZ;
    public final long LIZJ;
    public final BehaviorSubject<Integer> LIZLLL;
    public final String LJ;
    public long LJFF;
    public int LJI;
    public final StreamFetcherBackend LJII;

    public final void LIZ() {
        StreamFetcherBackend streamFetcherBackend = this.LJII;
        Disposable disposable = streamFetcherBackend.LIZJ;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        streamFetcherBackend.LIZJ = null;
        synchronized (this) {
            this.LIZLLL.onNext(0);
        }
    }

    public final void LIZIZ(String str) {
        Integer value;
        synchronized (this) {
            Integer value2 = this.LIZLLL.getValue();
            if ((value2 == null || value2.intValue() != 1) && ((value = this.LIZLLL.getValue()) == null || value.intValue() != 3)) {
                this.LIZLLL.onNext(1);
                this.LJII.LIZIZ(str);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0vZi] */
    public C1751660vZh(String convId, Message message, C1751650vZg c1751650vZg) {
        long conversationShortId;
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
        this.LIZIZ = c1751650vZg;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(convId);
        if (conversationLJII != null) {
            conversationShortId = conversationLJII.getConversationShortId();
        } else {
            conversationShortId = 0;
        }
        this.LIZJ = conversationShortId;
        BehaviorSubject<Integer> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(0);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LIZLLL = behaviorSubjectCreateDefault;
        this.LJ = C1709400uTX.LJIIIZ(message);
        behaviorSubjectCreateDefault.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 746), 85));
        this.LJII = new StreamFetcherBackend(conversationShortId, new InterfaceC1751760vZr() { // from class: X.0vZi
            @Override // X.InterfaceC1751760vZr
            public final void onComplete() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Stream finish ");
                sb.append(this.LIZ.LJ);
                IMLog.i(StringBuilderCache.release(sb));
                C1751660vZh c1751660vZh = this.LIZ;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("conv_short_id", c1751660vZh.LIZJ);
                    jSONObject.put("req_id", c1751660vZh.LJ);
                    jSONObject.put("log_type", "onComplete");
                    ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
                    C1707820uQz.LJII(FormatMonitorData.StreamAudio, new C1707830uR0((String) null, jSONObject, 6));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.for.tts1.Repository$backend$1", "ocom10", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                C1751660vZh c1751660vZh2 = this.LIZ;
                synchronized (c1751660vZh2) {
                    c1751660vZh2.LIZLLL.onNext(3);
                }
                InterfaceC1751710vZm interfaceC1751710vZm = this.LIZ.LIZIZ;
                if (interfaceC1751710vZm != null) {
                    interfaceC1751710vZm.onComplete();
                }
            }

            @Override // X.InterfaceC1751760vZr
            public final void onFailed(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Stream error ");
                sb.append(this.LIZ.LJ);
                sb.append(", ex: ");
                sb.append(th);
                IMLog.i("StreamFetcherBackend", StringBuilderCache.release(sb));
                C1751660vZh c1751660vZh = this.LIZ;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("conv_short_id", c1751660vZh.LIZJ);
                    jSONObject.put("req_id", c1751660vZh.LJ);
                    jSONObject.put("log_type", "onFailed");
                    ILiveOuterService iLiveOuterService = C1707820uQz.LIZ;
                    C1707820uQz.LJFF(FormatMonitorData.StreamAudio, new C1707830uR0(-1, String.valueOf(th), jSONObject));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.for.tts1.Repository$backend$1", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                C1751660vZh c1751660vZh2 = this.LIZ;
                synchronized (c1751660vZh2) {
                    c1751660vZh2.LIZLLL.onNext(2);
                }
                InterfaceC1751710vZm interfaceC1751710vZm = this.LIZ.LIZIZ;
                if (interfaceC1751710vZm != null) {
                    interfaceC1751710vZm.onError(th);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:81:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // X.InterfaceC1751760vZr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.ss.android.ugc.aweme.im.format.model.response.Format.StreamAudioV1PartResponse r9) {
                /*
                    Method dump skipped, instructions count: 362
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1751670vZi.LIZ(com.ss.android.ugc.aweme.im.format.model.response.Format$StreamAudioV1PartResponse):void");
            }
        });
    }
}

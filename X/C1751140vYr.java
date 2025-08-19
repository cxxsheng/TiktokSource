package X;

import Y.AConsumerS121S0100000_34;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioMessageUpdateOptSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.AudioToTextApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbRecordAudioMessageFetchCountSetting;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1751140vYr extends AbsMessageCardRequestHandler {
    public static final int LIZLLL = ((Number) ImAbRecordAudioMessageFetchCountSetting.LIZ.getValue()).intValue();

    static {
        new HashSet();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public C20453214tr LJIIJJI() {
        C20453214tr c20453214tr = new C20453214tr();
        c20453214tr.LJII(1);
        c20453214tr.LJIIIIZZ(5);
        c20453214tr.LJIIJ(0);
        return c20453214tr;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final String LJFF(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return String.valueOf(message.getMsgId());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final List<Disposable> LJIIL(List<Message> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (messages.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int size = (messages.size() - 1) / LIZLLL;
        if (size >= 0) {
            int i = 0;
            while (true) {
                int i2 = LIZLLL;
                int i3 = i + 1;
                List<Message> messages2 = messages.subList(i * i2, Math.min(messages.size(), i2 * i3));
                Intrinsics.checkNotNullParameter(messages2, "messages");
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : messages2) {
                    C1751260vZ3 c1751260vZ3LIZ = C1751160vYt.LIZ((Message) obj);
                    if (c1751260vZ3LIZ != null) {
                        arrayList3.add(c1751260vZ3LIZ);
                        arrayList4.add(obj);
                    }
                }
                AudioToTextApi.LIZ.getClass();
                AudioToTextApi value = AudioToTextApi.Companion.LIZIZ.getValue();
                C1751430vZK c1751430vZK = new C1751430vZK();
                c1751430vZK.LIZIZ(arrayList3);
                Disposable disposableSubscribe = value.recognitionVoice(c1751430vZK).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).onErrorResumeNext(Observable.empty()).subscribe(new AConsumerS121S0100000_34(new ALambdaS257S0300000_34(this, (C1751140vYr) arrayList2, (List<C20453114tq>) messages2, (List<Message>) 3), 24));
                Intrinsics.checkNotNull(disposableSubscribe);
                arrayList.add(disposableSubscribe);
                if (i == size) {
                    break;
                }
                i = i3;
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.AbsMessageCardRequestHandler
    public final void LJIILIIL(Message message, Object obj) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (obj instanceof C1751440vZL) {
            Map<String, String> localExt = message.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("isPlayed", ProfileManager.VERSION);
            Map<String, String> localExt2 = message.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
            localExt2.put("audio_text", ((C1751440vZL) obj).LIZIZ());
            if (ABIMAudioMessageUpdateOptSetting.LIZ()) {
                C1736770vBg.LJJII(message);
            } else {
                UpdateMessageParam.LJIIIIZZ.getClass();
                C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
            }
        }
    }
}

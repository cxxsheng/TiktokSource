package X;

import Y.AContinuationS679S0100000_34;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioMessageUpdateOptSetting;
import com.ss.android.ugc.aweme.im.abtest.VoiceTextConfigSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.AudioToTextApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.VoiceRecognitionResponse;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioContent;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioNewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioTextStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vYo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1751110vYo {
    public final InterfaceC1751580vZZ LIZ;
    public final List<Message> LIZIZ;
    public Message LIZJ;
    public final HashMap<String, AudioTextStatus> LIZLLL;
    public Message LJ;
    public Message LJFF;
    public int LJI;
    public boolean LJII;
    public final boolean LJIIIIZZ;
    public final List<Long> LJIIIZ;
    public final Lazy LJIIJ;

    public final void LIZJ() {
        Message message = this.LIZJ;
        if (message != null) {
            List<Message> list = this.LIZIZ;
            Intrinsics.checkNotNull(message);
            int iIndexOf = ((ArrayList) list).indexOf(message);
            if (iIndexOf >= 0 && iIndexOf < ((ArrayList) this.LIZIZ).size()) {
                for (int i = iIndexOf - 1; -1 < i; i--) {
                    Message message2 = (Message) ((ArrayList) this.LIZIZ).get(i);
                    if (C1746570vRU.LIZ(message2)) {
                        if (message2 != null) {
                            LIZIZ(message2, true);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public static AudioTextStatus LIZ(boolean z) {
        if (z) {
            return AudioTextStatus.TEXT_ERROR;
        }
        return AudioTextStatus.TEXT_ERROR_TOAST;
    }

    public C1751110vYo(C1751340vZB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = new ArrayList();
        this.LIZLLL = new HashMap<>();
        boolean zLIZ = ABIMAudioMessageUpdateOptSetting.LIZ();
        this.LJIIIIZZ = zLIZ;
        this.LJIIIZ = new ArrayList();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 99));
        this.LJIIJ = lazy;
        if (zLIZ) {
            C532290KnQ.LIZIZ();
            GlobalMsgObserver.a.addObserver((C530080Kjr) lazy.getValue());
        }
    }

    public final void LIZLLL(long j, boolean z) {
        long j2;
        if (this.LJII) {
            this.LJII = false;
            return;
        }
        if (!z) {
            LIZJ();
            return;
        }
        InterpolatorC827910WTa interpolatorC827910WTa = C0MYU.LIZ;
        if (j < 100 && j >= 0) {
            j2 = 370 - j;
        } else {
            j2 = 270;
        }
        Task.delay(j2).continueWith(new AContinuationS679S0100000_34(this, 15), Task.UI_THREAD_EXECUTOR);
    }

    public final void LIZIZ(final Message message, final boolean z) throws Throwable {
        String uuid;
        int iIntValue;
        IMUrlModel iMUrlModel;
        long jLongValue;
        if (message == null) {
            return;
        }
        String uuid2 = message.getUuid();
        Message message2 = this.LJFF;
        if (message2 != null) {
            uuid = message2.getUuid();
        } else {
            uuid = null;
        }
        if (Intrinsics.areEqual(uuid2, uuid)) {
            this.LJFF = null;
        }
        if (!z) {
            this.LJI = 0;
            this.LJII = C1746570vRU.LIZLLL(message);
        } else {
            int i = this.LJI;
            Integer numLIZ = ((C964410b5w) VoiceTextConfigSetting.LIZIZ.getValue()).LIZ();
            if (numLIZ != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = 0;
            }
            if (i >= iIntValue) {
                return;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJI(Boolean.TRUE, "auto");
            C1866710yZG.LJFF("audio_convert_to_text", c1849320y7D.builder());
            this.LJI++;
        }
        String strLIZJ = C1746570vRU.LIZJ(message);
        this.LIZJ = message;
        if (!TextUtils.isEmpty(strLIZJ)) {
            HashMap<String, AudioTextStatus> map = this.LIZLLL;
            String uuid3 = message.getUuid();
            AudioTextStatus audioTextStatus = AudioTextStatus.TEXT_COMPLETE;
            map.put(uuid3, audioTextStatus);
            LIZLLL(-1L, ((C1751340vZB) this.LIZ).LIZ(audioTextStatus, message.getUuid()));
            return;
        }
        AudioContent audioContentLIZJ = C577340Mdt.LIZJ(message);
        if (audioContentLIZJ != null && (iMUrlModel = audioContentLIZJ.url) != null) {
            if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
                ((C1751340vZB) this.LIZ).LIZ(LIZ(z), message.getUuid());
                return;
            }
            C1751260vZ3 c1751260vZ3 = new C1751260vZ3();
            if (audioContentLIZJ instanceof EncryptAudioContent) {
                EncryptAudioContent encryptAudioContent = (EncryptAudioContent) audioContentLIZJ;
                c1751260vZ3.LJI(encryptAudioContent.getTkey());
                c1751260vZ3.LJFF(encryptAudioContent.getSkey());
            } else if (audioContentLIZJ instanceof EncryptAudioNewContent) {
                EncryptAudioNewContent encryptAudioNewContent = (EncryptAudioNewContent) audioContentLIZJ;
                c1751260vZ3.LJI(encryptAudioNewContent.getTkey());
                c1751260vZ3.LJFF(encryptAudioNewContent.getSkey());
            } else {
                c1751260vZ3.LJI(iMUrlModel.getUri());
            }
            c1751260vZ3.LJ(message.getSecSender());
            c1751260vZ3.LIZLLL(message.getUuid());
            c1751260vZ3.LIZIZ(String.valueOf(message.getMsgId()));
            c1751260vZ3.LIZJ(Integer.valueOf(message.getMsgType()));
            c1751260vZ3.LIZ(String.valueOf(message.getConversationShortId()));
            HashMap<String, AudioTextStatus> map2 = this.LIZLLL;
            String uuid4 = message.getUuid();
            AudioTextStatus audioTextStatus2 = AudioTextStatus.TEXT_START;
            map2.put(uuid4, audioTextStatus2);
            ((C1751340vZB) this.LIZ).LIZ(audioTextStatus2, message.getUuid());
            final long jCurrentTimeMillis = System.currentTimeMillis();
            AudioToTextApi.LIZ.getClass();
            AudioToTextApi value = AudioToTextApi.Companion.LIZIZ.getValue();
            C1751430vZK c1751430vZK = new C1751430vZK();
            c1751430vZK.LIZIZ(CollectionsKt__CollectionsKt.mutableListOf(c1751260vZ3));
            Single singleObserveOn = Single.fromObservable(value.recognitionVoice(c1751430vZK)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread());
            Long lLIZJ = ((C964410b5w) VoiceTextConfigSetting.LIZIZ.getValue()).LIZJ();
            if (lLIZJ != null) {
                jLongValue = lLIZJ.longValue();
            } else {
                jLongValue = 10;
            }
            singleObserveOn.timeout(jLongValue, TimeUnit.SECONDS).subscribe(new SingleObserver<VoiceRecognitionResponse>() { // from class: X.0vYs
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    HashMap<String, AudioTextStatus> map3 = this.a.LIZLLL;
                    String uuid5 = message.getUuid();
                    C1751110vYo c1751110vYo = this.a;
                    boolean z2 = z;
                    c1751110vYo.getClass();
                    map3.put(uuid5, C1751110vYo.LIZ(z2));
                    ((C1751340vZB) this.a.LIZ).LIZ(C1751110vYo.LIZ(z), message.getUuid());
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(VoiceRecognitionResponse voiceRecognitionResponse) {
                    VoiceRecognitionResponse response = voiceRecognitionResponse;
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.error_code == 0 && C1748690vUu.LIZIZ(response.LJJLIIIJLJLI())) {
                        List<C1751440vZL> listLJJLIIIJLJLI = response.LJJLIIIJLJLI();
                        Intrinsics.checkNotNull(listLJJLIIIJLJLI);
                        C1751440vZL c1751440vZL = listLJJLIIIJLJLI.get(0);
                        if (TextUtils.isEmpty(c1751440vZL.LIZIZ())) {
                            HashMap<String, AudioTextStatus> map3 = this.a.LIZLLL;
                            String uuid5 = message.getUuid();
                            C1751110vYo c1751110vYo = this.a;
                            boolean z2 = z;
                            c1751110vYo.getClass();
                            map3.put(uuid5, C1751110vYo.LIZ(z2));
                            ((C1751340vZB) this.a.LIZ).LIZ(C1751110vYo.LIZ(z), message.getUuid());
                            return;
                        }
                        C1751110vYo c1751110vYo2 = this.a;
                        if (c1751110vYo2.LJIIIIZZ) {
                            if (!((ArrayList) c1751110vYo2.LJIIIZ).contains(Long.valueOf(message.getMsgId()))) {
                                C1746570vRU.LJII(message, c1751440vZL.LIZIZ());
                            }
                        } else {
                            C1746570vRU.LJII(message, c1751440vZL.LIZIZ());
                        }
                        HashMap<String, AudioTextStatus> map4 = this.a.LIZLLL;
                        String uuid6 = message.getUuid();
                        AudioTextStatus audioTextStatus3 = AudioTextStatus.TEXT_COMPLETE;
                        map4.put(uuid6, audioTextStatus3);
                        this.a.LIZLLL(System.currentTimeMillis() - jCurrentTimeMillis, ((C1751340vZB) this.a.LIZ).LIZ(audioTextStatus3, message.getUuid()));
                        return;
                    }
                    HashMap<String, AudioTextStatus> map5 = this.a.LIZLLL;
                    String uuid7 = message.getUuid();
                    C1751110vYo c1751110vYo3 = this.a;
                    boolean z3 = z;
                    c1751110vYo3.getClass();
                    map5.put(uuid7, C1751110vYo.LIZ(z3));
                    ((C1751340vZB) this.a.LIZ).LIZ(C1751110vYo.LIZ(z), message.getUuid());
                }
            });
            return;
        }
        ((C1751340vZB) this.LIZ).LIZ(LIZ(z), message.getUuid());
    }
}

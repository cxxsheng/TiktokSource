package X;

import Y.AObjectS494S0100000_12;
import android.media.MediaCodec;
import android.os.CountDownTimer;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.experiment.IMAudioEmojiSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioFeedPauseFixSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioKitEarlyReleaseSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioLivePauseFixSetting;
import com.ss.android.ugc.aweme.im.abtest.ABImVoiceLengthLimitExp;
import com.ss.android.ugc.aweme.im.abtest.ImUseAudiokitExp;
import com.ss.android.ugc.aweme.im.audiorecord.api.IAudioRecordProxyService;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.api.AudioUiApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioASRHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioEmojiPlayHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.PadMsgPIPAudioHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAudioFixSensorSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNearByEarPlayAudioOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioTextStatus;
import com.ss.android.ugc.aweme.im.service.model.audio.AudioPlayStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0vYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1751100vYn {
    public AudioUiApi LIZ;
    public List<Float> LIZIZ;
    public CountDownTimerC1751210vYy LIZJ;
    public final C1751110vYo LIZLLL = new C1751110vYo(new C1751340vZB(this));
    public final CopyOnWriteArrayList<InterfaceC1751380vZF> LJ;
    public boolean LJFF;
    public final C2385091IIe LJI;
    public final boolean LJII;
    public InterfaceC1726660uvN LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public C2385081IId LJIIJ;
    public C2385091IIe LJIIJJI;
    public IAudioRecordProxyService LJIIL;
    public final C1751090vYm LJIILIIL;
    public final AudioEmojiPlayHelper LJIILJJIL;

    public final void LIZLLL() {
        List<Float> list = this.LIZIZ;
        if (list != null) {
            ((ArrayList) list).clear();
        }
    }

    public final boolean LJIIJ() {
        AudioUiApi audioUiApi = this.LIZ;
        if (audioUiApi != null && audioUiApi.isSlideUpASRState()) {
            return true;
        }
        return false;
    }

    public final long LJI() {
        if (this.LJII) {
            InterfaceC1726660uvN interfaceC1726660uvN = this.LJIIIIZZ;
            if (interfaceC1726660uvN != null) {
                return interfaceC1726660uvN.LIZ();
            }
            return -1L;
        }
        return this.LJI.LIZ();
    }

    public final void LJIIL() {
        InterfaceC1726660uvN interfaceC1726660uvN;
        C1751090vYm c1751090vYm = this.LJIILIIL;
        c1751090vYm.getClass();
        if (ImNearByEarPlayAudioOpt.LIZ()) {
            C1833610xhs c1833610xhs = c1751090vYm.LIZ;
            C1751120vYp sensorListener = c1751090vYm.LJIIJJI;
            c1833610xhs.getClass();
            Intrinsics.checkNotNullParameter(sensorListener, "sensorListener");
            if (Intrinsics.areEqual(c1833610xhs.f3800m, sensorListener)) {
                c1833610xhs.f3800m = null;
            }
        }
        if (ABIMAudioKitEarlyReleaseSetting.LIZ() && this.LJII && (interfaceC1726660uvN = this.LJIIIIZZ) != null) {
            interfaceC1726660uvN.pause();
        }
    }

    public final void LJIILIIL() {
        InterfaceC1726660uvN interfaceC1726660uvN;
        C1751090vYm c1751090vYm = this.LJIILIIL;
        C1833610xhs c1833610xhs = c1751090vYm.LIZ;
        c1833610xhs.getClass();
        if (!ImAudioFixSensorSetting.LIZ() || ImNearByEarPlayAudioOpt.LIZ()) {
            c1833610xhs.LJIIIZ("onResume");
        }
        if (ImNearByEarPlayAudioOpt.LIZ()) {
            C1833610xhs c1833610xhs2 = c1751090vYm.LIZ;
            C1751120vYp sensorListener = c1751090vYm.LJIIJJI;
            c1833610xhs2.getClass();
            Intrinsics.checkNotNullParameter(sensorListener, "sensorListener");
            if (!Intrinsics.areEqual(c1833610xhs2.f3800m, sensorListener)) {
                c1833610xhs2.f3800m = sensorListener;
            }
        }
        if (this.LJII && (interfaceC1726660uvN = this.LJIIIIZZ) != null) {
            interfaceC1726660uvN.resume();
        }
    }

    public final void LJIILL() {
        String uuid;
        C1751090vYm c1751090vYm = this.LJIILIIL;
        c1751090vYm.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopPlaying from = ");
        sb.append("click");
        sb.append(" msgId = ");
        Message message = c1751090vYm.LJ;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        IMLog.i(StringBuilderCache.release(sb));
        c1751090vYm.LIZLLL = null;
        c1751090vYm.LIZ.LJII("click");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0vYu] */
    public C1751100vYn() {
        CopyOnWriteArrayList<InterfaceC1751380vZF> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.LJ = copyOnWriteArrayList;
        this.LJFF = false;
        this.LJI = new C2385091IIe(new C1751600vZb(this));
        this.LJII = ((Boolean) ImUseAudiokitExp.LIZ.getValue()).booleanValue();
        this.LJIIIZ = false;
        C1833610xhs c1833610xhs = new C1833610xhs(new InterfaceC1751530vZU() { // from class: X.0vZ5
            @Override // X.InterfaceC1751530vZU
            public final void LIZ(C1751290vZ6 c1751290vZ6) throws JSONException {
                if (c1751290vZ6 == null) {
                    return;
                }
                AbstractC1751480vZP abstractC1751480vZP = c1751290vZ6.LIZ;
                if (abstractC1751480vZP instanceof C1751490vZQ) {
                    this.LIZ.LJIILIIL.LIZ(c1751290vZ6);
                } else {
                    if (!(abstractC1751480vZP instanceof C1751470vZO) || IMAudioEmojiSetting.LIZ()) {
                        return;
                    }
                    this.LIZ.LJIILJJIL.LIZ(c1751290vZ6);
                }
            }
        }, true);
        this.LJIILIIL = new C1751090vYm(c1833610xhs, new InterfaceC1751530vZU() { // from class: X.0vYu
            @Override // X.InterfaceC1751530vZU
            public final void LIZ(C1751290vZ6 c1751290vZ6) {
                if (c1751290vZ6 != null) {
                    AudioPlayStatus audioPlayStatus = c1751290vZ6.LIZJ;
                    if (audioPlayStatus == AudioPlayStatus.PLAY_PREPARE_START) {
                        if (((Boolean) ABIMAudioLivePauseFixSetting.LIZ.getValue()).booleanValue() && this.LIZ.LJFF) {
                            return;
                        }
                        this.LIZ.LJFF = true;
                        C1752390vas.LIZLLL(true);
                        C1752640vbH.LIZLLL();
                    } else if (audioPlayStatus == AudioPlayStatus.PLAY_ON_COMPLETE || audioPlayStatus == AudioPlayStatus.PLAY_ON_ERROR || audioPlayStatus == AudioPlayStatus.PLAY_STOP || audioPlayStatus == AudioPlayStatus.PLAY_PAUSE) {
                        if (((Boolean) ABIMAudioLivePauseFixSetting.LIZ.getValue()).booleanValue() && !this.LIZ.LJFF) {
                            return;
                        }
                        this.LIZ.LJFF = false;
                        C1752390vas.LIZLLL(false);
                        if (!((Boolean) ABIMAudioFeedPauseFixSetting.LIZ.getValue()).booleanValue() || this.LIZ.LJIILIIL.LIZJ() == null) {
                            C1752640vbH.LJ();
                        }
                    }
                }
                CopyOnWriteArrayList<InterfaceC1751380vZF> copyOnWriteArrayList2 = this.LIZ.LJ;
                if (copyOnWriteArrayList2 != null) {
                    Iterator<InterfaceC1751380vZF> it = copyOnWriteArrayList2.iterator();
                    while (it.hasNext()) {
                        it.next().LIZJ(c1751290vZ6.LIZJ, c1751290vZ6);
                    }
                }
            }
        });
        this.LJIILJJIL = new AudioEmojiPlayHelper(c1833610xhs);
        Lazy lazy = PadMsgPIPAudioHelper.LIZ;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getPad().LJII() && platformAbility.getPad().LIZLLL()) {
            Lazy lazy2 = PadMsgPIPAudioHelper.LIZ;
            if (!copyOnWriteArrayList.contains(lazy2.getValue())) {
                copyOnWriteArrayList.add(lazy2.getValue());
            }
        }
    }

    public final void LJIIIIZZ() {
        if (this.LJII) {
            this.LJIIL = IAudioRecordProxyService.CC.get();
            C1751590vZa c1751590vZa = new C1751590vZa(this);
            if (this.LJIIL.LIZIZ(new AObjectS494S0100000_12(this, 0))) {
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "use audio kit", null);
                C2385081IId c2385081IId = new C2385081IId(c1751590vZa);
                this.LJIIJ = c2385081IId;
                this.LJIIIIZZ = c2385081IId;
                this.LJIIIZ = true;
            } else {
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "use audiorecord", null);
                C2385091IIe c2385091IIe = new C2385091IIe(c1751590vZa);
                this.LJIIJJI = c2385091IIe;
                this.LJIIIIZZ = c2385091IIe;
            }
        } else {
            C2385091IIe c2385091IIe2 = this.LJI;
            c2385091IIe2.LJIJJLI = true;
            c2385091IIe2.LJIJJ = new AudioASRHelper(c2385091IIe2.LJII);
            c2385091IIe2.LJJIIZ = new MediaCodec.BufferInfo();
        }
        C1751090vYm c1751090vYm = this.LJIILIIL;
        c1751090vYm.LIZ.LIZIZ();
        if (c1751090vYm.LJIIIIZZ) {
            C532290KnQ.LIZIZ();
            GlobalMsgObserver.a.addObserver((C530260Kk9) c1751090vYm.LJIIJ.getValue());
        }
    }

    public final void LJIJI() {
        IMLog.i("stopRecord");
        if (this.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this.LIZ.isSlideUpReleaseState());
            IMLog.i(StringBuilderCache.release(sb));
            if (this.LJII) {
                InterfaceC1726660uvN interfaceC1726660uvN = this.LJIIIIZZ;
                if (interfaceC1726660uvN != null) {
                    interfaceC1726660uvN.LJIIIIZZ(this.LIZ.isSlideUpReleaseState(), LJIIJ());
                    return;
                }
                return;
            }
            this.LJI.LJIIIIZZ(this.LIZ.isSlideUpReleaseState(), LJIIJ());
        }
    }

    public final void LJIIJJI() {
        if (this.LJII) {
            C2385091IIe c2385091IIe = this.LJIIJJI;
            if (c2385091IIe != null) {
                c2385091IIe.LJIJI();
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "destroy normalAudioManager", null);
            } else {
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "destroy normalAudioManager: null", null);
            }
            C2385081IId c2385081IId = this.LJIIJ;
            if (c2385081IId != null) {
                c2385081IId.LJIILIIL();
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "destroy audioKitManager", null);
            } else {
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "destroy audioKitManager: null", null);
            }
        } else {
            this.LJI.LJIJI();
        }
        C1751090vYm c1751090vYm = this.LJIILIIL;
        c1751090vYm.LIZ.LJIIJ(true);
        if (ImNearByEarPlayAudioOpt.LIZ()) {
            C1833610xhs c1833610xhs = c1751090vYm.LIZ;
            C1751120vYp sensorListener = c1751090vYm.LJIIJJI;
            c1833610xhs.getClass();
            Intrinsics.checkNotNullParameter(sensorListener, "sensorListener");
            if (Intrinsics.areEqual(c1833610xhs.f3800m, sensorListener)) {
                c1833610xhs.f3800m = null;
            }
        }
        ((ArrayList) c1751090vYm.LIZJ).clear();
        if (c1751090vYm.LJIIIIZZ) {
            C532290KnQ.LIZIZ();
            GlobalMsgObserver.a.removeObserver((C530260Kk9) c1751090vYm.LJIIJ.getValue());
        }
        C1751110vYo c1751110vYo = this.LIZLLL;
        ((ArrayList) c1751110vYo.LIZIZ).clear();
        if (c1751110vYo.LJIIIIZZ) {
            C532290KnQ.LIZIZ();
            GlobalMsgObserver.a.removeObserver((C530080Kjr) c1751110vYo.LJIIJ.getValue());
        }
        CopyOnWriteArrayList<InterfaceC1751380vZF> copyOnWriteArrayList = this.LJ;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
    }

    public final void LIZ(InterfaceC1751380vZF interfaceC1751380vZF) {
        if (!this.LJ.contains(interfaceC1751380vZF)) {
            this.LJ.add(interfaceC1751380vZF);
        }
    }

    public final void LJIILLIIL(InterfaceC1751380vZF interfaceC1751380vZF) {
        if (this.LJ.contains(interfaceC1751380vZF)) {
            this.LJ.remove(interfaceC1751380vZF);
        }
    }

    public final AudioTextStatus LJFF(String str) {
        C1751110vYo c1751110vYo = this.LIZLLL;
        if (c1751110vYo.LIZLLL.containsKey(str)) {
            return c1751110vYo.LIZLLL.get(str);
        }
        return null;
    }

    public final void LJII(Message message) {
        String uuid;
        C1751110vYo c1751110vYo = this.LIZLLL;
        Message message2 = c1751110vYo.LJFF;
        if (message2 != null) {
            String uuid2 = message2.getUuid();
            if (message != null) {
                uuid = message.getUuid();
            } else {
                uuid = null;
            }
            if (Intrinsics.areEqual(uuid2, uuid)) {
                c1751110vYo.LJFF = null;
            }
        }
    }

    public final boolean LIZJ(Message message) {
        String uuid;
        Message message2 = this.LIZLLL.LJFF;
        if (message2 != null) {
            String uuid2 = message2.getUuid();
            if (message != null) {
                uuid = message.getUuid();
            } else {
                uuid = null;
            }
            if (Intrinsics.areEqual(uuid2, uuid) && (message == null || !C1746570vRU.LIZLLL(message))) {
                return true;
            }
        }
        return false;
    }

    public final void LJIILJJIL(String str) {
        if (this.LJII) {
            InterfaceC1726660uvN interfaceC1726660uvN = this.LJIIIIZZ;
            if (interfaceC1726660uvN != null) {
                interfaceC1726660uvN.LJIIIIZZ(true, LJIIJ());
            }
        } else {
            this.LJI.LJIIIIZZ(true, LJIIJ());
        }
        this.LJIILIIL.LJI(str, true);
        this.LJIILJJIL.LJFF(str, true);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0vYy] */
    public final void LJIIIZ(AudioUiApi audioUiApi) {
        int iIntValue = ((Number) ABImVoiceLengthLimitExp.LIZ.getValue()).intValue();
        if (iIntValue > 0) {
            if (this.LJII) {
                InterfaceC1726660uvN interfaceC1726660uvN = this.LJIIIIZZ;
                if (interfaceC1726660uvN != null) {
                    interfaceC1726660uvN.LJI(iIntValue);
                }
            } else {
                this.LJI.LIZIZ = iIntValue;
            }
        }
        C1833610xhs c1833610xhs = this.LJIILIIL.LIZ;
        c1833610xhs.getClass();
        if (!ImAudioFixSensorSetting.LIZ()) {
            c1833610xhs.LJIIIZ("obtainManager");
        }
        this.LIZ = audioUiApi;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new CountDownTimer() { // from class: X.0vYy
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    AudioUiApi audioUiApi2 = this.LIZ.LIZ;
                    if (audioUiApi2 != null) {
                        audioUiApi2.notifyAlready60s();
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            {
                super(60000L, 20L);
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                float fLJIIIZ;
                C1751100vYn c1751100vYn = this.LIZ;
                if (c1751100vYn.LJII) {
                    fLJIIIZ = c1751100vYn.LJIIIIZZ.LJIIIZ();
                } else {
                    fLJIIIZ = c1751100vYn.LJI.LJIIIZ();
                }
                AudioUiApi audioUiApi2 = this.LIZ.LIZ;
                if (audioUiApi2 != null) {
                    if (j <= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        audioUiApi2.setCountDownFrom10s(j);
                    }
                    this.LIZ.LIZ.setVolumeLevel(fLJIIIZ);
                }
                List<Float> list = this.LIZ.LIZIZ;
                if (list != null) {
                    ((ArrayList) list).add(Float.valueOf(fLJIIIZ));
                }
            }
        };
    }

    public final void LJIJ(String str) {
        IAudioRecordProxyService iAudioRecordProxyService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("starRecord");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        this.LJIILIIL.LJI("mRecordManager start", false);
        this.LJIILIIL.LIZ.LJIILLIIL();
        if (this.LJII) {
            if (this.LJIIJ == null && (this.LJIIIZ || ((iAudioRecordProxyService = this.LJIIL) != null && iAudioRecordProxyService.LIZJ()))) {
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "starRecord, create ByteAudioKitManager", null);
                this.LJIIJ = new C2385081IId(new C1751590vZa(this));
                int iIntValue = ((Number) ABImVoiceLengthLimitExp.LIZ.getValue()).intValue();
                if (iIntValue > 0) {
                    this.LJIIJ.LIZIZ = iIntValue;
                }
                this.LJIIIIZZ = this.LJIIJ;
            } else {
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "not update currentRecordManager", null);
            }
            this.LJIIIIZZ.start(str);
            return;
        }
        this.LJI.start(str);
    }

    public final List<Float> LJ(long j) {
        Integer numLIZ;
        if (this.LIZIZ != null && (numLIZ = C1076620e0v.LIZ(Integer.valueOf((int) (j / 1000)))) != null) {
            int iIntValue = numLIZ.intValue();
            int size = ((ArrayList) this.LIZIZ).size();
            int i = 0;
            if (iIntValue != 0 && size != 0) {
                int iCeil = (int) Math.ceil(size / iIntValue);
                ArrayList arrayList = new ArrayList(iIntValue);
                for (int i2 = 0; i2 < iIntValue; i2++) {
                    int i3 = (i2 * iCeil) + (iCeil / 2);
                    int i4 = (iCeil - 1) / 2;
                    int i5 = i3 - i4;
                    if (i5 <= 0) {
                        i5 = 0;
                    }
                    int i6 = i3 + i4;
                    int i7 = size - 1;
                    if (i6 > i7) {
                        i6 = i7;
                    }
                    float fFloatValue = 0.0f;
                    if (i5 <= i6 && i6 < size) {
                        while (i5 <= i6) {
                            Float f = (Float) ((ArrayList) this.LIZIZ).get(i5);
                            if (f != null) {
                                fFloatValue += f.floatValue();
                            }
                            i5++;
                        }
                    }
                    arrayList.add(Float.valueOf(fFloatValue / iCeil));
                }
                return arrayList;
            }
            if (size >= iIntValue && iIntValue > 0) {
                int i8 = size / iIntValue;
                ArrayList arrayList2 = new ArrayList(iIntValue);
                while (i < size && arrayList2.size() <= iIntValue) {
                    int i9 = i + 1;
                    if (i9 % i8 == 0) {
                        arrayList2.add(((ArrayList) this.LIZIZ).get(i));
                    }
                    i = i9;
                }
                return arrayList2;
            }
            return null;
        }
        return null;
    }

    public final void LJIIZILJ(Message message, float f) {
        if (message == null) {
            return;
        }
        this.LJIILIIL.LJFF(message, f);
    }

    public final void LIZIZ(AudioRecordStatus audioRecordStatus, C1751630vZe c1751630vZe) {
        CopyOnWriteArrayList<InterfaceC1751380vZF> copyOnWriteArrayList = this.LJ;
        if (copyOnWriteArrayList != null) {
            Iterator<InterfaceC1751380vZF> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(audioRecordStatus, c1751630vZe);
            }
        }
    }

    public final void LJIJJ(Message message, String str) {
        C1751090vYm c1751090vYm = this.LJIILIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("user play");
        sb.append(str);
        c1751090vYm.LJII(message, false, StringBuilderCache.release(sb), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(java.util.List<com.bytedance.im.core.model.Message> r13, kotlin.jvm.functions.Function0<kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1751100vYn.LJIJJLI(java.util.List, kotlin.jvm.functions.Function0):void");
    }
}

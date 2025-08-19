package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.audio.IAudioServiceFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.gamora.editor.sticker.read.streamtts.TTSStreamService;
import java.io.File;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882650yyy implements InterfaceC1882700yz3 {
    public boolean LIZ;
    public boolean LIZIZ;
    public InterfaceC1101350eeo LIZJ;
    public String LIZLLL;

    @Override // X.InterfaceC1882700yz3
    public final boolean LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1882700yz3
    public final String LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1882700yz3
    public final void cancel() {
        ToolsLogUtil.d(ToolsLogBusiness.StreamTTS.INSTANCE, "TTSStreamFetchImpl cancel");
        Lazy<TTSStreamService> lazy = TTSStreamService.LIZIZ;
        ((InterfaceC1882660yyz) IAudioServiceFactory.DefaultImpls.getAudioService$default(C1882670yz0.LIZ(), null, 1, null)).LJII();
        LIZLLL(false);
        this.LIZLLL = null;
    }

    @Override // X.InterfaceC1882700yz3
    public final void destroy() {
        ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
        ToolsLogUtil.d(streamTTS, "TTSStreamFetchImpl destroy");
        Lazy<TTSStreamService> lazy = TTSStreamService.LIZIZ;
        ((InterfaceC1882660yyz) IAudioServiceFactory.DefaultImpls.getAudioService$default(C1882670yz0.LIZ(), null, 1, null)).destroy();
        LIZLLL(false);
        this.LIZLLL = null;
        this.LIZIZ = false;
        ToolsLogUtil.d(streamTTS, "TTSStreamFetchImpl destroy end.");
    }

    public final void LIZLLL(boolean z) {
        ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("----------changeDownloading:");
        sb.append(z);
        ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb));
        this.LIZ = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0yyx] */
    @Override // X.InterfaceC1882700yz3
    public final void LIZIZ(String text, String speakerId, Float f, String creationId, boolean z, InterfaceC1101350eeo callback) {
        int iLJFF;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(speakerId, "speakerId");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZJ = callback;
        String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(creationId, DraftResourceType.READ_TEXT_AUDIO);
        if (!new File(strLIZIZ).exists()) {
            new File(strLIZIZ).mkdirs();
        }
        String absolutePath = new File(strLIZIZ).getAbsolutePath();
        if (absolutePath == null) {
            return;
        }
        LIZLLL(true);
        this.LIZLLL = speakerId;
        ToolsLogBusiness.StreamTTS streamTTS = ToolsLogBusiness.StreamTTS.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchTTS-->isInit:");
        sb.append(this.LIZIZ);
        ToolsLogUtil.d(streamTTS, StringBuilderCache.release(sb));
        if (!this.LIZIZ) {
            Lazy<TTSStreamService> lazy = TTSStreamService.LIZIZ;
            iLJFF = ((InterfaceC1882660yyz) IAudioServiceFactory.DefaultImpls.getAudioService$default(C1882670yz0.LIZ(), null, 1, null)).LJFF(absolutePath, new InterfaceC1101350eeo() { // from class: X.0yyx
                @Override // X.InterfaceC1101350eeo
                public final void LIZJ(int i) {
                    InterfaceC1101350eeo interfaceC1101350eeo = this.LIZ.LIZJ;
                    if (interfaceC1101350eeo != null) {
                        interfaceC1101350eeo.LIZJ(i);
                    }
                }

                @Override // X.InterfaceC1101350eeo
                public final void LIZLLL(int i) {
                    InterfaceC1101350eeo interfaceC1101350eeo = this.LIZ.LIZJ;
                    if (interfaceC1101350eeo != null) {
                        interfaceC1101350eeo.LIZLLL(i);
                    }
                }

                @Override // X.InterfaceC1101350eeo
                public final void onCancel(int i) {
                    ToolsLogUtil.d(ToolsLogBusiness.StreamTTS.INSTANCE, "TTSStreamFetchImpl onCancel");
                    InterfaceC1101350eeo interfaceC1101350eeo = this.LIZ.LIZJ;
                    if (interfaceC1101350eeo != null) {
                        interfaceC1101350eeo.onCancel(i);
                    }
                    this.LIZ.LIZLLL(false);
                    this.LIZ.LIZLLL = null;
                }

                @Override // X.InterfaceC1101350eeo
                public final void LJ(int i, String result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    InterfaceC1101350eeo interfaceC1101350eeo = this.LIZ.LIZJ;
                    if (interfaceC1101350eeo != null) {
                        interfaceC1101350eeo.LJ(i, result);
                    }
                }

                @Override // X.InterfaceC1101350eeo
                public final void LIZ(int i, int i2, String msg, String str) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    ToolsLogUtil.d(ToolsLogBusiness.StreamTTS.INSTANCE, "TTSStreamFetchImpl onFailure");
                    InterfaceC1101350eeo interfaceC1101350eeo = this.LIZ.LIZJ;
                    if (interfaceC1101350eeo != null) {
                        interfaceC1101350eeo.LIZ(i, i2, msg, str);
                    }
                    this.LIZ.LIZLLL(false);
                    this.LIZ.LIZLLL = null;
                }

                @Override // X.InterfaceC1101350eeo
                public final void LIZIZ(int i, String outFile, String speakerId2, String str, boolean z2) {
                    Intrinsics.checkNotNullParameter(outFile, "outFile");
                    Intrinsics.checkNotNullParameter(speakerId2, "speakerId");
                    ToolsLogUtil.d(ToolsLogBusiness.StreamTTS.INSTANCE, "TTSStreamFetchImpl onSuccess");
                    C1882650yyy c1882650yyy = this.LIZ;
                    InterfaceC1101350eeo interfaceC1101350eeo = c1882650yyy.LIZJ;
                    if (interfaceC1101350eeo != null) {
                        String str2 = c1882650yyy.LIZLLL;
                        if (str2 == null) {
                            str2 = "";
                        }
                        interfaceC1101350eeo.LIZIZ(i, outFile, str2, str, false);
                    }
                    this.LIZ.LIZLLL(false);
                    this.LIZ.LIZLLL = null;
                }
            });
        } else {
            iLJFF = 0;
        }
        if (iLJFF == 0) {
            this.LIZIZ = true;
            Lazy<TTSStreamService> lazy2 = TTSStreamService.LIZIZ;
            ((InterfaceC1882660yyz) IAudioServiceFactory.DefaultImpls.getAudioService$default(C1882670yz0.LIZ(), null, 1, null)).LJIIJJI(text, speakerId, "", z);
        } else {
            InterfaceC1101350eeo interfaceC1101350eeo = this.LIZJ;
            if (interfaceC1101350eeo == null) {
                return;
            }
            interfaceC1101350eeo.LIZ(1, iLJFF, "", null);
        }
    }
}

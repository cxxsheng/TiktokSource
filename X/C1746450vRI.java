package X;

import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioNewContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.List;

/* renamed from: X.0vRI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746450vRI extends AbstractC1746400vRD {
    public CallbackRunnable _d_p;
    public final Handler l;

    /* renamed from: m, reason: collision with root package name */
    public final EncryptAudioNewContent f3725m;
    public final Message n;
    public String o;
    public final String p;

    @Override // X.AbstractC1746400vRD
    public final String LJIJJLI() {
        if (TextUtils.isEmpty(this.f)) {
            this.f = C1745010vOy.LJ(this.n);
        }
        return this.f;
    }

    @Override // X.AbstractC1746400vRD, X.RunnableC1744890vOm, java.lang.Runnable
    public final void run() throws InterruptedException {
        if (this.f3725m != null && this.n != null && this.l != null) {
            super.run();
        } else {
            CrashlyticsWrapper.log("log_message_audio_erroraudio message、 content or handler is null");
        }
    }

    @Override // X.AbstractC1746400vRD, X.InterfaceC1746370vRA
    public final void LIZJ(final C558620Lon c558620Lon) {
        super.LIZJ(c558620Lon);
        this.l.post(new Runnable() { // from class: X.0vRL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.b.n.isSelf()) {
                    this.b.n.setMsgStatus(3);
                }
                C1746570vRU.LJIIIIZZ(this.b.n);
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                Message message = this.b.n;
                if (message != null) {
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJJIFFI(UserBox.TYPE, message.getUuid());
                    c1849320y7D.LJJIFFI("conversation_id", this.b.n.getConversationId());
                }
                C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D2.LJJIFFI("url", GsonUtil.LJIIJJI(this.b.e));
                c1849320y7D2.LJJIFFI("from", this.b.p);
                c1849320y7D2.LJIJJLI(SystemClock.elapsedRealtime() - this.b.j, "down_duration");
                C558620Lon c558620Lon2 = c558620Lon;
                if (c558620Lon2 != null) {
                    c1849320y7D2.LJI(c558620Lon2.LIZ, "error_stage");
                    c1849320y7D2.LJI(c558620Lon.LIZIZ, "error_code");
                    c1849320y7D2.LJJIFFI("error_msg", c558620Lon.LIZJ);
                    c1849320y7D2.LJJIFFI("error_source", c558620Lon.LIZLLL);
                }
                C1724830usQ.LIZ("encrypt_audio", false, c1849320y7D2);
            }
        });
        LJIILIIL();
    }

    @Override // X.AbstractC1746400vRD
    public final boolean LJIILJJIL(String str) {
        File file;
        if (this.n.getMsgStatus() == 2) {
            file = new File(this.f, LJJI(str));
        } else {
            file = new File(str);
        }
        if (file.exists()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1746400vRD
    public final String LJJI(String str) {
        if (this.f3725m != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.f3725m.getMd5());
            sb.append(".m4a");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(".m4a");
        return StringBuilderCache.release(sb2);
    }

    @Override // X.AbstractC1746400vRD
    public final String LJIJJ(String str) {
        List<Attachment> attachments;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/");
        sb.append(this.f3725m.getMd5());
        sb.append(".m4a");
        String strRelease = StringBuilderCache.release(sb);
        if (this.n.isSelf() && (attachments = this.n.getAttachments()) != null && attachments.size() > 0) {
            Attachment attachment = attachments.get(0);
            if (this.n.getMsgStatus() == 3) {
                if (C1900090zR6.LJIILL(attachment.getLocalPath())) {
                    return attachment.getLocalPath();
                }
                return C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), attachment.getLocalPath());
            }
            return strRelease;
        }
        return strRelease;
    }

    @Override // X.AbstractC1746400vRD, X.InterfaceC1746370vRA
    public final void onSuccess(final String str, final UrlModel urlModel) {
        List<Attachment> attachments;
        LJIILIIL();
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str2 = this.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("/");
        sb.append("e_");
        sb.append(this.f3725m.getMd5());
        sb.append(".m4a");
        String strRelease = StringBuilderCache.release(sb);
        if (this.n.isSelf() && (attachments = this.n.getAttachments()) != null && attachments.size() > 0) {
            Attachment attachment = attachments.get(0);
            if (this.n.getMsgStatus() == 3) {
                strRelease = C1900090zR6.LJIILL(attachment.getLocalPath()) ? attachment.getLocalPath() : C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), attachment.getLocalPath());
            }
        }
        this.o = strRelease;
        if (C445980HUb.LIZ(str, strRelease, this.f3725m.getSkey())) {
            boolean zLJIJJ = FileHelper.LJIJJ(str);
            boolean zLJIL = FileHelper.LJIL(this.o, str);
            if (zLJIJJ && zLJIL) {
                this.n.setContent(GsonUtil.LJIIJJI(this.f3725m));
                this.l.post(new Runnable() { // from class: X.0vRN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!this.d.n.isSelf()) {
                            this.d.n.setMsgStatus(2);
                        }
                        C1746570vRU.LJFF(this.d.n, str);
                        C1746570vRU.LJIIIIZZ(this.d.n);
                        InterfaceC1746370vRA interfaceC1746370vRA = this.d.h;
                        if (interfaceC1746370vRA != null) {
                            interfaceC1746370vRA.onSuccess(str, urlModel);
                        }
                        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                        Message message = this.d.n;
                        if (message != null) {
                            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                            c1849320y7D.LJJIFFI(UserBox.TYPE, message.getUuid());
                            c1849320y7D.LJJIFFI("conversation_id", this.d.n.getConversationId());
                        }
                        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
                        c1849320y7D2.LJJIFFI("url", GsonUtil.LJIIJJI(this.d.e));
                        c1849320y7D2.LJJIFFI("from", this.d.p);
                        c1849320y7D2.LJIJJLI(jElapsedRealtime - this.d.j, "down_duration");
                        c1849320y7D2.LJIJJLI(SystemClock.elapsedRealtime() - jElapsedRealtime, "decrypt_duration");
                        C1724830usQ.LIZ("encrypt_audio", true, c1849320y7D2);
                    }
                });
                return;
            }
            InterfaceC1746370vRA interfaceC1746370vRA = this.h;
            if (interfaceC1746370vRA == null) {
                return;
            }
            C558610Lom c558610Lom = new C558610Lom(4);
            c558610Lom.LIZ(-27L);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("audio File removeSuccess = ");
            sb2.append(zLJIJJ);
            sb2.append(" renameSuccess = ");
            sb2.append(zLJIL);
            String strRelease2 = StringBuilderCache.release(sb2);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZJ = strRelease2;
            c558620Lon.LIZLLL = "decrypt";
            interfaceC1746370vRA.LIZJ(c558620Lon);
            return;
        }
        InterfaceC1746370vRA interfaceC1746370vRA2 = this.h;
        if (interfaceC1746370vRA2 == null) {
            return;
        }
        C558610Lom c558610Lom2 = new C558610Lom(4);
        c558610Lom2.LIZ(-28L);
        C558620Lon c558620Lon2 = c558610Lom2.LIZ;
        c558620Lon2.LIZLLL = "decrypt";
        interfaceC1746370vRA2.LIZJ(c558620Lon2);
    }

    public C1746450vRI(TransmitHandler transmitHandler, EncryptAudioNewContent encryptAudioNewContent, Message message, String str) {
        this.l = transmitHandler;
        this.f3725m = encryptAudioNewContent;
        this.n = message;
        this.e = encryptAudioNewContent.getUrl();
        this.a = AbstractC1746400vRD.LJIL(message);
        this.p = str;
    }
}

package X;

import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.List;

/* renamed from: X.0vRE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746410vRE extends AbstractC1746400vRD {
    public CallbackRunnable _d_p;
    public final Handler l;

    /* renamed from: m, reason: collision with root package name */
    public final AudioContent f3724m;
    public final Message n;
    public final String o;

    @Override // X.AbstractC1746400vRD
    public final String LJIJJLI() {
        if (TextUtils.isEmpty(this.f)) {
            this.f = C1745010vOy.LJ(this.n);
        }
        return this.f;
    }

    @Override // X.AbstractC1746400vRD
    public final String LJJI(String str) {
        return C1745010vOy.LIZLLL(this.f3724m, str);
    }

    @Override // X.AbstractC1746400vRD, X.InterfaceC1746370vRA
    public final void LIZJ(final C558620Lon c558620Lon) {
        super.LIZJ(c558620Lon);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFail error = ");
        sb.append(c558620Lon);
        IMLog.i(StringBuilderCache.release(sb));
        this.l.post(new Runnable() { // from class: X.0vRF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Message message = this.b.n;
                if (message != null && !message.isSelf()) {
                    this.b.n.setMsgStatus(3);
                }
                C1746570vRU.LJIIIIZZ(this.b.n);
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                Message message2 = this.b.n;
                if (message2 != null) {
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJJIFFI(UserBox.TYPE, message2.getUuid());
                    c1849320y7D.LJJIFFI("conversation_id", this.b.n.getConversationId());
                }
                C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D2.LJJIFFI("url", GsonUtil.LJIIJJI(this.b.e));
                c1849320y7D2.LJJIFFI("from", this.b.o);
                c1849320y7D2.LJIJJLI(SystemClock.elapsedRealtime() - this.b.j, "down_duration");
                C558620Lon c558620Lon2 = c558620Lon;
                if (c558620Lon2 != null) {
                    c1849320y7D2.LJI(c558620Lon2.LIZ, "error_stage");
                    c1849320y7D2.LJI(c558620Lon.LIZIZ, "error_code");
                    c1849320y7D2.LJJIFFI("error_msg", c558620Lon.LIZJ);
                    c1849320y7D2.LJJIFFI("error_source", c558620Lon.LIZLLL);
                }
                C1724830usQ.LIZ("audio", false, c1849320y7D2);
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
    public final String LJIJJ(String str) {
        List<Attachment> attachments;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("/");
        sb.append(C1745010vOy.LIZLLL(this.f3724m, null));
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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess filePath = ");
        sb.append(str);
        sb.append(" urlModel = ");
        sb.append(urlModel);
        IMLog.i(StringBuilderCache.release(sb));
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.n.setContent(GsonUtil.LJIIJJI(this.f3724m));
        this.l.post(new Runnable() { // from class: X.0vRG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onSuccess post audioMessage = ");
                sb2.append(this.d.n);
                IMLog.i(StringBuilderCache.release(sb2));
                Message message = this.d.n;
                if (message != null && !message.isSelf()) {
                    this.d.n.setMsgStatus(2);
                }
                Message message2 = this.d.n;
                if (message2 != null) {
                    C1746570vRU.LJFF(message2, str);
                }
                C1746570vRU.LJIIIIZZ(this.d.n);
                InterfaceC1746370vRA interfaceC1746370vRA = this.d.h;
                if (interfaceC1746370vRA != null) {
                    interfaceC1746370vRA.onSuccess(str, urlModel);
                }
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                Message message3 = this.d.n;
                if (message3 != null) {
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJJIFFI(UserBox.TYPE, message3.getUuid());
                    c1849320y7D.LJJIFFI("conversation_id", this.d.n.getConversationId());
                }
                C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D2.LJJIFFI("url", GsonUtil.LJIIJJI(this.d.e));
                c1849320y7D2.LJJIFFI("from", this.d.o);
                c1849320y7D2.LJIJJLI(jElapsedRealtime - this.d.j, "down_duration");
                C1724830usQ.LIZ("audio", true, c1849320y7D2);
            }
        });
        LJIILIIL();
    }

    public C1746410vRE(TransmitHandler transmitHandler, AudioContent audioContent, Message message, String str) {
        this.l = transmitHandler;
        this.f3724m = audioContent;
        this.n = message;
        this.e = audioContent.getUrl();
        this.a = AbstractC1746400vRD.LJIL(message);
        this.i = 120000L;
        this.o = str;
    }
}

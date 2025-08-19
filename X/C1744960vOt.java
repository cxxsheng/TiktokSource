package X;

import Y.ARunnableS166S0200000_34;
import Y.ARunnableS370S0100000_34;
import android.os.Handler;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioNewContent;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.RetryUploadItemCenter;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.0vOt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744960vOt extends C1744820vOf implements InterfaceC1746620vRZ {
    public CallbackRunnable _d_p;
    public final Handler h;
    public final Message i;
    public final EncryptAudioNewContent j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public long f3718m;
    public long n;
    public double o;

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @Override // X.RunnableC1744890vOm, java.lang.Runnable
    public final void run() {
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            if (RetryUploadItemCenter.LJIIIIZZ(this)) {
                IMLog.i("handle upload in the future");
                return;
            }
            C1745020vOz.LIZ(R.string.__res_0x7f114529, C1740710vI2.LIZJ());
            C558610Lom c558610Lom = new C558610Lom(3);
            c558610Lom.LIZ(-2L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "EncryptAudioNewUploadItem";
            LIZJ(c558620Lon);
            return;
        }
        if (TextUtils.isEmpty(this.k)) {
            C558610Lom c558610Lom2 = new C558610Lom(3);
            c558610Lom2.LIZ(-8L);
            C558620Lon c558620Lon2 = c558610Lom2.LIZ;
            c558620Lon2.LIZLLL = "EncryptAudioNewUploadItem";
            LIZJ(c558620Lon2);
            return;
        }
        this.f3718m = System.currentTimeMillis();
        this.o = C1900090zR6.LJIIJJI(this.k);
        UploadManager.LIZJ().LJ(this.k, this);
    }

    public final boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C1744970vOu) && (str = this.a) != null && str.equals(((RunnableC1744890vOm) obj).a)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        LJIILIIL();
        if (RetryUploadItemCenter.LJIIL(this, c558620Lon)) {
            return;
        }
        Message message = this.i;
        if (message != null) {
            message.setMsgStatus(3);
            this.h.post(new ARunnableS370S0100000_34(this, 6));
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        Message message2 = this.i;
        if (message2 != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI(UserBox.TYPE, message2.getUuid());
            c1849320y7D.LJJIFFI("conversation_id", this.i.getConversationId());
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("upload_method", LJIILJJIL());
        c1849320y7D2.LJIJJLI(System.currentTimeMillis() - this.f3718m, "upload_duration");
        c1849320y7D2.LJI(Boolean.valueOf(this.d), "is_auto_retry");
        c1849320y7D2.LJJIFFI("upload_type", "tt_uploader");
        c1849320y7D2.LJI(Double.valueOf(this.o), "origin_size");
        c1849320y7D2.LJJIFFI("log_extra", this.k);
        if (c558620Lon != null) {
            c1849320y7D2.LJI(c558620Lon.LIZ, "error_stage");
            c1849320y7D2.LJI(c558620Lon.LIZIZ, "error_code");
            c1849320y7D2.LJJIFFI("error_msg", c558620Lon.LIZJ);
            c1849320y7D2.LJJIFFI("error_source", c558620Lon.LIZLLL);
        }
        C1724830usQ.LIZIZ("encrypt_audio", false, c1849320y7D2);
    }

    @Override // X.InterfaceC1746620vRZ
    public final void LJIIJJI(EncryptUrlModel encryptUrlModel, String str) {
        LJIILIIL();
        RetryUploadItemCenter.LJIIIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.l);
        sb.append("/");
        sb.append(this.j.getMd5());
        sb.append(".m4a");
        C1745010vOy.LJFF(this.i, StringBuilderCache.release(sb), this.l, str);
        this.j.setUrl(encryptUrlModel);
        this.j.setSkey(encryptUrlModel.getSkey());
        this.j.setTkey(encryptUrlModel.getOid());
        this.i.setContent(GsonUtil.LJIIJJI(this.j));
        this.i.setMsgStatus(1);
        this.n = System.currentTimeMillis() - this.f3718m;
        LruCache<String, C1744800vOd> lruCache = C1727060uw1.LIZ;
        C1727060uw1.LIZLLL(this.i.getUuid(), Long.valueOf(this.e), Long.valueOf(this.n), this.d, Double.valueOf(this.o));
        this.h.post(new ARunnableS166S0200000_34(this, encryptUrlModel, 1));
    }

    public C1744960vOt(TransmitHandler transmitHandler, EncryptAudioNewContent encryptAudioNewContent, Message message) {
        String localPath;
        List<Attachment> attachments;
        this.h = transmitHandler;
        this.j = encryptAudioNewContent;
        this.i = message;
        if (message != null && (attachments = message.getAttachments()) != null && attachments.size() > 0) {
            localPath = attachments.get(0).getLocalPath();
        } else {
            localPath = null;
        }
        this.k = localPath;
        this.l = C1745010vOy.LJ(message);
        this.a = C1744820vOf.LJIJJ(message);
    }
}

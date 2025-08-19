package X;

import Y.ARunnableS166S0200000_34;
import Y.ARunnableS370S0100000_34;
import android.os.Handler;
import android.text.TextUtils;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioNewContent;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.RetryUploadItemCenter;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0vOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744950vOs extends C1744990vOw implements InterfaceC1746620vRZ {
    public CallbackRunnable _d_p;
    public final EncryptAudioNewContent k;
    public final Message l;

    /* renamed from: m, reason: collision with root package name */
    public final Handler f3717m;
    public final String n;
    public long o;
    public long p;
    public double q;

    @Override // X.C1744990vOw, X.RunnableC1744890vOm, java.lang.Runnable
    public final void run() {
        int iOptInt;
        if (!LJIJJLI(this.h)) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            if (RetryUploadItemCenter.LJIIIIZZ(this)) {
                IMLog.i("handle upload in the future");
                return;
            }
            C1745020vOz.LIZ(R.string.__res_0x7f114529, C1740710vI2.LIZJ());
            C558610Lom c558610Lom = new C558610Lom(3);
            c558610Lom.LIZ(-2L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "ImNewEncryptAudioUploadItem";
            LIZJ(c558620Lon);
            return;
        }
        this.o = System.currentTimeMillis();
        this.q = C1900090zR6.LJIIJJI(this.h);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C2320651Fls c2320651Fls = this.i;
            String str = this.h;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Constants.LIZ);
            sb.append("im/audio/upload/");
            String strLIZIZ = c2320651Fls.LIZIZ(this, str, StringBuilderCache.release(sb), new C1745140vPB(this));
            if (!TextUtils.isEmpty(strLIZIZ) && strLIZIZ.equals("retry_upload")) {
                IMLog.i("upload retry");
                return;
            }
            if (TextUtils.isEmpty(strLIZIZ)) {
                IMLog.LIZJ("upload response is null");
                return;
            }
            EncryptUrlModel encryptUrlModel = new EncryptUrlModel();
            try {
                JSONObject jSONObject = new JSONObject(strLIZIZ);
                if (jSONObject.has("status_code")) {
                    iOptInt = jSONObject.optInt("status_code");
                    if (iOptInt == 0) {
                        C964680b6N c964680b6N = (C964680b6N) GsonUtil.LJ(C964680b6N.class, JSONObjectProtectorUtils.getString(jSONObject, "data"));
                        if (c964680b6N != null && c964680b6N.LIZLLL() != null && !c964680b6N.LIZLLL().isEmpty()) {
                            encryptUrlModel.setMd5(c964680b6N.LIZ());
                            encryptUrlModel.setSkey(c964680b6N.LIZIZ());
                            encryptUrlModel.setOid(c964680b6N.LIZJ());
                            encryptUrlModel.setSize(C1900090zR6.LJIIIIZZ(this.h));
                            this.p = System.currentTimeMillis() - jCurrentTimeMillis;
                            LJIIJJI(encryptUrlModel, this.h);
                            return;
                        }
                        C558610Lom c558610Lom2 = new C558610Lom(3);
                        c558610Lom2.LIZ(-13L);
                        C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                        c558620Lon2.LIZLLL = "ImNewEncryptAudioUploadItem";
                        LIZJ(c558620Lon2);
                        return;
                    }
                } else {
                    iOptInt = -1;
                }
                C558610Lom c558610Lom3 = new C558610Lom(3);
                c558610Lom3.LIZ(iOptInt);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                c558620Lon3.LIZJ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                c558620Lon3.LIZLLL = "ImNewEncryptAudioUploadItem";
                LIZJ(c558620Lon3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.au.imn", "ru", "java/lang/Exception", ProfileManager.VERSION);
                C558610Lom c558610Lom4 = new C558610Lom(3);
                c558610Lom4.LIZ(-1L);
                c558610Lom4.LIZIZ(e);
                C558620Lon c558620Lon4 = c558610Lom4.LIZ;
                c558620Lon4.LIZLLL = "ImNewEncryptAudioUploadItem";
                LIZJ(c558620Lon4);
                C559630LqQ.LIZJ(e);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.mediaselectpage.sender.au.imn", "ru", "java/lang/Exception", ProfileManager.VERSION);
            C558610Lom c558610Lom5 = new C558610Lom(3);
            c558610Lom5.LIZ(-1L);
            c558610Lom5.LIZIZ(e2);
            C558620Lon c558620Lon5 = c558610Lom5.LIZ;
            c558620Lon5.LIZLLL = "ImNewEncryptAudioUploadItem";
            LIZJ(c558620Lon5);
            C559630LqQ.LIZJ(e2);
        }
    }

    @Override // X.C1744990vOw
    public final void LJIL(long j) {
        this.p = j;
    }

    @Override // X.C1744990vOw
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

    @Override // X.C1744990vOw, X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        super.LIZJ(c558620Lon);
        if (RetryUploadItemCenter.LJIIL(this, c558620Lon)) {
            return;
        }
        this.l.setMsgStatus(3);
        this.f3717m.post(new ARunnableS370S0100000_34(this, 8));
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        Message message = this.l;
        if (message != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI(UserBox.TYPE, message.getUuid());
            c1849320y7D.LJJIFFI("conversation_id", this.l.getConversationId());
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("upload_method", LJIILJJIL());
        c1849320y7D2.LJIJJLI(System.currentTimeMillis() - this.o, "upload_duration");
        c1849320y7D2.LJI(Boolean.valueOf(this.d), "is_auto_retry");
        c1849320y7D2.LJJIFFI("upload_type", "rx_uploader");
        c1849320y7D2.LJI(Double.valueOf(C1900090zR6.LJIIJJI(this.h)), "origin_size");
        c1849320y7D2.LJJIFFI("log_extra", this.h);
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
        InterfaceC558370LoO interfaceC558370LoO = this.f;
        if (interfaceC558370LoO != null && (interfaceC558370LoO instanceof InterfaceC1745070vP4)) {
            ((InterfaceC1745070vP4) interfaceC558370LoO).LJ(encryptUrlModel, str);
        }
        LJIILIIL();
        RetryUploadItemCenter.LJIIIZ(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.n);
        sb.append("/");
        sb.append(this.k.getMd5());
        sb.append(".m4a");
        C1745010vOy.LJFF(this.l, StringBuilderCache.release(sb), this.n, str);
        this.k.setUrl(encryptUrlModel);
        this.k.setSkey(encryptUrlModel.getSkey());
        this.k.setTkey(encryptUrlModel.getOid());
        this.l.setContent(GsonUtil.LJIIJJI(this.k));
        this.l.setMsgStatus(1);
        this.p = System.currentTimeMillis() - this.o;
        LruCache<String, C1744800vOd> lruCache = C1727060uw1.LIZ;
        C1727060uw1.LIZLLL(this.l.getUuid(), Long.valueOf(this.e), Long.valueOf(this.p), this.d, Double.valueOf(this.q));
        this.f3717m.post(new ARunnableS166S0200000_34(this, encryptUrlModel, 3));
    }

    public C1744950vOs(TransmitHandler transmitHandler, EncryptAudioNewContent encryptAudioNewContent, Message message) {
        String strLJIIJ;
        List<Attachment> attachments;
        this.f3717m = transmitHandler;
        this.k = encryptAudioNewContent;
        this.l = message;
        this.a = C1744820vOf.LJIJJ(message);
        if (message != null && (attachments = message.getAttachments()) != null && attachments.size() > 0) {
            Attachment attachment = attachments.get(0);
            if (C1900090zR6.LJIILL(attachment.getLocalPath())) {
                strLJIIJ = attachment.getLocalPath();
            } else {
                strLJIIJ = C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), attachment.getLocalPath());
            }
        } else {
            strLJIIJ = null;
        }
        this.h = strLJIIJ;
        this.n = C1745010vOy.LJ(message);
    }
}

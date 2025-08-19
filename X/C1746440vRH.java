package X;

import O.O;
import Y.AContinuationS13S1400000_34;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioContent;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioNewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.EncryptedVideoApiManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;

/* renamed from: X.0vRH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746440vRH extends C1745190vPG {
    public static final C1746520vRP LJFF = new AbstractC1744410vO0<C1746440vRH>() { // from class: X.0vRP
        @Override // X.AbstractC1744410vO0
        public final C1746440vRH LIZ() {
            return new C1746440vRH();
        }
    };

    public C1746440vRH() {
        this.LJ = "download_thread";
    }

    public static C1746440vRH LJ() {
        return LJFF.LIZIZ();
    }

    public static void LIZIZ() {
        IMLog2.LJIIJ(IMModuleTag.INIT, "start cleanOldExtDownloadCache", null);
        File file = new File(O.C(FileHelper.getCacheDir(C1740710vI2.LIZJ()).toString(), "/", C0FQE.LIZ(), "/im/audio/download/"));
        if (file.exists()) {
            FileHelper.LJIJ(file);
        }
        File file2 = new File(O.C(C1900090zR6.LJIILIIL().toString(), "/", C0FQE.LIZ(), "/im/audio/download/"));
        if (file2.exists()) {
            File fileLIZJ = C1745010vOy.LIZJ();
            try {
                if ((fileLIZJ.exists() || fileLIZJ.mkdirs()) && file2.renameTo(fileLIZJ)) {
                    IMLog.i(O.C("oldFile renameTo new path ", fileLIZJ.getAbsolutePath()));
                } else {
                    IMLog.i(O.C("oldFile renameTo failed old path ", file2.getAbsolutePath()));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.au.aud85", "cle1olext1dowca", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJ(e);
            }
        }
    }

    public final void LJI(final Message message) {
        if (message == null) {
            IMLog.LIZJ("preDownload chatMessage = null");
            return;
        }
        if (message.getMsgStatus() != 5) {
            return;
        }
        File fileLJ = C1746570vRU.LJ(message);
        if (fileLJ != null && fileLJ.exists()) {
            return;
        }
        if (this.LIZJ != null) {
            if (this.LIZJ.containsKey(AbstractC1746400vRD.LJIL(message))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preDownload isDownloading msgId = ");
                sb.append(message.getUuid());
                IMLog.LIZ(StringBuilderCache.release(sb));
                return;
            }
        }
        LIZLLL(message, new InterfaceC1746370vRA() { // from class: X.0vRO
            @Override // X.InterfaceC1746370vRA
            public final void LIZJ(C558620Lon c558620Lon) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preDownload onError info = ");
                sb2.append(c558620Lon);
                IMLog.LIZJ(StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC1746370vRA
            public final void LIZIZ(double d) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preDownload onProgress, msgId = ");
                sb2.append(message.getUuid());
                sb2.append(", percent = ");
                sb2.append(d);
                IMLog.i(StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC1746370vRA
            public final void onSuccess(String str, UrlModel urlModel) {
                IMLog.i("preDownload onSuccess");
            }
        }, "AudioMsgDownloadProcessor.preDownload");
    }

    public final void LIZJ(Message message, String str) {
        AbstractC1746400vRD abstractC1746400vRDLJFF;
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (baseContentLIZ != null && (abstractC1746400vRDLJFF = LJFF(message, baseContentLIZ, str)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(abstractC1746400vRDLJFF.LJIJJLI());
            sb.append("/");
            sb.append(abstractC1746400vRDLJFF.LJJI("download"));
            File file = new File(StringBuilderCache.release(sb));
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    public final AbstractC1746400vRD LJFF(Message message, BaseContent baseContent, String str) {
        if (baseContent instanceof EncryptAudioNewContent) {
            return new C1746450vRI(this.LIZ, (EncryptAudioNewContent) baseContent, message, str);
        }
        if (baseContent instanceof EncryptAudioContent) {
            return new C1746460vRJ(this.LIZ, (EncryptAudioContent) baseContent, message, str);
        }
        if (baseContent instanceof AudioContent) {
            return new C1746410vRE(this.LIZ, (AudioContent) baseContent, message, str);
        }
        return null;
    }

    public final void LIZLLL(Message message, InterfaceC1746370vRA interfaceC1746370vRA, String str) {
        if (message == null) {
            C558610Lom c558610Lom = new C558610Lom(4);
            c558610Lom.LIZ(-25L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "chatMessage null";
            interfaceC1746370vRA.LIZJ(c558620Lon);
            return;
        }
        if (this.LIZJ != null) {
            if (this.LIZJ.containsKey(AbstractC1746400vRD.LJIL(message)) && this.LIZJ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download isDownloading msgId = ");
                sb.append(message.getUuid());
                IMLog.i(StringBuilderCache.release(sb));
                RunnableC1744890vOm runnableC1744890vOm = this.LIZJ.get(AbstractC1746400vRD.LJIL(message));
                if (runnableC1744890vOm instanceof AbstractC1746400vRD) {
                    ((AbstractC1746400vRD) runnableC1744890vOm).LJJIFFI(interfaceC1746370vRA);
                    return;
                }
                return;
            }
        }
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (baseContentLIZ == null) {
            C558610Lom c558610Lom2 = new C558610Lom(4);
            c558610Lom2.LIZ(-25L);
            C558620Lon c558620Lon2 = c558610Lom2.LIZ;
            c558620Lon2.LIZLLL = "baseContent null";
            interfaceC1746370vRA.LIZJ(c558620Lon2);
            return;
        }
        if (baseContentLIZ instanceof EncryptAudioNewContent) {
            EncryptAudioNewContent encryptAudioNewContent = (EncryptAudioNewContent) baseContentLIZ;
            if (!encryptAudioNewContent.isUrlModelValid() && EncryptedVideoApiManager.LIZJ() != null) {
                EncryptedVideoApiManager.LIZJ().getEncryptAudioUrl(encryptAudioNewContent.getTkey()).continueWith(new AContinuationS13S1400000_34(this, interfaceC1746370vRA, message, baseContentLIZ, str, 0), Task.UI_THREAD_EXECUTOR);
                return;
            }
        } else if (baseContentLIZ instanceof EncryptAudioContent) {
            EncryptAudioContent encryptAudioContent = (EncryptAudioContent) baseContentLIZ;
            if (!encryptAudioContent.isUrlModelValid() && EncryptedVideoApiManager.LIZJ() != null) {
                IMLog.i("encrypted UrlModel need request");
                EncryptedVideoApiManager.LIZJ().getVideoPlayUrl(encryptAudioContent.getTkey()).continueWith(new AContinuationS13S1400000_34(this, interfaceC1746370vRA, message, baseContentLIZ, str, 1), Task.UI_THREAD_EXECUTOR);
                return;
            }
        } else if ((baseContentLIZ instanceof AudioContent) && !((AudioContent) baseContentLIZ).isUrlModelValid()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" audioContent url parse is null , message id is ");
            sb2.append(message.getMsgId());
            sb2.append(", conversation id : ");
            sb2.append(message.getConversationId());
            sb2.append(" , ");
            sb2.append(message.getContent());
            String strRelease = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("errorStr = ");
            sb3.append(strRelease);
            IMLog.i(StringBuilderCache.release(sb3));
            C558610Lom c558610Lom3 = new C558610Lom(4);
            c558610Lom3.LIZ(-25L);
            C558620Lon c558620Lon3 = c558610Lom3.LIZ;
            c558620Lon3.LIZLLL = "AudioContent isUrlModelValid";
            interfaceC1746370vRA.LIZJ(c558620Lon3);
            return;
        }
        AbstractC1746400vRD abstractC1746400vRDLJFF = LJFF(message, baseContentLIZ, str);
        if (abstractC1746400vRDLJFF != null) {
            IMLog.i("downloadWithCallback doTask");
            abstractC1746400vRDLJFF.LJJIFFI(interfaceC1746370vRA);
            LIZ(abstractC1746400vRDLJFF);
            return;
        }
        IMLog.LIZJ(" download downloadItem = null");
    }
}

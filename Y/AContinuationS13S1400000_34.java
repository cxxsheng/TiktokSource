package Y;

import X.AbstractC1746400vRD;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1746440vRH;
import X.C558610Lom;
import X.C558620Lon;
import X.C568800MCl;
import X.C576640Mcl;
import X.C963610b4e;
import X.InterfaceC1746370vRA;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioContent;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioNewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.AudioUrlResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes29.dex */
public class AContinuationS13S1400000_34 implements Continuation {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS13S1400000_34 aContinuationS13S1400000_34, Task task) {
        C1746440vRH c1746440vRH = (C1746440vRH) aContinuationS13S1400000_34.l1;
        InterfaceC1746370vRA interfaceC1746370vRA = (InterfaceC1746370vRA) aContinuationS13S1400000_34.l2;
        Message message = (Message) aContinuationS13S1400000_34.l3;
        BaseContent baseContent = (BaseContent) aContinuationS13S1400000_34.l4;
        String str = aContinuationS13S1400000_34.s0;
        c1746440vRH.getClass();
        if (task != null && !task.isFaulted() && task.getResult() != null && ((BaseResponse) task.getResult()).status_code == 0) {
            AudioUrlResponse audioUrlResponse = (AudioUrlResponse) task.getResult();
            EncryptAudioNewContent encryptAudioNewContent = (EncryptAudioNewContent) baseContent;
            String skey = encryptAudioNewContent.getSkey();
            String tkey = encryptAudioNewContent.getTkey();
            if (message == null) {
                IMLog.LIZJ("downloadWithTKey msg null");
                C558610Lom c558610Lom = new C558610Lom(4);
                c558610Lom.LIZ(-25L);
                C558620Lon c558620Lon = c558610Lom.LIZ;
                c558620Lon.LIZLLL = "msg null";
                interfaceC1746370vRA.LIZJ(c558620Lon);
                return null;
            }
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if (baseContentLIZ == null) {
                IMLog.LIZJ("downloadWithTKey content null");
                C558610Lom c558610Lom2 = new C558610Lom(4);
                c558610Lom2.LIZ(-25L);
                C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                c558620Lon2.LIZLLL = "baseContent null";
                interfaceC1746370vRA.LIZJ(c558620Lon2);
                return null;
            }
            if (baseContentLIZ instanceof EncryptAudioNewContent) {
                EncryptUrlModel encryptUrlModel = new EncryptUrlModel();
                encryptUrlModel.setSkey(skey);
                encryptUrlModel.setOid(tkey);
                ArrayList arrayList = new ArrayList();
                if (audioUrlResponse != null && audioUrlResponse.LJJLIIIJLJLI() != null) {
                    arrayList.addAll(audioUrlResponse.LJJLIIIJLJLI());
                }
                encryptUrlModel.setUrlList(arrayList);
                ((AudioContent) baseContentLIZ).setUrl(encryptUrlModel);
                if (encryptUrlModel.getUrlList() == null || encryptUrlModel.getUrlList().isEmpty()) {
                    IMLog.LIZJ("EncryptAudioContent urlModel null");
                    HashMap map = new HashMap();
                    map.put("tag", "AudioProcessor");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" audioContent url parse is null , message id is ");
                    sb.append(message.getMsgId());
                    sb.append(", conversation id : ");
                    sb.append(message.getConversationId());
                    sb.append(" , ");
                    sb.append(message.getContent());
                    String strRelease = StringBuilderCache.release(sb);
                    map.put("error", strRelease);
                    C568800MCl.LJIIJ("audio_message_download_error", map);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("log_message_audio_error");
                    sb2.append(strRelease);
                    CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
                    C558610Lom c558610Lom3 = new C558610Lom(4);
                    c558610Lom3.LIZ(-25L);
                    C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                    c558620Lon3.LIZJ = strRelease;
                    c558620Lon3.LIZLLL = "url null";
                    interfaceC1746370vRA.LIZJ(c558620Lon3);
                    return null;
                }
            }
            AbstractC1746400vRD abstractC1746400vRDLJFF = c1746440vRH.LJFF(message, baseContentLIZ, str);
            if (abstractC1746400vRDLJFF != null) {
                IMLog.i("AudioProcessor", "downloadWithTKey doTask");
                abstractC1746400vRDLJFF.LJJIFFI(interfaceC1746370vRA);
                c1746440vRH.LIZ(abstractC1746400vRDLJFF);
                return null;
            }
            IMLog.LIZJ(" downloadWithTKey downloadItem = null ");
            return null;
        }
        Context contextLIZJ = C1740710vI2.LIZJ();
        C1745020vOz.LIZJ(contextLIZJ, contextLIZJ.getString(R.string.__res_0x7f114529), 8);
        C558610Lom c558610Lom4 = new C558610Lom(4);
        c558610Lom4.LIZ(-2L);
        C558620Lon c558620Lon4 = c558610Lom4.LIZ;
        c558620Lon4.LIZLLL = "getEncryptAudioUrl";
        interfaceC1746370vRA.LIZJ(c558620Lon4);
        return null;
    }

    public static final Object then$1(AContinuationS13S1400000_34 aContinuationS13S1400000_34, Task task) {
        C1746440vRH c1746440vRH = (C1746440vRH) aContinuationS13S1400000_34.l1;
        InterfaceC1746370vRA interfaceC1746370vRA = (InterfaceC1746370vRA) aContinuationS13S1400000_34.l2;
        Message message = (Message) aContinuationS13S1400000_34.l3;
        BaseContent baseContent = (BaseContent) aContinuationS13S1400000_34.l4;
        String str = aContinuationS13S1400000_34.s0;
        c1746440vRH.getClass();
        if (task != null && !task.isFaulted() && task.getResult() != null) {
            C963610b4e c963610b4e = (C963610b4e) task.getResult();
            EncryptAudioContent encryptAudioContent = (EncryptAudioContent) baseContent;
            String skey = encryptAudioContent.getSkey();
            String tkey = encryptAudioContent.getTkey();
            if (message == null) {
                IMLog.LIZJ("downloadWithTKey msg null");
                C558610Lom c558610Lom = new C558610Lom(4);
                c558610Lom.LIZ(-25L);
                C558620Lon c558620Lon = c558610Lom.LIZ;
                c558620Lon.LIZLLL = "msg null";
                interfaceC1746370vRA.LIZJ(c558620Lon);
                return null;
            }
            BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
            if (baseContentLIZ == null) {
                IMLog.LIZJ("downloadWithTKey content null");
                C558610Lom c558610Lom2 = new C558610Lom(4);
                c558610Lom2.LIZ(-25L);
                C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                c558620Lon2.LIZLLL = "baseContent null";
                interfaceC1746370vRA.LIZJ(c558620Lon2);
                return null;
            }
            if (baseContentLIZ instanceof EncryptAudioContent) {
                EncryptUrlModel encryptUrlModel = new EncryptUrlModel();
                encryptUrlModel.setSkey(skey);
                encryptUrlModel.setOid(tkey);
                ArrayList arrayList = new ArrayList();
                if (c963610b4e != null && c963610b4e.LIZ() != null) {
                    arrayList.add(c963610b4e.LIZ().LIZIZ());
                    arrayList.add(c963610b4e.LIZ().LIZ());
                }
                encryptUrlModel.setUrlList(arrayList);
                ((AudioContent) baseContentLIZ).setUrl(encryptUrlModel);
                if (encryptUrlModel.getUrlList() == null || encryptUrlModel.getUrlList().isEmpty()) {
                    IMLog.LIZJ("EncryptAudioContent urlModel null");
                    HashMap map = new HashMap();
                    map.put("tag", "AudioProcessor");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" audioContent url parse is null , message id is ");
                    sb.append(message.getMsgId());
                    sb.append(", conversation id : ");
                    sb.append(message.getConversationId());
                    sb.append(" , ");
                    sb.append(message.getContent());
                    String strRelease = StringBuilderCache.release(sb);
                    map.put("error", strRelease);
                    C568800MCl.LJIIJ("audio_message_download_error", map);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("log_message_audio_error");
                    sb2.append(strRelease);
                    CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
                    C558610Lom c558610Lom3 = new C558610Lom(4);
                    c558610Lom3.LIZ(-25L);
                    C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                    c558620Lon3.LIZJ = strRelease;
                    c558620Lon3.LIZLLL = "url null";
                    interfaceC1746370vRA.LIZJ(c558620Lon3);
                    return null;
                }
            }
            AbstractC1746400vRD abstractC1746400vRDLJFF = c1746440vRH.LJFF(message, baseContentLIZ, str);
            if (abstractC1746400vRDLJFF != null) {
                IMLog.i("AudioProcessor", "downloadWithTKey doTask");
                abstractC1746400vRDLJFF.LJJIFFI(interfaceC1746370vRA);
                c1746440vRH.LIZ(abstractC1746400vRDLJFF);
                return null;
            }
            IMLog.LIZJ(" downloadWithTKey downloadItem = null ");
            return null;
        }
        Context contextLIZJ = C1740710vI2.LIZJ();
        C1745020vOz.LIZJ(contextLIZJ, contextLIZJ.getString(R.string.__res_0x7f114529), 8);
        C558610Lom c558610Lom4 = new C558610Lom(4);
        c558610Lom4.LIZ(-2L);
        C558620Lon c558620Lon4 = c558610Lom4.LIZ;
        c558620Lon4.LIZLLL = "getVideoPlayUrl";
        interfaceC1746370vRA.LIZJ(c558620Lon4);
        return null;
    }

    public AContinuationS13S1400000_34(C1746440vRH c1746440vRH, InterfaceC1746370vRA interfaceC1746370vRA, Message message, BaseContent baseContent, String str, int i) {
        this.$t = i;
        this.l1 = c1746440vRH;
        this.l2 = interfaceC1746370vRA;
        this.l3 = message;
        this.l4 = baseContent;
        this.s0 = str;
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.MultimediaSendLogger;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.VideoConcurrentMediaUploadSendMessage;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.ImMediaUploadCheckExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0vOR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744680vOR implements InterfaceC21446318pe, InterfaceC1745180vPF {
    public boolean a;
    public final /* synthetic */ VideoConcurrentMediaUploadSendMessage b;

    @Override // X.InterfaceC1745180vPF
    public final void LIZ() {
        this.a = true;
    }

    @Override // X.InterfaceC21446318pe
    public final void LJIJ() {
        MultimediaSendLogger multimediaSendLogger = MultimediaSendLogger.LIZ;
        C1744590vOI c1744590vOI = new C1744590vOI(this.b.LIZ);
        multimediaSendLogger.getClass();
        MultimediaSendLogger.LIZJ(c1744590vOI);
        this.b.LIZ.LIZ.LIZJ = System.currentTimeMillis() - this.b.LIZ.LIZ.LJI;
        IMLog2.LJIIJ(IMModuleTag.NEW_IM_MEDIA_SEND, "VideoConcurrentMediaUploadSendMessage onCompileSuccess", null);
    }

    public C1744680vOR(VideoConcurrentMediaUploadSendMessage videoConcurrentMediaUploadSendMessage) {
        this.b = videoConcurrentMediaUploadSendMessage;
    }

    @Override // X.InterfaceC21446318pe
    public final void LJI(C1744930vOq c1744930vOq) {
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoConcurrentMediaUploadSendMessage doRealUpload onCompileResult ");
        sb.append(c1744930vOq);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoConcurrentMediaUploadSendMessage onProgress ");
        sb.append(d);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC558370LoO interfaceC558370LoO = null;
        IMLog2.LJIIJ(iMModuleTag, strRelease, null);
        C1744790vOc c1744790vOc = this.b.LIZIZ;
        if (c1744790vOc != null) {
            interfaceC558370LoO = c1744790vOc.f;
        }
        if ((interfaceC558370LoO instanceof InterfaceC579730Mhk) && interfaceC558370LoO != null) {
            interfaceC558370LoO.LIZIZ(d);
        }
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoConcurrentMediaUploadSendMessage onError ");
        sb.append(c558620Lon);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC558370LoO interfaceC558370LoO = null;
        IMLog2.LJIIJ(iMModuleTag, strRelease, null);
        C1744830vOg c1744830vOg = new C1744830vOg();
        c1744830vOg.LIZ = false;
        c1744830vOg.LIZLLL = true;
        c1744830vOg.LJ = c558620Lon;
        c1744830vOg.LJIIIZ = this.a;
        C1744790vOc c1744790vOc = this.b.LIZIZ;
        if (c1744790vOc != null) {
            interfaceC558370LoO = c1744790vOc.f;
        }
        if ((interfaceC558370LoO instanceof InterfaceC579730Mhk) && interfaceC558370LoO != null) {
            interfaceC558370LoO.LIZJ(c558620Lon);
        }
        this.b.LJI(c1744830vOg);
    }

    @Override // X.InterfaceC21446318pe
    public final void LJIIL(UrlModel urlModel, String str) {
        String uri;
        C1744520vOB c1744520vOB;
        BaseContent baseContent;
        String uri2;
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoConcurrentMediaUploadSendMessage onGetCheckPic checkPath ");
        sb.append(str);
        sb.append(' ');
        if (urlModel != null) {
            uri = urlModel.getUri();
        } else {
            uri = null;
        }
        sb.append(uri);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1744480vO7 c1744480vO7 = this.b.LIZ.LIZ;
        if ((c1744480vO7 instanceof C1744520vOB) && (c1744520vOB = (C1744520vOB) c1744480vO7) != null && (baseContent = c1744520vOB.LJIILL) != null) {
            StoryVideoContent storyVideoContent = (StoryVideoContent) baseContent;
            if (urlModel != null) {
                uri2 = urlModel.getUri();
            } else {
                uri2 = null;
            }
            if (uri2 == null || uri2.length() == 0) {
                C559630LqQ.LJFF("setCheckPicToStory uri is null", false, false, false, 14);
            }
            if (urlModel != null) {
                List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) storyVideoContent.getCheckPicList());
                String uri3 = urlModel.getUri();
                if (uri3 == null) {
                    uri3 = "";
                }
                mutableList.add(uri3);
                storyVideoContent.setCheckPics(mutableList);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EncryptVideoFileUploader setCheckPicToStory ");
                sb2.append(storyVideoContent.getCheckPics());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("EncryptVideoFileUploader setCheckPicToStory checkPath ");
                sb3.append(str);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            }
        }
    }

    @Override // X.InterfaceC579730Mhk
    public final void LJIIJ(EncryptUrlModel encryptUrlModel, EncryptedVideoContent encryptedVideoContent, String str, boolean z) {
        InterfaceC579730Mhk interfaceC579730Mhk;
        String tosKey;
        String secretKey;
        String vid;
        String vid2;
        String tosKey2;
        this.b.getClass();
        InterfaceC558370LoO interfaceC558370LoO = null;
        boolean z2 = true;
        if (((Boolean) ImMediaUploadCheckExp.LIZ.getValue()).booleanValue() && (encryptedVideoContent == null || (((vid2 = encryptedVideoContent.getVid()) == null || vid2.length() == 0) && ((tosKey2 = encryptedVideoContent.getTosKey()) == null || tosKey2.length() == 0)))) {
            String str2 = C1848800y6N.LIZ;
            if (encryptedVideoContent != null) {
                tosKey = encryptedVideoContent.getTosKey();
                secretKey = encryptedVideoContent.getSecretKey();
                vid = encryptedVideoContent.getVid();
            } else {
                tosKey = null;
                secretKey = null;
                vid = null;
            }
            C1848800y6N.LLIIL(UGCMonitor.TYPE_VIDEO, secretKey, tosKey, vid);
        }
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoConcurrentMediaUploadSendMessage onComplete realUpload ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1744830vOg c1744830vOg = new C1744830vOg();
        VideoConcurrentMediaUploadSendMessage videoConcurrentMediaUploadSendMessage = this.b;
        c1744830vOg.LIZIZ = str;
        c1744830vOg.LIZJ = System.currentTimeMillis() - videoConcurrentMediaUploadSendMessage.LIZ.LIZ.LJI;
        c1744830vOg.LJII = encryptUrlModel;
        c1744830vOg.LJIIIIZZ = encryptedVideoContent;
        if (encryptedVideoContent == null) {
            z2 = false;
        }
        c1744830vOg.LIZ = z2;
        c1744830vOg.LIZLLL = z;
        c1744830vOg.LJIIIZ = this.a;
        C1744790vOc c1744790vOc = this.b.LIZIZ;
        if (c1744790vOc != null) {
            interfaceC558370LoO = c1744790vOc.f;
        }
        if ((interfaceC558370LoO instanceof InterfaceC579730Mhk) && (interfaceC579730Mhk = (InterfaceC579730Mhk) interfaceC558370LoO) != null) {
            interfaceC579730Mhk.LJIIJ(encryptUrlModel, encryptedVideoContent, str, z);
        }
        this.b.LJI(c1744830vOg);
    }
}

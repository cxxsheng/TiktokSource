package X;

import Y.ACallableS19S1200000_12;
import Y.ARunnableS370S0100000_34;
import android.os.Handler;
import android.text.TextUtils;
import android.util.LruCache;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ImMediaLinkCheckMockExperiment;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.IInlineManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.RetryUploadItemCenter;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLongCoverRatioExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vOS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744690vOS extends C1744820vOf implements InterfaceC558330LoK {
    public static int q;
    public CallbackRunnable _d_p;
    public final Handler h;
    public final Message i;
    public final StoryPictureContent j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public double f3714m;
    public final String n;
    public final boolean o;
    public final C2385441IJn p;

    public final int hashCode() {
        return super.hashCode();
    }

    @Override // X.RunnableC1744890vOm, java.lang.Runnable
    public final void run() {
        boolean zLIZLLL;
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "EncryptImageUploadItem start", null);
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            if (RetryUploadItemCenter.LJIIIIZZ(this)) {
                IMLog.i("EncryptImageUploadItem-im-media", "handle upload in the future");
            } else {
                C558610Lom c558610Lom = new C558610Lom(3);
                c558610Lom.LIZ(-2L);
                C558620Lon c558620Lon = c558610Lom.LIZ;
                c558620Lon.LIZLLL = "EncryptImageUploadItem";
                LIZJ(c558620Lon);
            }
            IMLog.i("[ImageUpLoad] network not available");
            return;
        }
        final String compressPath = this.j.getCompressPath(this.i);
        if (TextUtils.isEmpty(compressPath) || !C1900090zR6.LIZIZ(compressPath)) {
            compressPath = this.j.getPicturePath(this.i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLocalUploadPath path = ");
        sb.append(compressPath);
        IMLog.i("EncryptImageUploadItem-im-media", StringBuilderCache.release(sb));
        String str = this.n;
        boolean z = this.o;
        boolean z2 = true;
        if (!TextUtils.isEmpty(str)) {
            ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
            ImResCacheModel imResCacheModelLIZJ = C525130Kbs.LIZJ(0, Boolean.valueOf(z), str);
            if (imResCacheModelLIZJ != null && imResCacheModelLIZJ.isValid()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getCache Success imResCacheModel=");
                sb2.append(imResCacheModelLIZJ);
                IMLog.i("EncryptImageUploadItem-im-media", StringBuilderCache.release(sb2));
                LJIILL(imResCacheModelLIZJ.getImageContent(), str, false);
                IMLog.i("[ImageUpLoad] sendWithCache");
                return;
            }
        }
        if (this.j.isOutCheck()) {
            this.k = System.currentTimeMillis();
            this.f3714m = C1900090zR6.LJIIJJI(compressPath);
            if (this.j.getType() != 2703 && !this.j.isOnceViewGif()) {
                z2 = false;
            }
            C1744840vOh c1744840vOh = new C1744840vOh();
            C1744940vOr c1744940vOr = new C1744940vOr();
            c1744840vOh.LIZ = z2;
            Message message = this.i;
            if (message == null) {
                zLIZLLL = this.j.isOnceView();
            } else {
                zLIZLLL = C539450Kyy.LIZLLL(message);
            }
            c1744840vOh.LIZIZ = zLIZLLL;
            if (C1744560vOF.LIZ()) {
                Lazy lazy = ImLongCoverRatioExperiment.LIZ;
                c1744840vOh.LIZJ = ImLongCoverRatioExperiment.LIZ(this.j.getWidth(), this.j.getHeight());
                c1744840vOh.LIZLLL = ImLongCoverRatioExperiment.LIZIZ(this.j.getWidth(), this.j.getHeight());
                c1744940vOr.LIZ = this.j.getWidth();
                c1744940vOr.LIZIZ = this.j.getHeight();
            }
            UploadManager.LIZJ().LJII(compressPath, 1, 3, this, this.n, this.o, false, c1744840vOh, c1744940vOr);
            IMLog.i("[ImageUpLoad] upload without check");
            return;
        }
        List<String> checkPics = this.j.getCheckPics();
        if (checkPics != null && checkPics.size() != 0) {
            this.k = System.currentTimeMillis();
            String str2 = this.j.getCheckPics().get(0);
            this.f3714m = C1900090zR6.LJIIJJI(str2) + C1900090zR6.LJIIJJI(compressPath);
            UploadManager.LIZJ().LJI(str2, 0, 1, new InterfaceC558330LoK() { // from class: X.0vOa
                @Override // X.InterfaceC558370LoO
                public final void LIZIZ(double d) {
                }

                @Override // X.InterfaceC558370LoO
                public final void LIZJ(C558620Lon c558620Lon2) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("uploadImageSerial onFailed ");
                    sb3.append(c558620Lon2);
                    IMLog.e("EncryptImageUploadItem-im-media", StringBuilderCache.release(sb3));
                    this.b.LIZJ(c558620Lon2);
                }

                @Override // X.InterfaceC558330LoK
                public final void LJIILL(UrlModel urlModel, String str3, boolean z3) {
                    if (urlModel != null) {
                        String uri = urlModel.getUri();
                        if (this.b.j.getCheckPics() != null) {
                            this.b.j.getCheckPics().set(0, uri);
                        }
                        C1744840vOh c1744840vOh2 = new C1744840vOh();
                        C1744940vOr c1744940vOr2 = new C1744940vOr();
                        if (C1744560vOF.LIZ()) {
                            Lazy lazy2 = ImLongCoverRatioExperiment.LIZ;
                            c1744840vOh2.LIZJ = ImLongCoverRatioExperiment.LIZ(this.b.j.getWidth(), this.b.j.getHeight());
                            c1744840vOh2.LIZLLL = ImLongCoverRatioExperiment.LIZIZ(this.b.j.getWidth(), this.b.j.getHeight());
                            c1744940vOr2.LIZ = this.b.j.getWidth();
                            c1744940vOr2.LIZIZ = this.b.j.getHeight();
                        }
                        UploadManager uploadManagerLIZJ = UploadManager.LIZJ();
                        String str4 = compressPath;
                        C1744690vOS c1744690vOS = this.b;
                        uploadManagerLIZJ.LJII(str4, 1, 0, c1744690vOS, c1744690vOS.n, c1744690vOS.o, false, c1744840vOh2, c1744940vOr2);
                    }
                }
            }, this.n, false, false);
            IMLog.i("[ImageUpLoad] upload with check");
            return;
        }
        C558610Lom c558610Lom2 = new C558610Lom(3);
        c558610Lom2.LIZ(-10L);
        C558620Lon c558620Lon2 = c558610Lom2.LIZ;
        c558620Lon2.LIZLLL = "EncryptImageUploadItem";
        LIZJ(c558620Lon2);
        IMLog.i("[ImageUpLoad] return checkPics null");
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
        InterfaceC558370LoO interfaceC558370LoO = this.f;
        if (interfaceC558370LoO != null) {
            interfaceC558370LoO.LIZIZ(d);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1744690vOS)) {
            return false;
        }
        return this.a.equals(((RunnableC1744890vOm) obj).a);
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageUpLoad] onError ");
        sb.append(c558620Lon);
        IMLog.i(StringBuilderCache.release(sb));
        q++;
        LJIILIIL();
        if (RetryUploadItemCenter.LJIIL(this, c558620Lon)) {
            return;
        }
        InterfaceC558370LoO interfaceC558370LoO = this.f;
        if (interfaceC558370LoO != null) {
            interfaceC558370LoO.LIZJ(c558620Lon);
        }
        Message message = this.i;
        if (message != null) {
            message.setMsgStatus(3);
            this.h.post(new ARunnableS370S0100000_34(this, 10));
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
        c1849320y7D2.LJIJJLI(System.currentTimeMillis() - this.k, "upload_duration");
        c1849320y7D2.LJIJJLI(this.j.getEncodeTime(), "encode_duration");
        c1849320y7D2.LJI(Boolean.valueOf(this.d), "is_auto_retry");
        c1849320y7D2.LJJIFFI("upload_type", "tt_uploader");
        c1849320y7D2.LJI(Double.valueOf(C1900090zR6.LJIIJJI(this.n)), "origin_size");
        c1849320y7D2.LJJIFFI("log_extra", this.n);
        if (c558620Lon != null) {
            c1849320y7D2.LJI(c558620Lon.LIZ, "error_stage");
            c1849320y7D2.LJI(c558620Lon.LIZIZ, "error_code");
            c1849320y7D2.LJJIFFI("error_msg", c558620Lon.LIZJ);
            c1849320y7D2.LJJIFFI("error_source", c558620Lon.LIZLLL);
        }
        C1724830usQ.LIZIZ("pic", false, c1849320y7D2);
        C1724700usD.LJIJJ(this.i);
    }

    public C1744690vOS(TransmitHandler transmitHandler, StoryPictureContent storyPictureContent, Message message) {
        int i = C1744430vO2.LIZ;
        IInlineManager.LIZ.getClass();
        this.p = IInlineManager.Companion.LIZIZ.getValue();
        this.h = transmitHandler;
        this.j = storyPictureContent;
        this.i = message;
        this.a = C1744820vOf.LJIJJ(message);
        if (storyPictureContent != null) {
            this.n = storyPictureContent.getPicturePath(message);
            this.o = storyPictureContent.isSendRaw();
        }
    }

    @Override // X.InterfaceC558330LoK
    public final void LJIILL(final UrlModel urlModel, final String str, final boolean z) {
        Message message = this.i;
        if (message != null && C1752400vat.LIZ(message.getConversationId(), this.j, "upload_finish")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inline/encrypt onComplete uploadImagePath = ");
            sb.append(str);
            IMLog.i("EncryptImageUploadItem-im-media", StringBuilderCache.release(sb));
            LIZIZ(this.n, "upload_finish", new InterfaceC2385471IJq() { // from class: X.0vOj
                @Override // X.InterfaceC2385471IJq
                public final void onFailed() {
                    IMLog.i("EncryptImageUploadItem-im-media", "inline/encrypt onComplete onFailed");
                    this.LIZLLL.LJIJJLI(urlModel, str, z);
                }

                @Override // X.InterfaceC2385471IJq
                public final void onSuccess(String str2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("inline/encrypt onComplete onSuccess = ");
                    sb2.append(str2.length());
                    IMLog.i("EncryptImageUploadItem-im-media", StringBuilderCache.release(sb2));
                    C1752400vat.LIZLLL(this.LIZLLL.j, urlModel, str2);
                    this.LIZLLL.LJIJJLI(urlModel, str, z);
                }
            });
            return;
        }
        LJIJJLI(urlModel, str, z);
    }

    public final void LJIJJLI(UrlModel urlModel, String uploadPath, boolean z) {
        String str;
        String enterMethod;
        Map<String, String> mobParams;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageUpLoad] onComplete urlModel = ");
        sb.append(urlModel);
        sb.append(", mCurrentMessage = ");
        sb.append(this.i);
        IMLog.i(StringBuilderCache.release(sb));
        if (urlModel != null) {
            IMLog.i("[ImageUpLoad] onComplete2");
            Message message = this.i;
            Intrinsics.checkNotNullParameter(uploadPath, "uploadPath");
            if (C580980Mjl.LIZJ()) {
                Task.callInBackground(new ACallableS19S1200000_12(message, uploadPath, urlModel, 4));
            }
            EncryptUrlModel encryptUrlModel = (EncryptUrlModel) urlModel;
            this.j.setUrl(encryptUrlModel);
            if (z) {
                this.l = System.currentTimeMillis() - this.k;
            }
            InterfaceC558370LoO interfaceC558370LoO = this.f;
            if (interfaceC558370LoO != null && (interfaceC558370LoO instanceof InterfaceC558330LoK)) {
                ((InterfaceC558330LoK) interfaceC558370LoO).LJIILL(urlModel, uploadPath, z);
            }
            Message message2 = this.i;
            if (message2 != null) {
                message2.setContent(GsonUtil.LJIIJJI(this.j));
                LruCache<String, C1744800vOd> lruCache = C1727060uw1.LIZ;
                C1744800vOd c1744800vOdLIZ = C1727060uw1.LIZ(this.i.getUuid());
                c1744800vOdLIZ.LJIILL = this.j.isSendRaw();
                c1744800vOdLIZ.LIZ = Long.valueOf(this.e);
                c1744800vOdLIZ.LIZLLL = Long.valueOf(this.j.getEncodeTime());
                c1744800vOdLIZ.LJ = Long.valueOf(this.l);
                c1744800vOdLIZ.LJIILJJIL = this.d;
                if (c1744800vOdLIZ.LIZ != null) {
                    c1744800vOdLIZ.LJFF = Long.valueOf(System.currentTimeMillis() - c1744800vOdLIZ.LIZ.longValue());
                    Long l = c1744800vOdLIZ.LIZIZ;
                    if (l != null && l.longValue() > c1744800vOdLIZ.LIZ.longValue()) {
                        c1744800vOdLIZ.LIZJ = Long.valueOf(c1744800vOdLIZ.LIZIZ.longValue() - c1744800vOdLIZ.LIZ.longValue());
                    }
                }
                c1744800vOdLIZ.LJI = Double.valueOf(this.f3714m);
                c1744800vOdLIZ.LJII = Double.valueOf(C1900090zR6.LJIIJJI(this.j.getPicturePath(this.i)));
                c1744800vOdLIZ.LJIIIIZZ = !z ? 1 : 0;
                c1744800vOdLIZ.LJIIJJI = this.n;
                c1744800vOdLIZ.LJIIIZ = Long.valueOf(System.currentTimeMillis());
                c1744800vOdLIZ.LJIIL = this.j.getFromGallery();
                C1727060uw1.LIZJ(this.i.getUuid(), c1744800vOdLIZ);
                Message message3 = this.i;
                if (C580980Mjl.LIZJ() && message3 != null && (urlModel instanceof EncryptUrlModel)) {
                    Map<String, String> ext = message3.getExt();
                    if (ext == null) {
                        ext = new LinkedHashMap<>();
                    }
                    String oid = encryptUrlModel.getOid();
                    if (oid == null) {
                        oid = "";
                    }
                    ext.put("a:upload_oid", oid);
                    if (((Boolean) ImMediaLinkCheckMockExperiment.LIZ.getValue()).booleanValue()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(encryptUrlModel.getOid());
                        sb2.append("_11");
                        ext.put("a:upload_oid", StringBuilderCache.release(sb2));
                        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("checkImageUpload fillMediaLinkData test oid ");
                        sb3.append(encryptUrlModel.getOid());
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                    }
                    message3.setExt(ext);
                }
                IMLog.i("[ImageUpLoad] onComplete3");
                this.h.post(new ARunnableS370S0100000_34(this, 11));
            }
        }
        LJIILIIL();
        RetryUploadItemCenter.LJIIIZ(this);
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (this.i.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
            str = "private";
        } else {
            str = "group";
        }
        Message message4 = this.i;
        if (message4 != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI(UserBox.TYPE, message4.getUuid());
            c1849320y7D.LJJIFFI("chat_type", str);
            c1849320y7D.LJJIFFI("conversation_id", this.i.getConversationId());
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("url", GsonUtil.LJIIJJI(urlModel));
        c1849320y7D2.LJJIFFI("upload_method", LJIILJJIL());
        ImageUploadLogParams imageUploadLogParams = this.g;
        if (imageUploadLogParams != null) {
            enterMethod = imageUploadLogParams.getEnterMethod();
        } else {
            enterMethod = "unknown";
        }
        c1849320y7D2.LJJIFFI("entrance", enterMethod);
        c1849320y7D2.LJIJJLI(this.l, "upload_duration");
        c1849320y7D2.LJI(Double.valueOf(this.f3714m), "upload_size");
        c1849320y7D2.LJIJJLI(this.j.getEncodeTime(), "encode_duration");
        c1849320y7D2.LJI(Boolean.valueOf(this.d), "is_auto_retry");
        c1849320y7D2.LJI(Double.valueOf(C1900090zR6.LJIIJJI(this.n)), "origin_size");
        if (z) {
            c1849320y7D2.LJJIFFI("upload_type", "tt_uploader");
        } else {
            c1849320y7D2.LJJIFFI("upload_type", "res_uploader");
        }
        try {
            ImageUploadLogParams imageUploadLogParams2 = this.g;
            if (imageUploadLogParams2 != null && (mobParams = imageUploadLogParams2.getMobParams()) != null) {
                for (Map.Entry<String, String> entry : mobParams.entrySet()) {
                    c1849320y7D2.LJJIFFI(entry.getKey(), entry.getValue());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.pho.enc9", "doocom10", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
        }
        C1724830usQ.LIZIZ("pic", true, c1849320y7D2);
    }
}

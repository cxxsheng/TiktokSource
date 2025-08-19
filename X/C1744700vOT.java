package X;

import Y.ARunnableS370S0100000_34;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.LruCache;
import bytedance.io.BdFileSystem;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.im.core.api.net.NetworkState;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.ImMediaLinkCheckMockExperiment;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.IInlineManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.RetryUploadItemCenter;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONException;

/* renamed from: X.0vOT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744700vOT extends C1744820vOf implements InterfaceC579730Mhk, InterfaceC1865560yXP {

    /* renamed from: t, reason: collision with root package name */
    public static int f3715t;
    public CallbackRunnable _d_p;
    public final Handler h;
    public final Message i;
    public final StoryVideoContent j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f3716m;
    public double n;
    public long o;
    public double p;
    public String q;
    public final boolean r;
    public final C2385451IJo s;

    public final int hashCode() {
        return super.hashCode();
    }

    public final Pair<Attachment, Attachment> LJIL() {
        Attachment attachment = null;
        Attachment attachment2 = null;
        for (Attachment attachment3 : this.i.getAttachments()) {
            if (attachment3 != null) {
                if (attachment == null && attachment3.getIndex() == 0) {
                    attachment = attachment3;
                } else {
                    if (attachment2 == null && attachment3.getIndex() == 1) {
                        attachment2 = attachment3;
                    }
                    if (attachment == null) {
                        continue;
                    }
                }
                if (attachment2 != null) {
                    break;
                }
            }
        }
        return new Pair<>(attachment, attachment2);
    }

    @Override // X.RunnableC1744890vOm, java.lang.Runnable
    public final void run() {
        int i;
        long length;
        IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "EncryptedVideoUploadItem start", null);
        if (this.i.getAttachments() != null && this.i.getAttachments().size() >= 3) {
            Pair<Attachment, Attachment> pairLJIL = LJIL();
            Attachment first = pairLJIL.getFirst();
            Attachment second = pairLJIL.getSecond();
            this.q = second.getLocalPath();
            if (!C1900090zR6.LIZ(second.getLocalPath())) {
                String localPath = second.getLocalPath();
                C558610Lom c558610Lom = new C558610Lom(1);
                c558610Lom.LIZ(-7L);
                C558620Lon c558620Lon = c558610Lom.LIZ;
                c558620Lon.LIZJ = localPath;
                c558620Lon.LIZLLL = "EncryptedVideoUploadItem";
                LIZJ(c558620Lon);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
            ImResCacheModel imResCacheModelLIZJ = C525130Kbs.LIZJ(2, Boolean.valueOf(this.j.isSendRaw()), second.getLocalPath());
            if (imResCacheModelLIZJ != null) {
                i = 1;
            } else {
                i = 0;
            }
            String localPath2 = second.getLocalPath();
            if (localPath2 != null && Random.Default.nextFloat() < 0.5f) {
                if (C1900090zR6.LJIILL(localPath2)) {
                    length = new File(localPath2).length();
                } else {
                    length = BdMediaFileSystem.getLength(C1740710vI2.LIZJ(), Uri.parse(localPath2));
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJIJJLI(System.currentTimeMillis() - jCurrentTimeMillis, "duration");
                c1849320y7D.LJIL((int) (((length * 1.0d) / 1024.0d) / 1024.0d), "file_size_M");
                c1849320y7D.LJIL(i, "is_find_cache");
                C1866710yZG.LJFF("video_find_cache_from_db", c1849320y7D.builder());
            }
            if (imResCacheModelLIZJ != null && imResCacheModelLIZJ.isValid()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getVideoCache In DB Success imResCacheModel=");
                sb.append(imResCacheModelLIZJ);
                IMLog.i("UploadManager", StringBuilderCache.release(sb));
                ImResCacheModel imResCacheModelLIZJ2 = C525130Kbs.LIZJ(1, null, second.getLocalPath());
                if (imResCacheModelLIZJ2 != null && imResCacheModelLIZJ2.isValid()) {
                    ArrayList arrayList = new ArrayList();
                    if (imResCacheModelLIZJ2.getUrlModel() != null) {
                        arrayList.add(imResCacheModelLIZJ2.getUrlModel().getUri());
                    }
                    this.j.setCheckPics(arrayList);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getVideoCheckPicCache In DB Success imResCacheModel=");
                    sb2.append(imResCacheModelLIZJ2);
                    IMLog.i("UploadManager", StringBuilderCache.release(sb2));
                    LJIIJ((EncryptUrlModel) imResCacheModelLIZJ.getImageContent(), imResCacheModelLIZJ.getEncryptedVideoContent(), second.getLocalPath(), false);
                    return;
                }
            }
            if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
                if (RetryUploadItemCenter.LJIIIIZZ(this)) {
                    IMLog.i("handle upload in the future");
                    return;
                }
                C558610Lom c558610Lom2 = new C558610Lom(1);
                c558610Lom2.LIZ(-2L);
                C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                c558620Lon2.LIZLLL = "EncryptedVideoUploadItem";
                LIZJ(c558620Lon2);
                return;
            }
            C20437814rN.LJ();
            NetworkDependImpl.LIZ.LIZ(this);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("before mCurrentContent = ");
            sb3.append(this.j);
            sb3.append(" attachment=");
            sb3.append(this.i.getAttachments());
            IMLog.LIZIZ("EncryptedVideoUploadItem-im-media", StringBuilderCache.release(sb3));
            if (second.getStatus() >= 0 && first != null && C1900090zR6.LIZ(first.getLocalPath())) {
                if (Boolean.valueOf(this.c).booleanValue()) {
                    C558610Lom c558610Lom3 = new C558610Lom(3);
                    c558610Lom3.LIZ(-19L);
                    C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                    c558620Lon3.LIZLLL = "doRealUpload";
                    LIZJ(c558620Lon3);
                    return;
                }
                if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
                    C558610Lom c558610Lom4 = new C558610Lom(3);
                    c558610Lom4.LIZ(-2L);
                    C558620Lon c558620Lon4 = c558610Lom4.LIZ;
                    c558620Lon4.LIZLLL = "doRealUpload";
                    LIZJ(c558620Lon4);
                    return;
                }
                Pair<Attachment, Attachment> pairLJIL2 = LJIL();
                Attachment first2 = pairLJIL2.getFirst();
                Attachment second2 = pairLJIL2.getSecond();
                if (first2 != null && C1900090zR6.LIZ(first2.getLocalPath())) {
                    if (second2 != null && C1900090zR6.LIZ(second2.getLocalPath())) {
                        this.l = System.currentTimeMillis();
                        final String localPath3 = first2.getLocalPath();
                        String localExtValue = this.i.getLocalExtValue("origin_video_local_path");
                        if (TextUtils.isEmpty(localExtValue)) {
                            localExtValue = second2.getLocalPath();
                        }
                        final String localPath4 = second2.getLocalPath();
                        C21446018pb.LIZ.LIZJ(localPath3, localExtValue, localPath4, this.r, this.j.isSendRaw(), new InterfaceC21446318pe() { // from class: X.0vOe
                            @Override // X.InterfaceC21446318pe
                            public final void LJI(C1744930vOq c1744930vOq) {
                            }

                            @Override // X.InterfaceC21446318pe
                            public final void LJIJ() {
                                this.c.f3716m = System.currentTimeMillis() - this.c.k;
                            }

                            @Override // X.InterfaceC558370LoO
                            public final void LIZIZ(double d) {
                                this.c.LIZIZ(d);
                            }

                            @Override // X.InterfaceC558370LoO
                            public final void LIZJ(C558620Lon c558620Lon5) {
                                this.c.LIZJ(c558620Lon5);
                            }

                            @Override // X.InterfaceC21446318pe
                            public final void LJIIL(UrlModel urlModel, String str) {
                                if (urlModel != null) {
                                    this.c.j.getCheckPicList().add(urlModel.getUri());
                                }
                                this.c.p = C1900090zR6.LJIIJJI(localPath3) + C1900090zR6.LJIIJJI(localPath4);
                            }

                            @Override // X.InterfaceC579730Mhk
                            public final void LJIIJ(EncryptUrlModel encryptUrlModel, EncryptedVideoContent encryptedVideoContent, String str, boolean z) {
                                this.c.LJIIJ(encryptUrlModel, encryptedVideoContent, str, z);
                            }
                        });
                        return;
                    }
                    C558610Lom c558610Lom5 = new C558610Lom(3);
                    c558610Lom5.LIZ(-7L);
                    C558620Lon c558620Lon5 = c558610Lom5.LIZ;
                    c558620Lon5.LIZLLL = "doRealUpload";
                    LIZJ(c558620Lon5);
                    return;
                }
                C558610Lom c558610Lom6 = new C558610Lom(3);
                c558610Lom6.LIZ(-11L);
                C558620Lon c558620Lon6 = c558610Lom6.LIZ;
                c558620Lon6.LIZLLL = "doRealUpload";
                LIZJ(c558620Lon6);
                return;
            }
            String localPath5 = second.getLocalPath();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("compileVideoAndUpload rawVideoPath=");
            sb4.append(localPath5);
            IMLog.LIZIZ("EncryptedVideoUploadItem-im-media", StringBuilderCache.release(sb4));
            if (TextUtils.isEmpty(localPath5)) {
                CrashlyticsWrapper.log("EncryptedVideoUploadItem compileVideoAndUpload path empty");
                C558610Lom c558610Lom7 = new C558610Lom(1);
                c558610Lom7.LIZ(-6L);
                C558620Lon c558620Lon7 = c558610Lom7.LIZ;
                c558620Lon7.LIZLLL = "compileVideoAndUpload";
                LIZJ(c558620Lon7);
                return;
            }
            if (C1900090zR6.LJIILL(localPath5)) {
                if (!new File(localPath5).exists()) {
                    C558610Lom c558610Lom8 = new C558610Lom(1);
                    c558610Lom8.LIZ(-7L);
                    C558620Lon c558620Lon8 = c558610Lom8.LIZ;
                    c558620Lon8.LIZLLL = "compileVideoAndUpload";
                    LIZJ(c558620Lon8);
                    return;
                }
            } else if (!BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(localPath5))) {
                C558610Lom c558610Lom9 = new C558610Lom(1);
                c558610Lom9.LIZ(-7L);
                C558620Lon c558620Lon9 = c558610Lom9.LIZ;
                c558620Lon9.LIZLLL = "compileVideoAndUpload uri";
                LIZJ(c558620Lon9);
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("compileVideoAndUpload before current=");
            sb5.append(this.j);
            IMLog.LIZIZ("EncryptedVideoUploadItem-im-media", StringBuilderCache.release(sb5));
            this.k = System.currentTimeMillis();
            this.l = System.currentTimeMillis();
            C21446018pb.LIZ.LIZ(localPath5, this.j, this.r, new InterfaceC21446318pe() { // from class: X.0vOV
                @Override // X.InterfaceC21446318pe
                public final void LJIJ() {
                    this.a.f3716m = System.currentTimeMillis() - this.a.k;
                }

                @Override // X.InterfaceC558370LoO
                public final void LIZIZ(double d) {
                    this.a.LIZIZ(d);
                }

                @Override // X.InterfaceC558370LoO
                public final void LIZJ(C558620Lon c558620Lon10) {
                    this.a.LIZJ(c558620Lon10);
                }

                @Override // X.InterfaceC21446318pe
                public final void LJI(C1744930vOq result) {
                    C1744700vOT c1744700vOT = this.a;
                    StoryVideoContent storyVideoContent = c1744700vOT.j;
                    Message message = c1744700vOT.i;
                    Intrinsics.checkNotNullParameter(storyVideoContent, "storyVideoContent");
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(result, "result");
                    storyVideoContent.setMd5(result.LIZIZ);
                    storyVideoContent.setLocalVideo(result.LIZ);
                    storyVideoContent.setLocalCheckPic(result.LIZJ);
                    storyVideoContent.setLocalPoster(result.LIZLLL);
                    storyVideoContent.setWidth(result.LJ);
                    storyVideoContent.setHeight(result.LJFF);
                    List<Attachment> attachments = message.getAttachments();
                    if (attachments != null) {
                        int size = attachments.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            Attachment attachment = attachments.get(i2);
                            if (attachment != null) {
                                attachment.setStatus(0);
                                if (i2 != 0) {
                                    if (i2 != 1) {
                                        if (i2 == 2) {
                                            String str = message.getLocalExt().get("origin_video_poster_local_path");
                                            if (!C1900090zR6.LIZ(str)) {
                                                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("updateAfterVECompile old localPoster ");
                                                sb6.append(str);
                                                sb6.append(' ');
                                                sb6.append(C1900090zR6.LIZ(str));
                                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb6), null);
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append("updateAfterVECompile new localPoster ");
                                                sb7.append(storyVideoContent.getLocalPoster());
                                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb7), null);
                                                attachment.setLocalPath(storyVideoContent.getLocalPoster());
                                                message.addLocalExt("origin_video_poster_local_path", storyVideoContent.getLocalPoster());
                                            }
                                        }
                                    } else {
                                        message.addLocalExt("origin_video_local_path", attachment.getLocalPath());
                                        attachment.setLocalPath(storyVideoContent.getLocalVideo());
                                    }
                                } else {
                                    attachment.setLocalPath(storyVideoContent.getLocalCheckPic());
                                }
                            }
                        }
                    }
                }

                @Override // X.InterfaceC21446318pe
                public final void LJIIL(UrlModel urlModel, String str) throws JSONException, IOException {
                    if (urlModel != null) {
                        this.a.j.getCheckPicList().add(urlModel.getUri());
                    }
                    this.a.p += C1900090zR6.LJIIJJI(str);
                }

                @Override // X.InterfaceC579730Mhk
                public final void LJIIJ(EncryptUrlModel encryptUrlModel, EncryptedVideoContent encryptedVideoContent, String str, boolean z) throws JSONException, IOException {
                    this.a.p += C1900090zR6.LJIIJJI(str);
                    this.a.LJIIJ(encryptUrlModel, encryptedVideoContent, str, z);
                }
            });
            return;
        }
        C558610Lom c558610Lom10 = new C558610Lom(1);
        c558610Lom10.LIZ(-5L);
        C558620Lon c558620Lon10 = c558610Lom10.LIZ;
        c558620Lon10.LIZLLL = "EncryptedVideoUploadItem";
        LIZJ(c558620Lon10);
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZIZ(double d) {
        this.n = d;
        InterfaceC558370LoO interfaceC558370LoO = this.f;
        if (interfaceC558370LoO != null) {
            interfaceC558370LoO.LIZIZ(d);
        }
    }

    @Override // X.InterfaceC1865560yXP
    public final void LIZLLL(C1865490yXI c1865490yXI) {
        if (c1865490yXI.LIZ == NetworkState.CONNECTED) {
            this.l = System.currentTimeMillis();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1744700vOT)) {
            return false;
        }
        return this.a.equals(((RunnableC1744890vOm) obj).a);
    }

    @Override // X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        C20437814rN.LJ();
        NetworkDependImpl.LIZ.LJ(this);
        f3715t++;
        LJIILIIL();
        if (RetryUploadItemCenter.LJIIL(this, c558620Lon)) {
            return;
        }
        InterfaceC558370LoO interfaceC558370LoO = this.f;
        if (interfaceC558370LoO != null) {
            interfaceC558370LoO.LIZJ(c558620Lon);
        }
        LJJI(false);
        if (this.i != null) {
            this.h.post(new ARunnableS370S0100000_34(this, 3));
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        Message message = this.i;
        if (message != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI(UserBox.TYPE, message.getUuid());
            c1849320y7D.LJJIFFI("conversation_id", this.i.getConversationId());
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("upload_method", LJIILJJIL());
        c1849320y7D2.LJIJJLI(System.currentTimeMillis() - this.l, "upload_duration");
        c1849320y7D2.LJIJJLI(this.f3716m, "encode_duration");
        c1849320y7D2.LJI(Boolean.valueOf(this.d), "is_auto_retry");
        c1849320y7D2.LJJIFFI("upload_type", "tt_uploader");
        c1849320y7D2.LJI(Double.valueOf(C1900090zR6.LJIIJJI(this.j.getLocalVideo())), "origin_size");
        c1849320y7D2.LJJIFFI("log_extra", this.j.getLocalVideo());
        if (c558620Lon != null) {
            c1849320y7D2.LJI(c558620Lon.LIZ, "error_stage");
            c1849320y7D2.LJI(c558620Lon.LIZIZ, "error_code");
            c1849320y7D2.LJJIFFI("error_msg", c558620Lon.LIZJ);
            c1849320y7D2.LJJIFFI("error_source", c558620Lon.LIZLLL);
        }
        C1724830usQ.LIZIZ(UGCMonitor.TYPE_VIDEO, false, c1849320y7D2);
    }

    public final void LJJI(boolean z) {
        File file;
        File file2;
        boolean zRenameTo;
        boolean z2 = false;
        for (Attachment attachment : this.i.getAttachments()) {
            if (attachment != null && !TextUtils.isEmpty(attachment.getLocalPath())) {
                try {
                    if (C1900090zR6.LJIILL(attachment.getLocalPath())) {
                        file = new File(attachment.getLocalPath());
                    } else {
                        file = new File(C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), attachment.getLocalPath()));
                    }
                    String absolutePath = file.getAbsolutePath();
                    if (!TextUtils.isEmpty(absolutePath)) {
                        VideoMsgSender.LJFF.getClass();
                        if (LJJ(absolutePath, (String) VideoMsgSender.LJI.getValue()) || LJJ(absolutePath, (String) VideoMsgSender.LJII.getValue()) || LJJ(absolutePath, (String) VideoMsgSender.LJIIIIZZ.getValue())) {
                            if (!absolutePath.endsWith("_1") && !absolutePath.endsWith("_0")) {
                                if (z) {
                                    file2 = new File(absolutePath.concat("_1"));
                                } else {
                                    file2 = new File(absolutePath.concat("_0"));
                                }
                                if (file.exists()) {
                                    if (file2.exists()) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                    }
                                    zRenameTo = file.renameTo(file2);
                                    IMLog.i("EncryptedVideoUploadItem-im-media", "rename file path = " + file.getAbsolutePath() + " to newFile " + file2.getAbsolutePath());
                                    if (zRenameTo) {
                                        attachment.setLocalPath(file2.getAbsolutePath());
                                        z2 = true;
                                    }
                                    IMLog.i("EncryptedVideoUploadItem-im-media", "rename file path = " + file.getAbsolutePath() + " isSuccess = " + z + " result = " + zRenameTo);
                                } else if (file2.exists()) {
                                    zRenameTo = true;
                                    attachment.setLocalPath(file2.getAbsolutePath());
                                    z2 = true;
                                    IMLog.i("EncryptedVideoUploadItem-im-media", "rename file path = " + file.getAbsolutePath() + " isSuccess = " + z + " result = " + zRenameTo);
                                } else {
                                    zRenameTo = false;
                                    IMLog.i("EncryptedVideoUploadItem-im-media", "rename file path = " + file.getAbsolutePath() + " isSuccess = " + z + " result = " + zRenameTo);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.enc6", "ren3fi", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJ(e);
                }
            }
        }
        if (z2) {
            StoryVideoContent.Companion.updateContentLocal(this.j, this.i);
        }
    }

    public static boolean LJJ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return str.contains(str2);
        }
        return false;
    }

    public C1744700vOT(TransmitHandler transmitHandler, StoryVideoContent storyVideoContent, Message message) {
        int i = C1744430vO2.LIZ;
        IInlineManager.LIZ.getClass();
        this.s = IInlineManager.Companion.LIZ();
        this.h = transmitHandler;
        this.i = message;
        this.j = storyVideoContent;
        this.a = C1744820vOf.LJIJJ(message);
        boolean z = false;
        if (message.getMsgType() == 30 && ABManager.getInstance().getIntValue(true, "im_new_encrypt_opt", 31744, 0) != 0) {
            z = true;
        }
        this.r = z;
    }

    @Override // X.InterfaceC579730Mhk
    public final void LJIIJ(final EncryptUrlModel encryptUrlModel, final EncryptedVideoContent encryptedVideoContent, final String str, final boolean z) {
        Message message = this.i;
        if (message != null && C1752400vat.LIZ(message.getConversationId(), this.j, "video_upload_finish")) {
            LIZIZ(this.q, "video_upload_finish", new InterfaceC2385471IJq() { // from class: X.0vOi
                @Override // X.InterfaceC2385471IJq
                public final void onFailed() {
                    IMLog.i("inline/video send failed");
                    C1744700vOT c1744700vOT = this.LJ;
                    String str2 = str;
                    c1744700vOT.LJIJJLI(encryptUrlModel, encryptedVideoContent, str2, z);
                }

                @Override // X.InterfaceC2385471IJq
                public final void onSuccess(String str2) throws NoSuchAlgorithmException, InvalidKeyException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("inline/video send inline success ");
                    sb.append(str2.length());
                    IMLog.i(StringBuilderCache.release(sb));
                    C1752400vat.LJ(this.LJ.j, encryptedVideoContent, str2);
                    C1744700vOT c1744700vOT = this.LJ;
                    String str3 = str;
                    c1744700vOT.LJIJJLI(encryptUrlModel, encryptedVideoContent, str3, z);
                }
            });
        } else {
            IMLog.i("inline/video send without inline");
            LJIJJLI(encryptUrlModel, encryptedVideoContent, str, z);
        }
    }

    public final void LJIJJLI(EncryptUrlModel encryptUrlModel, EncryptedVideoContent encryptedVideoContent, String str, boolean z) {
        int i;
        C20437814rN.LJ();
        NetworkDependImpl.LIZ.LJ(this);
        LJJI(true);
        if (encryptedVideoContent != null) {
            this.j.setPoster(encryptUrlModel);
            this.j.setVideo(encryptedVideoContent);
            InterfaceC558370LoO interfaceC558370LoO = this.f;
            if (interfaceC558370LoO != null && (interfaceC558370LoO instanceof InterfaceC579730Mhk)) {
                ((InterfaceC579730Mhk) interfaceC558370LoO).LJIIJ(encryptUrlModel, encryptedVideoContent, str, z);
            }
            Message message = this.i;
            if (message != null) {
                message.setContent(GsonUtil.LJIIJJI(this.j));
                LruCache<String, C1744800vOd> lruCache = C1727060uw1.LIZ;
                C1744800vOd c1744800vOdLIZ = C1727060uw1.LIZ(this.i.getUuid());
                c1744800vOdLIZ.LIZ = Long.valueOf(this.e);
                if (z) {
                    this.o = System.currentTimeMillis() - this.l;
                    i = 0;
                } else {
                    this.o = 0L;
                    i = 1;
                }
                c1744800vOdLIZ.LIZLLL = Long.valueOf(this.f3716m);
                c1744800vOdLIZ.LJ = Long.valueOf(this.o);
                c1744800vOdLIZ.LJIILJJIL = this.d;
                if (c1744800vOdLIZ.LIZ != null) {
                    c1744800vOdLIZ.LJFF = Long.valueOf(System.currentTimeMillis() - c1744800vOdLIZ.LIZ.longValue());
                    Long l = c1744800vOdLIZ.LIZIZ;
                    if (l != null && l.longValue() > c1744800vOdLIZ.LIZ.longValue()) {
                        c1744800vOdLIZ.LIZJ = Long.valueOf(c1744800vOdLIZ.LIZIZ.longValue() - c1744800vOdLIZ.LIZ.longValue());
                    }
                }
                c1744800vOdLIZ.LJI = Double.valueOf(this.p);
                c1744800vOdLIZ.LJII = Double.valueOf(C1900090zR6.LJIIJJI(this.q));
                c1744800vOdLIZ.LJIIIIZZ = i;
                c1744800vOdLIZ.LJIIIZ = Long.valueOf(System.currentTimeMillis());
                c1744800vOdLIZ.LJIIJJI = this.q;
                c1744800vOdLIZ.LJIIL = this.j.getFromGallery();
                c1744800vOdLIZ.LJIILL = this.j.isSendRaw();
                C1727060uw1.LIZJ(this.i.getUuid(), c1744800vOdLIZ);
                Message message2 = this.i;
                if (C580980Mjl.LIZJ() && message2 != null) {
                    Map<String, String> ext = message2.getExt();
                    if (ext == null) {
                        ext = new LinkedHashMap<>();
                    }
                    String tosKey = encryptedVideoContent.getTosKey();
                    if (tosKey == null) {
                        tosKey = "";
                    }
                    ext.put("a:upload_oid", tosKey);
                    if (((Boolean) ImMediaLinkCheckMockExperiment.LIZ.getValue()).booleanValue()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(encryptedVideoContent.getTosKey());
                        sb.append("_11");
                        ext.put("a:upload_oid", StringBuilderCache.release(sb));
                        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("checkImageUpload fillVideoCheckData test oid ");
                        sb2.append(encryptedVideoContent.getTosKey());
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    }
                    message2.setExt(ext);
                }
                this.h.post(new ARunnableS370S0100000_34(this, 4));
            }
        }
        LJIILIIL();
        RetryUploadItemCenter.LJIIIZ(this);
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        Message message3 = this.i;
        if (message3 != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI(UserBox.TYPE, message3.getUuid());
            c1849320y7D.LJJIFFI("conversation_id", this.i.getConversationId());
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("url", GsonUtil.LJIIJJI(encryptUrlModel));
        c1849320y7D2.LJJIFFI("upload_method", LJIILJJIL());
        c1849320y7D2.LJIJJLI(this.o, "upload_duration");
        c1849320y7D2.LJI(Double.valueOf(this.p), "upload_size");
        c1849320y7D2.LJIJJLI(this.f3716m, "encode_duration");
        c1849320y7D2.LJI(Boolean.valueOf(this.d), "is_auto_retry");
        c1849320y7D2.LJI(Double.valueOf(C1900090zR6.LJIIJJI(this.q)), "origin_size");
        if (z) {
            c1849320y7D2.LJJIFFI("upload_type", "tt_uploader");
        } else {
            c1849320y7D2.LJJIFFI("upload_type", "res_uploader");
        }
        C1724830usQ.LIZIZ(UGCMonitor.TYPE_VIDEO, true, c1849320y7D2);
    }
}

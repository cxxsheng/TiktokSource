package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.DispatchPath;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishConfigModel;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.android.ugc.aweme.wavepublish.cloudcompile.CloudCompileManager;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753260TZx extends AbstractC753930Tb2 {
    public final String a;
    public final C753110TZi b;
    public C0T50 c;

    public C753260TZx(String useScene, C753110TZi videoUploadParam) {
        Intrinsics.checkNotNullParameter(useScene, "useScene");
        Intrinsics.checkNotNullParameter(videoUploadParam, "videoUploadParam");
        this.a = useScene;
        this.b = videoUploadParam;
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Object next;
        Object next2;
        final C0R93 c0r93LIZJ;
        int preUploadEncryptionMode;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            C0T50 c0t50 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next3 = it.next();
            if (next3 instanceof UploadAuthKeyConfig) {
                if (next3 != null) {
                    final UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) next3;
                    C753110TZi c753110TZi = this.b;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next4 = it2.next();
                        if (next4 instanceof C745140T4r) {
                            if (next4 != null) {
                                Iterator<T> it3 = args.LIZ.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next5 = it3.next();
                                    if (next5 instanceof C0T41) {
                                        if (next5 != null) {
                                            final VideoPublishEditModel videoPublishEditModel = ((C0T41) next5).LIZ;
                                            Iterator<T> it4 = args.LIZ.iterator();
                                            while (true) {
                                                if (it4.hasNext()) {
                                                    next = it4.next();
                                                    if (next instanceof CloudCompileManager) {
                                                        break;
                                                    }
                                                } else {
                                                    next = null;
                                                    break;
                                                }
                                            }
                                            if (!(next instanceof CloudCompileManager)) {
                                                next = null;
                                            }
                                            final CloudCompileManager cloudCompileManager = (CloudCompileManager) next;
                                            Iterator<T> it5 = args.LIZ.iterator();
                                            while (true) {
                                                if (!it5.hasNext()) {
                                                    break;
                                                }
                                                Object next6 = it5.next();
                                                if (next6 instanceof C0T50) {
                                                    if (next6 != null) {
                                                        this.c = (C0T50) next6;
                                                        Iterator<T> it6 = args.LIZ.iterator();
                                                        while (true) {
                                                            if (it6.hasNext()) {
                                                                next2 = it6.next();
                                                                if (next2 == null || (next2 instanceof PublishConfigModel)) {
                                                                    break;
                                                                }
                                                            } else {
                                                                next2 = null;
                                                                break;
                                                            }
                                                        }
                                                        PublishConfigModel publishConfigModel = (PublishConfigModel) next2;
                                                        if (publishConfigModel != null) {
                                                            Intrinsics.checkNotNull(publishConfigModel);
                                                            if (publishConfigModel.LJJLIIIJLJLI() && VideoPublishEditModelExtKt.LLD(videoPublishEditModel)) {
                                                                C1G59.LJIILIIL(C0GHI.LIZIZ, "use vid publish,skip VideoUploadTask");
                                                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, true);
                                                                return;
                                                            }
                                                        }
                                                        C0GHI c0ghi = C0GHI.LIZIZ;
                                                        C1G59.LJIILIIL(c0ghi, "use common VideoUploadTask");
                                                        C0T50 c0t502 = this.c;
                                                        if (c0t502 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
                                                        } else {
                                                            c0t50 = c0t502;
                                                        }
                                                        VideoCreation videoCreationLJIILIIL = C748050TFw.LJIILIIL(c0t50.LIZ.getCreationId());
                                                        if (videoCreationLJIILIIL != null && videoPublishEditModel.isRetryPublish) {
                                                            StringBuilder sb = StringBuilderCache.get();
                                                            sb.append("skip upload result: ");
                                                            sb.append(videoCreationLJIILIIL);
                                                            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
                                                            ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(videoCreationLJIILIIL, true);
                                                            return;
                                                        }
                                                        if (cloudCompileManager != null) {
                                                            if (cloudCompileManager.LIZLLL()) {
                                                                cloudCompileManager.LJFF();
                                                                VideoCreation videoCreation = new VideoCreation();
                                                                videoCreation.LJJZZIII(videoPublishEditModel.getRemoteVideoResourceId());
                                                                videoCreation.LJLI(Boolean.TRUE);
                                                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(videoCreation, true);
                                                                return;
                                                            }
                                                            c0r93LIZJ = cloudCompileManager.LIZJ((WaveNode.StartNodeCallback) nodeCallback);
                                                        } else {
                                                            c0r93LIZJ = nodeCallback;
                                                        }
                                                        try {
                                                            final BDVideoUploader bDVideoUploaderLJFF = C21442218oz.LJFF(uploadAuthKeyConfig);
                                                            try {
                                                                bDVideoUploaderLJFF.setListener(new BDVideoUploaderListener() { // from class: X.0TZy
                                                                    @Override // com.ss.bduploader.BDVideoUploaderListener
                                                                    public final String getStringFromExtern(int i) {
                                                                        return "";
                                                                    }

                                                                    @Override // com.ss.bduploader.BDVideoUploaderListener
                                                                    public final void onLog(int i, int i2, String info) {
                                                                        Intrinsics.checkNotNullParameter(info, "info");
                                                                    }

                                                                    @Override // com.ss.bduploader.BDVideoUploaderListener
                                                                    public final void onUploadVideoStage(int i, long j) {
                                                                    }

                                                                    @Override // com.ss.bduploader.BDVideoUploaderListener
                                                                    public final int videoUploadCheckNetState(int i, int i2) {
                                                                        return C532740Ko9.LIZ(uploadAuthKeyConfig.a, "SerialUpload");
                                                                    }

                                                                    @Override // com.ss.bduploader.BDVideoUploaderListener
                                                                    public final void onNotify(int i, long j, BDVideoInfo bDVideoInfo) {
                                                                        C0T50 c0t503 = null;
                                                                        if (i != 0) {
                                                                            if (i != 1) {
                                                                                if (i == 2) {
                                                                                    if (bDVideoInfo == null) {
                                                                                        c0r93LIZJ.LIZJ(-23305, new UploadException((BDVideoInfo) null));
                                                                                    } else {
                                                                                        c0r93LIZJ.LIZJ((int) bDVideoInfo.mErrorCode, new UploadException(bDVideoInfo));
                                                                                    }
                                                                                    bDVideoUploaderLJFF.close();
                                                                                    return;
                                                                                }
                                                                                return;
                                                                            }
                                                                            c0r93LIZJ.LIZ(new C753040TZb(j / 100), DispatchPath.OUTER);
                                                                            return;
                                                                        }
                                                                        if (bDVideoInfo == null) {
                                                                            c0r93LIZJ.LIZJ(-23305, new UploadException((BDVideoInfo) null));
                                                                        } else {
                                                                            VideoCreation videoCreationLJ = C0TGC.LJ(bDVideoInfo);
                                                                            C748050TFw c748050TFw = C748050TFw.LIZ;
                                                                            C0T50 c0t504 = this.LIZ.c;
                                                                            if (c0t504 == null) {
                                                                                Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
                                                                            } else {
                                                                                c0t503 = c0t504;
                                                                            }
                                                                            C748050TFw.LJIIZILJ(c0t503.LIZ.getCreationId(), videoCreationLJ);
                                                                            c0r93LIZJ.LIZIZ(videoCreationLJ, false);
                                                                        }
                                                                        bDVideoUploaderLJFF.close();
                                                                    }
                                                                });
                                                                bDVideoUploaderLJFF.setTraceId(videoPublishEditModel.getEditContextModel().getCreationId());
                                                                bDVideoUploaderLJFF.setScenesTag(this.a);
                                                                bDVideoUploaderLJFF.setPoster(c753110TZi.LIZIZ);
                                                                bDVideoUploaderLJFF.setPathName(c753110TZi.LIZ);
                                                                if (C0TKR.LIZ()) {
                                                                    bDVideoUploaderLJFF.setDiskResumeUniqueKey(videoPublishEditModel.getEditContextModel().getCreationId());
                                                                    if (C0TKQ.LIZ(videoPublishEditModel) && (preUploadEncryptionMode = C2268221DjV.LIZ().LJIJJLI().getPreUploadEncryptionMode(0)) > 0) {
                                                                        bDVideoUploaderLJFF.setPreUploadEncryptionMode(preUploadEncryptionMode);
                                                                        bDVideoUploaderLJFF.allowMergeUpload();
                                                                    }
                                                                }
                                                                bDVideoUploaderLJFF.start();
                                                                if (cloudCompileManager != null) {
                                                                    final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                                                                    cloudCompileManager.LJI(new InterfaceC754030TbC() { // from class: X.0TZz
                                                                        @Override // X.InterfaceC754030TbC
                                                                        public final void onSuccess() {
                                                                            bDVideoUploaderLJFF.cancelUpload();
                                                                            cloudCompileManager.LJFF();
                                                                            C0R93 c0r93 = startNodeCallback;
                                                                            VideoCreation videoCreation2 = new VideoCreation();
                                                                            videoCreation2.LJJZZIII(videoPublishEditModel.getRemoteVideoResourceId());
                                                                            videoCreation2.LJLI(Boolean.TRUE);
                                                                            c0r93.LIZIZ(videoCreation2, true);
                                                                        }
                                                                    });
                                                                    return;
                                                                }
                                                                return;
                                                            } catch (Throwable th) {
                                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.vid109", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                                c0r93LIZJ.LIZJ(-23304, th);
                                                                bDVideoUploaderLJFF.close();
                                                                return;
                                                            }
                                                        } catch (Throwable th2) {
                                                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.wa.vid109", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                            c0r93LIZJ.LIZJ(-23304, th2);
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishModelContainer");
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.EditModelContainer");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishId");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig");
    }
}

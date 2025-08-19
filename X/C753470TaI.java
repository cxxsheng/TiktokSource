package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.shortvideo.upload.PublishResultState;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.android.ugc.aweme.smartslice.InfiniNetworkSmartSliceController;
import com.ss.android.ugc.aweme.smartslice.NetworkSmartSliceConfiguration;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.MaterialUploadEmptyCheck;
import com.ss.bduploader.BDExternalFileReader;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import java.io.File;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TaI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753470TaI extends AbstractC753760Tal {
    public final C0T85<InfiniPackData, InfiniPackSyntheticData> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final C0T5N LJ;
    public volatile BDVideoUploader LJFF;
    public volatile InterfaceC753430TaE LJI;
    public volatile InterfaceC753490TaK LJII;
    public final C751810TUi LJIIIIZZ;

    public final void LIZLLL() {
        if (this.LJFF != null) {
            BDVideoUploader bDVideoUploader = this.LJFF;
            if (bDVideoUploader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                bDVideoUploader = null;
            }
            bDVideoUploader.close();
        }
    }

    @Override // X.AbstractC753760Tal
    public final void LIZIZ(final C753740Taj callback) {
        Object next;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C751810TUi c751810TUi = this.LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("run(isPreUpload=");
        sb.append(this.LIZJ);
        sb.append(",enableUploadingWhileCompile=");
        sb.append(this.LIZLLL);
        sb.append(')');
        c751810TUi.LIZIZ(StringBuilderCache.release(sb));
        Iterator<T> it = this.LIZ.LIZ.iterator();
        while (true) {
            BDVideoUploader bDVideoUploader = null;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            if (next2 instanceof C744950T3y) {
                if (next2 != null) {
                    final CreationData creationData = ((C744950T3y) next2).LIZ;
                    Iterator<T> it2 = this.LIZ.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next3 = it2.next();
                        if (next3 instanceof C753070TZe) {
                            if (next3 != null) {
                                final UploadAuthKeyConfig uploadAuthKeyConfig = ((C753070TZe) next3).LIZ;
                                Intrinsics.checkNotNull(uploadAuthKeyConfig);
                                Iterator<T> it3 = this.LIZ.LIZ.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        next = it3.next();
                                        if (next instanceof C0TZX) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                if (!(next instanceof C0TZX)) {
                                    next = null;
                                }
                                C0TZX c0tzx = (C0TZX) next;
                                this.LJFF = C21442218oz.LJFF(uploadAuthKeyConfig);
                                BDVideoUploader bDVideoUploader2 = this.LJFF;
                                if (bDVideoUploader2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                    bDVideoUploader2 = null;
                                }
                                bDVideoUploader2.setPoster(0.0f);
                                BDVideoUploader bDVideoUploader3 = this.LJFF;
                                if (bDVideoUploader3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                    bDVideoUploader3 = null;
                                }
                                bDVideoUploader3.setScenesTag("INFINI_VIDEO_PUBLISH");
                                BDVideoUploader bDVideoUploader4 = this.LJFF;
                                if (bDVideoUploader4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                    bDVideoUploader4 = null;
                                }
                                bDVideoUploader4.setTraceId(creationData.getEditContextModel().getCreationId());
                                BDVideoUploader bDVideoUploader5 = this.LJFF;
                                if (bDVideoUploader5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                    bDVideoUploader5 = null;
                                }
                                if (NetworkSmartSliceConfiguration.LIZIZ() != null) {
                                    Lazy<InfiniNetworkSmartSliceController> lazy = InfiniNetworkSmartSliceController.LIZ;
                                    C753410TaC c753410TaC = (C753410TaC) CollectionsKt___CollectionsKt.getOrNull(C753320Ta3.LIZ(creationData), 0);
                                    if (c753410TaC != null && (numValueOf = Integer.valueOf(c753410TaC.LIZ * 1024)) != null) {
                                        bDVideoUploader5.setSliceSize(numValueOf.intValue());
                                    }
                                }
                                BDVideoUploader bDVideoUploader6 = this.LJFF;
                                if (bDVideoUploader6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                    bDVideoUploader6 = null;
                                }
                                bDVideoUploader6.setListener(new BDVideoUploaderListener() { // from class: X.0TaJ
                                    @Override // com.ss.bduploader.BDVideoUploaderListener
                                    public final void onLog(int i, int i2, String str) {
                                    }

                                    @Override // com.ss.bduploader.BDVideoUploaderListener
                                    public final void onUploadVideoStage(int i, long j) {
                                    }

                                    @Override // com.ss.bduploader.BDVideoUploaderListener
                                    public final String getStringFromExtern(int i) {
                                        return C0TRC.LIZIZ(this.LIZ.LIZIZ.LIZIZ, new C749120TJz(creationData, this.LIZ.LIZIZ.LIZIZ));
                                    }

                                    @Override // com.ss.bduploader.BDVideoUploaderListener
                                    public final int videoUploadCheckNetState(int i, int i2) {
                                        return C532740Ko9.LIZ(uploadAuthKeyConfig.a, "VideoUploadSubTask");
                                    }

                                    @Override // com.ss.bduploader.BDVideoUploaderListener
                                    public final void onNotify(int i, long j, BDVideoInfo bDVideoInfo) {
                                        if (i != 0) {
                                            if (i != 1) {
                                                if (i != 2) {
                                                    if (i != 3 && i != 121) {
                                                        return;
                                                    }
                                                    this.LIZ.LIZLLL();
                                                    InterfaceC753430TaE interfaceC753430TaE = this.LIZ.LJI;
                                                    if (interfaceC753430TaE == null) {
                                                        return;
                                                    }
                                                    interfaceC753430TaE.LIZ(null);
                                                    return;
                                                }
                                                this.LIZ.LIZJ(callback, bDVideoInfo);
                                                return;
                                            }
                                            callback.LIZIZ(new C753040TZb((j / 100) * 0.5f));
                                            return;
                                        }
                                        if (bDVideoInfo == null) {
                                            this.LIZ.LIZJ(callback, null);
                                            return;
                                        }
                                        this.LIZ.LJIIIIZZ.LIZIZ("success");
                                        UploadData.Video videoLIZJ = C0TGL.LIZJ(this.LIZ.LIZIZ.LIZIZ);
                                        String mVideoId = bDVideoInfo.mVideoId;
                                        Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
                                        videoLIZJ.setVideoId(mVideoId);
                                        MaterialUploadEmptyCheck.LIZ("VideoUploadSubTask", bDVideoInfo.mVideoId);
                                        C753470TaI c753470TaI = this.LIZ;
                                        C0TZP c0tzp = callback;
                                        c753470TaI.LIZLLL();
                                        InterfaceC753490TaK interfaceC753490TaK = c753470TaI.LJII;
                                        if (interfaceC753490TaK != null) {
                                            interfaceC753490TaK.LJ(true);
                                        }
                                        c0tzp.onSuccess();
                                    }
                                });
                                if (this.LIZLLL) {
                                    Iterator<T> it4 = this.LIZ.LIZ.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            break;
                                        }
                                        Object next4 = it4.next();
                                        if (next4 instanceof C0TZV) {
                                            if (next4 != null) {
                                                this.LJII = ((C0TZV) next4).LIZ(this.LIZIZ.LIZIZ);
                                                BDVideoUploader bDVideoUploader7 = this.LJFF;
                                                if (bDVideoUploader7 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                                    bDVideoUploader7 = null;
                                                }
                                                final InterfaceC753490TaK interfaceC753490TaK = this.LJII;
                                                Intrinsics.checkNotNull(interfaceC753490TaK);
                                                bDVideoUploader7.setExternFileReader(new BDExternalFileReader() { // from class: X.0TaH
                                                    @Override // com.ss.bduploader.BDExternalFileReader
                                                    public final void cancel() {
                                                    }

                                                    @Override // com.ss.bduploader.BDExternalFileReader
                                                    public final long getValue(int i) {
                                                        int headerSize;
                                                        if (i == 0) {
                                                            if (interfaceC753490TaK.LJFF()) {
                                                                return new File(this.LIZIZ.LIZIZ.getSyntheticData().getParallelUploadOutputFile()).length();
                                                            }
                                                            return -1L;
                                                        }
                                                        if (i == 2) {
                                                            try {
                                                                headerSize = interfaceC753490TaK.getHeaderSize();
                                                            } catch (Exception e) {
                                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.subtask.VideoUploadSubTask$setExternFileReader$1", "gva", "java/lang/Exception", ProfileManager.VERSION);
                                                                this.LIZJ(callback, C753470TaI.LJ(interfaceC753490TaK, -23303));
                                                                headerSize = -1;
                                                            }
                                                            return headerSize;
                                                        }
                                                        return -1L;
                                                    }

                                                    @Override // com.ss.bduploader.BDExternalFileReader
                                                    public final long getCrc32ByOffset(long j, int i) {
                                                        return interfaceC753490TaK.LIZJ(j, i);
                                                    }

                                                    @Override // com.ss.bduploader.BDExternalFileReader
                                                    public final int readSlice(int i, byte[] bArr, int i2) {
                                                        try {
                                                            return interfaceC753490TaK.LIZIZ(i, i2, bArr);
                                                        } catch (Exception e) {
                                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.subtask.VideoUploadSubTask$setExternFileReader$1", "readSlice", "java/lang/Exception", ProfileManager.VERSION);
                                                            C751810TUi c751810TUi2 = this.LJIIIIZZ;
                                                            c751810TUi2.getClass();
                                                            C0TTX.LIZ.LJI(c751810TUi2.LIZ, e);
                                                            this.LIZJ(callback, C753470TaI.LJ(interfaceC753490TaK, -1));
                                                            return -1;
                                                        }
                                                    }

                                                    @Override // com.ss.bduploader.BDExternalFileReader
                                                    public final int readSliceByOffset(long j, byte[] bArr, int i, int i2) {
                                                        try {
                                                            return interfaceC753490TaK.LJIIJ(i, j, bArr, i2);
                                                        } catch (Exception e) {
                                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.subtask.VideoUploadSubTask$setExternFileReader$1", "readSliceByOffset", "java/lang/Exception", ProfileManager.VERSION);
                                                            this.LIZJ(callback, C753470TaI.LJ(interfaceC753490TaK, -23301));
                                                            return -1;
                                                        }
                                                    }
                                                });
                                            }
                                        }
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.infini.utils.ConcurrentUploadStrategyPool");
                                }
                                BDVideoUploader bDVideoUploader8 = this.LJFF;
                                if (bDVideoUploader8 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                    bDVideoUploader8 = null;
                                }
                                bDVideoUploader8.setPathName(C0TGL.LIZJ(this.LIZIZ.LIZIZ).getOutputPath());
                                if (this.LIZJ) {
                                    if (c0tzx != null && c0tzx.LIZIZ > 0) {
                                        BDVideoUploader bDVideoUploader9 = this.LJFF;
                                        if (bDVideoUploader9 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                            bDVideoUploader9 = null;
                                        }
                                        bDVideoUploader9.setPreUploadEncryptionMode(c0tzx.LIZIZ);
                                        InterfaceC753490TaK interfaceC753490TaK2 = this.LJII;
                                        if (interfaceC753490TaK2 != null) {
                                            interfaceC753490TaK2.LJI(new InterfaceC753590TaU() { // from class: X.0TaQ
                                                @Override // X.InterfaceC753590TaU
                                                public final void LIZ(PublishResultState publishResultState) {
                                                    if (publishResultState == PublishResultState.CANCEL) {
                                                        BDVideoUploader bDVideoUploader10 = this.LIZ.LJFF;
                                                        if (bDVideoUploader10 == null) {
                                                            Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                                            bDVideoUploader10 = null;
                                                        }
                                                        bDVideoUploader10.cancelUpload();
                                                    }
                                                }
                                            });
                                        }
                                        this.LJ.LIZIZ(new ALambdaS849S0100000_18(this, 919));
                                    } else {
                                        "Check failed.".toString();
                                        throw new IllegalStateException("Check failed.");
                                    }
                                } else {
                                    BDVideoUploader bDVideoUploader10 = this.LJFF;
                                    if (bDVideoUploader10 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                        bDVideoUploader10 = null;
                                    }
                                    bDVideoUploader10.allowMergeUpload();
                                }
                                BDVideoUploader bDVideoUploader11 = this.LJFF;
                                if (bDVideoUploader11 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                } else {
                                    bDVideoUploader = bDVideoUploader11;
                                }
                                bDVideoUploader.start();
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.UploadAuthKeyConfigContainer");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
    }

    public static final BDVideoInfo LJ(InterfaceC753490TaK interfaceC753490TaK, int i) {
        long j;
        if (interfaceC753490TaK.LIZ() == -1) {
            j = -6666601;
        } else {
            j = i;
        }
        return new BDVideoInfo("", "", j, "", "", "", "");
    }

    @Override // X.AbstractC753760Tal
    public final void LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC753490TaK interfaceC753490TaK = this.LJII;
        if (interfaceC753490TaK != null) {
            if (cause instanceof C745170T4u) {
                interfaceC753490TaK.LJ(false);
            } else {
                interfaceC753490TaK.cancelUpload();
            }
        }
        this.LJI = callback;
        if (this.LJFF != null) {
            BDVideoUploader bDVideoUploader = this.LJFF;
            if (bDVideoUploader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                bDVideoUploader = null;
            }
            bDVideoUploader.cancelUpload();
        }
    }

    public final void LIZJ(C0TZP c0tzp, BDVideoInfo bDVideoInfo) {
        BDVideoInfo bDVideoInfo2 = bDVideoInfo;
        LIZLLL();
        if (bDVideoInfo2 == null) {
            bDVideoInfo2 = new BDVideoInfo("", "", -23305L, "", "", "", "");
        }
        c0tzp.LIZ((int) bDVideoInfo2.mErrorCode, new UploadException(bDVideoInfo2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C753470TaI(C0T42 args, C0T85<InfiniPackData, InfiniPackSyntheticData> materialData, boolean z, boolean z2) {
        super(args);
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(materialData, "materialData");
        this.LIZIZ = materialData;
        this.LIZJ = z;
        this.LIZLLL = z2;
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0T5N) {
                if (next != null) {
                    this.LJ = (C0T5N) next;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("---VideoUploadSubTask(");
                    sb.append(this.LIZIZ.LIZIZ.getUuid());
                    sb.append(')');
                    this.LJIIIIZZ = new C751810TUi(StringBuilderCache.release(sb));
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
    }
}

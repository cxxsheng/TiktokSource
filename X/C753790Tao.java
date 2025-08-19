package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.MaterialUploadEmptyCheck;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753790Tao extends AbstractC753760Tal {
    public final List<C0T85<InfiniPackData, InfiniPackSyntheticData>> LIZIZ;
    public final boolean LIZJ;
    public volatile BDImageUploader LIZLLL;
    public volatile InterfaceC753430TaE LJ;
    public volatile List<C0T85<InfiniPackData, InfiniPackSyntheticData>> LJFF;
    public final C751810TUi LJI;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC753760Tal
    public final void LIZIZ(final C753740Taj callback) {
        Object next;
        boolean z;
        boolean z2;
        Integer num;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C751810TUi c751810TUi = this.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("run(isPreUpload=");
        sb.append(this.LIZJ);
        sb.append(')');
        c751810TUi.LIZIZ(StringBuilderCache.release(sb));
        List<C0T85<InfiniPackData, InfiniPackSyntheticData>> list = this.LIZIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!InfiniPackDataReviewerExtKt.LIZIZ((InfiniPackData) ((C0T85) obj).LIZIZ)) {
                arrayList.add(obj);
            }
        }
        this.LJFF = arrayList;
        if (this.LJFF.isEmpty()) {
            this.LJI.LIZIZ("empty skip.");
            callback.onSuccess();
            return;
        }
        Iterator<T> it = this.LIZ.LIZ.iterator();
        while (true) {
            BDImageUploader bDImageUploader = null;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            if (next2 instanceof C753070TZe) {
                if (next2 != null) {
                    final UploadAuthKeyConfig uploadAuthKeyConfig = ((C753070TZe) next2).LIZ;
                    Intrinsics.checkNotNull(uploadAuthKeyConfig);
                    Iterator<T> it2 = this.LIZ.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next3 = it2.next();
                        if (next3 instanceof C0T5N) {
                            if (next3 != null) {
                                C0T5N c0t5n = (C0T5N) next3;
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
                                int size = arrayList.size();
                                if (c0tzx != null && c0tzx.LJIIIIZZ) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (size <= C753980Tb7.LIZ(z).LIZ()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    UploadImageConfig imgConfig = uploadAuthKeyConfig.c;
                                    Intrinsics.checkNotNullExpressionValue(imgConfig, "imgConfig");
                                    UploadSettingConfig uploadSettingConfig = uploadAuthKeyConfig.b;
                                    Intrinsics.checkNotNullExpressionValue(uploadSettingConfig, "uploadSettingConfig");
                                    this.LIZLLL = C21442218oz.LJ(imgConfig, uploadSettingConfig, "ImagesUploadTask");
                                    if (c0tzx != null && (num = c0tzx.LJIIIZ) != null) {
                                        int iIntValue = num.intValue();
                                        BDImageUploader bDImageUploader2 = this.LIZLLL;
                                        if (bDImageUploader2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                            bDImageUploader2 = null;
                                        }
                                        bDImageUploader2.setMaxConcurrentFileNum(iIntValue);
                                    }
                                    final BDImageUploader bDImageUploader3 = this.LIZLLL;
                                    if (bDImageUploader3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                        bDImageUploader3 = null;
                                    }
                                    final HashMap map = new HashMap();
                                    bDImageUploader3.setListener(new BDImageUploaderListener() { // from class: X.0Tas
                                        @Override // com.ss.bduploader.BDImageUploaderListener
                                        public final void onLog(int i, int i2, String str) {
                                        }

                                        @Override // com.ss.bduploader.BDImageUploaderListener
                                        public final int imageUploadCheckNetState(int i, int i2) {
                                            return C532740Ko9.LIZ(uploadAuthKeyConfig.a, "ImagesUploadSubTask");
                                        }

                                        @Override // com.ss.bduploader.BDImageUploaderListener
                                        public final void onNotify(int i, long j, BDImageInfo bDImageInfo) {
                                            BDImageUploader bDImageUploader4 = null;
                                            if (i != 0) {
                                                if (i != 1) {
                                                    if (i != 3 && i != 121) {
                                                        if (i != 6) {
                                                            if (i == 7) {
                                                                this.LIZ.LIZJ(callback, bDImageInfo);
                                                                return;
                                                            }
                                                            return;
                                                        } else {
                                                            if (bDImageInfo == null) {
                                                                this.LIZ.LIZJ(callback, null);
                                                                return;
                                                            }
                                                            UploadData.Image imageLIZIZ = C0TGL.LIZIZ(this.LIZ.LJFF.get(bDImageInfo.mFileIndex).LIZIZ);
                                                            String mImageTosKey = bDImageInfo.mImageTosKey;
                                                            Intrinsics.checkNotNullExpressionValue(mImageTosKey, "mImageTosKey");
                                                            imageLIZIZ.setUploadTosKey(mImageTosKey);
                                                            MaterialUploadEmptyCheck.LIZ("LowVersionUploadSubTask", bDImageInfo.mImageTosKey);
                                                            map.put(imageLIZIZ.getOutputPath(), 100);
                                                            return;
                                                        }
                                                    }
                                                    bDImageUploader3.close();
                                                    InterfaceC753430TaE interfaceC753430TaE = this.LIZ.LJ;
                                                    if (interfaceC753430TaE == null) {
                                                        return;
                                                    }
                                                    interfaceC753430TaE.LIZ(null);
                                                    return;
                                                }
                                                HashMap<String, Integer> map2 = map;
                                                List<C0T85<InfiniPackData, InfiniPackSyntheticData>> list2 = this.LIZ.LJFF;
                                                Intrinsics.checkNotNull(bDImageInfo);
                                                map2.put(C0TGL.LIZIZ(list2.get(bDImageInfo.mFileIndex).LIZIZ).getOutputPath(), Integer.valueOf((int) j));
                                                Intrinsics.checkNotNullExpressionValue(map.values(), "<get-values>(...)");
                                                callback.LIZIZ(new C753040TZb(((CollectionsKt___CollectionsKt.sumOfInt(r1) / 100.0f) / this.LIZ.LJFF.size()) * 0.5f));
                                                return;
                                            }
                                            this.LIZ.LJI.LIZIZ("success");
                                            C753790Tao c753790Tao = this.LIZ;
                                            C0TZP c0tzp = callback;
                                            if (c753790Tao.LIZLLL != null) {
                                                BDImageUploader bDImageUploader5 = c753790Tao.LIZLLL;
                                                if (bDImageUploader5 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                                } else {
                                                    bDImageUploader4 = bDImageUploader5;
                                                }
                                                bDImageUploader4.close();
                                            }
                                            c0tzp.onSuccess();
                                        }
                                    });
                                    BDImageUploader bDImageUploader4 = this.LIZLLL;
                                    if (bDImageUploader4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                        bDImageUploader4 = null;
                                    }
                                    int size2 = this.LJFF.size();
                                    int size3 = this.LJFF.size();
                                    String[] strArr = new String[size3];
                                    for (int i = 0; i < size3; i++) {
                                        strArr[i] = C0TGL.LIZIZ(this.LJFF.get(i).LIZIZ).getOutputPath();
                                    }
                                    bDImageUploader4.setFilePath(size2, strArr);
                                    if (this.LIZJ) {
                                        if (c0tzx != null && c0tzx.LIZJ > 0) {
                                            BDImageUploader bDImageUploader5 = this.LIZLLL;
                                            if (bDImageUploader5 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                                bDImageUploader5 = null;
                                            }
                                            bDImageUploader5.setPreUploadEncryptionMode(c0tzx.LIZJ);
                                            c0t5n.LIZIZ(new ALambdaS849S0100000_18(this, 918));
                                        } else {
                                            "Check failed.".toString();
                                            throw new IllegalStateException("Check failed.");
                                        }
                                    } else {
                                        BDImageUploader bDImageUploader6 = this.LIZLLL;
                                        if (bDImageUploader6 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                            bDImageUploader6 = null;
                                        }
                                        bDImageUploader6.allowMergeUpload();
                                    }
                                    BDImageUploader bDImageUploader7 = this.LIZLLL;
                                    if (bDImageUploader7 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                    } else {
                                        bDImageUploader = bDImageUploader7;
                                    }
                                    bDImageUploader.start();
                                    return;
                                }
                                "Check failed.".toString();
                                throw new IllegalStateException("Check failed.");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.UploadAuthKeyConfigContainer");
    }

    @Override // X.AbstractC753760Tal
    public final void LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJ = callback;
        if (this.LIZLLL != null) {
            BDImageUploader bDImageUploader = this.LIZLLL;
            if (bDImageUploader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                bDImageUploader = null;
            }
            bDImageUploader.cancelUpload();
        }
    }

    public final void LIZJ(C0TZP c0tzp, BDImageInfo bDImageInfo) {
        BDImageInfo bDImageInfo2 = bDImageInfo;
        if (this.LIZLLL != null) {
            BDImageUploader bDImageUploader = this.LIZLLL;
            if (bDImageUploader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                bDImageUploader = null;
            }
            bDImageUploader.close();
        }
        if (bDImageInfo2 == null) {
            bDImageInfo2 = new BDImageInfo("", 0L, "", 0, "", "");
            bDImageInfo2.mErrorCode = -23305L;
        }
        c0tzp.LIZ((int) bDImageInfo2.mErrorCode, new UploadException(bDImageInfo2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C753790Tao(C0T42 args, List<C0T85<InfiniPackData, InfiniPackSyntheticData>> materialDataList, boolean z) {
        super(args);
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(materialDataList, "materialDataList");
        this.LIZIZ = materialDataList;
        this.LIZJ = z;
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0T5N) {
                if (next != null) {
                    this.LJFF = this.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("---VideoLowVersionUploadSubTask(");
                    sb.append(this.LIZIZ.size());
                    sb.append(')');
                    this.LJI = new C751810TUi(StringBuilderCache.release(sb));
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.ClickPublishWaiter");
    }
}

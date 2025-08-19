package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.videoquality.meta.IgnoreNullMutableMap;
import com.ss.android.ugc.aweme.videoquality.publish.da.InfiniImageQualityMobUtil;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.DebugMaterialUploadTosSetEmptySetting;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.MaterialUploadEmptyCheck;
import com.ss.android.ugc.aweme.wavepublish.infini.utils.MultiMaterialsUploadTosEmptyFixSwitch;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderAbstractListener;
import com.ss.bduploader.BDImageUploaderListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tan, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753780Tan extends AbstractC753760Tal {
    public final List<C0T85<InfiniPackData, InfiniPackSyntheticData>> LIZIZ;
    public final boolean LIZJ;
    public final C0T5N LIZLLL;
    public volatile BDImageUploader LJ;
    public volatile InterfaceC753430TaE LJFF;
    public final C751810TUi LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean LJ(C753780Tan c753780Tan) {
        List<C0T85<InfiniPackData, InfiniPackSyntheticData>> list = c753780Tan.LIZIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (C0TGL.LIZ((InfiniPackData) ((C0T85) it.next()).LIZIZ).getUploadTosKey().length() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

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
                        if (it2.hasNext()) {
                            next = it2.next();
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
                    int size = this.LIZIZ.size();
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
                        this.LJ = C21442218oz.LJ(imgConfig, uploadSettingConfig, "ImagesUploadTask");
                        if (c0tzx != null && (num = c0tzx.LJIIIZ) != null) {
                            int iIntValue = num.intValue();
                            BDImageUploader bDImageUploader2 = this.LJ;
                            if (bDImageUploader2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                bDImageUploader2 = null;
                            }
                            bDImageUploader2.setMaxConcurrentFileNum(iIntValue);
                        }
                        final BDImageUploader bDImageUploader3 = this.LJ;
                        if (bDImageUploader3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                            bDImageUploader3 = null;
                        }
                        final HashMap map = new HashMap();
                        bDImageUploader3.setListener(new BDImageUploaderListener() { // from class: X.0Tar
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
                                        if (i != 3) {
                                            if (i != 6) {
                                                if (i != 7) {
                                                    if (i != 121) {
                                                        if (i == 122) {
                                                            C753780Tan c753780Tan = this.LIZ;
                                                            C0TZP c0tzp = callback;
                                                            c753780Tan.getClass();
                                                            if (C753780Tan.LJ(c753780Tan) && ((Number) MultiMaterialsUploadTosEmptyFixSwitch.LIZ.getValue()).intValue() > 0) {
                                                                ThreadExtensionKt.LIZIZ(new ALambdaS543S0200000_18(c753780Tan, c0tzp, 110));
                                                                return;
                                                            } else {
                                                                C753780Tan.LIZLLL(c753780Tan, c0tzp);
                                                                return;
                                                            }
                                                        }
                                                        return;
                                                    }
                                                } else {
                                                    this.LIZ.LIZJ(callback, bDImageInfo);
                                                    return;
                                                }
                                            } else {
                                                if (bDImageInfo == null) {
                                                    this.LIZ.LIZJ(callback, null);
                                                    return;
                                                }
                                                UploadData.Image imageLIZ = C0TGL.LIZ(this.LIZ.LIZIZ.get(bDImageInfo.mFileIndex).LIZIZ);
                                                String mImageTosKey = bDImageInfo.mImageTosKey;
                                                Intrinsics.checkNotNullExpressionValue(mImageTosKey, "mImageTosKey");
                                                imageLIZ.setUploadTosKey(mImageTosKey);
                                                if (((Boolean) DebugMaterialUploadTosSetEmptySetting.LIZ.getValue()).booleanValue()) {
                                                    imageLIZ.setUploadTosKey("");
                                                }
                                                MaterialUploadEmptyCheck.LIZ("ImagesUploadSubTask", bDImageInfo.mImageTosKey);
                                                map.put(imageLIZ.getOutputPath(), 100);
                                                return;
                                            }
                                        }
                                        bDImageUploader3.close();
                                        InterfaceC753430TaE interfaceC753430TaE = this.LIZ.LJFF;
                                        if (interfaceC753430TaE == null) {
                                            return;
                                        }
                                        interfaceC753430TaE.LIZ(null);
                                        return;
                                    }
                                    HashMap<String, Integer> map2 = map;
                                    List<C0T85<InfiniPackData, InfiniPackSyntheticData>> list = this.LIZ.LIZIZ;
                                    Intrinsics.checkNotNull(bDImageInfo);
                                    map2.put(C0TGL.LIZ(list.get(bDImageInfo.mFileIndex).LIZIZ).getOutputPath(), Integer.valueOf((int) j));
                                    Intrinsics.checkNotNullExpressionValue(map.values(), "<get-values>(...)");
                                    callback.LIZIZ(new C753040TZb((CollectionsKt___CollectionsKt.sumOfInt(r1) / 100.0f) / this.LIZ.LIZIZ.size()));
                                    return;
                                }
                                C753780Tan c753780Tan2 = this.LIZ;
                                if (c753780Tan2.LJ == null) {
                                    return;
                                }
                                BDImageUploader bDImageUploader5 = c753780Tan2.LJ;
                                if (bDImageUploader5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                } else {
                                    bDImageUploader4 = bDImageUploader5;
                                }
                                bDImageUploader4.close();
                            }
                        });
                        BDImageUploader bDImageUploader4 = this.LJ;
                        if (bDImageUploader4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                            bDImageUploader4 = null;
                        }
                        Iterator<T> it3 = this.LIZ.LIZ.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            Object next3 = it3.next();
                            if (next3 instanceof C744950T3y) {
                                if (next3 != null) {
                                    final CreationData creationData = ((C744950T3y) next3).LIZ;
                                    bDImageUploader4.setProcessActionType(2);
                                    bDImageUploader4.setEnableCommitUpload(2);
                                    bDImageUploader4.setAbstractListener(new BDImageUploaderAbstractListener() { // from class: X.0Tav
                                        @Override // com.ss.bduploader.BDImageUploaderAbstractListener
                                        public final String getStringFromExtern(int i) {
                                            String strLIZJ;
                                            CreationData creationData2 = creationData;
                                            List<C0T85<InfiniPackData, InfiniPackSyntheticData>> list = this.LIZIZ;
                                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                            Iterator<T> it4 = list.iterator();
                                            while (it4.hasNext()) {
                                                arrayList.add(((C0T85) it4.next()).LIZIZ);
                                            }
                                            Intrinsics.checkNotNullParameter(creationData2, "creationData");
                                            try {
                                                IgnoreNullMutableMap ignoreNullMutableMap = new IgnoreNullMutableMap();
                                                InfiniImageQualityMobUtil.LJ(ignoreNullMutableMap);
                                                InfiniImageQualityMobUtil.LJFF(creationData2, ignoreNullMutableMap, arrayList);
                                                strLIZJ = C2325508x8.LIZJ(ignoreNullMutableMap);
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.pu.da.inf81", "gmet1d", "java/lang/Exception", ProfileManager.VERSION);
                                                C771600U8l.LIZJ.LJ(O.C("image quality error : ", e.getMessage()));
                                            }
                                            if (strLIZJ == null) {
                                                return "";
                                            }
                                            return strLIZJ;
                                        }
                                    });
                                    BDImageUploader bDImageUploader5 = this.LJ;
                                    if (bDImageUploader5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                        bDImageUploader5 = null;
                                    }
                                    int size2 = this.LIZIZ.size();
                                    int size3 = this.LIZIZ.size();
                                    String[] strArr = new String[size3];
                                    for (int i = 0; i < size3; i++) {
                                        strArr[i] = C0TGL.LIZ(this.LIZIZ.get(i).LIZIZ).getOutputPath();
                                    }
                                    bDImageUploader5.setFilePath(size2, strArr);
                                    if (this.LIZJ) {
                                        if (c0tzx != null && c0tzx.LIZJ > 0) {
                                            BDImageUploader bDImageUploader6 = this.LJ;
                                            if (bDImageUploader6 == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                                bDImageUploader6 = null;
                                            }
                                            bDImageUploader6.setPreUploadEncryptionMode(c0tzx.LIZJ);
                                            this.LIZLLL.LIZIZ(new ALambdaS849S0100000_18(this, 916));
                                        } else {
                                            "Check failed.".toString();
                                            throw new IllegalStateException("Check failed.");
                                        }
                                    } else {
                                        BDImageUploader bDImageUploader7 = this.LJ;
                                        if (bDImageUploader7 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                            bDImageUploader7 = null;
                                        }
                                        bDImageUploader7.allowMergeUpload();
                                    }
                                    BDImageUploader bDImageUploader8 = this.LJ;
                                    if (bDImageUploader8 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                                    } else {
                                        bDImageUploader = bDImageUploader8;
                                    }
                                    bDImageUploader.start();
                                    return;
                                }
                            }
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.CreationDataContainer");
                    }
                    "Check failed.".toString();
                    throw new IllegalStateException("Check failed.");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.UploadAuthKeyConfigContainer");
    }

    @Override // X.AbstractC753760Tal
    public final void LIZ(AbstractC745160T4t cause, WaveNode.CancelCallback callback) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJFF = callback;
        if (this.LJ != null) {
            BDImageUploader bDImageUploader = this.LJ;
            if (bDImageUploader == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bdUploader");
                bDImageUploader = null;
            }
            bDImageUploader.cancelUpload();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZLLL(C753780Tan c753780Tan, C0TZP c0tzp) {
        Iterator<T> it = c753780Tan.LIZIZ.iterator();
        while (it.hasNext()) {
            MaterialUploadEmptyCheck.LIZ("dealTosUploadSuccess_image", C0TGL.LIZ((InfiniPackData) ((C0T85) it.next()).LIZIZ).getUploadTosKey());
        }
        c753780Tan.LJI.LIZIZ("success");
        c0tzp.onSuccess();
    }

    public final void LIZJ(C0TZP c0tzp, BDImageInfo bDImageInfo) {
        BDImageInfo bDImageInfo2 = bDImageInfo;
        if (this.LJ != null) {
            BDImageUploader bDImageUploader = this.LJ;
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
    public C753780Tan(C0T42 args, List<C0T85<InfiniPackData, InfiniPackSyntheticData>> materialDataList, boolean z) {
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
                    this.LIZLLL = (C0T5N) next;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("---ImagesUploadSubTask(");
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

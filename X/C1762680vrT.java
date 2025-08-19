package X;

import android.graphics.PointF;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VERectF;
import com.ss.android.vesdk.algorithm.VEBachQRCodeResult;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;
import com.ss.android.vesdk.constants.VETrackType;
import com.ss.android.vesdk.faceinfo.VEFaceAttributeInfo;
import com.ss.android.vesdk.faceinfo.VEFaceDetectInfo;
import com.ss.android.vesdk.faceinfo.VESkeletonInfo;
import com.ss.android.vesdk.faceinfo.VESmartBeauty;
import com.ss.android.vesdk.internal.jni.TERecAlgorithmControlJNI;
import com.ss.android.vesdk.internal.tools.TENativeObjectCache;
import com.ss.android.vesdk.lens.VEBaseRecorderLensParams;
import com.ss.android.vesdk.listener.VEAlgorithmResultCallback;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.0vrT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762680vrT extends AbstractC1762710vrW implements InterfaceC1762590vrK, VEAlgorithmResultCallback {
    public final Set<VEAlgorithmResultCallback> b = new HashSet();
    public final HashMap<Integer, VEAlgorithmResultCallback> c = new HashMap<>();
    public long d = 0;

    @Override // X.AbstractC1762710vrW
    public final void LJJLJLI() {
        synchronized (this.b) {
            ((HashSet) this.b).clear();
        }
        synchronized (this) {
            long j = this.d;
            if (j != 0) {
                TERecAlgorithmControlJNI.removeEffectAlgorithmCallback(this.a, j);
                this.d = 0L;
            }
        }
        long j2 = this.a;
        if (j2 != 0) {
            TERecAlgorithmControlJNI.nativeDestroy(j2);
            this.a = 0L;
        }
    }

    public C1762680vrT(long j) {
    }

    @Override // X.InterfaceC1762590vrK
    public final int LJJIIJ(int i) {
        if (this.a == 0) {
            return -112;
        }
        if (this.c.containsKey(Integer.valueOf(i))) {
            LJJLIIIIJ(this.c.get(Integer.valueOf(i)));
        }
        return TERecAlgorithmControlJNI.removeAlgorithm(this.a, i);
    }

    @Override // X.InterfaceC1762590vrK
    public final int LJJLIIIIJ(VEAlgorithmResultCallback vEAlgorithmResultCallback) {
        boolean zIsEmpty;
        if (this.a == 0) {
            return -112;
        }
        synchronized (this.b) {
            ((HashSet) this.b).remove(vEAlgorithmResultCallback);
            zIsEmpty = ((HashSet) this.b).isEmpty();
        }
        synchronized (this) {
            if (zIsEmpty) {
                long j = this.d;
                if (j != 0) {
                    int iRemoveEffectAlgorithmCallback = TERecAlgorithmControlJNI.removeEffectAlgorithmCallback(this.a, j);
                    this.d = 0L;
                    return iRemoveEffectAlgorithmCallback;
                }
            }
            return 0;
        }
    }

    @Override // X.InterfaceC1762590vrK
    public final int addAlgorithm(final VEBaseAlgorithmParam vEBaseAlgorithmParam) {
        Object obj;
        int iLJJJJJL = LJJJJJL(VETrackType.VideoTrack, "track_camera", vEBaseAlgorithmParam);
        if ((vEBaseAlgorithmParam instanceof VEBaseRecorderLensParams) && (obj = ((VEBaseRecorderLensParams) vEBaseAlgorithmParam).resultCallback) != null && (obj instanceof VERecorder.VERecorderLensCallback) && !this.c.containsKey(Integer.valueOf(iLJJJJJL))) {
            VEAlgorithmResultCallback vEAlgorithmResultCallback = new VEAlgorithmResultCallback() { // from class: X.0vrz
                @Override // com.ss.android.vesdk.listener.VEAlgorithmResultCallback
                public final void onResult(int i, Object obj2) {
                    VEBaseAlgorithmParam vEBaseAlgorithmParam2 = vEBaseAlgorithmParam;
                    int i2 = VEInfo.TE_INFO_LENS_INFO;
                    if (((i != i2 && i != VEInfo.TE_INFO_LENS_ERROR) || !(obj2 instanceof C1763040vs3)) && (i != VEInfo.TE_INFO_LENS_SUCCESS || !(obj2 instanceof C1763030vs2))) {
                        return;
                    }
                    try {
                        VERecorder.VERecorderLensCallback vERecorderLensCallback = (VERecorder.VERecorderLensCallback) ((VEBaseRecorderLensParams) vEBaseAlgorithmParam2).resultCallback;
                        if (i == i2) {
                            C1763040vs3 c1763040vs3 = (C1763040vs3) obj2;
                            vERecorderLensCallback.onInfo(c1763040vs3.LIZ, c1763040vs3.LIZIZ, c1763040vs3.LIZJ, c1763040vs3.LIZLLL);
                        } else if (i == VEInfo.TE_INFO_LENS_ERROR) {
                            C1763040vs3 c1763040vs32 = (C1763040vs3) obj2;
                            vERecorderLensCallback.onError(c1763040vs32.LIZ, c1763040vs32.LIZJ, c1763040vs32.LIZLLL);
                        } else {
                            if (i != VEInfo.TE_INFO_LENS_SUCCESS) {
                                return;
                            }
                            C1763030vs2 c1763030vs2 = (C1763030vs2) obj2;
                            vERecorderLensCallback.onSuccess(c1763030vs2.LIZ, c1763030vs2.LIZIZ, c1763030vs2.LIZJ);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ve.in.api3.ver12", "lam30alg2", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("exception message: ");
                        sb.append(e.getMessage());
                        C1765120vvP.LIZJ("VERecAlgorithmControl", StringBuilderCache.release(sb));
                    }
                }
            };
            LJJJJIZL(vEAlgorithmResultCallback);
            this.c.put(Integer.valueOf(iLJJJJJL), vEAlgorithmResultCallback);
        }
        return iLJJJJJL;
    }

    @Override // X.InterfaceC1762590vrK
    public final int LJJJJIZL(VEAlgorithmResultCallback vEAlgorithmResultCallback) {
        boolean z;
        synchronized (this.b) {
            if (((HashSet) this.b).contains(vEAlgorithmResultCallback)) {
                return -100;
            }
            ((HashSet) this.b).add(vEAlgorithmResultCallback);
            if (((HashSet) this.b).size() > 0) {
                z = true;
            } else {
                z = false;
            }
            synchronized (this) {
                if (z) {
                    if (this.d == 0) {
                        long jAddEffectAlgorithmCallback = TERecAlgorithmControlJNI.addEffectAlgorithmCallback(this.a, new VEAlgorithmResultCallback(this) { // from class: X.0vry
                            public final VEAlgorithmResultCallback a;

                            {
                                this.a = this;
                            }

                            public static byte[] LIZ(Object obj) {
                                if (obj instanceof ByteBuffer) {
                                    ByteBuffer byteBuffer = (ByteBuffer) obj;
                                    if (byteBuffer.hasArray()) {
                                        return byteBuffer.array();
                                    }
                                    int iCapacity = byteBuffer.capacity();
                                    byte[] bArr = new byte[iCapacity];
                                    byteBuffer.get(bArr, 0, iCapacity);
                                    return bArr;
                                }
                                return null;
                            }

                            public static VEFrame LIZIZ(String str) {
                                if (TextUtils.isEmpty(str)) {
                                    return null;
                                }
                                Object object = TENativeObjectCache.getObject(str);
                                TENativeObjectCache.remove(str);
                                if (!(object instanceof VEFrame)) {
                                    return null;
                                }
                                return (VEFrame) object;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r3v0, types: [X.0vs3] */
                            /* JADX WARN: Type inference failed for: r3v1, types: [X.0vrL] */
                            /* JADX WARN: Type inference failed for: r3v11, types: [X.0vss] */
                            /* JADX WARN: Type inference failed for: r3v13 */
                            /* JADX WARN: Type inference failed for: r3v15 */
                            /* JADX WARN: Type inference failed for: r3v16 */
                            /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
                            /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
                            /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
                            /* JADX WARN: Type inference failed for: r3v5, types: [X.0vsw] */
                            /* JADX WARN: Type inference failed for: r3v6, types: [X.0vs2] */
                            /* JADX WARN: Type inference failed for: r3v8, types: [X.0vs6] */
                            /* JADX WARN: Type inference failed for: r3v9, types: [X.0vrx] */
                            @Override // com.ss.android.vesdk.listener.VEAlgorithmResultCallback
                            public final void onResult(int i, Object obj) {
                                Object c1763040vs3;
                                if (VEInfo.TE_INFO_SKELETON2_DETECT_RESULT == i && (obj instanceof ByteBuffer)) {
                                    c1763040vs3 = VESkeletonInfo.convert(LIZ(obj));
                                } else {
                                    boolean z2 = false;
                                    if (VEInfo.TE_INFO_SMART_BEAUTY_RESULT == i && (obj instanceof ByteBuffer)) {
                                        C1764190vtu c1764190vtu = new C1764190vtu(LIZ(obj));
                                        int iLIZJ = c1764190vtu.LIZJ();
                                        VESmartBeauty[] vESmartBeautyArr = new VESmartBeauty[iLIZJ];
                                        for (int i2 = 0; i2 < iLIZJ; i2++) {
                                            VESmartBeauty vESmartBeauty = new VESmartBeauty();
                                            vESmartBeautyArr[i2] = vESmartBeauty;
                                            vESmartBeauty.setId(c1764190vtu.LIZJ());
                                            vESmartBeautyArr[i2].setLeftPlump(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setLeftPlumpScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setRightPlump(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setRightPlumpScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setLeftDouble(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setLeftDoubleScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setRightDouble(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setRightDoubleScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setFace(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setFaceScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setFaceLong(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setFaceLongScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setEye(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setEyeScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setJaw(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setJawScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setFaceWidth(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setFaceWidthScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setFaceSmooth(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setFaceSmoothScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setNoseWidth(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setNoseWidthScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setForeHead(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setForeHeadScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setChin(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setChinScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setLwrinkle(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setLwrinkleScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setLeyebag(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setLeyebagScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setRwrinkle(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setRwrinkleScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setReyebag(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setReyebagScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setFaceratio(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setFaceratioScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setMouthwidth(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setMouthwidthScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setEyeshape(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setEyeshapeScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setEyedist(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setEyedistScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setEyebrowdist(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setEyebrowdistScore(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setAge(c1764190vtu.LIZIZ());
                                            vESmartBeautyArr[i2].setGender(c1764190vtu.LIZIZ());
                                        }
                                        c1763040vs3 = new Object() { // from class: X.0vss
                                        };
                                    } else if (VEInfo.TE_INFO_FACE_INFO_RESULT == i && (obj instanceof ByteBuffer)) {
                                        byte[] bArrLIZ = LIZ(obj);
                                        c1763040vs3 = new C1762980vrx();
                                        C1764190vtu c1764190vtu2 = new C1764190vtu(bArrLIZ);
                                        VEFaceAttributeInfo vEFaceAttributeInfo = new VEFaceAttributeInfo();
                                        c1763040vs3.LIZ = vEFaceAttributeInfo;
                                        vEFaceAttributeInfo.setParcelWrapper(c1764190vtu2);
                                        c1763040vs3.LIZ.readFromParcel();
                                        VEFaceDetectInfo vEFaceDetectInfo = new VEFaceDetectInfo();
                                        c1763040vs3.LIZIZ = vEFaceDetectInfo;
                                        vEFaceDetectInfo.setParcelWrapper(c1764190vtu2);
                                        c1763040vs3.LIZIZ.readFromParcel();
                                    } else if (VEInfo.TE_INFO_EFF_ALGO_PERF_DATA == i && (obj instanceof ByteBuffer)) {
                                        byte[] bArrLIZ2 = LIZ(obj);
                                        c1763040vs3 = new C1763070vs6();
                                        C1764190vtu c1764190vtu3 = new C1764190vtu(bArrLIZ2);
                                        c1764190vtu3.LIZIZ();
                                        int iLIZJ2 = c1764190vtu3.LIZJ();
                                        c1763040vs3.LIZ = new SparseArray<>();
                                        for (int i3 = 0; i3 < iLIZJ2; i3++) {
                                            c1763040vs3.LIZ.put((int) c1764190vtu3.LJ().longValue(), Long.valueOf(c1764190vtu3.LJ().longValue()));
                                        }
                                    } else if (VEInfo.TE_INFO_EFF_LAND_MARK_STATUS == i && (obj instanceof ByteBuffer)) {
                                        if (new C1764190vtu(LIZ(obj)).LIZJ() == 1) {
                                            z2 = true;
                                        }
                                        c1763040vs3 = Boolean.valueOf(z2);
                                    } else if ((VEInfo.TE_INFO_LENS_INFO == i || VEInfo.TE_INFO_LENS_ERROR == i) && (obj instanceof ByteBuffer)) {
                                        byte[] bArrLIZ3 = LIZ(obj);
                                        c1763040vs3 = new C1763040vs3();
                                        C1764190vtu c1764190vtu4 = new C1764190vtu(bArrLIZ3);
                                        c1763040vs3.LIZ = c1764190vtu4.LIZJ();
                                        c1763040vs3.LIZIZ = c1764190vtu4.LIZJ();
                                        c1763040vs3.LIZJ = c1764190vtu4.LIZJ();
                                        c1763040vs3.LIZLLL = c1764190vtu4.LJFF();
                                    } else if (VEInfo.TE_INFO_LENS_SUCCESS == i && (obj instanceof ByteBuffer)) {
                                        byte[] bArrLIZ4 = LIZ(obj);
                                        c1763040vs3 = new C1763030vs2();
                                        C1764190vtu c1764190vtu5 = new C1764190vtu(bArrLIZ4);
                                        c1763040vs3.LIZ = c1764190vtu5.LIZJ();
                                        c1763040vs3.LIZJ = c1764190vtu5.LIZJ();
                                        c1763040vs3.LIZIZ = c1764190vtu5.LIZIZ();
                                    } else if (VEInfo.TE_INFO_EFF_FACE_DETECT_RESULT_CODE == i && (obj instanceof ByteBuffer)) {
                                        byte[] bArrLIZ5 = LIZ(obj);
                                        c1763040vs3 = new Object() { // from class: X.0vsw
                                        };
                                        C1764190vtu c1764190vtu6 = new C1764190vtu(bArrLIZ5);
                                        c1764190vtu6.LIZJ();
                                        c1764190vtu6.LIZJ();
                                    } else if (VEInfo.TE_INFO_ENIGMA_RESULT == i && (obj instanceof ByteBuffer)) {
                                        c1763040vs3 = VEBachQRCodeResult.makeList(LIZ(obj));
                                        for (VEBachQRCodeResult vEBachQRCodeResult : c1763040vs3) {
                                            if (vEBachQRCodeResult.getCurrentFrameWidth() > 0 && vEBachQRCodeResult.getCurrentFrameHeight() > 0) {
                                                vEBachQRCodeResult.setCurrentFrame(LIZIZ(vEBachQRCodeResult.getSourceImageKey()).toBitmap());
                                            }
                                        }
                                    } else if (VEInfo.TE_INFO_SCAN_OBJECT_RESULT == i && (obj instanceof ByteBuffer)) {
                                        C1764190vtu c1764190vtu7 = new C1764190vtu(LIZ(obj));
                                        int iLIZJ3 = c1764190vtu7.LIZJ();
                                        c1763040vs3 = new ArrayList();
                                        for (int i4 = 0; i4 < iLIZJ3; i4++) {
                                            C698610RLs c698610RLs = new C698610RLs();
                                            c698610RLs.LIZ = c1764190vtu7.LIZJ();
                                            c698610RLs.LIZIZ = c1764190vtu7.LJI(c1764190vtu7.LIZJ());
                                            c698610RLs.LJ = c1764190vtu7.LJI(c1764190vtu7.LIZJ());
                                            c698610RLs.LIZJ = c1764190vtu7.LJI(c1764190vtu7.LIZJ());
                                            c698610RLs.LIZLLL = c1764190vtu7.LJI(c1764190vtu7.LIZJ());
                                            c698610RLs.LJFF = c1764190vtu7.LIZIZ();
                                            VERectF vERectF = new VERectF();
                                            vERectF.fX = c1764190vtu7.LIZIZ();
                                            vERectF.fY = c1764190vtu7.LIZIZ();
                                            vERectF.fWidth = c1764190vtu7.LIZIZ();
                                            vERectF.fHeight = c1764190vtu7.LIZIZ();
                                            c698610RLs.LJI = vERectF;
                                            PointF pointF = new PointF();
                                            pointF.x = c1764190vtu7.LIZIZ();
                                            pointF.y = c1764190vtu7.LIZIZ();
                                            c698610RLs.LJII = pointF;
                                            c698610RLs.LJIIJ = c1764190vtu7.LIZ();
                                            c1764190vtu7.LIZJ();
                                            c1764190vtu7.LIZJ();
                                            c698610RLs.LJIIIZ = c1764190vtu7.LJI(c1764190vtu7.LIZJ());
                                            c1763040vs3.add(c698610RLs);
                                        }
                                        Iterator it = c1763040vs3.iterator();
                                        while (it.hasNext()) {
                                            C698610RLs c698610RLs2 = (C698610RLs) it.next();
                                            c698610RLs2.LJIIIIZZ = LIZIZ(c698610RLs2.LJIIIZ);
                                        }
                                    } else if (VEInfo.TE_INFO_SCAN_DETECT_RESULT == i && (obj instanceof ByteBuffer)) {
                                        C1764190vtu c1764190vtu8 = new C1764190vtu(LIZ(obj));
                                        int iLIZJ4 = c1764190vtu8.LIZJ();
                                        c1763040vs3 = new ArrayList();
                                        for (int i5 = 0; i5 < iLIZJ4; i5++) {
                                            C1763050vs4 c1763050vs4 = new C1763050vs4();
                                            c1764190vtu8.LIZJ();
                                            c1764190vtu8.LIZJ();
                                            c1763050vs4.LIZ = c1764190vtu8.LIZIZ();
                                            new VERectF();
                                            c1764190vtu8.LIZIZ();
                                            c1764190vtu8.LIZIZ();
                                            c1764190vtu8.LIZIZ();
                                            c1764190vtu8.LIZIZ();
                                            c1764190vtu8.LIZJ();
                                            c1764190vtu8.LIZJ();
                                            c1763050vs4.LIZJ = c1764190vtu8.LJI(c1764190vtu8.LIZJ());
                                            c1763040vs3.add(c1763050vs4);
                                        }
                                        Iterator it2 = c1763040vs3.iterator();
                                        while (it2.hasNext()) {
                                            C1763050vs4 c1763050vs42 = (C1763050vs4) it2.next();
                                            c1763050vs42.LIZIZ = LIZIZ(c1763050vs42.LIZJ);
                                        }
                                    } else {
                                        if (VEInfo.TE_INFO_BACH_ALGORITHM_RESULT != i || !(obj instanceof ByteBuffer)) {
                                            return;
                                        }
                                        byte[] bArrLIZ6 = LIZ(obj);
                                        c1763040vs3 = new C1762600vrL();
                                        c1763040vs3.LIZ = new C1764190vtu(bArrLIZ6);
                                        c1763040vs3.LIZ();
                                    }
                                    this.a.onResult(i, c1763040vs3);
                                }
                                if (c1763040vs3 == 0) {
                                    return;
                                }
                                this.a.onResult(i, c1763040vs3);
                            }
                        });
                        this.d = jAddEffectAlgorithmCallback;
                        if (jAddEffectAlgorithmCallback == 0) {
                            return -1;
                        }
                    }
                }
                return 0;
            }
        }
    }

    @Override // X.InterfaceC1762590vrK
    public final int LJJLI(int i, VEBaseAlgorithmParam vEBaseAlgorithmParam) {
        if (this.a == 0) {
            return -112;
        }
        TEBundle bundle = vEBaseAlgorithmParam.getBundle();
        if (bundle == null) {
            return -100;
        }
        int iUpdateAlgorithm = TERecAlgorithmControlJNI.updateAlgorithm(this.a, i, bundle.getHandle());
        bundle.recycle();
        return iUpdateAlgorithm;
    }

    @Override // com.ss.android.vesdk.listener.VEAlgorithmResultCallback
    public final void onResult(int i, Object obj) {
        HashSet hashSet;
        synchronized (this.b) {
            hashSet = new HashSet(this.b);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            VEAlgorithmResultCallback vEAlgorithmResultCallback = (VEAlgorithmResultCallback) it.next();
            if (vEAlgorithmResultCallback != null) {
                vEAlgorithmResultCallback.onResult(i, obj);
            }
        }
    }

    @Override // X.InterfaceC1762590vrK
    public final int LJJJJJL(VETrackType vETrackType, String str, VEBaseAlgorithmParam vEBaseAlgorithmParam) {
        if (this.a == 0) {
            return -112;
        }
        TEBundle bundle = vEBaseAlgorithmParam.getBundle();
        if (bundle == null) {
            return -100;
        }
        bundle.setString("TrackIndex", str);
        bundle.setInt("TrackType", vETrackType.ordinal());
        int iAddAlgorithm = TERecAlgorithmControlJNI.addAlgorithm(this.a, bundle.getHandle());
        bundle.recycle();
        return iAddAlgorithm;
    }
}

package X;

import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import com.ss.android.medialib.qr.ScanSettings;
import com.ss.android.ugc.asve.scanner.IScanController;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;
import com.ss.android.vesdk.algorithm.VEScanResult;
import com.ss.android.vesdk.entities.VEGestureTouchEvent;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.lens.VEBaseRecorderLensParams;
import com.ss.android.vesdk.listener.VEAlgorithmResultCallback;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vqc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762150vqc implements IScanController {
    public final IVERecorderBusiness a;
    public final HashMap<Integer, VEBaseAlgorithmParam> b;
    public IScanController.VEScanAlgorithmCallback c;
    public int d;
    public long e;
    public final C1762530vrE f;

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void LIZ(boolean z, long j) {
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void LIZIZ(String picPath, ScanSettings scanSettings, long j) {
        Intrinsics.checkNotNullParameter(picPath, "picPath");
        Intrinsics.checkNotNullParameter(scanSettings, "scanSettings");
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void LIZLLL(C21327718Rs c21327718Rs) {
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void release() {
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void stop() {
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void stopPicScan() {
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void removeAlgorithmCallback() {
        if (this.d < 0) {
            return;
        }
        this.d = -1;
        this.c = null;
        this.a.getAlgorithmControl().LJJLIIIIJ(this.f);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final int removeTrackAlgorithm(int i) {
        return removeAlgorithm(null, i);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void pauseEffectAudio(boolean z) {
        this.a.getEffectControl().LJJIJLIJ(z);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0vrE] */
    public C1762150vqc(IVERecorderBusiness recBizApi) {
        Intrinsics.checkNotNullParameter(recBizApi, "recBizApi");
        this.a = recBizApi;
        this.b = new HashMap<>();
        this.d = -1;
        this.f = new VEAlgorithmResultCallback() { // from class: X.0vrE
            @Override // com.ss.android.vesdk.listener.VEAlgorithmResultCallback
            public final void onResult(int i, Object obj) {
                IScanController.VEScanAlgorithmCallback vEScanAlgorithmCallback;
                List<? extends VEScanResult> list;
                if ((i == VEInfo.TE_INFO_ENIGMA_RESULT || i == VEInfo.TE_INFO_QRCODE_DETECT_RESULT || i == VEInfo.TE_INFO_SCAN_OBJECT_RESULT || i == VEInfo.TE_INFO_SCAN_DETECT_RESULT) && (vEScanAlgorithmCallback = this.a.c) != null) {
                    if (obj instanceof List) {
                        list = (List) obj;
                    } else {
                        list = null;
                    }
                    vEScanAlgorithmCallback.onResult(list);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void setAlgorithmCallback(IScanController.VEScanAlgorithmCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.d > 0) {
            return;
        }
        this.c = callback;
        this.d = this.a.getAlgorithmControl().LJJJJIZL(this.f);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final int addAlgorithm(VEBaseAlgorithmParam algorithmParam) {
        Integer numValueOf;
        VEBaseRecorderLensParams vEBaseRecorderLensParams;
        VEBaseRecorderLensParams vEBaseRecorderLensParams2;
        Intrinsics.checkNotNullParameter(algorithmParam, "algorithmParam");
        HashMap<Integer, VEBaseAlgorithmParam> map = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<Integer, VEBaseAlgorithmParam>> it = map.entrySet().iterator();
        while (true) {
            Integer numValueOf2 = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<Integer, VEBaseAlgorithmParam> next = it.next();
            VEBaseAlgorithmParam value = next.getValue();
            if (value.getAlgorithmType() == 24) {
                if ((value instanceof VEBaseRecorderLensParams) && (vEBaseRecorderLensParams2 = (VEBaseRecorderLensParams) value) != null) {
                    numValueOf = Integer.valueOf(vEBaseRecorderLensParams2.algorithmFlag);
                } else {
                    numValueOf = null;
                }
                if ((algorithmParam instanceof VEBaseRecorderLensParams) && (vEBaseRecorderLensParams = (VEBaseRecorderLensParams) algorithmParam) != null) {
                    numValueOf2 = Integer.valueOf(vEBaseRecorderLensParams.algorithmFlag);
                }
                if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                    linkedHashMap.put(next.getKey(), next.getValue());
                }
            } else if (value.getAlgorithmType() == algorithmParam.getAlgorithmType()) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        List list = MapsKt___MapsKt.toList(linkedHashMap);
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) ((Pair) it2.next()).getFirst()).intValue();
                this.b.remove(Integer.valueOf(iIntValue));
                this.a.getAlgorithmControl().LJJIIJ(iIntValue);
            }
        }
        int iAddAlgorithm = this.a.getAlgorithmControl().addAlgorithm(algorithmParam);
        this.b.put(Integer.valueOf(iAddAlgorithm), algorithmParam);
        return iAddAlgorithm;
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        Pair pair;
        VEBaseRecorderLensParams vEBaseRecorderLensParams;
        HashMap<Integer, VEBaseAlgorithmParam> map = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<Integer, VEBaseAlgorithmParam>> it = map.entrySet().iterator();
        while (true) {
            fArr = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<Integer, VEBaseAlgorithmParam> next = it.next();
            VEBaseAlgorithmParam value = next.getValue();
            if ((value instanceof VEBaseRecorderLensParams) && (vEBaseRecorderLensParams = (VEBaseRecorderLensParams) value) != null && vEBaseRecorderLensParams.algorithmFlag == 34) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        List list = MapsKt___MapsKt.toList(linkedHashMap);
        if ((!list.isEmpty()) && (pair = (Pair) list.get(0)) != null) {
            int iIntValue = ((Number) pair.getFirst()).intValue();
            Object second = pair.getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type com.ss.android.vesdk.lens.VEShakingDetectParam");
            C1761670vpq c1761670vpq = (C1761670vpq) second;
            long j = this.e;
            if (sensorEvent.sensor.getType() == 4) {
                fArr = new float[9];
                float[] fArr2 = new float[4];
                if (j != 0) {
                    float f = (sensorEvent.timestamp - j) * 1.0E-9f;
                    float[] fArr3 = sensorEvent.values;
                    float f2 = fArr3[0];
                    float f3 = fArr3[1];
                    float f4 = fArr3[2];
                    float fSqrt = (float) Math.sqrt((f2 * f2) + (f3 * f3) + (f4 * f4));
                    if (fSqrt > 5120.0f) {
                        f2 /= fSqrt;
                        f3 /= fSqrt;
                        f4 /= fSqrt;
                    }
                    double d = (fSqrt * f) / 2.0f;
                    float fSin = (float) Math.sin(d);
                    float fCos = (float) Math.cos(d);
                    fArr2[0] = f2 * fSin;
                    fArr2[1] = f3 * fSin;
                    fArr2[2] = fSin * f4;
                    fArr2[3] = fCos;
                }
                SensorManager.getRotationMatrixFromVector(fArr, fArr2);
            }
            c1761670vpq.LIZJ = fArr;
            this.a.getAlgorithmControl().LJJLI(iIntValue, c1761670vpq);
            this.e = sensorEvent.timestamp;
        }
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final int initScanAlgorithm(C698840RMp c698840RMp, VEBaseAlgorithmParam vEBaseAlgorithmParam) {
        if (vEBaseAlgorithmParam == null) {
            CukaieManifest.LJFF().d("BizApiScanController addAlgorithm algorithm param null");
            return -1;
        }
        return addAlgorithm(vEBaseAlgorithmParam);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void processTouchEvent(float f, float f2) {
        InterfaceC1762160vqd effectControl = this.a.getEffectControl();
        VEGestureTouchEvent vEGestureTouchEvent = new VEGestureTouchEvent();
        vEGestureTouchEvent.LJ = VEGestureTouchEvent.GestureEventType.TOUCH;
        vEGestureTouchEvent.LIZ = f;
        vEGestureTouchEvent.LIZIZ = f2;
        effectControl.LJIIJJI(vEGestureTouchEvent);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final int removeAlgorithm(VEBaseAlgorithmParam vEBaseAlgorithmParam, int i) {
        if (this.b.containsKey(Integer.valueOf(i))) {
            this.b.remove(Integer.valueOf(i));
        }
        return this.a.getAlgorithmControl().LJJIIJ(i);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void resetQRDetectZoom(float f, boolean z) {
        HashMap<Integer, VEBaseAlgorithmParam> map = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, VEBaseAlgorithmParam> entry : map.entrySet()) {
            if (entry.getValue().getAlgorithmType() == 13) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        List list = MapsKt___MapsKt.toList(linkedHashMap);
        if (!list.isEmpty()) {
            Pair pair = (Pair) list.get(0);
            Object second = pair.getSecond();
            Intrinsics.checkNotNull(second, "null cannot be cast to non-null type com.ss.android.vesdk.algorithm.VEBachQRCodeDetectParam");
            C1762190vqg c1762190vqg = (C1762190vqg) second;
            int iIntValue = ((Number) pair.getFirst()).intValue();
            c1762190vqg.LJIJ = 1.0f;
            c1762190vqg.LJIJI = true;
            c1762190vqg.algorithmConfig = "{\n    \"version\": \"1.0\",\n    \"mode\": 2,\n    \"nodes\": [\n        {\n            \"name\": \"input_0\",\n            \"type\": \"blit\"\n        },\n        {\n            \"name\": \"ImageTransform\",\n            \"type\": \"nh_image_transform\",\n            \"config\":   {\n                \"keyMaps\":  {\n                    \"intParam\": {\n                        \"data_convert_rtype\":    3,\n                        \"cvt_color_code\":    1,\n                        \"side_mode\": 3,\n                        \"side_model_len\": 192,\n                        \"max_stride\": 32\n                    },\n                    \"floatParam\":   {\n                        \"data_convert_alpha\": 1,\n                        \"data_convert_beta\":    -128\n                    },\n                    \"stringParam\":  {\n                        \"transforms\":    \"side_mode_resize:cvt_color:data_convert\"\n                    }\n                }\n            }\n        },\n        {\n            \"name\": \"ToTensor\",\n            \"type\": \"nh_convert_to_tensor\",\n            \"config\":   {\n                \"keyMaps\":  {\n                    \"intParam\": {\n                    },\n                    \"floatParam\":   {\n                    },\n                    \"stringParam\":  {\n                    }\n                }\n            }\n        },\n        {\n            \"name\": \"Inference\",\n            \"type\": \"nh_inference\",\n            \"config\":   {\n                \"keyMaps\":  {\n                    \"intParam\": {\n                        \"num_thread\":    1,\n                        \"forward_type\":    0\n                    },\n                    \"floatParam\":   {\n                    },\n                    \"stringParam\":  {\n                        \"model_name\": \"tt_qrcode_det_nhapi_nas50\",\n                        \"output_names\": \"bbox_head.fcos_reg_all.0:bbox_head.fcos_reg_all.1:bbox_head.fcos_reg_all.2:bbox_head.fcos_cls_all.0:bbox_head.fcos_cls_all.1:bbox_head.fcos_cls_all.2:bbox_head.fcos_centerness_all.0:bbox_head.fcos_centerness_all.1:bbox_head.fcos_centerness_all.2\"\n                    }\n                }\n            }\n        },\n        {\n            \"name\": \"NHObjectDetectionPostProcess\",\n            \"type\": \"nh_object_detection_post_process\",\n            \"config\": {\n                \"keymaps\": {\n                    \"stringParam\": {\n                        \"m_anchorBaseSizes\": \"8,16,32\",\n                        \"m_baseSize\": \"8,16,32\",\n                        \"m_minSizes\": \"4,8,16\",\n                        \"m_strides\": \"8,16,32\",\n                        \"m_means\": \"0,0,0,0\",\n                        \"m_stds\": \"1,1,1,1\",\n                        \"m_scaleVec\": \"1:1:1\",\n                        \"m_ratioVec\": \"1:1:1\",\n                        \"m_bboxPredLayerNames\": \"bbox_head.fcos_reg_all.0,bbox_head.fcos_reg_all.1,bbox_head.fcos_reg_all.2\",\n                        \"m_clsScoreLayerNames\": \"bbox_head.fcos_cls_all.0,bbox_head.fcos_cls_all.1,bbox_head.fcos_cls_all.2\",\n                        \"m_centernessLayerNames\": \"bbox_head.fcos_centerness_all.0,bbox_head.fcos_centerness_all.1,bbox_head.fcos_centerness_all.2\"\n                    },\n                    \"intParam\": {\n                    \"m_nmsPreTopn\": 1000,\n                    \"m_nmsPostTopn\": 200,\n                    \"m_bits\": 16,\n                    \"m_detModelType\": 2,\n                    \"m_useCenterness\": 1\n                    },\n                    \"floatParam\": {\n                    \"m_nmsThresh\": 0.1,\n                    \"m_probThresh\": 0.1\n                    }\n                }\n            }\n        }\n    ],\n    \"links\": [\n        {\n            \"fromNode\": \"input_0\",\n            \"fromIndex\": 0,\n            \"toNode\": \"ImageTransform\",\n            \"toIndex\": 0\n        },\n        {\n            \"fromNode\": \"ImageTransform\",\n            \"fromIndex\": 0,\n            \"toNode\": \"ToTensor\",\n            \"toIndex\": 0\n        },\n        {\n            \"fromNode\": \"ToTensor\",\n            \"fromIndex\": 0,\n            \"toNode\": \"Inference\",\n            \"toIndex\": 0\n        },\n        {\n            \"fromNode\": \"Inference\",\n            \"fromIndex\": 0,\n            \"toNode\": \"NHObjectDetectionPostProcess\",\n            \"toIndex\": 0\n        },\n        {\n            \"fromNode\": \"input_0\",\n            \"fromIndex\": 0,\n            \"toNode\": \"NHObjectDetectionPostProcess\",\n            \"toIndex\": 1\n        },\n        {\n            \"fromNode\": \"ImageTransform\",\n            \"fromIndex\": 0,\n            \"toNode\": \"NHObjectDetectionPostProcess\",\n            \"toIndex\": 2\n        }\n    ]\n}";
            this.a.getAlgorithmControl().LJJLI(iIntValue, c1762190vqg);
        }
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final int LIZJ(float f, float f2, float f3, float f4) {
        C1759780vmn c1759780vmn = new C1759780vmn();
        c1759780vmn.LIZ = f;
        c1759780vmn.LIZIZ = f2;
        c1759780vmn.LIZJ = f3;
        c1759780vmn.LIZLLL = f4;
        c1759780vmn.LJ = true;
        c1759780vmn.LJFF = 65536L;
        return addAlgorithm(c1759780vmn);
    }

    @Override // com.ss.android.ugc.asve.scanner.IScanController
    public final void switchEffectWithTag(String strResPath, int i, int i2, String stickerTag) {
        Intrinsics.checkNotNullParameter(strResPath, "strResPath");
        Intrinsics.checkNotNullParameter(stickerTag, "stickerTag");
        InterfaceC1762160vqd effectControl = this.a.getEffectControl();
        VEEffectFilterParam vEEffectFilterParam = new VEEffectFilterParam();
        vEEffectFilterParam.effectPath = strResPath;
        vEEffectFilterParam.stickerId = i;
        vEEffectFilterParam.reqId = i2;
        vEEffectFilterParam.stickerTag = stickerTag;
        effectControl.LJIJJLI(vEEffectFilterParam);
    }
}

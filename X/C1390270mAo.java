package X;

import Y.AObjectS281S0100000_8;
import android.graphics.Bitmap;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.ilasdk.jni.AEFlipMode;
import com.bytedance.ilasdk.jni.AEPixelFormat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.xray.feature.FeatureAnalysisManager;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* renamed from: X.0mAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390270mAo extends LogicComponent<InterfaceC771740U8z> implements InterfaceC771740U8z, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C1390270mAo b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final MutableLiveData<Map<String, List<ILAImageBuffer>>> e;
    public final String f;

    @Override // X.InterfaceC771740U8z
    public final MutableLiveData Z9() {
        return this.e;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, g[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InfiniWindowsPreviewApi) this.c.getValue(this, g[0])).Yh().observe(this, new AObjectS281S0100000_8(this, 1));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1390270mAo.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1390270mAo.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final Map<String, List<ILAImageBuffer>> s0() {
        HashMap<Integer, ArrayList<FrameItem>> linkedHashMap;
        String strLIZ;
        int iFloatValue;
        List<FrameItem> arrayList;
        ToolsLogUtil.i(C1776250wDM.LIZIZ, "xmq startToExtractFeature extract");
        boolean z = true;
        if (C1875830yny.LJI(getCreationData()) == 1) {
            z = false;
        }
        if (z) {
            if (CreationReviewerExtKt.LLZLLIL(getCreationData()) && !CreationReviewerExtKt.S(getCreationData())) {
                ToolsLogUtil.i(ToolsLogBusiness.PreProcessFrames.INSTANCE, "start to pre process frame for generic template, reusing safe data");
                ArrayList arrayList2 = new ArrayList();
                ExtractFramesModel extractFramesModel = getCreationData().getSafeData().getExtractFramesModel();
                if (extractFramesModel == null || (linkedHashMap = extractFramesModel.getFramesV1()) == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                int iLJ = C1875830yny.LJ(getCreationData());
                List<InfiniClipOriginalData> originDataList = ((InfiniWindowsPreviewApi) this.c.getValue(this, g[0])).r5().getData().getOriginDataList();
                int i = 0;
                for (Object obj : originDataList) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) obj;
                    if (i < linkedHashMap.size()) {
                        ArrayList<FrameItem> arrayList3 = linkedHashMap.get(Integer.valueOf(i));
                        if (arrayList3 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3)) == null) {
                            arrayList = new ArrayList();
                        }
                        if (arrayList.size() > iLJ) {
                            ArrayList arrayList4 = new ArrayList();
                            float size = ((arrayList.size() - 1) * 1.0f) / (iLJ - 1);
                            int i3 = iLJ - 2;
                            if (i3 >= 0) {
                                int i4 = 0;
                                while (true) {
                                    arrayList4.add(arrayList.get(MathKt__MathJVMKt.roundToInt(i4 * size)));
                                    if (i4 == i3) {
                                        break;
                                    }
                                    i4++;
                                }
                            }
                            arrayList4.add(CollectionsKt___CollectionsKt.last(arrayList));
                            arrayList = arrayList4;
                        }
                        for (FrameItem frameItem : arrayList) {
                            int duration = 0;
                            for (int i5 = 0; i5 < i; i5++) {
                                duration += originDataList.get(i5).getDuration();
                            }
                            frameItem.setTimeStamp(frameItem.getTimeStamp() - duration);
                        }
                        arrayList2.add(new C1390280mAp(infiniClipOriginalData, arrayList));
                    }
                    i = i2;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    C1390280mAp c1390280mAp = (C1390280mAp) it.next();
                    String originResourcePath = c1390280mAp.LIZ.getOriginResourcePath();
                    if (!FileUtils.LIZJ(originResourcePath)) {
                        ToolsLogBusiness.PreProcessFrames preProcessFrames = ToolsLogBusiness.PreProcessFrames.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("material not exist, path = ");
                        sb.append(originResourcePath);
                        ToolsLogUtil.e(preProcessFrames, StringBuilderCache.release(sb));
                        strLIZ = null;
                    } else {
                        long jLastModified = new File(originResourcePath).lastModified();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(originResourcePath);
                        sb2.append(jLastModified);
                        strLIZ = C0H89.LIZ(StringBuilderCache.release(sb2));
                    }
                    if (strLIZ != null) {
                        ArrayList arrayList5 = new ArrayList();
                        for (FrameItem frameItem2 : c1390280mAp.LIZIZ) {
                            try {
                                if (!FileUtils.LIZJ(frameItem2.getPath())) {
                                    ToolsLogBusiness.PreProcessFrames preProcessFrames2 = ToolsLogBusiness.PreProcessFrames.INSTANCE;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("Frame not exist,  path -> ");
                                    sb3.append(frameItem2.getPath());
                                    ToolsLogUtil.e(preProcessFrames2, StringBuilderCache.release(sb3));
                                } else {
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(new File(frameItem2.getPath()).getAbsolutePath());
                                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                                        byte[] bArrLIZJ = FeatureAnalysisManager.LIZ.LIZJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, this.f);
                                        if (bArrLIZJ == null) {
                                            ToolsLogUtil.e(ToolsLogBusiness.PreProcessFrames.INSTANCE, "bitmap to byteArray null");
                                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
                                        } else {
                                            int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth();
                                            int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight();
                                            long timeStamp = frameItem2.getTimeStamp();
                                            Float rotate = frameItem2.getRotate();
                                            if (rotate != null) {
                                                iFloatValue = (int) rotate.floatValue();
                                            } else {
                                                iFloatValue = 0;
                                            }
                                            arrayList5.add(new ILAImageBuffer(width, height, timeStamp, AEPixelFormat.RGBA8UNORM, iFloatValue, AEFlipMode.FLIP_NONE, bArrLIZJ, false, false));
                                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.rec2.inf147", "col1fra4foass1", "java/lang/Exception", ProfileManager.VERSION);
                                ToolsLogBusiness.PreProcessFrames preProcessFrames3 = ToolsLogBusiness.PreProcessFrames.INSTANCE;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("[InfiniGenericTemplatePreProcessFrameComponent#analysis] File → ByteArray Failed.\n");
                                sb4.append(e.getMessage());
                                ToolsLogUtil.e(preProcessFrames3, StringBuilderCache.release(sb4));
                            }
                        }
                        linkedHashMap2.put(strLIZ, arrayList5);
                    }
                }
                return linkedHashMap2;
            }
            return new LinkedHashMap();
        }
        return new LinkedHashMap();
    }

    public C1390270mAo(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = new MutableLiveData<>();
        this.f = "InfiniGenericTemplatePreProcessFrameComponent";
    }
}

package X;

import X.C0GOV;
import X.C0GOW;
import X.C0GOX;
import X.C1G59;
import X.C2268221DjV;
import X.C418110GKw;
import X.C418950GOc;
import X.InterfaceC679930Qey;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import com.bytedance.byted_bach_sdk.buffer.AlgorithmResultUnion;
import com.bytedance.byted_bach_sdk.buffer.BachObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.vealgorithm.VECommonAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VECommonParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraReferenceImageChecker$checkImages$dialogJob$1;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraReferenceImageChecker$checkImages$realCheckListener$1;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.aigc.model.AICreationCheckResult;
import com.ss.android.ugc.aweme.album.api.impl.AICreationLoraRefImgChosenResultImpl$startLocalCheck$checkListener$1;
import com.ss.android.ugc.aweme.album.api.impl.AICreationLoraRefImgChosenResultImpl$startLocalCheck$effectListener$1;
import com.ss.android.ugc.aweme.detect.DetectScene;
import com.ss.android.ugc.aweme.detector.EnableMaterialSDKMigrateAigcDetect;
import com.ss.android.ugc.aweme.port.in.common.DetectError;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.algorithm.VEAlgoCommUnion;
import com.ss.android.vesdk.algorithm.VECommAlgoInfo;
import com.ss.android.vesdk.algorithm.VECommCallbackType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS15S0202000_9;
import kotlin.jvm.internal.ALambdaS16S1500000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* renamed from: X.0GOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418950GOc {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZIZ(Effect effect, final List list, final AICreationLoraReferenceImageChecker$checkImages$realCheckListener$1 aICreationLoraReferenceImageChecker$checkImages$realCheckListener$1) {
        aICreationLoraReferenceImageChecker$checkImages$realCheckListener$1.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(effect.getUnzipPath());
        sb.append("/algorithmConfig.json");
        String strRelease = StringBuilderCache.release(sb);
        final ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            aICreationLoraReferenceImageChecker$checkImages$realCheckListener$1.onError(new IllegalArgumentException("No images provided."), null);
            return;
        }
        VECommonParam vECommonParam = new VECommonParam();
        vECommonParam.configPath = strRelease;
        vECommonParam.applicationName = "aweme-aigc-creat-digital-lora-model";
        VECommonParam.TimeRange timeRange = new VECommonParam.TimeRange();
        timeRange.startTime = 0L;
        timeRange.endTime = -1L;
        vECommonParam.timeRange = timeRange;
        vECommonParam.frameType = VECommonParam.VECommAlgoExtractFrameType.IMAGE_MULTIPLE.ordinal();
        vECommonParam.imagePaths = C567970M9g.LIZ(list);
        VECommonAlgorithm vECommonAlgorithm = new VECommonAlgorithm();
        vECommonAlgorithm.init(vECommonParam);
        final Ref.IntRef intRef = new Ref.IntRef();
        vECommonAlgorithm.setCommAlgInfoListener(new VEListener.VECommAlgInfoListener() { // from class: X.0GMW
            @Override // com.ss.android.vesdk.VEListener.VECommAlgInfoListener
            public final void LIZ(int i, HashMap<String, VECommAlgoInfo> map) {
                String message;
                Integer numValueOf;
                String str;
                Double d;
                int iDoubleValue;
                AICreationCheckResult aICreationCheckResult;
                Object next;
                Double d2;
                Integer numValueOf2;
                VEAlgoCommUnion vEAlgoCommUnion;
                Pair pair;
                Set<Map.Entry<String, VECommAlgoInfo>> setEntrySet = map.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = setEntrySet.iterator();
                while (true) {
                    message = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    Object objLIZ = C0GJ7.LIZ((VECommAlgoInfo) value);
                    if (objLIZ != null && (pair = TuplesKt.to(key, objLIZ)) != null) {
                        arrayList2.add(pair);
                    }
                }
                Map map2 = MapsKt__MapsKt.toMap(arrayList2);
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("realCheck: callbackType = ");
                sb2.append(i);
                sb2.append(", infoMap = ");
                sb2.append(map);
                sb2.append(", mapped = ");
                sb2.append(map2);
                C1G59.LJIILJJIL(c1dwt, "AICreationLoraReferenceImageChecker", StringBuilderCache.release(sb2));
                if (i == VECommCallbackType.CALLBACK_TYPE_ERROR.ordinal()) {
                    VECommAlgoInfo vECommAlgoInfo = map.get("error");
                    if (vECommAlgoInfo != null && (vEAlgoCommUnion = vECommAlgoInfo.unionValue1) != null) {
                        numValueOf2 = Integer.valueOf(vEAlgoCommUnion.intValue);
                    } else {
                        numValueOf2 = null;
                    }
                    VECommAlgoInfo vECommAlgoInfo2 = map.get("error");
                    if (vECommAlgoInfo2 != null) {
                        message = vECommAlgoInfo2.jsonString;
                    }
                    aICreationLoraReferenceImageChecker$checkImages$realCheckListener$1.onError(new IllegalStateException(message), numValueOf2);
                    return;
                }
                if (i != VECommCallbackType.CALLBACK_TYPE_RESULT_PER_FRAME.ordinal()) {
                    return;
                }
                List<String> list2 = list;
                Ref.IntRef intRef2 = intRef;
                int i2 = intRef2.element;
                intRef2.element = i2 + 1;
                String str2 = list2.get(i2);
                Object obj = map2.get("invalid");
                if ((obj instanceof Double) && (d2 = (Double) obj) != null) {
                    numValueOf = Integer.valueOf((int) d2.doubleValue());
                } else {
                    numValueOf = null;
                }
                Object obj2 = map2.get("message");
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                Object obj3 = map2.get("faceCount");
                if (obj3 instanceof Double) {
                    d = (Double) obj3;
                } else {
                    d = null;
                }
                if (d != null) {
                    iDoubleValue = (int) d.doubleValue();
                } else {
                    iDoubleValue = 0;
                }
                if (numValueOf != null && numValueOf.intValue() == 0 && iDoubleValue >= 1) {
                    aICreationCheckResult = new AICreationCheckResult(true, str, iDoubleValue, str2, null, null, null, null, null, null);
                } else {
                    aICreationCheckResult = new AICreationCheckResult(false, str, iDoubleValue, str2, null, null, null, null, null, null);
                }
                arrayList.add(aICreationCheckResult);
                aICreationLoraReferenceImageChecker$checkImages$realCheckListener$1.onProgress(intRef.element, list.size());
                if (arrayList.size() < list.size()) {
                    return;
                }
                List<AICreationCheckResult> list3 = arrayList;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : list3) {
                    if (((AICreationCheckResult) obj4).getValid()) {
                        arrayList3.add(obj4);
                    }
                }
                List<AICreationCheckResult> list4 = arrayList;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj5 : list4) {
                    if (!((AICreationCheckResult) obj5).getValid()) {
                        arrayList4.add(obj5);
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (arrayList.get(i3).getValid()) {
                        arrayList5.add(Integer.valueOf(i3));
                    } else {
                        arrayList6.add(Integer.valueOf(i3));
                    }
                }
                C0GOW<List<AICreationCheckResult>> c0gow = aICreationLoraReferenceImageChecker$checkImages$realCheckListener$1;
                Iterator<T> it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (!((AICreationCheckResult) next).getValid()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                AICreationCheckResult aICreationCheckResult2 = (AICreationCheckResult) next;
                if (aICreationCheckResult2 != null) {
                    message = aICreationCheckResult2.getMessage();
                }
                c0gow.LIZ(arrayList5, arrayList6, arrayList3, arrayList4, message);
            }
        });
        vECommonAlgorithm.start();
    }

    public static void LIZ(Context context, final List imagePaths, final AICreationLoraRefImgChosenResultImpl$startLocalCheck$effectListener$1 aICreationLoraRefImgChosenResultImpl$startLocalCheck$effectListener$1, final AICreationLoraRefImgChosenResultImpl$startLocalCheck$checkListener$1 checkListener) {
        Effect effectLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Intrinsics.checkNotNullParameter(checkListener, "checkListener");
        if (!NetworkUtils.isNetworkAvailable(context)) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b489, context);
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        String string = context.getString(R.string.__res_0x7f110438);
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LIZJ = string;
        c1883160yzn.LIZIZ = true;
        c1883160yzn.LIZLLL = true;
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS40S0100000_2(booleanRef, 1412);
        final InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1805, creativeStyleProgressBuilder);
        final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AICreationLoraReferenceImageChecker$checkImages$dialogJob$1(interfaceC679930QeyLIZ, null), 3, null);
        if (((Boolean) EnableMaterialSDKMigrateAigcDetect.LIZ.getValue()).booleanValue()) {
            DetectScene detectScene = DetectScene.AIGC_LORA_REFERENCE;
            AICreationLoraPreDownloader.LIZ.getClass();
            C549030LYk c549030LYk = new C549030LYk(detectScene, imagePaths, false, AICreationLoraPreDownloader.LIZLLL, null, null, LivePhotoEditExperiments.DEFAULT);
            final ArrayList arrayList = new ArrayList();
            final int size = imagePaths.size();
            C2268221DjV.LIZ().LJJJJZI().LIZ(c549030LYk, new InterfaceC549040LYl() { // from class: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraReferenceImageChecker$checkImages$1
                public final /* synthetic */ String LJIIIIZZ = "album";

                @Override // X.InterfaceC549040LYl
                public final void LJ() {
                }

                @Override // X.InterfaceC549040LYl
                public final void LIZJ() {
                    if (booleanRef.element) {
                        return;
                    }
                    C1G59.LJIILJJIL(C418110GKw.LIZIZ, "AICreationLoraReferenceImageChecker", "startLocalCheck: real check start");
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9(interfaceC679930QeyLIZ, (InterfaceC679930Qey) checkListener, (C0GOW<List<AICreationCheckResult>>) 1));
                }

                @Override // X.InterfaceC549040LYl
                public final void LIZLLL(Effect effect) {
                    IFetchEffectListener iFetchEffectListener;
                    if (!booleanRef.element && (iFetchEffectListener = aICreationLoraRefImgChosenResultImpl$startLocalCheck$effectListener$1) != null) {
                        iFetchEffectListener.onSuccess(effect);
                    }
                }

                @Override // X.InterfaceC549040LYl
                public final void onProgress(int i) {
                    if (booleanRef.element) {
                        return;
                    }
                    C418110GKw c418110GKw = C418110GKw.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startLocalCheck: current = ");
                    sb.append(i);
                    sb.append(", total = ");
                    sb.append(size);
                    C1G59.LJIILJJIL(c418110GKw, "AICreationLoraReferenceImageChecker", StringBuilderCache.release(sb));
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS15S0202000_9(interfaceC679930QeyLIZ, (InterfaceC679930Qey) i, size, (int) checkListener, (C0GOW<List<AICreationLoraImageCheckResult>>) 2));
                }

                @Override // X.InterfaceC549040LYl
                public final void LIZIZ(C0GOX result) {
                    List<Map<String, Object>> list;
                    Map<String, Object> map;
                    Integer numValueOf;
                    String str;
                    int i;
                    AICreationCheckResult aICreationCheckResult;
                    BachObject bachObject;
                    AlgorithmResultUnion algorithmResultUnion;
                    BachObject bachObject2;
                    AlgorithmResultUnion algorithmResultUnion2;
                    BachObject bachObject3;
                    AlgorithmResultUnion algorithmResultUnion3;
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (result instanceof C0GOV) {
                        C0GOV c0gov = (C0GOV) result;
                        if (c0gov != null && (list = c0gov.LIZIZ) != null && (map = list.get(0)) != null) {
                            String str2 = ((C0GOV) result).LIZ;
                            Object obj = map.get("invalid");
                            if ((obj instanceof BachObject) && (bachObject3 = (BachObject) obj) != null && (algorithmResultUnion3 = bachObject3.valueResult) != null) {
                                numValueOf = Integer.valueOf((int) algorithmResultUnion3.doubleVal);
                            } else {
                                numValueOf = null;
                            }
                            Object obj2 = map.get("message");
                            if ((obj2 instanceof BachObject) && (bachObject2 = (BachObject) obj2) != null && (algorithmResultUnion2 = bachObject2.valueResult) != null) {
                                str = algorithmResultUnion2.stringVal;
                            } else {
                                str = null;
                            }
                            Object obj3 = map.get("faceCount");
                            if ((obj3 instanceof BachObject) && (bachObject = (BachObject) obj3) != null && (algorithmResultUnion = bachObject.valueResult) != null) {
                                i = (int) algorithmResultUnion.doubleVal;
                            } else {
                                i = 0;
                            }
                            if (numValueOf != null && numValueOf.intValue() == 0 && i >= 1) {
                                aICreationCheckResult = new AICreationCheckResult(true, str, i, str2, null, null, null, null, null, null);
                            } else {
                                aICreationCheckResult = new AICreationCheckResult(false, str, i, str2, null, null, null, null, null, null);
                            }
                            arrayList.add(aICreationCheckResult);
                            if (arrayList.size() >= imagePaths.size()) {
                                List<AICreationCheckResult> list2 = arrayList;
                                final ArrayList arrayList2 = new ArrayList();
                                for (Object obj4 : list2) {
                                    if (((AICreationCheckResult) obj4).getValid()) {
                                        arrayList2.add(obj4);
                                    }
                                }
                                List<AICreationCheckResult> list3 = arrayList;
                                final ArrayList arrayList3 = new ArrayList();
                                for (Object obj5 : list3) {
                                    if (!((AICreationCheckResult) obj5).getValid()) {
                                        arrayList3.add(obj5);
                                    }
                                }
                                final ArrayList arrayList4 = new ArrayList();
                                final ArrayList arrayList5 = new ArrayList();
                                int size2 = arrayList.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (arrayList.get(i2).getValid()) {
                                        arrayList4.add(Integer.valueOf(i2));
                                    } else {
                                        arrayList5.add(Integer.valueOf(i2));
                                    }
                                }
                                Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                                if (booleanRef.element) {
                                    return;
                                }
                                final String str3 = this.LJIIIIZZ;
                                final List<AICreationCheckResult> list4 = arrayList;
                                final InterfaceC679930Qey interfaceC679930Qey = interfaceC679930QeyLIZ;
                                final C0GOW<List<AICreationCheckResult>> c0gow = checkListener;
                                ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraReferenceImageChecker$checkImages$1$onResult$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        String message;
                                        Object next;
                                        String message2;
                                        Object next2;
                                        IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
                                        long jCurrentTimeMillis = System.currentTimeMillis() - C418950GOc.LIZ;
                                        int size3 = arrayList4.size() + arrayList5.size();
                                        int size4 = arrayList2.size();
                                        int size5 = arrayList5.size();
                                        String str4 = str3;
                                        Iterator<T> it = list4.iterator();
                                        while (true) {
                                            message = null;
                                            if (it.hasNext()) {
                                                next = it.next();
                                                if (!((AICreationCheckResult) next).getValid()) {
                                                    break;
                                                }
                                            } else {
                                                next = null;
                                                break;
                                            }
                                        }
                                        AICreationCheckResult aICreationCheckResult2 = (AICreationCheckResult) next;
                                        if (aICreationCheckResult2 != null) {
                                            message2 = aICreationCheckResult2.getMessage();
                                        } else {
                                            message2 = null;
                                        }
                                        iAIGCMobServiceLJJLIIIJJIZ.LJIIIIZZ(true, jCurrentTimeMillis, null, size3, size4, size5, str4, false, "reference_image", message2);
                                        C418110GKw c418110GKw = C418110GKw.LIZIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("startGoNext: 合格图片下标: ");
                                        sb.append(arrayList4);
                                        sb.append("\n不合格图片下标: ");
                                        sb.append(arrayList5);
                                        sb.append("\n合格图片信息：");
                                        sb.append(arrayList2);
                                        C1G59.LJIILJJIL(c418110GKw, "AICreationLoraReferenceImageChecker", StringBuilderCache.release(sb));
                                        interfaceC679930Qey.dismiss();
                                        C0GOW<List<AICreationCheckResult>> c0gow2 = c0gow;
                                        List<Integer> list5 = arrayList4;
                                        List<Integer> list6 = arrayList5;
                                        List<AICreationCheckResult> list7 = arrayList2;
                                        List<AICreationCheckResult> list8 = arrayList3;
                                        Iterator<T> it2 = list4.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                next2 = it2.next();
                                                if (!((AICreationCheckResult) next2).getValid()) {
                                                    break;
                                                }
                                            } else {
                                                next2 = null;
                                                break;
                                            }
                                        }
                                        AICreationCheckResult aICreationCheckResult3 = (AICreationCheckResult) next2;
                                        if (aICreationCheckResult3 != null) {
                                            message = aICreationCheckResult3.getMessage();
                                        }
                                        c0gow2.LIZ(list5, list6, list7, list8, message);
                                        return Unit.INSTANCE;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                    }
                    checkListener.onError(new IllegalStateException("value is null"), -1);
                }

                @Override // X.InterfaceC549040LYl
                public final void LIZ(Exception exception, DetectError error) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    Intrinsics.checkNotNullParameter(error, "error");
                    if (booleanRef.element) {
                        return;
                    }
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS16S1500000_9(exception, (Exception) error, (DetectError) interfaceC679930QeyLIZ, (InterfaceC679930Qey) imagePaths, (List<String>) this.LJIIIIZZ, (String) checkListener, (C0GOW<List<AICreationCheckResult>>) 0));
                }
            });
            return;
        }
        final AICreationLoraReferenceImageChecker$checkImages$realCheckListener$1 aICreationLoraReferenceImageChecker$checkImages$realCheckListener$1 = new AICreationLoraReferenceImageChecker$checkImages$realCheckListener$1(booleanRef, interfaceC679930QeyLIZ, checkListener, jobLaunch$default, imagePaths);
        LIZ = System.currentTimeMillis();
        AICreationLoraPreDownloader.LIZ.getClass();
        String str = AICreationLoraPreDownloader.LIZLLL;
        if (AICreationLoraPreDownloader.LJFF(str) == null) {
            AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
            IEffectDownloadProgressListener iEffectDownloadProgressListener = new IEffectDownloadProgressListener() { // from class: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraReferenceImageChecker$checkImages$2
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                    IFetchEffectListener iFetchEffectListener;
                    if (!booleanRef.element && (iFetchEffectListener = aICreationLoraRefImgChosenResultImpl$startLocalCheck$effectListener$1) != null) {
                        iFetchEffectListener.onStart(effect);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    if (!booleanRef.element) {
                        IFetchEffectListener iFetchEffectListener = aICreationLoraRefImgChosenResultImpl$startLocalCheck$effectListener$1;
                        if (iFetchEffectListener != null) {
                            iFetchEffectListener.onSuccess(effect2);
                        }
                        if (effect2 != null) {
                            AICreationLoraPreDownloader.LIZ.getClass();
                            String effectId = AICreationLoraPreDownloader.LIZLLL;
                            Intrinsics.checkNotNullParameter(effectId, "effectId");
                            AICreationLoraPreDownloader.LJ.put(effectId, effect2);
                            C418950GOc.LIZIZ(effect2, imagePaths, aICreationLoraReferenceImageChecker$checkImages$realCheckListener$1);
                        }
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                    if (booleanRef.element) {
                        return;
                    }
                    IFetchEffectListener iFetchEffectListener = aICreationLoraRefImgChosenResultImpl$startLocalCheck$effectListener$1;
                    if (iFetchEffectListener != null) {
                        iFetchEffectListener.onFail(effect, e);
                    }
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(interfaceC679930QeyLIZ, 24));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect, int i, long j) {
                    IEffectDownloadProgressListener iEffectDownloadProgressListener2;
                    if (booleanRef.element) {
                        return;
                    }
                    IFetchEffectListener iFetchEffectListener = aICreationLoraRefImgChosenResultImpl$startLocalCheck$effectListener$1;
                    if ((iFetchEffectListener instanceof IEffectDownloadProgressListener) && (iEffectDownloadProgressListener2 = (IEffectDownloadProgressListener) iFetchEffectListener) != null) {
                        iEffectDownloadProgressListener2.onProgress(effect, i, j);
                    }
                }
            };
            aICreationEffectDownloader.getClass();
            AICreationEffectDownloader.LIZ(str, iEffectDownloadProgressListener);
            return;
        }
        AICreationEffectDownloader.LIZ.getClass();
        if (!AICreationEffectDownloader.LJFF().LJIJI(AICreationLoraPreDownloader.LJFF(str))) {
            Effect effectLJFF2 = AICreationLoraPreDownloader.LJFF(str);
            if (effectLJFF2 == null) {
                return;
            }
            AICreationEffectDownloader.LIZIZ(effectLJFF2, new IEffectDownloadProgressListener() { // from class: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraReferenceImageChecker$checkImages$3
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                    IFetchEffectListener iFetchEffectListener;
                    if (!booleanRef.element && (iFetchEffectListener = aICreationLoraRefImgChosenResultImpl$startLocalCheck$effectListener$1) != null) {
                        iFetchEffectListener.onStart(effect);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    Effect effect2 = effect;
                    if (!booleanRef.element) {
                        IFetchEffectListener iFetchEffectListener = aICreationLoraRefImgChosenResultImpl$startLocalCheck$effectListener$1;
                        if (iFetchEffectListener != null) {
                            iFetchEffectListener.onSuccess(effect2);
                        }
                        if (effect2 != null) {
                            C418950GOc.LIZIZ(effect2, imagePaths, aICreationLoraReferenceImageChecker$checkImages$realCheckListener$1);
                        }
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                    if (booleanRef.element) {
                        return;
                    }
                    IFetchEffectListener iFetchEffectListener = aICreationLoraRefImgChosenResultImpl$startLocalCheck$effectListener$1;
                    if (iFetchEffectListener != null) {
                        iFetchEffectListener.onFail(effect, e);
                    }
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(interfaceC679930QeyLIZ, 25));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect, int i, long j) {
                    IEffectDownloadProgressListener iEffectDownloadProgressListener2;
                    if (booleanRef.element) {
                        return;
                    }
                    IFetchEffectListener iFetchEffectListener = aICreationLoraRefImgChosenResultImpl$startLocalCheck$effectListener$1;
                    if ((iFetchEffectListener instanceof IEffectDownloadProgressListener) && (iEffectDownloadProgressListener2 = (IEffectDownloadProgressListener) iFetchEffectListener) != null) {
                        iEffectDownloadProgressListener2.onProgress(effect, i, j);
                    }
                }
            });
            return;
        }
        if (booleanRef.element || (effectLJFF = AICreationLoraPreDownloader.LJFF(str)) == null) {
            return;
        }
        LIZIZ(effectLJFF, imagePaths, aICreationLoraReferenceImageChecker$checkImages$realCheckListener$1);
    }
}

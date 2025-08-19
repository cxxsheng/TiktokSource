package X;

import X.C14WI;
import X.C14WM;
import X.C14WQ;
import X.C20304614Qf;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.openplatform.bulletjsb.util.CompressTask;
import com.ss.android.ugc.aweme.openplatform.bulletjsb.util.MultiCompressExecutor$executeTasks$1;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.14WI, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14WI extends C14WN {
    public static final /* synthetic */ int d = 0;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        boolean zBooleanValue;
        C14WL params = (C14WL) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final List<String> imagePathArray = params.getImagePathArray();
        Boolean keepRatio = params.getConfig().getKeepRatio();
        char c = 1;
        if (keepRatio != null) {
            zBooleanValue = keepRatio.booleanValue();
        } else {
            zBooleanValue = true;
        }
        Number targetWidth = params.getConfig().getTargetWidth();
        if (targetWidth == null) {
            targetWidth = 1440;
        }
        Number targetHeight = params.getConfig().getTargetHeight();
        if (targetHeight == null) {
            targetHeight = 1920;
        }
        Number quality = params.getConfig().getQuality();
        if (quality == null) {
            quality = 100;
        }
        final String reactId = params.getReactId();
        final AtomicInteger atomicInteger = new AtomicInteger(imagePathArray.size());
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imagePathArray, 10));
        for (String str : imagePathArray) {
            int[] iArrLIZLLL = C540660L2f.LIZLLL(str);
            if (iArrLIZLLL == null) {
                iArrLIZLLL = new int[]{0, 0};
            }
            final C20304614Qf c20304614Qf = new C20304614Qf(str, iArrLIZLLL[0], iArrLIZLLL[c]);
            arrayList.add(new CompressTask(new C20304514Qe(true, zBooleanValue, targetWidth.intValue(), targetHeight.intValue(), quality.intValue()), c20304614Qf, new Function1<C20304614Qf, Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.bulletjsb.StudioCompressImageMethod$handle$tasks$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C20304614Qf c20304614Qf2) {
                    String str2;
                    int iValueOf;
                    int iValueOf2;
                    C20304614Qf c20304614Qf3 = c20304614Qf2;
                    Map<String, C20304614Qf> map = linkedHashMap;
                    C20304614Qf c20304614Qf4 = c20304614Qf;
                    String str3 = c20304614Qf4.LIZ;
                    if (c20304614Qf3 == null) {
                        c20304614Qf3 = c20304614Qf4;
                    }
                    map.put(str3, c20304614Qf3);
                    if (atomicInteger.decrementAndGet() == 0) {
                        CompletionBlock<C14WM> completionBlock = callback;
                        String str4 = reactId;
                        List<String> list = imagePathArray;
                        Map<String, C20304614Qf> map2 = linkedHashMap;
                        int i = C14WI.d;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(C14WM.class));
                        C14WM c14wm = (C14WM) xBaseModelCreateXModel;
                        c14wm.setReactId(str4);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str5 : list) {
                            C14WQ c14wq = (C14WQ) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C14WQ.class));
                            C20304614Qf c20304614Qf5 = map2.get(str5);
                            if (c20304614Qf5 == null || (str2 = c20304614Qf5.LIZ) == null) {
                                str2 = str5;
                            }
                            c14wq.setPath(str2);
                            C20304614Qf c20304614Qf6 = map2.get(str5);
                            if (c20304614Qf6 != null) {
                                iValueOf = Integer.valueOf(c20304614Qf6.LIZIZ);
                            } else {
                                iValueOf = 0;
                            }
                            c14wq.setWidth(iValueOf);
                            C20304614Qf c20304614Qf7 = map2.get(str5);
                            if (c20304614Qf7 != null) {
                                iValueOf2 = Integer.valueOf(c20304614Qf7.LIZJ);
                            } else {
                                iValueOf2 = 0;
                            }
                            c14wq.setHeight(iValueOf2);
                            arrayList2.add(c14wq);
                        }
                        c14wm.setResultImageArray(arrayList2);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    }
                    return Unit.INSTANCE;
                }
            }));
            c = 1;
        }
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        }
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
        QmiHandler.setName2(transmitHandler, "MultiCompressExecutor_summitTasks_handler");
        LinkedList<CompressTask> linkedList = C14WJ.LIZIZ;
        linkedList.addAll(arrayList);
        if (!linkedList.isEmpty()) {
            transmitHandler.post(new MultiCompressExecutor$executeTasks$1(transmitHandler));
        }
    }
}

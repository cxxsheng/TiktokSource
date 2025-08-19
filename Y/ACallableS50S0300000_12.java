package Y;

import X.C0KY1;
import X.C0KYH;
import X.C1674810tZk;
import X.C1723450uqC;
import X.C1725910uuA;
import X.C1745320vPT;
import X.C2239721Ced;
import X.C501040Je7;
import X.C503370Jhs;
import X.C503690JiO;
import X.InterfaceC522440KUd;
import X.InterfaceC522480KUh;
import X.InterfaceC522490KUi;
import android.util.Base64;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.prefetchv2.PrefetchResult;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.conversation.ClearDeletedConvListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler;
import com.bytedance.im.core.mi.MultiInstanceBaseForIMClient;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.recycle.DeletedConvBean;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fe.method.upload.PickPhotoUploadFeature;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.debug.msgmock.pic.PictureMockViewModel;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.poi.content.rank.ui.inner.PoiRankListModalViewDialogFragment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.story.shootvideo.send.IMStoryPublisher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS16S0202000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS53S1000000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public class ACallableS50S0300000_12 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS50S0300000_12 aCallableS50S0300000_12) {
        ((Function2) aCallableS50S0300000_12.l0).invoke(((C501040Je7) aCallableS50S0300000_12.l1).LIZ, Long.valueOf(((C1674810tZk) aCallableS50S0300000_12.l2).LIZJ));
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS50S0300000_12 aCallableS50S0300000_12) {
        C0KYH c0kyh = (C0KYH) aCallableS50S0300000_12.l0;
        Map map = (Map) aCallableS50S0300000_12.l1;
        InterfaceC522490KUi awemeCacheConfig = ((InterfaceC522480KUh) aCallableS50S0300000_12.l2).getAwemeCacheConfig();
        c0kyh.getClass();
        C0KYH.LIZJ(map, awemeCacheConfig);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS50S0300000_12 aCallableS50S0300000_12) {
        C0KY1 c0ky1 = (C0KY1) aCallableS50S0300000_12.l0;
        if (c0ky1 != null) {
            ((ArrayList) aCallableS50S0300000_12.l1).add(c0ky1);
        }
        return ((PickPhotoUploadFeature) aCallableS50S0300000_12.l2).buildObject((ArrayList) aCallableS50S0300000_12.l1);
    }

    public static final Object call$2(ACallableS50S0300000_12 aCallableS50S0300000_12) {
        long jIntValue;
        Function2 function2 = (Function2) aCallableS50S0300000_12.l0;
        String str = ((C501040Je7) aCallableS50S0300000_12.l1).LIZ;
        Integer num = (Integer) aCallableS50S0300000_12.l2;
        if (num != null) {
            jIntValue = num.intValue();
        } else {
            jIntValue = 0;
        }
        function2.invoke(str, Long.valueOf(jIntValue));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$6(ACallableS50S0300000_12 aCallableS50S0300000_12) {
        PictureMockViewModel pictureMockViewModel = (PictureMockViewModel) aCallableS50S0300000_12.l0;
        Message message = (Message) aCallableS50S0300000_12.l1;
        final ALambdaS235S0300000_12 aLambdaS235S0300000_12 = new ALambdaS235S0300000_12(pictureMockViewModel, (PictureMockViewModel) aCallableS50S0300000_12.l2, (Function1<? super List<C2239721Ced>, Unit>) message, (Message) 32);
        pictureMockViewModel.getClass();
        C1745320vPT.LIZ().LIZLLL(message.getConversationId(), CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(message.getMsgId())), new IRequestListener<List<? extends Message>>() { // from class: X.05OE
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                aLambdaS235S0300000_12.invoke(null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<? extends Message> list) {
                Object objFirstOrNull;
                List<? extends Message> list2 = list;
                if (list2 != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2)) != null) {
                    aLambdaS235S0300000_12.invoke(objFirstOrNull);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS50S0300000_12 aCallableS50S0300000_12) {
        Keva repo = Keva.getRepo("poi_repo");
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.con4.ra.ui.inn1.PoiRankListModalViewDialogFragment$checkShowJumpHint$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
        }
        if (!repo.getBoolean("poi_rank_jump_total_rank_hint_show", false)) {
            repo.storeBoolean("poi_rank_jump_total_rank_hint_show", true);
            final DmtTextView dmtTextView = (DmtTextView) aCallableS50S0300000_12.l0;
            final PoiRankListModalViewDialogFragment poiRankListModalViewDialogFragment = (PoiRankListModalViewDialogFragment) aCallableS50S0300000_12.l1;
            final FragmentActivity fragmentActivity = (FragmentActivity) aCallableS50S0300000_12.l2;
            TimonTransmit.android_view_View_post(dmtTextView, new Runnable() { // from class: X.0XTp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view_$_findCachedViewById = poiRankListModalViewDialogFragment._$_findCachedViewById(R.id._1tg_res_0x7f0ab4d1);
                    if (view_$_findCachedViewById == null) {
                        return;
                    }
                    int i = DuxPopoverLayout.C;
                    int i2 = DuxPopoverLayout.C;
                    float measuredWidth = dmtTextView.getMeasuredWidth() - (((DimensUtilKt.getDp(Float.valueOf(12.0f)) + i2) * 2) + view_$_findCachedViewById.getMeasuredWidth());
                    float f = DuxPopoverLayout.E;
                    float dp = (measuredWidth + (i2 + f)) - DimensUtilKt.getDp(8);
                    float f2 = ((r3 - i2) - f) - (i2 / 2);
                    float f3 = -i2;
                    if (dp < f3) {
                        f2 += dp - f3;
                        dp = f3;
                    }
                    DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivity);
                    builder.setXOffset((int) dp);
                    builder.setYOffset(DimensUtilKt.getDp(9));
                    builder.LJJ = 12.0f;
                    builder.setArrowOffset(f2);
                    builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f0601d2));
                    builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                    builder.LJIILL = R.string.__res_0x7f117329;
                    builder.setTextSize(13.0f);
                    builder.setOutSideTouchable(true);
                    builder.build().show(dmtTextView, 80, false);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS50S0300000_12 aCallableS50S0300000_12) {
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11577e, ((IMStoryPublisher) aCallableS50S0300000_12.l0).LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) aCallableS50S0300000_12.l1);
        Runnable runnable = (Runnable) aCallableS50S0300000_12.l2;
        if (runnable != null) {
            runnable.run();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$9(ACallableS50S0300000_12 aCallableS50S0300000_12) {
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11577e, ((IMStoryPublisher) aCallableS50S0300000_12.l0).LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) aCallableS50S0300000_12.l1);
        Runnable runnable = (Runnable) aCallableS50S0300000_12.l2;
        if (runnable != null) {
            runnable.run();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$4(ACallableS50S0300000_12 aCallableS50S0300000_12) {
        Object objLJIIZILJ = C1723450uqC.LIZ().LJIIZILJ();
        List<C503690JiO> list = ((C503370Jhs) aCallableS50S0300000_12.l0).LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C1725910uuA) next).LJFF) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C503690JiO c503690JiO = (C503690JiO) it2.next();
            String str = c503690JiO.LIZ;
            long j = c503690JiO.LJII;
            int i = c503690JiO.LJI;
            arrayList2.add(new DeletedConvBean(str, j, c503690JiO.LJIIIZ, c503690JiO.LJIIIIZZ, i));
        }
        final C503370Jhs c503370Jhs = (C503370Jhs) aCallableS50S0300000_12.l0;
        final Function2 function2 = (Function2) aCallableS50S0300000_12.l1;
        final Function1 function1 = (Function1) aCallableS50S0300000_12.l2;
        IRequestListener<List<? extends String>> iRequestListener = new IRequestListener<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.im.business.recovermsgpage.model.ChatRecoverMsgModel$deleteSelectedConversation$1$3
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag = IMModuleTag.RECOVER_MSG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error is ");
                sb.append(iMError);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                NoticeSessionUtilsKt.runOnMain(this, new ALambdaS537S0200000_12((Function1) function1, (Function1<? super Integer, Unit>) iMError, (IMError) 35));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<? extends String> list2) {
                List<? extends String> list3 = list2;
                IMLog2.LJIIJ(IMModuleTag.RECOVER_MSG, "onSuccess callback", null);
                int size = ((ArrayList) c503370Jhs.LIZ).size();
                if (list3 != null) {
                    C503370Jhs c503370Jhs2 = c503370Jhs;
                    Iterator<T> it3 = list3.iterator();
                    while (it3.hasNext()) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) c503370Jhs2.LIZ, (Function1) new ALambdaS53S1000000_2((String) it3.next(), 2));
                    }
                }
                NoticeSessionUtilsKt.runOnMain(this, new ALambdaS16S0202000_12(function2, c503370Jhs, size, ((ArrayList) c503370Jhs.LIZ).size(), 0));
            }
        };
        MultiInstanceBaseForIMClient multiInstanceBaseForIMClient = (MultiInstanceBaseForIMClient) objLJIIZILJ;
        multiInstanceBaseForIMClient.getClass();
        new ClearDeletedConvListHandler(multiInstanceBaseForIMClient.imSdkContext, iRequestListener).G3(arrayList2);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS50S0300000_12 aCallableS50S0300000_12) {
        int length;
        String sessionId = ((InterfaceC522440KUd) aCallableS50S0300000_12.l0).getStreamSessionId();
        Intrinsics.checkNotNull(sessionId);
        IBDXBridgeContext bridgeContext = (IBDXBridgeContext) aCallableS50S0300000_12.l1;
        PrefetchResult prefetchResult = (PrefetchResult) aCallableS50S0300000_12.l2;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        if (prefetchResult != null) {
            ByteArrayOutputStream byteArrayOutputStream = prefetchResult.LJIIIIZZ;
            if (byteArrayOutputStream != null) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "_byteArrayOutputStream.toByteArray()");
                length = byteArray.length;
                String data = Base64.encodeToString(byteArray, 2);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("streamLoadType", 1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bytes=0-");
                sb.append(length);
                linkedHashMap.put("content-range", StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(data, "data");
                linkedHashMap.put("data", data);
                linkedHashMap.put("length", Integer.valueOf(data.length()));
                linkedHashMap.put("streamSessionId", sessionId);
                linkedHashMap.put("stage", "inProgress");
                linkedHashMap.put("dataType", "base64");
                bridgeContext.sendEvent("x.requestChunkData", linkedHashMap);
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("发送流式 Prefetch 全部缓存数据 size = ");
                sb2.append(length);
                hybridLogger.i("XPrefetch", StringBuilderCache.release(sb2), null, null);
            } else {
                length = 0;
                if (prefetchResult != null) {
                }
            }
            if (prefetchResult.LJIIIZ) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("streamLoadType", 1);
                linkedHashMap2.put("length", Integer.valueOf(length));
                linkedHashMap2.put("stage", "complete");
                linkedHashMap2.put("streamSessionId", sessionId);
                linkedHashMap2.put("dataType", "base64");
                bridgeContext.sendEvent("x.requestChunkData", linkedHashMap2);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS50S0300000_12 aCallableS50S0300000_12) {
        Object objLJIIZILJ = C1723450uqC.LIZ().LJIIZILJ();
        List<C503690JiO> list = ((C503370Jhs) aCallableS50S0300000_12.l0).LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C1725910uuA) next).LJFF) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C503690JiO c503690JiO = (C503690JiO) it2.next();
            String str = c503690JiO.LIZ;
            long j = c503690JiO.LJII;
            int i = c503690JiO.LJI;
            arrayList2.add(new DeletedConvBean(str, j, c503690JiO.LJIIIZ, c503690JiO.LJIIIIZZ, i));
        }
        final C503370Jhs c503370Jhs = (C503370Jhs) aCallableS50S0300000_12.l0;
        final Function2 function2 = (Function2) aCallableS50S0300000_12.l1;
        final Function1 function1 = (Function1) aCallableS50S0300000_12.l2;
        IRequestListener<List<? extends String>> iRequestListener = new IRequestListener<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.im.business.recovermsgpage.model.ChatRecoverMsgModel$recoverySelectedConversation$1$3
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                IMModuleTag iMModuleTag = IMModuleTag.RECOVER_MSG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recoverySelectedConversation error ");
                sb.append(iMError);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                NoticeSessionUtilsKt.runOnMain(this, new ALambdaS537S0200000_12((Function1) function1, (Function1<? super Integer, Unit>) iMError, (IMError) 37));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<? extends String> list2) {
                Integer numValueOf;
                List<? extends String> list3 = list2;
                IMModuleTag iMModuleTag = IMModuleTag.RECOVER_MSG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recoverySelectedConversation success callback ");
                if (list3 != null) {
                    numValueOf = Integer.valueOf(list3.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                int size = ((ArrayList) c503370Jhs.LIZ).size();
                if (list3 != null) {
                    C503370Jhs c503370Jhs2 = c503370Jhs;
                    Iterator<T> it3 = list3.iterator();
                    while (it3.hasNext()) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) c503370Jhs2.LIZ, (Function1) new ALambdaS53S1000000_2((String) it3.next(), 3));
                    }
                }
                NoticeSessionUtilsKt.runOnMain(this, new ALambdaS16S0202000_12(function2, c503370Jhs, size, ((ArrayList) c503370Jhs.LIZ).size(), 1));
            }
        };
        MultiInstanceBaseForIMClient multiInstanceBaseForIMClient = (MultiInstanceBaseForIMClient) objLJIIZILJ;
        multiInstanceBaseForIMClient.getClass();
        RestoreDeletedConvListHandler.i.getClass();
        RestoreDeletedConvListHandler.k.clear();
        RestoreDeletedConvListHandler.I3(new RestoreDeletedConvListHandler(multiInstanceBaseForIMClient.imSdkContext, iRequestListener), arrayList2);
        return Unit.INSTANCE;
    }

    public ACallableS50S0300000_12(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj3;
        this.l2 = obj;
    }
}

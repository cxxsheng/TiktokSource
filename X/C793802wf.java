package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.AfterSendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.BeforeSendSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendRespSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.SendSliceFactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C793802wf {
    public static final List<SendRespSliceFactory> LIZ;
    public static final List<ParserSliceFactory<?>> LIZIZ;
    public static final List<SendSliceFactory<?>> LIZJ;
    public static final List<AfterSendSliceFactory<?>> LIZLLL;
    public static final List<BeforeSendSliceFactory<?>> LJ;

    static {
        Map<Class<? extends SendRespSliceFactory>, Integer> map = C791802wL.LJ;
        Map<Class<? extends SendRespSliceFactory>, Integer> map2 = C791902wM.LJ;
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_SendRespSliceFactory = MonsterSingleTon.com_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_SendRespSliceFactory(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_SendRespSliceFactory, "getServices(...)");
        LIZ = LIZ(map, map2, setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_SendRespSliceFactory);
        Map<Class<? extends ParserSliceFactory<?>>, Integer> map3 = C791802wL.LIZIZ;
        Map<Class<? extends ParserSliceFactory<?>>, Integer> map4 = C791902wM.LIZIZ;
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_ParserSliceFactory = MonsterSingleTon.com_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_ParserSliceFactory(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_ParserSliceFactory, "getServices(...)");
        LIZIZ = LIZ(map3, map4, setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_ParserSliceFactory);
        Map<Class<? extends SendSliceFactory<?>>, Integer> map5 = C791802wL.LIZ;
        Map<Class<? extends SendSliceFactory<?>>, Integer> map6 = C791902wM.LIZ;
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_SendSliceFactory = MonsterSingleTon.com_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_SendSliceFactory(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_SendSliceFactory, "getServices(...)");
        LIZJ = LIZ(map5, map6, setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_SendSliceFactory);
        Map<Class<? extends AfterSendSliceFactory<?>>, Integer> map7 = C791802wL.LIZLLL;
        Map<Class<? extends AfterSendSliceFactory<?>>, Integer> map8 = C791902wM.LIZLLL;
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_AfterSendSliceFactory = MonsterSingleTon.com_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_AfterSendSliceFactory(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_AfterSendSliceFactory, "getServices(...)");
        LIZLLL = LIZ(map7, map8, setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_AfterSendSliceFactory);
        Map<Class<? extends BeforeSendSliceFactory<?>>, Integer> map9 = C791802wL.LIZJ;
        Map<Class<? extends BeforeSendSliceFactory<?>>, Integer> map10 = C791902wM.LIZJ;
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_BeforeSendSliceFactory = MonsterSingleTon.com_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_BeforeSendSliceFactory(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_BeforeSendSliceFactory, "getServices(...)");
        LJ = LIZ(map9, map10, setCom_ss_android_ugc_aweme_im_sdk_share_pipeline_factory_interfaces_BeforeSendSliceFactory);
    }

    public static List LIZ(Map map, Map map2, Set set) {
        for (Map.Entry entry : map.entrySet()) {
            if (((Number) entry.getValue()).intValue() > 10 || ((Number) entry.getValue()).intValue() < -10) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("biz priority slice [");
                sb.append(((Class) entry.getKey()).getSimpleName());
                sb.append("] not validate, priority should in [-10, 10] but got ");
                sb.append(((Number) entry.getValue()).intValue());
                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
            }
        }
        Map mapPlus = MapsKt__MapsKt.plus(map, map2);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
        for (Object obj : set) {
            Object obj2 = mapPlus.get(obj.getClass());
            if (obj2 == null) {
                obj2 = 0;
            }
            arrayList.add(TuplesKt.to(obj, obj2));
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02Bz
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues((Integer) ((Pair) t3).getSecond(), (Integer) ((Pair) t2).getSecond());
            }
        });
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Pair) it.next()).getFirst());
        }
        return arrayList2;
    }
}

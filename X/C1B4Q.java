package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.layout.LayoutStrategySource;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.CacheFromType;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.OutFlowParamsManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B4Q, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1B4Q extends LayoutStrategy {
    public LayoutStrategySource LIZJ = LayoutStrategySource.OTHERS;

    /* JADX WARN: Multi-variable type inference failed */
    public List<Aweme> LJFF(List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        return awemeList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<Aweme> LJI(List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        return awemeList;
    }

    public int LJII() {
        return 1;
    }

    public boolean LJIIIIZZ(List<? extends Aweme> awemes) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<Aweme> LJIIJ(List<? extends Aweme> awemes) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        return awemes;
    }

    public abstract int LJIIJJI();

    public abstract List<C2Model> LJIIL();

    public static List LJIILIIL(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Set<String> set = C1B0L.LIZ;
            if (!CollectionsKt___CollectionsKt.contains(C1B0L.LIZ, ((Aweme) obj).getAid())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.LayoutStrategy
    public final List<Aweme> LIZ(List<? extends Aweme> awemeList) {
        String str;
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        for (Aweme aweme : awemeList) {
            ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
            if (chanFeedVideoStruct == null || (str = chanFeedVideoStruct.type) == null) {
                str = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            C1702050uHg.LIZJ(aweme, str);
        }
        StringBuilder sb = new StringBuilder("beforeClassifyData: ");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(awemeList, 10));
        for (Aweme aweme2 : awemeList) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aid:");
            sb2.append(aweme2.getAid());
            sb2.append(", originType:");
            sb2.append(C1702050uHg.LIZ(aweme2));
            sb2.append(",  transType");
            sb2.append(C1702050uHg.LIZIZ(aweme2));
            sb2.append('\n');
            arrayList.add(StringBuilderCache.release(sb2));
        }
        sb.append(arrayList);
        C21331418Td.LIZIZ(sb.toString());
        List<Aweme> listLJFF = LJFF(super.LIZ(LJI(awemeList)));
        StringBuilder sb3 = new StringBuilder("afterClassifyData: ");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(awemeList, 10));
        for (Aweme aweme3 : awemeList) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("aid:");
            sb4.append(aweme3.getAid());
            sb4.append(", originType:");
            sb4.append(C1702050uHg.LIZ(aweme3));
            sb4.append(",  transType");
            sb4.append(C1702050uHg.LIZIZ(aweme3));
            sb4.append('\n');
            arrayList2.add(StringBuilderCache.release(sb4));
        }
        sb3.append(arrayList2);
        C21331418Td.LIZIZ(sb3.toString());
        if (this.LIZJ == LayoutStrategySource.LAYOUT) {
            C1B4R.LIZJ = listLJFF.size() - awemeList.size();
            OutFlowParamsManager outFlowParamsManager = OutFlowParamsManager.LIZ;
            OutFlowParams requestParams = OutFlowParamsManager.LIZIZ();
            int size = listLJFF.size();
            Intrinsics.checkNotNullParameter(requestParams, "requestParams");
            C1B4R.LJII = size;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("pull_type", requestParams.LJFF);
            eventMapBuilderNewBuilder.appendParam("request_count", requestParams.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("origin_feed_size", C1B4R.LIZ);
            if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                C814970VrI c814970VrILJIIIZ = IPadUIService.LIZ.getInstance().LJIIIZ();
                String value = requestParams.LJFF.getValue();
                DuxWindowAdaptManager.INSTANCE.getClass();
                eventMapBuilderNewBuilder.appendParam("request_video_count", c814970VrILJIIIZ.LIZJ(value, DuxWindowAdaptManager.LJIILIIL(null), 0));
            }
            eventMapBuilderNewBuilder.appendParam("final_feed_size", size);
            int i = C1B4R.LIZIZ;
            if (i != 0) {
                eventMapBuilderNewBuilder.appendParam("filter_diff_count", i);
            }
            int i2 = C1B4R.LIZJ;
            if (i2 != 0) {
                eventMapBuilderNewBuilder.appendParam("classify_diff_count", i2);
            }
            int i3 = C1B4R.LIZLLL;
            if (i3 != 0) {
                eventMapBuilderNewBuilder.appendParam("process_diff_count", i3);
            }
            int i4 = C1B4R.LJ;
            if (i4 != 0) {
                eventMapBuilderNewBuilder.appendParam("fast_load_more_cache_count", i4);
            }
            C1B4R.LIZ = 0;
            C1B4R.LIZIZ = 0;
            C1B4R.LIZJ = 0;
            C1B4R.LIZLLL = 0;
            C1B4R.LJ = 0;
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_feed_diff", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.MissCardEventKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.MissCardEventKt", "sendFeedDataDiffEvent", "(Lcom/ss/android/ugc/aweme/ml/video/channel/repository/params/OutFlowParams;I)V", ProfileManager.VERSION);
        }
        return listLJFF;
    }

    public List<Aweme> LJIIIZ(List<? extends Aweme> awemes, CacheFromType fromType) {
        Intrinsics.checkNotNullParameter(awemes, "awemes");
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        ArrayList arrayList = new ArrayList();
        for (Object obj : awemes) {
            if (CardUIUtilsKt.LIZLLL((Aweme) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.take(arrayList, PageLayoutSetting.LJ());
    }
}

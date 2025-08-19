package X;

import Y.ACallableS421S0100000_34;
import Y.AContinuationS314S0200000_34;
import Y.AContinuationS61S0110000_34;
import Y.AContinuationS679S0100000_34;
import bolts.Task;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiExtParams;
import com.ss.android.ugc.aweme.emoji.experiment.GifTabRefreshOptExperiment;
import com.ss.android.ugc.aweme.emoji.experiment.GifTabUpdateSetting;
import com.ss.android.ugc.aweme.emoji.gifemoji.model.TrendingEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741110vIg extends AbstractC1740950vIQ {
    public static long LJII;
    public static long LJIIIIZZ;
    public static boolean LJIIIZ;
    public static final int LJIIJ = ((C1741300vIz) GifTabUpdateSetting.LIZIZ.getValue()).LIZIZ();
    public final String LIZJ;
    public final String LIZLLL;
    public final CopyOnWriteArrayList<Emoji> LJ;
    public List<? extends Emoji> LJFF;
    public boolean LJI;

    @Override // X.AbstractC1740950vIQ
    public final String LIZIZ() {
        return "TRENDING";
    }

    @Override // X.AbstractC1740950vIQ
    public final List<Emoji> LIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC1740950vIQ
    public final void LIZLLL() {
        this.LIZIZ = null;
        this.LJ.clear();
        this.LJFF = CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LJIIIIZZ() {
        InterfaceC1742070vKE interfaceC1742070vKE = this.LIZIZ;
        if (interfaceC1742070vKE != null) {
            interfaceC1742070vKE.LIZ(new C1740410vHY(C1741930vK0.LIZ));
        }
    }

    public final String LJII() {
        if (this.LIZ.getCallerType() == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL);
            sb.append(C1740940vIP.LIZLLL());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZJ);
        sb2.append(C1740940vIP.LIZLLL());
        return StringBuilderCache.release(sb2);
    }

    public final void LJIIIZ() {
        if (!this.LJ.isEmpty()) {
            return;
        }
        List listLIZJ = C2177331A3c.LIZJ(Emoji.class, LJII());
        if (!((ArrayList) listLIZJ).isEmpty()) {
            this.LJ.clear();
            this.LJ.addAll(listLIZJ);
            LJIIIIZZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1741110vIg(EmojiChooseParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZJ = "GIF_EMOJIS";
        this.LIZLLL = "GIF_COMMENT_EMOJIS";
        this.LJ = new CopyOnWriteArrayList<>();
    }

    public final void LJIIJJI(List<TrendingEmoji> list) {
        if (list != null && !list.isEmpty()) {
            this.LJ.clear();
            this.LJ.addAll(list);
        } else {
            this.LJ.clear();
            this.LJ.addAll(C2177331A3c.LIZJ(Emoji.class, LJII()));
        }
        this.LJFF = C1739920vGl.LIZ().LIZIZ();
        LJIIIZ = false;
    }

    @Override // X.AbstractC1740950vIQ
    public final void LJI(AbstractC1741360vJ5 fetchReason) {
        Intrinsics.checkNotNullParameter(fetchReason, "fetchReason");
        String awemeId = null;
        if (Intrinsics.areEqual(fetchReason, C1741990vK6.LIZ)) {
            if (this.LIZ.isIMScene()) {
                if (!(!this.LJ.isEmpty())) {
                    IMLog.i("EmoticonSourceManager", "Gif表情数据本地拉取");
                    List listLIZJ = C2177331A3c.LIZJ(Emoji.class, LJII());
                    if (((ArrayList) listLIZJ).isEmpty()) {
                        IMLog.i("EmoticonSourceManager", "无磁盘缓存，Gif表情数据拉取");
                        int callerType = this.LIZ.getCallerType();
                        EmojiChooseParams emojiChooseParams = this.LIZ;
                        boolean z = emojiChooseParams.showLastEmoji;
                        EmojiExtParams emojiExtParams = emojiChooseParams.extParams;
                        if (emojiExtParams != null) {
                            awemeId = emojiExtParams.getAwemeId();
                        }
                        LJIIJ(callerType, awemeId, z);
                        return;
                    }
                    this.LJ.clear();
                    this.LJ.addAll(listLIZJ);
                    this.LJFF = C1739920vGl.LIZ().LIZIZ();
                    return;
                }
                return;
            }
            int callerType2 = this.LIZ.getCallerType();
            EmojiChooseParams emojiChooseParams2 = this.LIZ;
            boolean z2 = emojiChooseParams2.showLastEmoji;
            EmojiExtParams emojiExtParams2 = emojiChooseParams2.extParams;
            if (emojiExtParams2 != null) {
                awemeId = emojiExtParams2.getAwemeId();
            }
            LJIIJ(callerType2, awemeId, z2);
            return;
        }
        if (!Intrinsics.areEqual(fetchReason, C1741950vK2.LIZ) && !Intrinsics.areEqual(fetchReason, C1741960vK3.LIZ) && !Intrinsics.areEqual(fetchReason, new AbstractC1741360vJ5() { // from class: X.0vK4
        }) && !Intrinsics.areEqual(fetchReason, C1742000vK7.LIZ)) {
            return;
        }
        int callerType3 = this.LIZ.getCallerType();
        EmojiChooseParams emojiChooseParams3 = this.LIZ;
        boolean z3 = emojiChooseParams3.showLastEmoji;
        EmojiExtParams emojiExtParams3 = emojiChooseParams3.extParams;
        if (emojiExtParams3 != null) {
            awemeId = emojiExtParams3.getAwemeId();
        }
        LJIIJ(callerType3, awemeId, z3);
    }

    @Override // X.AbstractC1740950vIQ
    public final Integer LJ(ResourcesListAggregationResponse resourcesListAggregationResponse, boolean z) {
        C1741380vJ7 gifEmojis;
        if (this.LIZ.isCommentScene()) {
            return -1;
        }
        this.LJI = false;
        if (resourcesListAggregationResponse != null) {
            gifEmojis = resourcesListAggregationResponse.getGifEmojis();
        } else {
            gifEmojis = null;
        }
        if (z && gifEmojis != null) {
            List<TrendingEmoji> listLIZ = gifEmojis.LIZ();
            if (listLIZ != null && (!listLIZ.isEmpty())) {
                Iterator<TrendingEmoji> it = listLIZ.iterator();
                while (it.hasNext()) {
                    it.next().setLogPb(resourcesListAggregationResponse.getLogPb());
                }
                IMLog.i("EmoticonSourceManager", "聚合接口更新Gif数据");
                C2177331A3c.LJ(LJII(), listLIZ);
                LJII = System.currentTimeMillis();
                LJIIJJI(listLIZ);
                LJIIIIZZ();
                return 1;
            }
            LJIIIIZZ();
            return -1;
        }
        if (!this.LJ.isEmpty()) {
            return 2;
        }
        LJIIJJI(null);
        LJIIIIZZ();
        return 2;
    }

    public final void LJIIJ(int i, String str, boolean z) {
        String str2;
        if (!C1740940vIP.LJ()) {
            return;
        }
        boolean z2 = false;
        if (this.LIZ.isIMScene()) {
            if (z && (CollectionUtils.isEmpty(this.LJFF) || LJIIIZ)) {
                Task.call(new ACallableS421S0100000_34(this, 8), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS679S0100000_34(this, 8), Task.UI_THREAD_EXECUTOR);
            }
            if (((Number) GifTabRefreshOptExperiment.LIZ.getValue()).intValue() != 0 && this.LIZ.getCallerType() == 0 && System.currentTimeMillis() - LJII > ((C1741300vIz) GifTabUpdateSetting.LIZIZ.getValue()).LIZJ()) {
                z2 = true;
            } else {
                LJIIIZ();
                if (!this.LJ.isEmpty()) {
                    return;
                }
            }
        } else if (LJIIIIZZ > 0) {
            LJIIIZ();
            if (!this.LJ.isEmpty()) {
                return;
            }
        }
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            Task.call(new ACallableS421S0100000_34(this, 9), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS679S0100000_34(this, 9), Task.UI_THREAD_EXECUTOR);
            return;
        }
        if (this.LJI) {
            return;
        }
        if (i == 1) {
            str2 = UGCMonitor.EVENT_COMMENT;
        } else {
            str2 = "im";
        }
        C1741500vJJ c1741500vJJ = new C1741500vJJ();
        String str3 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.emoji.emoticonpanel.page.gif.GifEmojiSource$tryLoadEmojis$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }).second;
        this.LJI = true;
        c1741500vJJ.LIZJ();
        if (this.LIZ.isIMScene()) {
            LJII = System.currentTimeMillis();
        } else {
            LJIIIIZZ = System.currentTimeMillis();
        }
        IMLog.i("EmoticonSourceManager", "请求Gif表情数据");
        EmojiApiUtil.LIZ.getTrendingEmojis(str3, 0, LJIIJ, str2, str).continueWith(new AContinuationS314S0200000_34(this, c1741500vJJ, 2), Task.BACKGROUND_EXECUTOR).continueWith(new AContinuationS61S0110000_34(this, z2, 0), Task.UI_THREAD_EXECUTOR);
    }
}

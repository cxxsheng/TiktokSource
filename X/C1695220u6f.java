package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.ugc.aweme.SeriesHighlight;
import com.ss.ugc.aweme.SeriesMaterialInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u6f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695220u6f {
    public final String LIZ;
    public final String LIZIZ;
    public final List<C03O2> LIZJ;
    public final Map<String, String> LIZLLL;
    public final C1697180u9p LJ;
    public Aweme LJFF;
    public Object LJI;
    public final List<String> LJII;
    public boolean LJIIIIZZ;

    public final void LIZ(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZLLL.putAll(map);
    }

    public final void LJ(Object obj) {
        final C1695330u6q c1695330u6q;
        final String str = this.LIZ;
        if (str != null && (obj instanceof C1695330u6q) && (c1695330u6q = (C1695330u6q) obj) != null) {
            Object obj2 = c1695330u6q.LJIL;
            if (obj2 instanceof Aweme) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
                LIZLLL((Aweme) obj2);
            } else {
                ((ArrayList) this.LIZJ).add(new C03O2(c1695330u6q, str) { // from class: X.0u6n
                    public final C1695330u6q LIZJ;

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Removed duplicated region for block: B:110:0x0159  */
                    @Override // X.C03O2
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.util.Map<java.lang.String, java.lang.String> LIZIZ() {
                        /*
                            Method dump skipped, instructions count: 750
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1695300u6n.LIZIZ():java.util.Map");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(str, CollectionsKt__CollectionsKt.emptyList());
                        Intrinsics.checkNotNullParameter(str, "scene");
                        this.LIZJ = c1695330u6q;
                    }
                });
            }
        }
        this.LJI = obj;
    }

    public final void LIZLLL(final Aweme aweme) {
        this.LJFF = aweme;
        final String str = this.LIZ;
        if (str != null) {
            ((ArrayList) this.LIZJ).add(new C03O2(str, aweme) { // from class: X.0u32
                public final Aweme LIZJ;

                @Override // X.C03O2
                public final Map<String, String> LIZIZ() {
                    String aid;
                    String authorUid;
                    int seriesCurrentEpisode;
                    String seriesId;
                    LogPbBean logPbBean;
                    String imprId;
                    String imprId2;
                    LogPbBean logPbBean2;
                    Pair[] pairArr = new Pair[2];
                    Aweme aweme2 = this.LIZJ;
                    String str2 = "";
                    if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                        aid = "";
                    }
                    pairArr[0] = TuplesKt.to("ce_current_group_id", aid);
                    Aweme aweme3 = this.LIZJ;
                    if (aweme3 == null || (authorUid = aweme3.getAuthorUid()) == null) {
                        authorUid = "";
                    }
                    pairArr[1] = TuplesKt.to("author_id", authorUid);
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    Aweme aweme4 = this.LIZJ;
                    if (aweme4 != null && (logPbBean = aweme4.logPb) != null && (imprId = logPbBean.getImprId()) != null && imprId.length() != 0) {
                        Aweme aweme5 = this.LIZJ;
                        if (aweme5 == null || (logPbBean2 = aweme5.logPb) == null || (imprId2 = logPbBean2.getImprId()) == null) {
                            imprId2 = "";
                        }
                        mapMutableMapOf.put("impr_id", imprId2);
                    }
                    Aweme aweme6 = this.LIZJ;
                    long currentPosition = -1;
                    if (aweme6 != null && !C1692520u2J.LIZIZ.LJFF(aweme6)) {
                        currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                    }
                    if (mapMutableMapOf != null) {
                        String strValueOf = String.valueOf(currentPosition);
                        if (strValueOf == null) {
                            strValueOf = "";
                        }
                        mapMutableMapOf.put("play_video_duration", strValueOf);
                    }
                    C649602Yp c649602Yp = C649602Yp.LIZIZ;
                    Aweme aweme7 = this.LIZJ;
                    if (aweme7 != null && (seriesId = aweme7.getSeriesId()) != null) {
                        str2 = seriesId;
                    }
                    Aweme aweme8 = this.LIZJ;
                    if (aweme8 != null) {
                        seriesCurrentEpisode = (int) aweme8.getSeriesCurrentEpisode();
                    } else {
                        seriesCurrentEpisode = -1;
                    }
                    String strLIZIZ = c649602Yp.LIZIZ(seriesCurrentEpisode, str2);
                    if (strLIZIZ.length() > 0 && mapMutableMapOf != null) {
                        mapMutableMapOf.put("req_id", strLIZIZ);
                    }
                    return mapMutableMapOf;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(str, CollectionsKt__CollectionsJVMKt.listOf(new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"ce_current_group_id", "author_id"}))));
                    Intrinsics.checkNotNullParameter(str, "scene");
                    this.LIZJ = aweme;
                }
            });
            if (aweme != null) {
                if (aweme.seriesInfo != null) {
                    ((ArrayList) this.LIZJ).add(new C03O2(str, aweme) { // from class: X.0u2y
                        public final Aweme LIZJ;

                        @Override // X.C03O2
                        public final Map<String, String> LIZIZ() {
                            String str2;
                            String string;
                            String str3;
                            SeriesMaterialInfo seriesMaterialInfo;
                            String string2;
                            SeriesStructV2 seriesStructV2;
                            SeriesStructV2 seriesStructV22;
                            SeriesStatsStruct seriesStatsStruct;
                            SeriesStructV2 seriesStructV23;
                            if (C1695870u7i.LIZ(this.LIZJ)) {
                                Aweme aweme2 = this.LIZJ;
                                if (aweme2 != null) {
                                    SeriesHighlight seriesHighlight = aweme2.seriesHighlight;
                                }
                            } else {
                                Aweme aweme3 = this.LIZJ;
                                if (aweme3 != null) {
                                    aweme3.getAid();
                                }
                            }
                            Pair[] pairArr = new Pair[5];
                            pairArr[0] = TuplesKt.to("ce_content_type", "playlet");
                            Aweme aweme4 = this.LIZJ;
                            String str4 = "";
                            if (aweme4 == null || (seriesStructV23 = aweme4.seriesInfo) == null || (str2 = seriesStructV23.seriesId) == null) {
                                str2 = "";
                            }
                            pairArr[1] = TuplesKt.to("ce_content_id", str2);
                            Aweme aweme5 = this.LIZJ;
                            if (aweme5 == null || (seriesStructV22 = aweme5.seriesInfo) == null || (seriesStatsStruct = seriesStructV22.stats) == null || (string = Long.valueOf(seriesStatsStruct.currentEpisode).toString()) == null) {
                                string = "";
                            }
                            pairArr[2] = TuplesKt.to("episode_rank", string);
                            Aweme aweme6 = this.LIZJ;
                            if (aweme6 == null || (seriesStructV2 = aweme6.seriesInfo) == null || (str3 = seriesStructV2.seriesId) == null) {
                                str3 = "";
                            }
                            pairArr[3] = TuplesKt.to("playlet_id", str3);
                            Aweme aweme7 = this.LIZJ;
                            if (aweme7 != null && (seriesMaterialInfo = aweme7.seriesMaterialInfo) != null && (string2 = Integer.valueOf(seriesMaterialInfo.materialType).toString()) != null) {
                                str4 = string2;
                            }
                            pairArr[4] = TuplesKt.to("ce_material_type", str4);
                            return MapsKt__MapsKt.mapOf(pairArr);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(str, CollectionsKt__CollectionsJVMKt.listOf(new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"ce_content_type", "ce_content_id"}))));
                            Intrinsics.checkNotNullParameter(str, "scene");
                            this.LIZJ = aweme;
                        }
                    });
                }
                if (aweme != null) {
                    if (aweme.lvideoBrief != null) {
                        ((ArrayList) this.LIZJ).add(new C03O2(str, aweme) { // from class: X.0tzu
                            public final Aweme LIZJ;

                            /* JADX WARN: Removed duplicated region for block: B:75:0x0149  */
                            @Override // X.C03O2
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.util.Map<java.lang.String, java.lang.String> LIZIZ() {
                                /*
                                    Method dump skipped, instructions count: 332
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1691030tzu.LIZIZ():java.util.Map");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(str, CollectionsKt__CollectionsJVMKt.listOf(new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"ce_content_type", "ce_content_id"}))));
                                Intrinsics.checkNotNullParameter(str, "scene");
                                this.LIZJ = aweme;
                            }
                        });
                    }
                    if (aweme != null) {
                        if (aweme.getMixInfo() != null) {
                            ((ArrayList) this.LIZJ).add(new C03O2(str, aweme) { // from class: X.0tzv
                                public final Aweme LIZJ;

                                @Override // X.C03O2
                                public final Map<String, String> LIZIZ() {
                                    String str2;
                                    MixStruct mixInfo;
                                    Pair[] pairArr = new Pair[2];
                                    pairArr[0] = TuplesKt.to("ce_content_type", "compilation");
                                    Aweme aweme2 = this.LIZJ;
                                    if (aweme2 == null || (mixInfo = aweme2.getMixInfo()) == null || (str2 = mixInfo.mixId) == null) {
                                        str2 = "";
                                    }
                                    pairArr[1] = TuplesKt.to("ce_content_id", str2);
                                    return MapsKt__MapsKt.mapOf(pairArr);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(str, CollectionsKt__CollectionsJVMKt.listOf(new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"ce_content_type", "ce_content_id"}))));
                                    Intrinsics.checkNotNullParameter(str, "scene");
                                    this.LIZJ = aweme;
                                }
                            });
                        }
                        if (aweme != null) {
                            if (aweme.seriesInfo == null) {
                                if (aweme != null) {
                                    if (aweme.lvideoBrief == null) {
                                        if (aweme != null) {
                                            if (aweme.getMixInfo() == null) {
                                                if (aweme != null) {
                                                    if (aweme.chargeInfo != null) {
                                                        ((ArrayList) this.LIZJ).add(new C03O2(str, aweme) { // from class: X.032i
                                                            public final Aweme LIZJ;

                                                            @Override // X.C03O2
                                                            public final Map<String, String> LIZIZ() {
                                                                String aid;
                                                                Pair[] pairArr = new Pair[2];
                                                                pairArr[0] = TuplesKt.to("ce_content_type", UGCMonitor.TYPE_VIDEO);
                                                                Aweme aweme2 = this.LIZJ;
                                                                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                                                                    aid = "";
                                                                }
                                                                pairArr[1] = TuplesKt.to("ce_content_id", aid);
                                                                return MapsKt__MapsKt.mapOf(pairArr);
                                                            }

                                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                            {
                                                                super(str, CollectionsKt__CollectionsJVMKt.listOf(new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"ce_content_id", "ce_content_type"}))));
                                                                Intrinsics.checkNotNullParameter(str, "scene");
                                                                this.LIZJ = aweme;
                                                            }
                                                        });
                                                    }
                                                } else {
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                } else {
                                    return;
                                }
                            }
                            if (aweme != null) {
                                ((ArrayList) this.LIZJ).add(new C03O2(str, aweme) { // from class: X.0u6Y
                                    public final Aweme LIZJ;

                                    @Override // X.C03O2
                                    public final Map<String, String> LIZIZ() {
                                        return new C1695130u6W(this.LIZJ).LIZ().LIZ();
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(str, CollectionsKt__CollectionsJVMKt.listOf(new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"ce_content_pany_type", "ce_item_pany_type", "ce_item_pany_status", "ce_item_succ_type"}))));
                                        Intrinsics.checkNotNullParameter(str, "scene");
                                        this.LIZJ = aweme;
                                    }
                                });
                            }
                        }
                    }
                }
            }
        }
    }

    public C1695220u6f(String str, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = str;
        this.LIZIZ = eventName;
        this.LIZJ = new ArrayList();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new C1697180u9p();
        this.LJII = new ArrayList();
    }

    public final MobTrackerChain LIZIZ(boolean z, boolean z2) {
        String str = this.LIZ;
        C1697180u9p c1697180u9p = this.LJ;
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str);
        Aweme aweme = this.LJFF;
        String strLJFF = C1697140u9l.LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        return new MobTrackerChain(str, c1697180u9p, interfaceC1697150u9mLJIIIIZZ, aweme, strLJFF, this.LIZIZ, C1697140u9l.LJII(this.LIZ, z, z2), this.LIZLLL, this.LIZJ, this.LJII, this.LJI, this.LJIIIIZZ, z2);
    }
}

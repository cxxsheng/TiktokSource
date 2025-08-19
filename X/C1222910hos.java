package X;

import X.C1222910hos;
import X.C1222930hou;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.commodity.api.ActionReportConfig;
import com.ss.android.ugc.aweme.discover.commodity.helper.RealTimeRankPitayaHelper;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0hos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1222910hos {
    public static final Map<Integer, C1222910hos> LJI = new LinkedHashMap();
    public static final LinkedList<Integer> LJII = new LinkedList<>();
    public boolean LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final Gson LIZ = new Gson();
    public final PriorityQueue<C1222920hot> LJ = new PriorityQueue<>(10, new Comparator<C1222920hot>() { // from class: X.0hox
        @Override // java.util.Comparator
        public final int compare(C1222920hot c1222920hot, C1222920hot c1222920hot2) {
            long jLIZIZ;
            C1222920hot c1222920hot3 = c1222920hot;
            C1222920hot c1222920hot4 = c1222920hot2;
            if (c1222920hot3 != null) {
                long jLIZIZ2 = c1222920hot3.LIZIZ();
                if (c1222920hot4 != null) {
                    jLIZIZ = c1222920hot4.LIZIZ();
                } else {
                    jLIZIZ = 0;
                }
                return Intrinsics.compare(jLIZIZ2, jLIZIZ);
            }
            return 0;
        }
    });
    public final PriorityQueue<C1222930hou> LJFF = new PriorityQueue<>(10, new Comparator<C1222930hou>() { // from class: X.0how
        @Override // java.util.Comparator
        public final int compare(C1222930hou c1222930hou, C1222930hou c1222930hou2) {
            long jLIZ;
            C1222930hou c1222930hou3 = c1222930hou;
            C1222930hou c1222930hou4 = c1222930hou2;
            if (c1222930hou3 != null) {
                long jLIZ2 = c1222930hou3.LIZ();
                if (c1222930hou4 != null) {
                    jLIZ = c1222930hou4.LIZ();
                } else {
                    jLIZ = 0;
                }
                return Intrinsics.compare(jLIZ2, jLIZ);
            }
            return 0;
        }
    });

    public final String LIZJ() {
        Object valueForKey;
        IKVStore iKVStoreCreateInMemoryKVStore;
        if (C1181720gkR.LIZ()) {
            try {
                try {
                    try {
                        System.currentTimeMillis();
                        IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                        if (featureCore != null && (iKVStoreCreateInMemoryKVStore = featureCore.createInMemoryKVStore("douyin_clientai_ecom_feature")) != null) {
                            valueForKey = iKVStoreCreateInMemoryKVStore.getValueForKey("pitaya_douyin_feature_search_in_mall_key");
                        } else {
                            valueForKey = null;
                        }
                        if (valueForKey instanceof JSONArray) {
                            C0Z1B.LIZ((JSONArray) valueForKey, new Function1<JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.discover.commodity.helper.RealTimeRankManager$insertPitayaFeature$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                                    Long lValueOf;
                                    JSONObject it = jSONObject;
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    C1222930hou c1222930hou = new C1222930hou();
                                    c1222930hou.LJ(it.optLong("ts"));
                                    c1222930hou.LJFF(it.optInt("type"));
                                    c1222930hou.LIZLLL(it.optInt("rank"));
                                    c1222930hou.LIZJ(it.optLong("doc_id"));
                                    c1222930hou.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(it.optString("detail"))));
                                    C1222910hos c1222910hos = this.this$0;
                                    if (c1222910hos.LIZIZ && c1222910hos.LIZJ > 0) {
                                        if (c1222910hos.LJFF.contains(c1222930hou)) {
                                            CollectionsKt___CollectionsKt.elementAt(c1222910hos.LJFF, CollectionsKt___CollectionsKt.indexOf(c1222910hos.LJFF, c1222930hou));
                                        } else if (c1222910hos.LJFF.size() < c1222910hos.LIZJ) {
                                            c1222910hos.LJFF.offer(c1222930hou);
                                        } else {
                                            C1222930hou c1222930houPoll = c1222910hos.LJFF.poll();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("addDocActionInfo: queue is full, drop oldest action info: ");
                                            if (c1222930houPoll != null) {
                                                lValueOf = Long.valueOf(c1222930houPoll.LIZ());
                                            } else {
                                                lValueOf = null;
                                            }
                                            sb.append(lValueOf);
                                            sb.append(", add new actionInfo");
                                            Logger.d("RealTimeRankManager", StringBuilderCache.release(sb));
                                            c1222910hos.LJFF.offer(c1222930hou);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.h.rea18", "inspifea", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } catch (Error e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.com5.h.rea18", "inspifea", "java/lang/Error", ProfileManager.VERSION);
                }
            } finally {
                RealTimeRankPitayaHelper.LIZIZ("loadmore");
            }
        }
        C1222900hor c1222900hor = new C1222900hor();
        c1222900hor.LIZIZ(CollectionsKt___CollectionsKt.toList(this.LJ));
        c1222900hor.LIZ(CollectionsKt___CollectionsKt.toList(this.LJFF));
        String json = GsonProtectorUtils.toJson(this.LIZ, c1222900hor);
        Intrinsics.checkNotNull(json);
        return json;
    }

    public final void LIZLLL(ActionReportConfig actionReportConfig) {
        if (actionReportConfig != null) {
            this.LIZIZ = actionReportConfig.getNeedReportDocAction();
            this.LIZJ = actionReportConfig.getReportActionWindSize();
            this.LIZLLL = actionReportConfig.getReportShowWindSize();
            this.LJ.clear();
            this.LJFF.clear();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0hoy, java.lang.Object] */
    public final void LIZ(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Long lValueOf;
        if (this.LIZIZ && this.LIZJ > 0 && searchAggregateCommodity != null) {
            C1222930hou c1222930hou = new C1222930hou();
            c1222930hou.LIZJ(searchAggregateCommodity.getDocId());
            c1222930hou.LIZLLL(i);
            c1222930hou.LJ(System.currentTimeMillis());
            c1222930hou.LJFF(1);
            ?? r1 = new Object() { // from class: X.0hoy

                @SerializedName("event_log")
                public String LIZ = "";

                public final void LIZ(String str) {
                    this.LIZ = str;
                }
            };
            r1.LIZ(searchAggregateCommodity.getEventLog());
            c1222930hou.LIZIZ(GsonProtectorUtils.toJson(this.LIZ, (Object) r1));
            if (this.LJFF.contains(c1222930hou)) {
                CollectionsKt___CollectionsKt.elementAt(this.LJFF, CollectionsKt___CollectionsKt.indexOf(this.LJFF, c1222930hou));
                return;
            }
            if (this.LJFF.size() < this.LIZJ) {
                this.LJFF.offer(c1222930hou);
                return;
            }
            C1222930hou c1222930houPoll = this.LJFF.poll();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addDocActionInfo: queue is full, drop oldest action info: ");
            if (c1222930houPoll != null) {
                lValueOf = Long.valueOf(c1222930houPoll.LIZ());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(", add new actionInfo");
            Logger.d("RealTimeRankManager", StringBuilderCache.release(sb));
            this.LJFF.offer(c1222930hou);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0hov, java.lang.Object] */
    public final void LIZIZ(SearchAggregateCommodity searchAggregateCommodity, int i) {
        Long lValueOf;
        if (this.LIZIZ && this.LIZLLL > 0 && searchAggregateCommodity != null) {
            C1222920hot c1222920hot = new C1222920hot();
            c1222920hot.LIZLLL(searchAggregateCommodity.getDocId());
            c1222920hot.LJ(i);
            c1222920hot.LJFF(System.currentTimeMillis());
            c1222920hot.LJI();
            ?? r1 = new Object() { // from class: X.0hov

                @SerializedName("count")
                public int LIZ;

                @SerializedName("event_log")
                public String LIZIZ = "";

                public final int LIZ() {
                    return this.LIZ;
                }

                public final void LIZIZ(int i2) {
                    this.LIZ = i2;
                }

                public final void LIZJ(String str) {
                    this.LIZIZ = str;
                }
            };
            r1.LIZIZ(1);
            r1.LIZJ(searchAggregateCommodity.getEventLog());
            c1222920hot.LIZJ(GsonProtectorUtils.toJson(this.LIZ, (Object) r1));
            if (this.LJ.contains(c1222920hot)) {
                C1222920hot c1222920hot2 = (C1222920hot) CollectionsKt___CollectionsKt.elementAt(this.LJ, CollectionsKt___CollectionsKt.indexOf(this.LJ, c1222920hot));
                c1222920hot2.LJFF(System.currentTimeMillis());
                C1222940hov c1222940hov = (C1222940hov) GsonProtectorUtils.fromJson(this.LIZ, c1222920hot2.LIZ(), C1222940hov.class);
                if (c1222940hov != null) {
                    c1222940hov.LIZIZ(c1222940hov.LIZ() + 1);
                }
                c1222920hot2.LIZJ(GsonProtectorUtils.toJson(this.LIZ, c1222940hov));
                return;
            }
            if (this.LJ.size() < this.LIZLLL) {
                this.LJ.offer(c1222920hot);
                return;
            }
            C1222920hot c1222920hotPoll = this.LJ.poll();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addDocShowInfo: queue is full, drop oldest show info: ");
            if (c1222920hotPoll != null) {
                lValueOf = Long.valueOf(c1222920hotPoll.LIZIZ());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(", add new showInfo");
            Logger.d("RealTimeRankManager", StringBuilderCache.release(sb));
            this.LJ.offer(c1222920hot);
        }
    }
}

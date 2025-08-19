package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.optimize.ResponseStatus;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Z7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898690Z7g {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final HashSet<C898780Z7p> LIZLLL;
    public final HashSet<Set<C898780Z7p>> LJ;
    public final HashSet<Set<C898780Z7p>> LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;

    public final void LIZ() throws JSONException {
        Object objValueOf;
        int i;
        Object objValueOf2;
        Object objValueOf3;
        Object objValueOf4;
        Object objValueOf5;
        Object objValueOf6;
        JSONObject jSONObject = new JSONObject();
        String str = this.LIZJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        jSONObject.put(Scene.SCENE_SERVICE, str);
        String str3 = this.LIZ;
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("keyword", str3);
        String str4 = this.LIZIZ;
        if (str4 != null) {
            str2 = str4;
        }
        jSONObject.put("search_source", str2);
        Iterator<C898780Z7p> it = this.LIZLLL.iterator();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            C898780Z7p next = it.next();
            int i5 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C898780Z7p c898780Z7p = next;
            jSONObject.put("card_type_name_" + i3, c898780Z7p.LIZ);
            int i6 = c898780Z7p.LIZIZ;
            i2 += i6;
            int i7 = c898780Z7p.LIZJ;
            i4 += i7;
            if (i6 == 0) {
                objValueOf6 = 0;
            } else {
                objValueOf6 = Float.valueOf(i7 / i6);
            }
            jSONObject.put("card_type_name_" + i3 + "_hit_ratio", objValueOf6);
            i3 = i5;
        }
        if (i2 == 0) {
            objValueOf = 0;
        } else {
            objValueOf = Float.valueOf(i4 / i2);
        }
        jSONObject.put("hit_ratio", objValueOf);
        if (i2 == 0) {
            i = 0;
        } else {
            i = 1;
        }
        jSONObject.put("has_data", i);
        Iterator<Set<C898780Z7p>> it2 = this.LJ.iterator();
        int i8 = 0;
        while (it2.hasNext()) {
            Set<C898780Z7p> next2 = it2.next();
            int i9 = i8 + 1;
            if (i8 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            for (Object obj : next2) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C898780Z7p c898780Z7p2 = (C898780Z7p) obj;
                jSONObject.put("forcast_chunk_" + i8 + "_card_type_name_" + i11, c898780Z7p2.LIZ);
                int i14 = c898780Z7p2.LIZIZ;
                i10 += i14;
                int i15 = c898780Z7p2.LIZJ;
                i12 += i15;
                if (i14 == 0) {
                    objValueOf5 = 0;
                } else {
                    objValueOf5 = Float.valueOf(i15 / i14);
                }
                jSONObject.put("forcast_chunk_" + i8 + "_card_type_name_" + i11 + "_hit_ratio", objValueOf5);
                i11 = i13;
            }
            if (i10 == 0) {
                objValueOf4 = 0;
            } else {
                objValueOf4 = Float.valueOf(i12 / i10);
            }
            jSONObject.put("forcast_chunk_" + i8 + "_hit_ratio", objValueOf4);
            i8 = i9;
        }
        Iterator<Set<C898780Z7p>> it3 = this.LJFF.iterator();
        int i16 = 0;
        while (it3.hasNext()) {
            Set<C898780Z7p> next3 = it3.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            for (Object obj2 : next3) {
                int i21 = i19 + 1;
                if (i19 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C898780Z7p c898780Z7p3 = (C898780Z7p) obj2;
                jSONObject.put("real_data_chunk_" + i16 + "_card_type_name_" + i19, c898780Z7p3.LIZ);
                int i22 = c898780Z7p3.LIZIZ;
                i18 += i22;
                int i23 = c898780Z7p3.LIZJ;
                i20 += i23;
                if (i22 == 0) {
                    objValueOf3 = 0;
                } else {
                    objValueOf3 = Float.valueOf(i23 / i22);
                }
                jSONObject.put("real_data_chunk_" + i16 + "_card_type_name_" + i19 + "_hit_ratio", objValueOf3);
                i19 = i21;
            }
            if (i18 == 0) {
                objValueOf2 = 0;
            } else {
                objValueOf2 = Float.valueOf(i20 / i18);
            }
            jSONObject.put("real_data_chunk_" + i16 + "_hit_ratio", objValueOf2);
            i16 = i17;
        }
        jSONObject.put("forecast_cost", this.LJII - this.LJI);
        jSONObject.put("remaining_time_for_preload", this.LJIIIIZZ - this.LJII);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_preload_forecast_monitor", jSONObject, "com.ss.android.ugc.aweme.search.optimize.preload.monitor.SearchPreloadForecastMonitorMob", "com.ss.android.ugc.aweme.search.optimize.preload.monitor.SearchPreloadForecastMonitorMob", "sendEvent", "()V", "0");
    }

    public final void LIZIZ(ResponseStatus responseStatus, Set<C898780Z7p> preloadConfigHitStatus) {
        Intrinsics.checkNotNullParameter(responseStatus, "responseStatus");
        Intrinsics.checkNotNullParameter(preloadConfigHitStatus, "preloadConfigHitStatus");
        int[] iArr = C898730Z7k.LIZ;
        int i = iArr[responseStatus.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4 && this.LJIIIIZZ == 0) {
                    long j = this.LJIIIZ;
                    if (j > 0) {
                        this.LJIIIIZZ = j;
                        this.LJIIIZ = 0L;
                    } else {
                        this.LJIIIIZZ = System.currentTimeMillis();
                        this.LJIIIZ = 0L;
                    }
                }
            } else {
                this.LJIIIZ = System.currentTimeMillis();
            }
        } else if (this.LJIIIIZZ == 0) {
            this.LJIIIIZZ = System.currentTimeMillis();
        }
        if (preloadConfigHitStatus.isEmpty()) {
            return;
        }
        int i2 = iArr[responseStatus.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        this.LIZLLL.addAll(preloadConfigHitStatus);
                        return;
                    }
                    return;
                }
                this.LJ.add(preloadConfigHitStatus);
                return;
            }
            this.LIZLLL.addAll(preloadConfigHitStatus);
            this.LJFF.add(preloadConfigHitStatus);
            return;
        }
        this.LIZLLL.addAll(preloadConfigHitStatus);
    }

    public C898690Z7g(String keyword, String searchSource, String scene) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = keyword;
        this.LIZIZ = searchSource;
        this.LIZJ = scene;
        this.LIZLLL = new HashSet<>();
        this.LJ = new HashSet<>();
        this.LJFF = new HashSet<>();
    }
}

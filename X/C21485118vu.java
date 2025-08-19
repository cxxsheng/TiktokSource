package X;

import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.18vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21485118vu extends AbstractC945640abf {
    public final Function0<RewardedAdTimer> LIZIZ;
    public final Function0<C21489918wg> LIZJ;
    public final int LIZLLL;
    public Aweme LJ;
    public final Map<String, C1920300zxh> LJFF;
    public Disposable LJI;

    public final boolean LIZJ() {
        boolean z;
        String drawRewardLivePendantUrl;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LJ);
        if (awemeRawAdLIZIZ != null && (drawRewardLivePendantUrl = awemeRawAdLIZIZ.getDrawRewardLivePendantUrl()) != null && drawRewardLivePendantUrl.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // X.AbstractC945640abf
    public final Map<String, BaseStatefulMethod.Provider> LIZ() {
        List<IJsBridgeMethod> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new IJsBridgeMethod[]{new C21483318vc(new InterfaceC21483218vb() { // from class: X.18vv
            /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
            @Override // X.InterfaceC21483218vb
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C21483418vd create(java.lang.String r14) {
                /*
                    r13 = this;
                    X.18vu r0 = r13.LIZ
                    kotlin.jvm.functions.Function0<com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer> r0 = r0.LIZIZ
                    java.lang.Object r6 = r0.invoke()
                    com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer r6 = (com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer) r6
                    r2 = 0
                    if (r6 == 0) goto Lb9
                    boolean r0 = r6.LIZIZ()
                    if (r0 != 0) goto Lb9
                    if (r14 == 0) goto Lb9
                    X.18vu r0 = r13.LIZ
                    boolean r0 = r0.LIZJ()
                    if (r0 == 0) goto Lb9
                    X.18vu r0 = r13.LIZ
                    java.util.Map<java.lang.String, X.0zxh> r0 = r0.LJFF
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.lang.Object r0 = r0.get(r14)
                    if (r0 != 0) goto L35
                    X.18vu r0 = r13.LIZ
                    java.util.Map<java.lang.String, X.0zxh> r1 = r0.LJFF
                    X.0zxh r0 = new X.0zxh
                    r0.<init>(r2)
                    r1.put(r14, r0)
                L35:
                    X.18vu r0 = r13.LIZ
                    java.util.Map<java.lang.String, X.0zxh> r0 = r0.LJFF
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.lang.Object r2 = r0.get(r14)
                    X.0zxh r2 = (X.C1920300zxh) r2
                    if (r2 == 0) goto L49
                    long r0 = r6.LIZ
                    r2.LIZIZ = r0
                    r2.LIZ = r0
                L49:
                    X.18vu r0 = r13.LIZ
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJ
                    r9 = 0
                    if (r0 == 0) goto Lb7
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(r0)
                    if (r0 == 0) goto Lb7
                    java.lang.String r0 = r0.getIdStr()
                L5a:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r0)
                    r2 = 0
                    if (r0 == 0) goto La3
                    X.18vu r0 = r13.LIZ
                    kotlin.jvm.functions.Function0<X.18wg> r0 = r0.LIZJ
                    java.lang.Object r0 = r0.invoke()
                    X.18wg r0 = (X.C21489918wg) r0
                    if (r0 == 0) goto Lb4
                    long r4 = r0.LJ
                L70:
                    r0 = 30000(0x7530, double:1.4822E-319)
                    long r0 = r0 - r4
                    X.18vd r7 = new X.18vd
                    boolean r4 = r6.LIZIZ()
                    r8 = r4 ^ 1
                    X.18vu r4 = r13.LIZ
                    com.ss.android.ugc.aweme.feed.model.Aweme r4 = r4.LJ
                    if (r4 == 0) goto L8b
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r4 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
                    if (r4 == 0) goto L8b
                    java.lang.String r9 = r4.getDrawRewardLivePendantUrl()
                L8b:
                    long r4 = r6.LIZIZ
                    java.lang.Long r10 = java.lang.Long.valueOf(r4)
                    long r4 = r6.LIZ
                    java.lang.Long r11 = java.lang.Long.valueOf(r4)
                    long r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
                    java.lang.Long r12 = java.lang.Long.valueOf(r0)
                    r7.<init>(r8, r9, r10, r11, r12)
                    return r7
                La3:
                    X.18vu r0 = r13.LIZ
                    java.util.Map<java.lang.String, X.0zxh> r0 = r0.LJFF
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.lang.Object r0 = r0.get(r14)
                    X.0zxh r0 = (X.C1920300zxh) r0
                    if (r0 == 0) goto Lb4
                    long r4 = r0.LIZJ
                    goto L70
                Lb4:
                    r4 = 0
                    goto L70
                Lb7:
                    r0 = r9
                    goto L5a
                Lb9:
                    X.18vd r7 = new X.18vd
                    r8 = 0
                    r9 = 0
                    r12 = 30
                    r10 = r9
                    r11 = r9
                    r7.<init>(r8, r9, r10, r11, r12)
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21485218vv.create(java.lang.String):X.18vd");
            }
        }), new C21482518vU(new InterfaceC21483918vi() { // from class: X.18vw
            @Override // X.InterfaceC21483918vi
            public final void LIZ(long j, long j2, String str) {
                C1920300zxh c1920300zxh;
                if (str != null && (c1920300zxh = (C1920300zxh) ((LinkedHashMap) this.LIZ.LJFF).get(str)) != null) {
                    c1920300zxh.LIZJ += j - c1920300zxh.LIZIZ;
                    c1920300zxh.LIZIZ = j;
                }
                RewardedAdTimer rewardedAdTimerInvoke = this.LIZ.LIZIZ.invoke();
                if (rewardedAdTimerInvoke != null) {
                    rewardedAdTimerInvoke.LJI(j);
                }
            }
        }, Integer.valueOf(this.LIZLLL))});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (final IJsBridgeMethod iJsBridgeMethod : listListOf) {
            Pair pair = TuplesKt.to(iJsBridgeMethod.getName(), new BaseStatefulMethod.Provider() { // from class: X.0qtd
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    IJsBridgeMethod iJsBridgeMethod2 = iJsBridgeMethod;
                    Intrinsics.checkNotNullParameter(iJsBridgeMethod2, "<this>");
                    return new C1571800qtb(iJsBridgeMethod2);
                }
            });
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public C21485118vu(Function0 timerProvider, int i, Function0 timeRecordProvider) {
        Intrinsics.checkNotNullParameter(timerProvider, "timerProvider");
        Intrinsics.checkNotNullParameter(timeRecordProvider, "timeRecordProvider");
        this.LIZIZ = timerProvider;
        this.LIZJ = timeRecordProvider;
        this.LIZLLL = i;
        this.LJFF = new LinkedHashMap();
    }
}

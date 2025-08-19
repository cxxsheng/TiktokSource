package X;

import android.animation.AnimatorSet;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.basic.utils.feed.MobUtil;
import com.bytedance.locallife.aweme.groupon.container.api.model.GrouponColumn;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeAdData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.BaseComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.lifecycle.visibility.State;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0boi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C992170boi implements InterfaceC992220bon {
    public final C991430bnW LIZ;
    public final GuessLikeNode LIZIZ;
    public BaseComponentView<? super C992170boi> LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public float LJFF;
    public long LJI;
    public long LJII;
    public final CopyOnWriteArrayList<Pair<View, Pair<AnimatorSet, AnimatorSet>>> LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public final boolean LJIILIIL;
    public final List<State> LJIILJJIL;
    public final List<Runnable> LJIILL;
    public State LJIILLIIL;
    public AwemeRawAd LJIIZILJ;
    public boolean LJIJ;

    public void LJIL() {
    }

    public GuessLikeBizData LJJI() {
        return null;
    }

    public int LJJIIJ() {
        return 0;
    }

    public void LJJIJIIJIL(Map<String, String> selfMap) {
        Intrinsics.checkNotNullParameter(selfMap, "selfMap");
    }

    public boolean LJJIJIL() {
        return false;
    }

    public void LJJIZ(long j, boolean z, long j2, ImageInfo imageInfo, Throwable th) {
    }

    public boolean LJJIIJZLJL() {
        return this.LJIILIIL;
    }

    public final Map<String, String> LJJIIZ() {
        return this.LIZ.LIZJ(null);
    }

    public boolean LJJIJIIJI() {
        if (this.LJII > 0) {
            return true;
        }
        return false;
    }

    public final String LJJIFFI() {
        Object obj;
        Map<String, Object> mapLIZIZ = this.LIZIZ.LIZIZ();
        if (mapLIZIZ != null && (obj = mapLIZIZ.get("card_id")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final boolean LJJIJL() {
        AbstractC991550bni currentViewHolder;
        BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
        if (baseComponentView != null && (currentViewHolder = baseComponentView.getCurrentViewHolder()) != null) {
            return currentViewHolder.h2();
        }
        return this.LJ;
    }

    public void LJJJI() {
        BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
        if (baseComponentView != null && baseComponentView.w) {
            baseComponentView.LJJIJL();
        }
        synchronized (this.LJIILL) {
            ((ArrayList) this.LJIILL).clear();
        }
    }

    public final Integer LJJII() {
        Object obj;
        Map<String, Object> mapLIZIZ = this.LIZIZ.LIZIZ();
        if (mapLIZIZ != null) {
            obj = mapLIZIZ.get("card_type");
        } else {
            obj = null;
        }
        if (obj instanceof Double) {
            return Integer.valueOf((int) ((Number) obj).doubleValue());
        }
        Map<String, Object> mapLIZIZ2 = this.LIZIZ.LIZIZ();
        if (mapLIZIZ2 == null) {
            return null;
        }
        return FormatExtensionKtKt.LIZLLL("card_type", mapLIZIZ2);
    }

    public final void LJJIJLIJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("life_fresh_action_type", "fresh_dual_outer");
        String strLJJIFFI = LJJIFFI();
        if (C1009520cGh.LIZ(strLJJIFFI)) {
            linkedHashMap.put("outer_card_id", strLJJIFFI);
        }
        LJJIJIIJIL(linkedHashMap);
        this.LIZ.LJ("fresh_client_click", linkedHashMap, this);
    }

    public void LJJIL() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("life_fresh_action_type", "fresh_dual_outer");
        String strLJJIFFI = LJJIFFI();
        if (C1009520cGh.LIZ(strLJJIFFI)) {
            linkedHashMap.put("outer_card_id", strLJJIFFI);
        }
        LJJIJIIJIL(linkedHashMap);
        this.LIZ.LJ("fresh_client_show", linkedHashMap, this);
    }

    public final void LJIJJLI() {
        if (this.LJIIL) {
            return;
        }
        int i = this.LIZLLL - 1;
        CopyOnWriteArrayList<C992170boi> copyOnWriteArrayList = this.LIZ.a.getAdapter().c;
        if (copyOnWriteArrayList.size() > i && i >= 0) {
            if (!Intrinsics.areEqual(copyOnWriteArrayList.get(i), this)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkIsSameToData not same ");
                sb.append(i);
                sb.append(": ");
                sb.append(LJJIFFI());
                sb.append(" : ");
                sb.append(copyOnWriteArrayList.get(i).LJJIFFI());
                CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb));
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkIsSameToData size error: ");
            sb2.append(copyOnWriteArrayList.size());
            sb2.append(" : ");
            sb2.append(i);
            CrashlyticsWrapper.log(6, "GuessLikeData", StringBuilderCache.release(sb2));
        }
        this.LJIIL = true;
    }

    public final AwemeRawAd LJJIIZI() {
        String rawAdData;
        GuessLikeAdData adData;
        if (this.LJIJ) {
            return this.LJIIZILJ;
        }
        GuessLikeBizData guessLikeBizDataLJJI = LJJI();
        if (guessLikeBizDataLJJI != null && (adData = guessLikeBizDataLJJI.getAdData()) != null) {
            rawAdData = adData.getRawAdData();
        } else {
            rawAdData = null;
        }
        if (C1009520cGh.LIZ(rawAdData)) {
            try {
                this.LJIIZILJ = ((AwemeRawAd) C021T.LIZ(rawAdData, AwemeRawAd.class)).convertAwemeRawAd();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.v.vie1.BaseViewModel", "graadd", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.LJIJ = true;
        }
        return this.LJIIZILJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0017 A[PHI: r7
      0x0017: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:7:0x000f, B:9:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0011 A[PHI: r7
      0x0011: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:7:0x000f, B:5:0x000c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> LJJ() {
        /*
            r9 = this;
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData r8 = r9.LJJI()
            java.lang.String r3 = ""
            if (r8 == 0) goto Le
            java.lang.String r7 = r8.getProductId()
            if (r7 != 0) goto L11
        Le:
            r7 = r3
            if (r8 == 0) goto L17
        L11:
            java.lang.String r6 = r8.getPoiId()
            if (r6 != 0) goto L18
        L17:
            r6 = r3
        L18:
            com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode r0 = r9.LIZIZ
            java.util.Map r1 = r0.LJII()
            if (r1 == 0) goto L28
            java.lang.String r0 = "request_id"
            java.lang.Object r5 = r1.get(r0)
            if (r5 != 0) goto L29
        L28:
            r5 = r3
        L29:
            com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode r0 = r9.LIZIZ
            java.util.Map r1 = r0.LJII()
            if (r1 == 0) goto L39
            java.lang.String r0 = "feed_type"
            java.lang.Object r4 = r1.get(r0)
            if (r4 != 0) goto L3a
        L39:
            r4 = r3
        L3a:
            r0 = 4
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r0 = "life_product_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r7)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "life_poi_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r6)
            r0 = 1
            r2[r0] = r1
            java.lang.String r0 = "life_req_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r5)
            r0 = 2
            r2[r0] = r1
            java.lang.String r0 = "life_groupon_feed_type"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r4)
            r0 = 3
            r2[r0] = r1
            java.util.Map r2 = kotlin.collections.MapsKt.mutableMapOf(r2)
            r1 = 0
            if (r8 == 0) goto La5
            java.lang.String r0 = r8.getRoomId()
        L6c:
            boolean r0 = X.C1009520cGh.LIZ(r0)
            if (r0 == 0) goto L8a
            if (r8 == 0) goto L7b
            java.lang.String r0 = r8.getRoomId()
            if (r0 == 0) goto L7b
            r3 = r0
        L7b:
            java.lang.String r0 = "life_room_id"
            r2.put(r0, r3)
        L80:
            X.0bnW r0 = r9.LIZ
            X.0beM r0 = r0.h
            if (r0 == 0) goto L89
            r0.CF(r2)
        L89:
            return r2
        L8a:
            if (r8 == 0) goto L90
            java.lang.String r1 = r8.getAid()
        L90:
            boolean r0 = X.C1009520cGh.LIZ(r1)
            if (r0 == 0) goto L80
            if (r8 == 0) goto L9f
            java.lang.String r0 = r8.getAid()
            if (r0 == 0) goto L9f
            r3 = r0
        L9f:
            java.lang.String r0 = "life_gid"
            r2.put(r0, r3)
            goto L80
        La5:
            r0 = r1
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C992170boi.LJJ():java.util.Map");
    }

    public final Map<String, String> LJJIJ() {
        String str;
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Integer numValueOf = Integer.valueOf(this.LIZ.w.LIZLLL.LJ.size());
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            linkedHashMap.put("on_firstscreen_show_cards_count", String.valueOf(iIntValue));
            if (this.LIZLLL <= iIntValue) {
                z = true;
            } else {
                z = false;
            }
            linkedHashMap.put("is_card_on_first_screen", String.valueOf(z));
        }
        Map<String, Object> mapLJII = this.LIZIZ.LJII();
        if (mapLJII != null) {
            for (Map.Entry<String, Object> entry : mapLJII.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    linkedHashMap.put(key, value.toString());
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("show_index", String.valueOf(this.LIZLLL));
        linkedHashMap2.put("show_order", String.valueOf(this.LIZLLL));
        if (LJJIJL()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap2.put("is_right", str);
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            Object key2 = entry2.getKey();
            Object value2 = entry2.getValue();
            if (value2 != null) {
                linkedHashMap.put(key2, value2);
            }
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC992220bon
    public void LIZJ(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.InterfaceC992220bon
    public void LIZLLL(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // X.InterfaceC992220bon
    public void LJIILIIL(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    public final void LJJJIL(State value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJIILLIIL = value;
        ((ArrayList) this.LJIILJJIL).add(value);
    }

    @Override // X.InterfaceC992220bon
    public final void LJ(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        State state = this.LJIILLIIL;
        State state2 = State.SHOW_ALL;
        if (state != state2) {
            LIZLLL(contextState);
            LJJJIL(state2);
        }
    }

    @Override // X.InterfaceC992220bon
    public final void LJIIJ(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        State state = this.LJIILLIIL;
        State state2 = State.SHOW_1PX;
        if (state != state2) {
            LJII(contextState);
            LJJJIL(state2);
        }
    }

    @Override // X.InterfaceC992220bon
    public final void LJIIJJI(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        State state = this.LJIILLIIL;
        State state2 = State.HIDE_ALL;
        if (state != state2) {
            LIZJ(contextState);
            LJJJIL(state2);
        }
    }

    @Override // X.InterfaceC992220bon
    public final void LJIILLIIL(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        State state = this.LJIILLIIL;
        State state2 = State.HIDE_PART;
        if (state != state2) {
            LJIJ(contextState);
            LJJJIL(state2);
        }
    }

    @Override // X.InterfaceC992220bon
    public final void LJIJI(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        State state = this.LJIILLIIL;
        State state2 = State.SHOW_PART;
        if (state != state2) {
            LJIILJJIL(contextState);
            LJJJIL(state2);
        }
    }

    @Override // X.InterfaceC992220bon
    public final void LJIJJ(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        State state = this.LJIILLIIL;
        State state2 = State.HIDE_1PX;
        if (state != state2) {
            LJIILIIL(contextState);
            LJJJIL(state2);
        }
    }

    @Override // X.InterfaceC992220bon
    public void LJII(NearbyC2CardState contextState) {
        int holderPosition;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (this.LJII <= 0) {
            C992180boj c992180boj = this.LIZ.w.LIZLLL;
            BaseComponentView<? super C992170boi> baseComponentView = this.LIZJ;
            if (baseComponentView != null) {
                holderPosition = baseComponentView.getHolderPosition();
            } else {
                holderPosition = 0;
            }
            c992180boj.LIZ(holderPosition);
            this.LJII = System.currentTimeMillis();
        }
        if (!((ArrayList) this.LJIILJJIL).contains(State.SHOW_1PX) && LJJIIJZLJL()) {
            LJJIL();
        }
    }

    @Override // X.InterfaceC992220bon
    public void LJIILJJIL(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        this.LJI = System.currentTimeMillis();
        if (!((ArrayList) this.LJIILJJIL).contains(State.SHOW_PART) && LJJIIJZLJL()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("life_fresh_action_type", "fresh_dual_outer");
            String strLJJIFFI = LJJIFFI();
            if (C1009520cGh.LIZ(strLJJIFFI)) {
                linkedHashMap.put("outer_card_id", strLJJIFFI);
            }
            this.LIZ.LJ("fresh_client_partial_show", linkedHashMap, this);
            C991130bn2 c991130bn2 = this.LIZ.i;
            if (c991130bn2 != null) {
                c991130bn2.LIZLLL(this);
            }
        }
    }

    @Override // X.InterfaceC992220bon
    public void LJIJ(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        long jMax = Math.max(0L, System.currentTimeMillis() - this.LJI);
        if (!((ArrayList) this.LJIILJJIL).contains(State.HIDE_PART) && LJJIIJZLJL()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("duration", String.valueOf(jMax));
            linkedHashMap.put("leave_method", MobUtil.LIZJ(contextState));
            linkedHashMap.put("life_fresh_action_type", "fresh_dual_outer");
            String strLJJIFFI = LJJIFFI();
            if (C1009520cGh.LIZ(strLJJIFFI)) {
                linkedHashMap.put("outer_card_id", strLJJIFFI);
            }
            this.LIZ.LJ("fresh_client_partial_showtime", linkedHashMap, this);
        }
    }

    public final int LJJIII(GuessLikeNode guessLikeNode) {
        boolean z;
        Map<String, GuessLikeNode> mapLJ;
        GuessLikeNode guessLikeNode2;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        Integer numLIZIZ3;
        String strLJFF = guessLikeNode.LJFF();
        if (strLJFF != null && strLJFF.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return 2;
        }
        GuessLikePageViewModel guessLikePageViewModel = this.LIZ.c;
        if (guessLikePageViewModel != null && (mapLJ = guessLikePageViewModel.LJ()) != null && (guessLikeNode2 = mapLJ.get(strLJFF)) != null) {
            if (guessLikeNode2.LJIIJ()) {
                C1910490zhs c1910490zhsLIZJ = guessLikeNode2.LIZJ();
                if (c1910490zhsLIZJ != null && (numLIZIZ3 = c1910490zhsLIZJ.LIZIZ()) != null) {
                    return numLIZIZ3.intValue();
                }
                return GrouponColumn.DUAL.getValue();
            }
            if (guessLikeNode2.LJIIJJI()) {
                C1910490zhs c1910490zhsLIZJ2 = guessLikeNode2.LIZJ();
                if (c1910490zhsLIZJ2 != null && (numLIZIZ2 = c1910490zhsLIZJ2.LIZIZ()) != null) {
                    return numLIZIZ2.intValue();
                }
                return LJJIII(guessLikeNode2);
            }
            C1910490zhs c1910490zhsLIZJ3 = guessLikeNode2.LIZJ();
            if (c1910490zhsLIZJ3 == null || (numLIZIZ = c1910490zhsLIZJ3.LIZIZ()) == null) {
                return 2;
            }
            return numLIZIZ.intValue();
        }
        return GrouponColumn.DUAL.getValue();
    }

    public C992170boi(C991430bnW guessLikeContext, GuessLikeNode node) {
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        Intrinsics.checkNotNullParameter(node, "node");
        this.LIZ = guessLikeContext;
        this.LIZIZ = node;
        this.LJIIIIZZ = new CopyOnWriteArrayList<>();
        this.LJIILIIL = true;
        this.LJIILJJIL = new ArrayList();
        this.LJIILL = new ArrayList();
        this.LJIILLIIL = State.HIDE_ALL;
    }
}

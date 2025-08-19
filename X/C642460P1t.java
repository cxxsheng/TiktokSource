package X;

import com.bytedance.live.livelink.kmp.impl.extend.ExtendContext;
import com.bytedance.live.livelink.kmp.impl.extend.model.MixedStreamConfigProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.data.HumanOrientation;
import com.ss.bytertc.engine.data.Orientation;
import com.ss.bytertc.engine.data.Position;
import com.ss.bytertc.engine.live.MixedStreamLayoutRegionConfig;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642460P1t implements C0P3E, C0P4R {
    public final ExtendContext LIZ;
    public final C0P2S LIZIZ;
    public final CompositeDisposable LIZJ;
    public boolean LIZLLL;
    public final Map<Integer, C0P2Y> LJ;
    public final Map<String, Position> LJFF;
    public List<String> LJI;
    public final String LJII;

    @Override // X.C0P4R
    public final ExtendContext LIZJ() {
        return this.LIZ;
    }

    @Override // X.C0P3E
    public final void LLIILZL() {
        this.LIZLLL = false;
        this.LJI = CollectionsKt__CollectionsKt.emptyList();
        ((LinkedHashMap) this.LJFF).clear();
        ((LinkedHashMap) this.LJ).clear();
    }

    public final C0P27 LIZIZ(C642670P2o c642670P2o) {
        HashMap<String, Object> map = c642670P2o.LIZ;
        if (map == null) {
            return C642670P2o.LIZIZ;
        }
        Object obj = map.get("mixedConfig");
        if (obj == null) {
            return C642670P2o.LIZIZ;
        }
        MixedStreamConfigProxy mixedStreamConfigProxy = new MixedStreamConfigProxy(obj);
        if (this.LIZIZ.LJI() && !Intrinsics.areEqual(this.LJII, "#")) {
            if (this.LIZLLL && this.LJI.size() > 3) {
                C642790P3a c642790P3a = (C642790P3a) mixedStreamConfigProxy.LIZIZ.getValue();
                c642790P3a.LIZ.enableSpatialRender = true;
                c642790P3a.LIZ.audienceSpatialPosition = new Position(0.0f, 0.0f, 0.0f);
                c642790P3a.LIZ.audienceSpatialOrientation = new HumanOrientation(new Orientation(0.0f, 0.0f, 0.0f), new Orientation(0.0f, 0.0f, 0.0f), new Orientation(0.0f, 0.0f, 0.0f));
                MixedStreamLayoutRegionConfig[] mixedStreamLayoutRegionConfigArr = mixedStreamConfigProxy.LIZ.regions;
                Intrinsics.checkNotNullExpressionValue(mixedStreamLayoutRegionConfigArr, "mixedStreamConfig.regions");
                ArrayList arrayList = new ArrayList(mixedStreamLayoutRegionConfigArr.length);
                for (MixedStreamLayoutRegionConfig it : mixedStreamLayoutRegionConfigArr) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    arrayList.add(new C0P3Z(it));
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C0P3Z c0p3z = (C0P3Z) it2.next();
                    String str = c0p3z.LIZ.userID;
                    Intrinsics.checkNotNullExpressionValue(str, "config.userID");
                    if (Intrinsics.areEqual(str, this.LJII)) {
                        c0p3z.LIZ.applySpatialAudio = false;
                    } else if (this.LJFF.containsKey(str)) {
                        c0p3z.LIZ.applySpatialAudio = true;
                        Position position = (Position) ((LinkedHashMap) this.LJFF).get(str);
                        if (position != null) {
                            c0p3z.LIZ.spatialPosition = position;
                        }
                    } else {
                        c0p3z.LIZ.applySpatialAudio = false;
                    }
                }
            } else {
                ((C642790P3a) mixedStreamConfigProxy.LIZIZ.getValue()).LIZ.enableSpatialRender = false;
            }
        }
        return C642670P2o.LIZIZ;
    }

    @Override // X.C0P3E
    public final void LLFII(List<String> singerList) {
        Object next;
        Intrinsics.checkNotNullParameter(singerList, "singerList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(singerList, 10));
        int i = 0;
        for (Object obj : singerList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String strRelease = (String) obj;
            if (strRelease.length() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("test_");
                sb.append(i);
                strRelease = StringBuilderCache.release(sb);
            }
            arrayList.add(strRelease);
            i = i2;
        }
        this.LJI = arrayList;
        ((LinkedHashMap) this.LJ).clear();
        if (this.LIZLLL && this.LJI.size() > 3) {
            List<String> list = this.LJI;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (!Intrinsics.areEqual(obj2, this.LJII)) {
                    arrayList2.add(obj2);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            for (Map.Entry entry : ((LinkedHashMap) this.LJ).entrySet()) {
                ((Number) entry.getKey()).intValue();
                C0P2Y c0p2y = (C0P2Y) entry.getValue();
                if (c0p2y.LIZJ) {
                    Integer numValueOf = Integer.valueOf(mutableList.indexOf(c0p2y.LIZ));
                    if (numValueOf.intValue() >= 0) {
                        int iIntValue = numValueOf.intValue();
                        this.LJFF.put(c0p2y.LIZ, c0p2y.LIZIZ);
                        if (mutableList.remove(iIntValue) == null) {
                        }
                    }
                    c0p2y.LIZJ = false;
                    c0p2y.LIZ = "";
                }
            }
            for (int i3 = 0; i3 < mutableList.size(); i3++) {
                Iterator it = ((LinkedHashMap) this.LJ).values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (!((C0P2Y) next).LIZJ) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C0P2Y c0p2y2 = (C0P2Y) next;
                if (c0p2y2 != null) {
                    c0p2y2.LIZJ = true;
                    String str = (String) mutableList.get(i3);
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c0p2y2.LIZ = str;
                    this.LJFF.put(str, c0p2y2.LIZIZ);
                } else {
                    return;
                }
            }
        }
    }

    public C642460P1t(ExtendContext extendContext, C0P2S chorusScope) {
        Intrinsics.checkNotNullParameter(extendContext, "extendContext");
        Intrinsics.checkNotNullParameter(chorusScope, "chorusScope");
        this.LIZ = extendContext;
        this.LIZIZ = chorusScope;
        this.LIZJ = new CompositeDisposable();
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = CollectionsKt__CollectionsKt.emptyList();
        this.LJII = "#";
    }

    @Override // X.C0P3E
    public final void LJFF(C0P4C layout, int i) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.LIZLLL = true;
        float f = i;
        if (Intrinsics.areEqual(layout, C0P4E.LIZIZ)) {
            Map<Integer, C0P2Y> map = this.LJ;
            float f2 = -f;
            map.put(0, new C0P2Y(new Position(100.0f, f2, 0.0f)));
            map.put(1, new C0P2Y(new Position(100.0f, f, 0.0f)));
            map.put(2, new C0P2Y(new Position(101.0f, f2 * 0.8f, 0.0f)));
            map.put(3, new C0P2Y(new Position(101.0f, 0.8f * f, 0.0f)));
            map.put(4, new C0P2Y(new Position(102.0f, f2 * 0.6f, 0.0f)));
            map.put(5, new C0P2Y(new Position(102.0f, 0.6f * f, 0.0f)));
            map.put(6, new C0P2Y(new Position(103.0f, f2 * 0.4f, 0.0f)));
            map.put(7, new C0P2Y(new Position(103.0f, 0.4f * f, 0.0f)));
            map.put(8, new C0P2Y(new Position(104.0f, f2 * 0.2f, 0.0f)));
            map.put(9, new C0P2Y(new Position(104.0f, f * 0.2f, 0.0f)));
            return;
        }
        Map<Integer, C0P2Y> map2 = this.LJ;
        float f3 = -f;
        map2.put(0, new C0P2Y(new Position(100.0f, f3, 0.0f)));
        map2.put(1, new C0P2Y(new Position(100.0f, f, 0.0f)));
        map2.put(2, new C0P2Y(new Position(105.0f, f3, 0.0f)));
        map2.put(3, new C0P2Y(new Position(105.0f, f, 0.0f)));
        float f4 = 2;
        float f5 = f3 / f4;
        map2.put(4, new C0P2Y(new Position(100.0f, f5, 0.0f)));
        float f6 = f / f4;
        map2.put(5, new C0P2Y(new Position(100.0f, f6, 0.0f)));
        map2.put(6, new C0P2Y(new Position(105.0f, f5, 0.0f)));
        map2.put(7, new C0P2Y(new Position(105.0f, f6, 0.0f)));
        map2.put(8, new C0P2Y(new Position(100.0f, 0.0f, 0.0f)));
        map2.put(9, new C0P2Y(new Position(105.0f, 0.0f, 0.0f)));
    }
}

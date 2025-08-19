package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.fuctiontrack.video.VideoItemView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0STM, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0STM implements C0LVP {
    public final TrackGroup a;
    public final int b;
    public final int c;
    public final ConcurrentHashMap<NLETrackSlot, C0SSS> d;
    public Map<NLETrackSlot, Set<C0LVS>> e;
    public final String f;

    @Override // X.C0LVP
    public final String getTag() {
        return this.f;
    }

    @Override // X.C0LVP
    public final synchronized C0LVZ LJIILL() {
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        LinkedHashSet linkedHashSet3;
        C0STN c0stn;
        Map mutableMap = MapsKt__MapsKt.toMutableMap(this.e);
        linkedHashSet = new LinkedHashSet();
        linkedHashSet2 = new LinkedHashSet();
        linkedHashSet3 = new LinkedHashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        float timelineScale = this.a.getTimelineScale();
        int scrollX = this.a.getScrollX();
        int i = TrackGroup.P;
        float f = (scrollX - TrackGroup.R) / timelineScale;
        float width = this.a.getWidth() / timelineScale;
        float f2 = C0STN.g / timelineScale;
        for (Map.Entry<NLETrackSlot, C0SSS> entry : this.d.entrySet()) {
            NLETrackSlot key = entry.getKey();
            C0SSS value = entry.getValue();
            C0STW c0stw = value.LIZIZ;
            if ((c0stw instanceof C0STN) && (c0stn = (C0STN) c0stw) != null) {
                if (c0stn.b) {
                    Set set = (Set) mutableMap.remove(key);
                    if (set != null) {
                        linkedHashSet3.addAll(set);
                        linkedHashMap.put(key, set);
                    }
                } else {
                    VideoItemView videoItemView = c0stn.e;
                    if ((videoItemView instanceof VideoItemView) && videoItemView != null) {
                        Set<C0LVS> setLIZ = LIZ(key, value.LIZ, videoItemView.c, f, width, f2);
                        Set set2 = (Set) mutableMap.remove(key);
                        if (set2 == null) {
                            linkedHashSet2.addAll(setLIZ);
                        } else {
                            linkedHashSet.addAll(SetsKt___SetsKt.minus(set2, (Iterable) setLIZ));
                            linkedHashSet2.addAll(SetsKt___SetsKt.minus((Set) setLIZ, (Iterable) set2));
                        }
                        linkedHashSet3.addAll(setLIZ);
                        linkedHashMap.put(key, setLIZ);
                    }
                }
            }
        }
        Iterator it = mutableMap.entrySet().iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll((Set) ((Map.Entry) it.next()).getValue());
        }
        this.e = linkedHashMap;
        return new C0LVZ(CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet), CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet2), CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet3));
    }

    @Override // X.C0LVP
    public final void LLJJJIL(C548150LVa key) {
        VideoItemView videoItemView;
        Set<C0LVS> set;
        Intrinsics.checkNotNullParameter(key, "key");
        for (Map.Entry<NLETrackSlot, C0SSS> entry : this.d.entrySet()) {
            NLETrackSlot key2 = entry.getKey();
            View view = entry.getValue().LIZIZ.getView();
            if ((view instanceof VideoItemView) && (videoItemView = (VideoItemView) view) != null && (set = this.e.get(key2)) != null) {
                Iterator<T> it = set.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (Intrinsics.areEqual(((C0LVS) next).LJFF, key)) {
                            if (next != null) {
                                if (videoItemView.h) {
                                    this.a.postInvalidate();
                                } else {
                                    videoItemView.postInvalidate();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public C0STM(TrackGroup trackGroup, int i, int i2) {
        Intrinsics.checkNotNullParameter(trackGroup, "trackGroup");
        this.a = trackGroup;
        this.b = i;
        this.c = i2;
        this.d = new ConcurrentHashMap<>();
        this.e = new LinkedHashMap();
        this.f = "MuxerFrameRequest";
    }

    public final Set<C0LVS> LIZ(NLETrackSlot nLETrackSlot, int i, boolean z, float f, float f2, float f3) {
        long j;
        long duration;
        boolean z2;
        boolean z3;
        int i2;
        int i3;
        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
        if (z) {
            float timeClipStart = nLESegmentVideoDynamicCast.getTimeClipStart() / 1000;
            Intrinsics.checkNotNull(nLESegmentVideoDynamicCast);
            j = -((long) (timeClipStart / C721520SBv.LIZ(nLESegmentVideoDynamicCast)));
        } else {
            j = 0;
        }
        long j2 = 1000;
        long jMax = Math.max((nLETrackSlot.LJIIJJI() / j2) + j, (long) (f - (2 * f2)));
        if (z) {
            duration = nLESegmentVideoDynamicCast.getDuration() / j2;
        } else {
            duration = nLETrackSlot.getDuration() / j2;
        }
        long jMin = Math.min((nLETrackSlot.LJIIJJI() / j2) + duration, (long) (f + (3 * f2)));
        if (jMin - jMax <= 0) {
            return SetsKt__SetsKt.emptySet();
        }
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.a);
        int i4 = this.b;
        int i5 = (this.c + i4) * i;
        int i6 = i4 + i5;
        if (i5 - this.a.getHeight() < iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY && i6 > iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (nLESegmentVideoDynamicCast.getType() == NLEResType.IMAGE) {
            if (nLETrackSlot.LIZLLL() / j2 > f && nLETrackSlot.LJIIJJI() / j2 < f2 + f) {
                if (z2) {
                    i3 = 3;
                } else {
                    i3 = 1;
                }
            } else if (z2) {
                i3 = 2;
            } else {
                i3 = 0;
            }
            String strLJ = nLESegmentVideoDynamicCast.getResource().LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
            String strLJ2 = nLESegmentVideoDynamicCast.getResource().LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ2, "getResourceFile(...)");
            return SetsKt__SetsKt.mutableSetOf(new C0LVS(0, C548350LVu.LIZIZ(strLJ2), i3, strLJ, true));
        }
        float fLJIIJJI = nLETrackSlot.LJIIJJI() / j2;
        float timeClipStart2 = nLESegmentVideoDynamicCast.getTimeClipStart() / j2;
        Intrinsics.checkNotNull(nLESegmentVideoDynamicCast);
        float fLIZ = fLJIIJJI - (timeClipStart2 / C721520SBv.LIZ(nLESegmentVideoDynamicCast));
        float f4 = fLIZ;
        while (true) {
            float f5 = f4 + f3;
            if (f5 >= jMax) {
                break;
            }
            f4 = f5;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Float.valueOf(f4));
        while (true) {
            f4 += f3;
            if (f4 > jMin) {
                break;
            }
            arrayList.add(Float.valueOf(f4));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String strLIZJ = C548350LVu.LIZJ(nLETrackSlot);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            if (fFloatValue + f3 >= f && fFloatValue - f3 <= f + f2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z2) {
                if (z3) {
                    i2 = 3;
                } else {
                    i2 = 2;
                }
            } else if (z3) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            int iLIZ = C548350LVu.LIZ((int) ((fFloatValue - fLIZ) * C721520SBv.LIZ(nLESegmentVideoDynamicCast)));
            if (iLIZ > nLESegmentVideoDynamicCast.getResource().getDuration() / j2) {
                iLIZ = (int) (nLESegmentVideoDynamicCast.getResource().getDuration() / j2);
            }
            linkedHashSet.add(new C0LVS(iLIZ, C548350LVu.LIZIZ(strLIZJ), i2, strLIZJ, false));
        }
        return linkedHashSet;
    }
}

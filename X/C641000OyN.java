package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.data.HumanOrientation;
import com.ss.bytertc.engine.data.Orientation;
import com.ss.bytertc.engine.data.Position;
import com.ss.bytertc.engine.live.MixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamLayoutRegionConfig;
import com.ss.bytertc.engine.live.MixedStreamSpatialAudioConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0OyN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C641000OyN {
    public boolean LIZ;
    public List<String> LIZIZ = new ArrayList();
    public final Map<String, Position> LIZJ;
    public final C641100OyX LIZLLL;
    public final Map<Integer, C640980OyL> LJ;
    public String LJFF;
    public final int LJI;

    public final void LIZIZ() {
        ((HashMap) this.LIZJ).clear();
        if (this.LIZ && this.LIZIZ.size() > 3) {
            ArrayList arrayList = new ArrayList(this.LIZIZ);
            for (int i = 0; i < arrayList.size(); i++) {
                if (((String) arrayList.get(i)).equals(this.LJFF)) {
                    arrayList.remove(i);
                }
            }
            for (Map.Entry entry : ((HashMap) this.LJ).entrySet()) {
                C640980OyL c640980OyL = (C640980OyL) entry.getValue();
                int iIndexOf = arrayList.indexOf(c640980OyL.LIZ);
                if (c640980OyL.LIZJ) {
                    if (iIndexOf < 0) {
                        c640980OyL.LIZJ = false;
                        c640980OyL.LIZ = "";
                        ((HashMap) this.LJ).put(entry.getKey(), c640980OyL);
                    } else {
                        ((HashMap) this.LIZJ).put(c640980OyL.LIZ, c640980OyL.LIZIZ);
                        arrayList.remove(iIndexOf);
                    }
                }
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                int i3 = 0;
                while (true) {
                    if (i3 < this.LJI) {
                        C640980OyL c640980OyL2 = (C640980OyL) ((HashMap) this.LJ).get(Integer.valueOf(i3));
                        if (c640980OyL2 != null && !c640980OyL2.LIZJ) {
                            c640980OyL2.LIZJ = true;
                            c640980OyL2.LIZ = (String) arrayList.get(i2);
                            ((HashMap) this.LJ).put(Integer.valueOf(i3), c640980OyL2);
                            ((HashMap) this.LIZJ).put(c640980OyL2.LIZ, c640980OyL2.LIZIZ);
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
    }

    public C641000OyN(C641100OyX c641100OyX) {
        HashMap map = new HashMap();
        this.LIZJ = map;
        HashMap map2 = new HashMap();
        this.LJ = map2;
        this.LJFF = "#";
        this.LJI = 10;
        this.LIZLLL = c641100OyX;
        this.LIZIZ.clear();
        this.LIZ = false;
        map.clear();
        map2.clear();
    }

    public final void LIZJ(List<String> list) {
        this.LIZIZ = list;
        for (int i = 0; i < this.LIZIZ.size(); i++) {
            if (this.LIZIZ.get(i).equals("")) {
                List<String> list2 = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("test_");
                sb.append(String.valueOf(i));
                list2.set(i, StringBuilderCache.release(sb));
            }
        }
        LIZIZ();
    }

    public final MixedStreamConfig LIZ(MixedStreamConfig mixedStreamConfig) {
        if (mixedStreamConfig != null && this.LIZLLL.LJJIII && !this.LJFF.equals("#")) {
            if (this.LIZ && this.LIZIZ.size() > 3) {
                MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = mixedStreamConfig.spatialAudioConfig;
                mixedStreamSpatialAudioConfig.enableSpatialRender = true;
                mixedStreamSpatialAudioConfig.audienceSpatialPosition = new Position(0.0f, 0.0f, 0.0f);
                HumanOrientation humanOrientation = new HumanOrientation();
                humanOrientation.forward = new Orientation(1.0f, 0.0f, 0.0f);
                humanOrientation.right = new Orientation(0.0f, 1.0f, 0.0f);
                humanOrientation.up = new Orientation(0.0f, 0.0f, 1.0f);
                mixedStreamConfig.spatialAudioConfig.audienceSpatialOrientation = humanOrientation;
                int i = 0;
                while (true) {
                    MixedStreamLayoutRegionConfig[] mixedStreamLayoutRegionConfigArr = mixedStreamConfig.regions;
                    if (i < mixedStreamLayoutRegionConfigArr.length) {
                        if (this.LJFF.equals(mixedStreamLayoutRegionConfigArr[i].userID)) {
                            mixedStreamConfig.regions[i].applySpatialAudio = false;
                        } else {
                            if (((HashMap) this.LIZJ).containsKey(mixedStreamConfig.regions[i].userID)) {
                                MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig = mixedStreamConfig.regions[i];
                                mixedStreamLayoutRegionConfig.applySpatialAudio = true;
                                mixedStreamLayoutRegionConfig.spatialPosition = (Position) ((HashMap) this.LIZJ).get(mixedStreamLayoutRegionConfig.userID);
                            } else {
                                mixedStreamConfig.regions[i].applySpatialAudio = false;
                            }
                        }
                        i++;
                    } else {
                        return mixedStreamConfig;
                    }
                }
            } else {
                mixedStreamConfig.spatialAudioConfig.enableSpatialRender = false;
            }
        }
        return mixedStreamConfig;
    }
}

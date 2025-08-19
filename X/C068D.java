package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.livesdk.widgetdescriptor.loadstrategy.DescriptorContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.068D, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C068D implements C068F {
    public final Map<String, Double> LIZ;
    public final C1532505sW LIZIZ;
    public final DataCenter LIZJ;
    public final LayerContext LIZLLL;
    public final TreeMap<Double, DescriptorContainer> LJ;
    public final TreeMap<Double, DescriptorContainer> LJFF;
    public final TreeMap<Double, DescriptorContainer> LJI;
    public final TreeMap<Double, DescriptorContainer> LJII;

    @Override // X.C068F
    public final TreeMap<Double, DescriptorContainer> LIZ() {
        return this.LJFF;
    }

    @Override // X.C068F
    public final TreeMap<Double, DescriptorContainer> LIZIZ() {
        return this.LJI;
    }

    @Override // X.C068F
    public final TreeMap<Double, DescriptorContainer> LIZJ() {
        return this.LJII;
    }

    @Override // X.C068F
    public final TreeMap<Double, DescriptorContainer> LIZLLL() {
        return this.LJ;
    }

    @Override // X.C068F
    public final void release() {
        this.LJ.clear();
        this.LJFF.clear();
        this.LJI.clear();
        this.LJII.clear();
    }

    @Override // X.C068F
    public final void LJ() {
        LayerDescriptorList layerDescriptorList;
        LayerDescriptorList layerDescriptorList2;
        C1571905ys.LIZ("calculate start");
        C1532505sW c1532505sW = this.LIZIZ;
        if (c1532505sW != null && (layerDescriptorList2 = c1532505sW.LIZ) != null) {
            Iterator<LayerDescriptor<? extends LayerContext>> it = layerDescriptorList2.iterator();
            while (it.hasNext()) {
                LayerDescriptor<? extends LayerContext> next = it.next();
                try {
                    Intrinsics.checkNotNull(next, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor<com.bytedance.android.live.core.tetris.layer.LayerContext>");
                    LJFF(true, next);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.wid1.pri7.def18", "cal2", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("descriptor", "LiveLayerContext cast failed");
                }
            }
        }
        C1532505sW c1532505sW2 = this.LIZIZ;
        if (c1532505sW2 != null && (layerDescriptorList = c1532505sW2.LIZIZ) != null) {
            Iterator<LayerDescriptor<? extends LayerContext>> it2 = layerDescriptorList.iterator();
            while (it2.hasNext()) {
                LayerDescriptor<? extends LayerContext> next2 = it2.next();
                try {
                    Intrinsics.checkNotNull(next2, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor<com.bytedance.android.live.core.tetris.layer.LayerContext>");
                    LJFF(false, next2);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.wid1.pri7.def18", "cal2", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("descriptor", "LiveLayerContext cast failed");
                }
            }
        }
        C1571905ys.LIZ("calculate end");
    }

    public final void LJFF(boolean z, LayerDescriptor layerDescriptor) {
        double dAudiencePortraitPriority;
        Boolean bool;
        DataCenter dataCenter;
        Boolean bool2;
        double dDoubleValue;
        TreeMap<Double, DescriptorContainer> treeMap;
        Double d;
        Boolean bool3;
        String tag = layerDescriptor.LJIILLIIL(this.LIZLLL).getTag();
        DataCenter dataCenter2 = this.LIZJ;
        if (dataCenter2 != null && (bool3 = (Boolean) dataCenter2.get("data_is_anchor", (String) Boolean.FALSE)) != null && bool3.booleanValue()) {
            dAudiencePortraitPriority = layerDescriptor.anchorPriority(this.LIZLLL);
        } else {
            DataCenter dataCenter3 = this.LIZJ;
            if (dataCenter3 != null && (bool = (Boolean) dataCenter3.get("data_is_portrait", (String) Boolean.TRUE)) != null && !bool.booleanValue() && (dataCenter = this.LIZJ) != null && (bool2 = (Boolean) dataCenter.get("data_is_portrait", (String) Boolean.TRUE)) != null && (!bool2.booleanValue())) {
                dAudiencePortraitPriority = layerDescriptor.audienceLandscapePriority(this.LIZLLL);
            } else {
                dAudiencePortraitPriority = layerDescriptor.audiencePortraitPriority(this.LIZLLL);
            }
        }
        Map<String, Double> map = this.LIZ;
        if (map != null && (d = map.get(tag)) != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = -1.0d;
        }
        if (dDoubleValue > 0.0d) {
            dAudiencePortraitPriority = dDoubleValue;
        }
        if (dAudiencePortraitPriority > 0.0d && dAudiencePortraitPriority < 1.0d) {
            treeMap = this.LJ;
        } else if (dAudiencePortraitPriority >= 1.0d && dAudiencePortraitPriority < 2.0d) {
            treeMap = this.LJFF;
        } else if (dAudiencePortraitPriority >= 2.0d && dAudiencePortraitPriority < 3.0d) {
            treeMap = this.LJI;
        } else {
            treeMap = this.LJII;
        }
        DescriptorContainer descriptorContainer = treeMap.get(Double.valueOf(dAudiencePortraitPriority));
        if (descriptorContainer == null) {
            descriptorContainer = new DescriptorContainer(new LayerDescriptorList(), new LayerDescriptorList());
            treeMap.put(Double.valueOf(dAudiencePortraitPriority), descriptorContainer);
        }
        descriptorContainer.put(z, layerDescriptor);
    }

    public C068D(Map<String, Double> map, C1532505sW c1532505sW, DataCenter dataCenter, LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        this.LIZ = map;
        this.LIZIZ = c1532505sW;
        this.LIZJ = dataCenter;
        this.LIZLLL = layerContext;
        this.LJ = new TreeMap<>();
        this.LJFF = new TreeMap<>();
        this.LJI = new TreeMap<>();
        this.LJII = new TreeMap<>();
    }
}

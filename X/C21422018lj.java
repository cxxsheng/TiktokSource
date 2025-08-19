package X;

import android.content.Context;
import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.LayerStateInquirer;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.command.IVideoLayerCommand;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.event.IVideoLayerEvent;
import com.ss.android.videoshop.layer.ILayer;
import com.ss.android.videoshop.layer.ILayerHost;
import com.ss.android.videoshop.mediaview.LayerHostMediaLayout;
import com.ss.android.videoshop.settings.PlaySettings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* renamed from: X.18lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21422018lj implements ILayerHost {
    public InterfaceC21422118lk LJFF;
    public final SparseArray<TreeSet<ILayer>> LIZ = new SparseArray<>();
    public final SparseArray<TreeSet<ILayer>> LIZIZ = new SparseArray<>();
    public final SparseArray<ILayer> LIZJ = new SparseArray<>();
    public final SparseArray<LayerStateInquirer> LIZLLL = new SparseArray<>();
    public final TreeSet<ILayer> LJ = new TreeSet<>();
    public final Map<Class<? extends LayerStateInquirer>, LayerStateInquirer> LJI = new HashMap();
    public boolean LJII = false;
    public boolean LJIIIIZZ = false;
    public final Set<Integer> LJIIIZ = new LinkedHashSet();
    public boolean LJIIJ = false;

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final Object getData() {
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final void registerVideoMonitor(InterfaceC21413718kO interfaceC21413718kO) {
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final void unregisterVideoMonitor(InterfaceC21413718kO interfaceC21413718kO) {
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final PlayEntity getBindPlayEntity() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getBindPlayEntity();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final Context getContext() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getContext();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final ViewGroup getLayerForePlayContainer() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getLayerForePlayContainer();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final ViewGroup getLayerMainContainer() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getLayerMainContainer();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final ViewGroup getLayerRootContainer() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getLayerRootContainer();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final Lifecycle getObservedLifecycle() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getObservedLifecycle();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final PlayEntity getPlayEntity() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getPlayEntity();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final PlaySettings getPlaySettings() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getPlaySettings();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final RectF getTextureRealRectF() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getTextureRealRectF();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final float getTextureScaleX() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getTextureScaleX();
        }
        return 0.0f;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final float getTextureScaleY() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getTextureScaleY();
        }
        return 0.0f;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final int getTextureViewHeight() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getTextureViewHeight();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final int getTextureViewWidth() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getTextureViewWidth();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final VideoStateInquirer getVideoStateInquirer() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            return interfaceC21422118lk.getVideoStateInquirer();
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final boolean isDispatchingEvent() {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            interfaceC21422118lk.getClass();
            return false;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final <T> T getData(Class<T> cls) {
        if (cls != null) {
            cls.isInstance(null);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final void registerVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            interfaceC21422118lk.registerVideoPlayListener(iVideoPlayListener);
        }
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final void unregisterVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            interfaceC21422118lk.unregisterVideoPlayListener(iVideoPlayListener);
        }
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final void execCommand(IVideoLayerCommand iVideoLayerCommand) {
        InterfaceC21422118lk interfaceC21422118lk = this.LJFF;
        if (interfaceC21422118lk != null) {
            ((LayerHostMediaLayout) interfaceC21422118lk).LIZJ(iVideoLayerCommand);
        }
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final ILayer getLayer(int i) {
        SparseArray<ILayer> sparseArray = this.LIZJ;
        if (sparseArray != null) {
            return sparseArray.get(i);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final LayerStateInquirer getLayerStateInquirer(int i) {
        return this.LIZLLL.get(i);
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final void removeLayer(int i) {
        ILayer iLayer;
        SparseArray<ILayer> sparseArray = this.LIZJ;
        if (sparseArray == null) {
            iLayer = null;
        } else {
            iLayer = sparseArray.get(i);
        }
        removeLayer(iLayer);
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final void addLayers(List<? extends ILayer> list) {
        Iterator it = ((ArrayList) LIZIZ(list)).iterator();
        while (it.hasNext()) {
            addLayer((ILayer) it.next());
        }
    }

    public final List<ILayer> LIZIZ(List<? extends ILayer> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (ILayer iLayer : list) {
                if (iLayer != null && this.LIZJ.get(iLayer.getLayerType()) == null) {
                    arrayList.add(iLayer);
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final void addLayers(ILayer... iLayerArr) {
        Iterator it = ((ArrayList) LIZIZ(Arrays.asList(iLayerArr))).iterator();
        while (it.hasNext()) {
            addLayer((ILayer) it.next());
        }
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final <T extends LayerStateInquirer> T getLayerStateInquirer(Class<T> cls) {
        if (cls == null) {
            return null;
        }
        if (((HashMap) this.LJI).containsKey(cls)) {
            return (T) ((HashMap) this.LJI).get(cls);
        }
        for (T t2 : ((HashMap) this.LJI).values()) {
            if (cls.isInstance(t2)) {
                return t2;
            }
        }
        return null;
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final void removeLayer(ILayer iLayer) {
        SparseArray<ILayer> sparseArray;
        if (iLayer != null && (sparseArray = this.LIZJ) != null && sparseArray.get(iLayer.getLayerType()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeLayer:");
            sb.append(iLayer.getClass().getSimpleName());
            sb.append(" layerType:");
            sb.append(iLayer.getLayerType());
            StringBuilderCache.release(sb);
            this.LIZJ.delete(iLayer.getLayerType());
            LIZJ(this.LIZ, iLayer);
            LIZJ(this.LIZIZ, iLayer);
            TreeSet<ILayer> treeSet = this.LJ;
            if (treeSet != null && treeSet.contains(iLayer)) {
                this.LJ.remove(iLayer);
                LayerStateInquirer layerStateInquirer = this.LIZLLL.get(iLayer.getLayerType());
                if (layerStateInquirer != null) {
                    ((HashMap) this.LJI).remove(layerStateInquirer.getClass());
                }
                this.LIZLLL.remove(iLayer.getLayerType());
                iLayer.onUnregister(this);
            }
            iLayer.setActivated(false);
        }
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final void addLayer(ILayer iLayer) {
        if (iLayer == null) {
            return;
        }
        if (this.LIZJ.get(iLayer.getLayerType()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("layerType:");
            sb.append(iLayer.getLayerType());
            sb.append(" already exist, remove the old before adding new one! ");
            sb.append(hashCode());
            StringBuilderCache.release(sb);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("add layer:");
        sb2.append(iLayer.getClass().getSimpleName());
        sb2.append(" layerType:");
        sb2.append(iLayer.getLayerType());
        sb2.append(" ");
        sb2.append(hashCode());
        StringBuilderCache.release(sb2);
        this.LIZJ.put(iLayer.getLayerType(), iLayer);
        this.LJ.add(iLayer);
        iLayer.onRegister(this);
        LayerStateInquirer layerStateInquirer = iLayer.getLayerStateInquirer();
        if (layerStateInquirer != null) {
            this.LIZLLL.put(iLayer.getLayerType(), layerStateInquirer);
            ((HashMap) this.LJI).put(layerStateInquirer.getClass(), layerStateInquirer);
        }
        ArrayList<Integer> supportEvents = iLayer.getSupportEvents();
        if (supportEvents != null) {
            Iterator<Integer> it = supportEvents.iterator();
            while (it.hasNext()) {
                LIZ(this.LIZ, it.next().intValue(), iLayer);
            }
        }
        if (!this.LJII) {
            Set<Integer> activateEvents = iLayer.getActivateEvents();
            if (activateEvents != null && !activateEvents.isEmpty()) {
                Iterator<Integer> it2 = activateEvents.iterator();
                while (it2.hasNext()) {
                    LIZ(this.LIZIZ, it2.next().intValue(), iLayer);
                }
            }
            iLayer.setActivated(true);
            iLayer.getLayerType();
            return;
        }
        Set<Integer> activateEvents2 = iLayer.getActivateEvents();
        ArrayList arrayList = null;
        if (activateEvents2 != null && !activateEvents2.isEmpty()) {
            for (Integer num : activateEvents2) {
                LIZ(this.LIZIZ, num.intValue(), iLayer);
                if (this.LJIIIZ.contains(num)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(num);
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                iLayer.setActivated(true);
                iLayer.onActivate(arrayList, getVideoStateInquirer());
                return;
            }
            return;
        }
        iLayer.setActivated(true);
        iLayer.onActivate(null, getVideoStateInquirer());
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final boolean notifyEvent(IVideoLayerEvent iVideoLayerEvent) {
        boolean zLIZIZ;
        if (iVideoLayerEvent == null || this.LIZ == null) {
            return false;
        }
        if (this.LJIIIZ.isEmpty() && !this.LJII) {
            Iterator<ILayer> it = this.LJ.iterator();
            while (it.hasNext()) {
                ILayer next = it.next();
                if (!next.isActivated()) {
                    next.setActivated(true);
                }
            }
        }
        this.LJIIIZ.add(Integer.valueOf(iVideoLayerEvent.getType()));
        if (this.LJII) {
            TreeSet<ILayer> treeSet = this.LIZIZ.get(iVideoLayerEvent.getType());
            if (treeSet != null && !treeSet.isEmpty()) {
                TreeSet treeSet2 = new TreeSet();
                Iterator<ILayer> it2 = treeSet.iterator();
                while (it2.hasNext()) {
                    ILayer next2 = it2.next();
                    if (next2 != null) {
                        treeSet2.add(next2);
                    }
                }
                Iterator it3 = treeSet2.iterator();
                while (it3.hasNext()) {
                    ILayer iLayer = (ILayer) it3.next();
                    if (!iLayer.isActivated()) {
                        iLayer.setActivated(true);
                        iLayer.onActivate(Collections.singletonList(Integer.valueOf(iVideoLayerEvent.getType())), getVideoStateInquirer());
                    }
                }
            }
            if (!this.LJIIJ && this.LJIIIIZZ) {
                Iterator<ILayer> it4 = this.LJ.iterator();
                while (it4.hasNext()) {
                    ILayer next3 = it4.next();
                    if (next3 != null && next3.getActivateEvents() == null && !next3.isActivated()) {
                        next3.setActivated(true);
                        next3.onActivate(Collections.singletonList(Integer.valueOf(iVideoLayerEvent.getType())), getVideoStateInquirer());
                    }
                }
                this.LJIIJ = true;
            }
        }
        TreeSet<ILayer> treeSet3 = this.LIZ.get(iVideoLayerEvent.getType());
        if (treeSet3 != null && !treeSet3.isEmpty()) {
            TreeSet treeSet4 = new TreeSet();
            Iterator<ILayer> it5 = treeSet3.iterator();
            while (it5.hasNext()) {
                ILayer next4 = it5.next();
                if (next4 != null) {
                    treeSet4.add(next4);
                }
            }
            Iterator it6 = treeSet4.iterator();
            loop5: while (true) {
                zLIZIZ = false;
                while (it6.hasNext()) {
                    ILayer iLayer2 = (ILayer) it6.next();
                    if (iLayer2 instanceof InterfaceC21413618kN) {
                        if (!((InterfaceC21413618kN) iLayer2).LIZIZ(iVideoLayerEvent) && !zLIZIZ) {
                            break;
                        }
                    } else if ((!this.LJII || iLayer2.isActivated()) && (iLayer2 instanceof AbstractC21413518kM)) {
                        zLIZIZ = ((AbstractC21413518kM) iLayer2).LIZIZ(iVideoLayerEvent);
                    } else if (!this.LJII || iLayer2.isActivated()) {
                        if (iLayer2.handleVideoEvent(iVideoLayerEvent)) {
                        }
                    }
                    zLIZIZ = true;
                }
            }
        } else {
            zLIZIZ = false;
        }
        if (iVideoLayerEvent.getType() == 101) {
            this.LJIIIZ.clear();
            if (this.LJII && this.LJIIIIZZ) {
                Iterator<ILayer> it7 = this.LJ.iterator();
                while (it7.hasNext()) {
                    ILayer next5 = it7.next();
                    if (next5 != null) {
                        next5.setActivated(false);
                    }
                }
                this.LJIIJ = false;
            }
        }
        return zLIZIZ;
    }

    public static void LIZJ(SparseArray sparseArray, ILayer iLayer) {
        if (sparseArray != null && iLayer != null) {
            for (int i = 0; i < sparseArray.size(); i++) {
                if (sparseArray.valueAt(i) != null) {
                    ((TreeSet) sparseArray.valueAt(i)).remove(iLayer);
                }
            }
        }
    }

    @Override // com.ss.android.videoshop.layer.ILayerHost
    public final int findPositionForLayer(ILayer iLayer, ViewGroup viewGroup) {
        TreeSet<ILayer> treeSet;
        View lastAddedViewForGroup;
        if (iLayer == null || viewGroup == null || (treeSet = this.LJ) == null || !treeSet.contains(iLayer)) {
            return -1;
        }
        ILayer iLayerLower = this.LJ.lower(iLayer);
        while (iLayerLower != null && !iLayerLower.hasUI()) {
            iLayerLower = this.LJ.lower(iLayerLower);
        }
        int i = 0;
        if (iLayerLower != null && (lastAddedViewForGroup = iLayerLower.getLastAddedViewForGroup(viewGroup)) != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= viewGroup.getChildCount()) {
                    break;
                }
                if (lastAddedViewForGroup == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2)) {
                    if (i2 >= 0) {
                        return i2 + 1;
                    }
                } else {
                    i2++;
                }
            }
        }
        ILayer iLayerHigher = this.LJ.higher(iLayer);
        while (true) {
            if (iLayerHigher == null) {
                break;
            }
            if (!iLayerHigher.hasUI()) {
                iLayerHigher = this.LJ.higher(iLayerHigher);
            } else {
                View firstAddedViewForGroup = iLayerHigher.getFirstAddedViewForGroup(viewGroup);
                if (firstAddedViewForGroup != null) {
                    while (true) {
                        if (i >= viewGroup.getChildCount()) {
                            break;
                        }
                        if (firstAddedViewForGroup == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i)) {
                            if (i >= 0) {
                                return i;
                            }
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        return viewGroup.getChildCount();
    }

    public static void LIZ(SparseArray sparseArray, int i, ILayer iLayer) {
        if (sparseArray.indexOfKey(i) >= 0) {
            ((TreeSet) sparseArray.get(i)).add(iLayer);
            return;
        }
        TreeSet treeSet = new TreeSet();
        treeSet.add(iLayer);
        sparseArray.put(i, treeSet);
    }
}

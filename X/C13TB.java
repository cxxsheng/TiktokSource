package X;

import Y.ARunnableS43S1200000_40;
import android.text.TextUtils;
import android.util.Pair;
import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.playkit.common.ServiceManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13TB, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13TB {
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public SimVideoUrlModel LJ;
    public final C13TE LJFF;
    public final Map<String, C13TA> LIZ = new ConcurrentHashMap();
    public final Map<String, C1830090xcC<SimVideoUrlModel>> LJI = new ConcurrentHashMap();
    public final List<C13TF> LJII = new CopyOnWriteArrayList();

    public final boolean LJIIIIZZ() {
        if (PlayerSettingCenter.getSyncMediaConfig().LIZ() == 2) {
            return true;
        }
        return false;
    }

    public final SimVideoUrlModel LIZIZ() {
        if (this.LJ == null && !TextUtils.isEmpty(this.LIZLLL)) {
            this.LJ = LIZJ(this.LIZLLL);
        }
        return this.LJ;
    }

    public C13TB() {
        C20091713ce c20091713ce = C20091713ce.LJIJI;
        c20091713ce.LIZ.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13T9
            /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
            @Override // X.InterfaceC791210Uu4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void accept(java.lang.Object r10) {
                /*
                    Method dump skipped, instructions count: 252
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C13T9.accept(java.lang.Object):void");
            }
        });
        c20091713ce.LIZLLL.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13TD
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                C13TB c13tb = this.a;
                C20057113Ta c20057113Ta = (C20057113Ta) obj;
                c13tb.getClass();
                if (!TextUtils.isEmpty(c20057113Ta.LIZIZ) && !TextUtils.equals(c20057113Ta.LIZIZ, c13tb.LIZLLL)) {
                    String str = c20057113Ta.LIZIZ;
                    c13tb.LIZLLL = str;
                    c13tb.LJ = c13tb.LIZJ(str);
                }
            }
        });
        c20091713ce.LJFF.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13TJ
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                C13TB c13tb = this.a;
                c13tb.getClass();
                if (TextUtils.equals(((C13TZ) obj).LIZIZ, c13tb.LIZLLL)) {
                    c13tb.LIZLLL = null;
                    c13tb.LJ = null;
                }
            }
        });
        if (PlayerSettingCenter.getSyncMediaConfig().LJFF() == 2) {
            this.LJFF = (C13TE) ServiceManager.getCompatService("com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager");
        }
    }

    public final void LJI(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.LIZJ = str;
        if (this.LIZIZ == null) {
            this.LIZIZ = str;
        }
        Iterator it = ((CopyOnWriteArrayList) this.LJII).iterator();
        while (it.hasNext()) {
            ((C13TF) it.next()).onMoveToScene(str);
        }
    }

    public final void LJIIJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        List<SimVideoUrlModel> listLIZLLL = LIZLLL(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSCMediaByReset ,sceneId =");
        sb.append(str);
        sb.append(",media size = ");
        sb.append(listLIZLLL.size());
        C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb));
        C13TE c13te = this.LJFF;
        if (c13te != null) {
            c13te.LJJLI(str, true, true, listLIZLLL);
        }
    }

    public final SimVideoUrlModel LIZJ(String str) {
        SimVideoUrlModel simVideoUrlModel;
        String str2 = this.LIZJ;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && !((ConcurrentHashMap) this.LIZ).isEmpty()) {
            C13TA c13ta = (C13TA) ((ConcurrentHashMap) this.LIZ).get(str2);
            if (c13ta != null && !TextUtils.isEmpty(str) && (simVideoUrlModel = (SimVideoUrlModel) ((ConcurrentHashMap) c13ta.LIZJ).get(str)) != null) {
                return simVideoUrlModel;
            }
            Iterator it = ((ConcurrentHashMap) this.LIZ).values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C13TA c13ta2 = (C13TA) it.next();
                c13ta2.getClass();
                if (!TextUtils.isEmpty(str) && ((ConcurrentHashMap) c13ta2.LIZJ).containsKey(str)) {
                    if (!TextUtils.isEmpty(str)) {
                        return (SimVideoUrlModel) ((ConcurrentHashMap) c13ta2.LIZJ).get(str);
                    }
                }
            }
        }
        return null;
    }

    public final List<SimVideoUrlModel> LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        for (C13TA c13ta : ((ConcurrentHashMap) this.LIZ).values()) {
            c13ta.getClass();
            if (!TextUtils.isEmpty(str) && ((ConcurrentHashMap) c13ta.LIZJ).containsKey(str)) {
                return new ArrayList(c13ta.LIZIZ);
            }
        }
        return new ArrayList();
    }

    public final void LJIIIZ(String str) {
        C13TA c13ta;
        if (!TextUtils.isEmpty(str) && ((ConcurrentHashMap) this.LJI).containsKey(str)) {
            final List listLIZLLL = LIZLLL(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateSCMediaByDiff ,sceneId =");
            sb.append(str);
            sb.append(",media size = ");
            sb.append(listLIZLLL.size());
            C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb));
            final C1830090xcC c1830090xcC = (C1830090xcC) ((ConcurrentHashMap) this.LJI).get(str);
            ARunnableS43S1200000_40 aRunnableS43S1200000_40 = new ARunnableS43S1200000_40(this, str, listLIZLLL, 9);
            if (listLIZLLL == c1830090xcC.LIZLLL) {
                aRunnableS43S1200000_40.run();
            } else {
                List list = c1830090xcC.LJ;
                if (listLIZLLL.isEmpty()) {
                    int size = c1830090xcC.LIZLLL.size();
                    c1830090xcC.LIZLLL = null;
                    c1830090xcC.LJ = Collections.emptyList();
                    c1830090xcC.LIZ.onRemoved(0, size);
                    c1830090xcC.LIZ(list, aRunnableS43S1200000_40);
                } else {
                    List<T> list2 = c1830090xcC.LIZLLL;
                    if (list2 != 0 && !list2.isEmpty()) {
                        final List<T> list3 = c1830090xcC.LIZLLL;
                        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.0xcA
                            @Override // androidx.recyclerview.widget.DiffUtil.Callback
                            public final int getNewListSize() {
                                return listLIZLLL.size();
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.Callback
                            public final int getOldListSize() {
                                return list3.size();
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.Callback
                            public final boolean areItemsTheSame(int i, int i2) {
                                Object obj = list3.get(i);
                                Object obj2 = listLIZLLL.get(i2);
                                if (obj != null) {
                                    if (obj2 != null) {
                                        return c1830090xcC.LIZIZ.areItemsTheSame(obj, obj2);
                                    }
                                    return false;
                                }
                                if (obj2 == null) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.Callback
                            public final boolean areContentsTheSame(int i, int i2) {
                                Object obj = list3.get(i);
                                Object obj2 = listLIZLLL.get(i2);
                                if (obj != null) {
                                    if (obj2 != null) {
                                        return c1830090xcC.LIZIZ.areContentsTheSame(obj, obj2);
                                    }
                                } else if (obj2 == null) {
                                    return true;
                                }
                                throw new AssertionError();
                            }
                        });
                        List list4 = c1830090xcC.LJ;
                        c1830090xcC.LIZLLL = listLIZLLL;
                        c1830090xcC.LJ = Collections.unmodifiableList(listLIZLLL);
                        diffResultCalculateDiff.dispatchUpdatesTo(c1830090xcC.LIZ);
                        c1830090xcC.LIZ(list4, aRunnableS43S1200000_40);
                    } else {
                        c1830090xcC.LIZLLL = listLIZLLL;
                        c1830090xcC.LJ = Collections.unmodifiableList(listLIZLLL);
                        c1830090xcC.LIZ.onInserted(0, listLIZLLL.size());
                        c1830090xcC.LIZ(list, aRunnableS43S1200000_40);
                    }
                }
            }
            if (PlayerSettingCenter.getSyncMediaConfig().LIZJ() > 0 && (c13ta = (C13TA) ((ConcurrentHashMap) this.LIZ).get(str)) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setLastPartData ================== size = ");
                sb2.append(Integer.valueOf(listLIZLLL.size()));
                C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb2));
                c13ta.LJ = new ArrayList(listLIZLLL);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.List] */
    public final List<SimVideoUrlModel> LIZLLL(String str) {
        String str2;
        ArrayList arrayListSubList;
        ArrayList arrayListSubList2;
        ArrayList arrayListSubList3;
        C13TA c13ta = (C13TA) ((ConcurrentHashMap) this.LIZ).get(str);
        if (c13ta == null) {
            c13ta = new C13TA();
            ((ConcurrentHashMap) this.LIZ).put(str, c13ta);
        }
        ArrayList arrayList = new ArrayList(c13ta.LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMediaForSC ,sceneId =");
        sb.append(str);
        sb.append(",all media size = ");
        sb.append(arrayList.size());
        C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb));
        ArrayList arrayList2 = arrayList;
        if (PlayerSettingCenter.getSyncMediaConfig().LIZJ() > 0) {
            int iLIZJ = PlayerSettingCenter.getSyncMediaConfig().LIZJ();
            int iLIZLLL = PlayerSettingCenter.getSyncMediaConfig().LIZLLL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getPartMediaForSC ,sceneId =");
            sb2.append(str);
            sb2.append(",offset = ");
            sb2.append(iLIZLLL);
            sb2.append(",count = ");
            sb2.append(iLIZJ);
            C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb2));
            arrayList2 = arrayList;
            if (iLIZJ > 0) {
                if (!TextUtils.isEmpty(this.LIZLLL)) {
                    String str3 = this.LIZLLL;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        }
                        SimVideoUrlModel simVideoUrlModel = (SimVideoUrlModel) arrayList.get(i);
                        if (simVideoUrlModel != null && TextUtils.equals(str3, simVideoUrlModel.getSourceId())) {
                            if (i >= 0) {
                                int iMax = Math.max(0, iLIZLLL + i);
                                int iMin = Math.min(iLIZJ + iMax, arrayList.size());
                                if (iMax < iMin) {
                                    c13ta.LIZIZ(iMax, iMin);
                                    arrayListSubList3 = arrayList.subList(iMax, iMin);
                                } else {
                                    C20101313eC.LIZ("PMOperate_SM", "getPartMediaForSC ,all data,subList index error!!!");
                                    arrayListSubList3 = arrayList;
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("getPartMediaForSC ,playingIndex =");
                                sb3.append(i);
                                sb3.append(",startIndex = ");
                                sb3.append(iMax);
                                sb3.append(",endIndex = ");
                                sb3.append(iMin);
                                C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb3));
                                arrayList2 = arrayListSubList3;
                            }
                        } else {
                            i++;
                        }
                    }
                    Pair<Integer, Integer> pair = c13ta.LIZ;
                    if (pair != null) {
                        int iIntValue = ((Integer) pair.first).intValue();
                        int iIntValue2 = ((Integer) pair.second).intValue();
                        int iMax2 = Math.max(0, iIntValue);
                        int iMin2 = Math.min(iIntValue2, arrayList.size());
                        if (iMax2 < iMin2) {
                            c13ta.LIZIZ(iMax2, iMin2);
                            arrayListSubList2 = arrayList.subList(iMax2, iMin2);
                        } else {
                            C20101313eC.LIZ("PMOperate_SM", "getPartMediaForSC,tag = last,all data,subList index error!!!");
                            arrayListSubList2 = arrayList;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("getPartMediaForSC , playing source not find ,tag = last ,startIndex = ");
                        sb4.append(iMax2);
                        sb4.append(",endIndex = ");
                        sb4.append(iMin2);
                        C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb4));
                        arrayList2 = arrayListSubList2;
                    } else {
                        C20101313eC.LIZ("PMOperate_SM", "getPartMediaForSC , playing source not find ,all data");
                        arrayList2 = arrayList;
                    }
                } else {
                    int iMax3 = Math.max(0, iLIZLLL);
                    int iMin3 = Math.min(iLIZJ + iMax3, arrayList.size());
                    Pair<Integer, Integer> pair2 = c13ta.LIZ;
                    if (pair2 == null) {
                        str2 = "default";
                    } else {
                        str2 = "last";
                        int iIntValue3 = ((Integer) pair2.first).intValue();
                        int iIntValue4 = ((Integer) pair2.second).intValue();
                        iMax3 = Math.max(0, iIntValue3);
                        iMin3 = Math.min(iIntValue4, arrayList.size());
                    }
                    if (iMax3 < iMin3) {
                        c13ta.LIZIZ(iMax3, iMin3);
                        arrayListSubList = arrayList.subList(iMax3, iMin3);
                    } else {
                        C20101313eC.LIZ("PMOperate_SM", "getPartMediaForSC ,all data,subList index error!!!");
                        arrayListSubList = arrayList;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("getPartMediaForSC , playing source null ,tag = ");
                    sb5.append(str2);
                    sb5.append(",startIndex = ");
                    sb5.append(iMax3);
                    sb5.append(",endIndex = ");
                    sb5.append(iMin3);
                    C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb5));
                    arrayList2 = arrayListSubList;
                }
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("getMediaForSC ,sceneId =");
        sb6.append(str);
        sb6.append(",sync media size = ");
        sb6.append(arrayList2.size());
        C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb6));
        return arrayList2;
    }

    public final void LJII(String str, int i, int i2) {
        if (TextUtils.isEmpty(str) || i < 0 || i2 < 1 || !((ConcurrentHashMap) this.LIZ).containsKey(str)) {
            return;
        }
        C13TA c13ta = (C13TA) ((ConcurrentHashMap) this.LIZ).get(str);
        c13ta.getClass();
        int i3 = i2 + i;
        if (i3 <= ((CopyOnWriteArrayList) c13ta.LIZIZ).size()) {
            ((CopyOnWriteArrayList) c13ta.LIZIZ).subList(i, i3).clear();
        }
        C13TE c13te = this.LJFF;
        if (c13te != null) {
            c13te.LJ(str, i, i2);
        }
        Iterator it = ((CopyOnWriteArrayList) this.LJII).iterator();
        while (it.hasNext()) {
            ((C13TF) it.next()).onRemoveMedia(str, i, i2);
        }
    }

    public final void LIZ(String str, List<SimVideoUrlModel> list, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addMediaList ,sceneId =");
        sb.append(str);
        sb.append(",media size = ");
        sb.append(list.size());
        sb.append(",isReset = ");
        sb.append(z);
        C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (C13QW.LIZ(list)) {
            list = new ArrayList<>();
        }
        C13TA c13ta = (C13TA) ((ConcurrentHashMap) this.LIZ).get(str);
        if (c13ta == null) {
            c13ta = new C13TA();
            ((ConcurrentHashMap) this.LIZ).put(str, c13ta);
        }
        if (z) {
            ((ConcurrentHashMap) c13ta.LIZJ).clear();
            ((ConcurrentHashMap) c13ta.LIZLLL).clear();
            ((CopyOnWriteArrayList) c13ta.LIZIZ).clear();
        }
        for (SimVideoUrlModel simVideoUrlModel : list) {
            if (simVideoUrlModel != null) {
                ((CopyOnWriteArrayList) c13ta.LIZIZ).add(simVideoUrlModel);
                c13ta.LIZ(simVideoUrlModel);
            }
        }
        if (PlayerSettingCenter.getSyncMediaConfig().LJFF() == 2) {
            if (PlayerSettingCenter.getSyncMediaConfig().LJ() == 2) {
                LJIIJ(str);
            } else if (PlayerSettingCenter.getSyncMediaConfig().LJ() == 3 && ((ConcurrentHashMap) this.LJI).containsKey(str)) {
                LJIIIZ(str);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("updateSCMediaByOrigin ,sceneId =");
                sb2.append(str);
                sb2.append(",media size = ");
                sb2.append(list.size());
                sb2.append(",isReset = ");
                sb2.append(z);
                C20101313eC.LIZ("PMOperate_SM", StringBuilderCache.release(sb2));
                C13TE c13te = this.LJFF;
                if (c13te != null) {
                    c13te.LJJLI(str, z, z, list);
                }
            }
        }
        Iterator it = ((CopyOnWriteArrayList) this.LJII).iterator();
        while (it.hasNext()) {
            ((C13TF) it.next()).onAddMediaList(str, list, z);
        }
    }

    public final void LJFF(int i, int i2, String str, List list) {
        if (!TextUtils.isEmpty(str) && i >= 0 && i2 >= 1 && !C13QW.LIZ(list)) {
            ArrayList arrayList = (ArrayList) list;
            if (i2 != arrayList.size()) {
                return;
            }
            C13TA c13ta = (C13TA) ((ConcurrentHashMap) this.LIZ).get(str);
            if (c13ta == null) {
                c13ta = new C13TA();
                ((ConcurrentHashMap) this.LIZ).put(str, c13ta);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertMedia startPotion = ");
            sb.append(i);
            sb.append(",count = ");
            sb.append(Integer.valueOf(arrayList.size()));
            StringBuilderCache.release(sb);
            ((CopyOnWriteArrayList) c13ta.LIZIZ).size();
            arrayList.isEmpty();
            Iterator it = arrayList.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                SimVideoUrlModel simVideoUrlModel = (SimVideoUrlModel) it.next();
                if (simVideoUrlModel == null) {
                    it.remove();
                } else {
                    int i4 = i + i3;
                    if (i4 <= ((CopyOnWriteArrayList) c13ta.LIZIZ).size()) {
                        ((CopyOnWriteArrayList) c13ta.LIZIZ).add(i4, simVideoUrlModel);
                        c13ta.LIZ(simVideoUrlModel);
                        i3++;
                    }
                }
            }
            C13TE c13te = this.LJFF;
            if (c13te != null) {
                c13te.LJJJ(i, i2, str, list);
            }
            Iterator it2 = ((CopyOnWriteArrayList) this.LJII).iterator();
            while (it2.hasNext()) {
                ((C13TF) it2.next()).onInsertMedia(str, i, list);
            }
        }
    }
}

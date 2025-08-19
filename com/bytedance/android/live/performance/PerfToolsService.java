package com.bytedance.android.live.performance;

import X.C1621630sBy;
import X.C1804930wxc;
import X.C2243681Cl1;
import X.C2243711Cl4;
import X.C2243731Cl6;
import X.C2381221I3h;
import X.C2381231I3i;
import X.C2381241I3j;
import Y.ARunnableS179S0200000_48;
import android.app.Activity;
import android.app.Dialog;
import android.text.TextUtils;
import android.view.WindowManager;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.android.live.performance.views.charts.LineChartView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class PerfToolsService implements IPerfToolsService {
    public C2381221I3h mPresenter;

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void clearDynamicData() {
        C2381231I3i.LIZIZ();
    }

    public PerfToolsService() {
        ServiceManager.registerService(IPerfToolsService.class, this);
        this.mPresenter = new C2381221I3h();
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public int getCurrentEntrance() {
        C2381221I3h c2381221I3h = this.mPresenter;
        if (c2381221I3h == null) {
            return -1;
        }
        return c2381221I3h.LJJI;
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public int getCurrentPerformanceType() {
        C2381221I3h c2381221I3h = this.mPresenter;
        if (c2381221I3h == null) {
            return -1;
        }
        return c2381221I3h.LJJIFFI;
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public boolean isContentVisible() {
        C2381221I3h c2381221I3h = this.mPresenter;
        if (c2381221I3h != null && c2381221I3h.LJI) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public boolean isNormalViewVisible() {
        C2381221I3h c2381221I3h = this.mPresenter;
        if (c2381221I3h != null && c2381221I3h.LIZLLL()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public boolean isPerformanceViewVisible() {
        C2381221I3h c2381221I3h = this.mPresenter;
        if (c2381221I3h != null && c2381221I3h.LJ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void dismiss() {
        C2381221I3h c2381221I3h = this.mPresenter;
        if (c2381221I3h == null) {
            return;
        }
        c2381221I3h.LIZ();
        c2381221I3h.LIZIZ();
        c2381221I3h.LJJ = null;
        c2381221I3h.LJIJJ = null;
        c2381221I3h.LIZ = null;
        C2381231I3i.LIZIZ();
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void clearSceneInfo() {
        for (String str : C2381231I3i.LIZIZ.keySet()) {
            HashMap<String, C2381241I3j> map = C2381231I3i.LIZIZ;
            C2381241I3j c2381241I3j = map.get(str);
            if (c2381241I3j != null && c2381241I3j.LIZLLL == 1) {
                HashMap<String, String> map2 = c2381241I3j.LIZIZ;
                if (map2 != null) {
                    map2.clear();
                }
                map.remove(str);
                C2381231I3i.LJIIJ(str, false);
            }
        }
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void verifyEntranceNormalData() {
        C2381221I3h c2381221I3h;
        if (C1804930wxc.LIZ() && (c2381221I3h = this.mPresenter) != null) {
            c2381221I3h.getClass();
            ArrayList arrayList = new ArrayList();
            if (c2381221I3h.LJJI == 4) {
                if (c2381221I3h.LJIJ != null && c2381221I3h.LJ()) {
                    arrayList.addAll(c2381221I3h.LJIJ.b);
                }
            } else if (c2381221I3h.LJIIJJI != null && c2381221I3h.LIZLLL()) {
                arrayList.addAll(c2381221I3h.LJIIJJI.b);
            }
            int i = this.mPresenter.LJJI;
            IPerfToolsService iPerfToolsService = C2381231I3i.LIZ;
            if (!arrayList.isEmpty()) {
                if (i == 1) {
                    if (C2381231I3i.LJIIIIZZ()) {
                        i = 9;
                    } else {
                        i = 10;
                    }
                } else if (i == 2) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!C2381231I3i.LIZ(((C2243731Cl6) it.next()).LIZ)) {
                            it.remove();
                        }
                    }
                }
                List<String> list = C2381231I3i.LIZJ.get(Integer.valueOf(i));
                if (list != null && !list.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (!list.contains(((C2243731Cl6) it2.next()).LIZ)) {
                            it2.remove();
                        }
                    }
                }
            }
            C2381221I3h c2381221I3h2 = this.mPresenter;
            if (c2381221I3h2.LJJI == 4) {
                if (c2381221I3h2.LJIJ != null && c2381221I3h2.LJ()) {
                    C2243681Cl1 c2243681Cl1 = c2381221I3h2.LJIJ;
                    ((ArrayList) c2243681Cl1.b).clear();
                    ((ArrayList) c2243681Cl1.b).addAll(arrayList);
                    c2243681Cl1.notifyDataSetChanged();
                    return;
                }
                return;
            }
            if (c2381221I3h2.LJIIJJI != null && c2381221I3h2.LIZLLL()) {
                C2243711Cl4 c2243711Cl4 = c2381221I3h2.LJIIJJI;
                ((ArrayList) c2243711Cl4.b).clear();
                ((ArrayList) c2243711Cl4.b).addAll(arrayList);
                c2243711Cl4.notifyDataSetChanged();
            }
        }
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public List<C2243731Cl6> getDataForEntrance(int i) {
        return C2381231I3i.LJFF(i);
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public String getNormalInfo(String str) {
        return C2381231I3i.LJI(str);
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public String getPerformanceChartTitle(int i) {
        return C2381231I3i.LJII(i).get("data_performance_title");
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void initAndShowDebugTool(boolean z) {
        if (this.mPresenter == null) {
            this.mPresenter = new C2381221I3h();
        }
        if (!z) {
            dismiss();
            return;
        }
        C2381221I3h c2381221I3h = this.mPresenter;
        if (!c2381221I3h.LJII && !c2381221I3h.LJI) {
            c2381221I3h.LIZJ();
        }
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public IPerfToolsService setActivity(Activity activity) {
        C2381221I3h c2381221I3h = this.mPresenter;
        if (c2381221I3h == null) {
            return this;
        }
        c2381221I3h.LJJ = activity;
        if (activity != null) {
            c2381221I3h.LIZ = (WindowManager) activity.getApplicationContext().getSystemService("window");
        }
        return this;
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void updatePerformanceChart(double d) {
        C2381221I3h c2381221I3h = this.mPresenter;
        if (c2381221I3h != null && c2381221I3h.LJIIL != null) {
            LineChartView.Data data = new LineChartView.Data(d, new Date());
            LineChartView lineChartView = c2381221I3h.LJIIL;
            ((ArrayList) lineChartView.j).add(data);
            lineChartView.LJIIIIZZ();
        }
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void addLiveCoreInfoKey(JSONObject jSONObject) {
        List<String> list;
        if (jSONObject != null) {
            if (C2381231I3i.LJ && (list = C2381231I3i.LIZJ.get(10)) != null) {
                ArrayList arrayList = new ArrayList(list);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    arrayList.add(itKeys.next());
                }
                C2381231I3i.LIZJ.put(10, arrayList);
                C2381231I3i.LJ = false;
                return;
            }
            return;
        }
        IPerfToolsService iPerfToolsService = C2381231I3i.LIZ;
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public List<Double> getDataForPerformanceEntrance(int i) {
        C2381241I3j c2381241I3j;
        String str = C2381231I3i.LJII(i).get("data_performance_type");
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            HashMap<String, C2381241I3j> map = C2381231I3i.LIZIZ;
            if (map.containsKey(str) && (c2381241I3j = map.get(str)) != null && c2381241I3j.LIZLLL == 2) {
                arrayList.addAll(c2381241I3j.LIZJ);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void removeClientInfo(JSONObject jSONObject) {
        final C2381221I3h c2381221I3h;
        if (jSONObject != null && (c2381221I3h = this.mPresenter) != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                final String next = itKeys.next();
                if (c2381221I3h.LJIIJJI != null) {
                    if (!C1804930wxc.LIZ()) {
                        c2381221I3h.LJJII.post(new Runnable() { // from class: X.1Cl5
                            @Override // java.lang.Runnable
                            public final void run() {
                                C2243731Cl6 c2243731Cl6LLLLJI;
                                C2381221I3h c2381221I3h2 = c2381221I3h;
                                String str = next;
                                C2243711Cl4 c2243711Cl4 = c2381221I3h2.LJIIJJI;
                                if (c2243711Cl4 != null && (c2243731Cl6LLLLJI = c2243711Cl4.LLLLJI(str)) != null) {
                                    ((ArrayList) c2243711Cl4.b).remove(c2243731Cl6LLLLJI);
                                    c2243711Cl4.notifyDataSetChanged();
                                }
                            }
                        });
                    } else {
                        C2243711Cl4 c2243711Cl4 = c2381221I3h.LJIIJJI;
                        C2243731Cl6 c2243731Cl6LLLLJI = c2243711Cl4.LLLLJI(next);
                        if (c2243731Cl6LLLLJI != null) {
                            ((ArrayList) c2243711Cl4.b).remove(c2243731Cl6LLLLJI);
                            c2243711Cl4.notifyDataSetChanged();
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void removeSceneInfo(String str) {
        C2381241I3j c2381241I3j;
        IPerfToolsService iPerfToolsService = C2381231I3i.LIZ;
        if (!TextUtils.isEmpty(str)) {
            HashMap<String, C2381241I3j> map = C2381231I3i.LIZIZ;
            if (map.containsKey(str) && (c2381241I3j = map.get(str)) != null && c2381241I3j.LIZLLL == 1) {
                map.remove(str);
                C2381231I3i.LJIIJ(str, false);
            }
        }
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void addClientInfoKey(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (C2381231I3i.LJFF) {
                HashMap<Integer, List<String>> map = C2381231I3i.LIZJ;
                List<String> list = map.get(10);
                List<String> list2 = map.get(9);
                if (list2 != null && list != null) {
                    ArrayList arrayList = new ArrayList(list);
                    ArrayList arrayList2 = new ArrayList(list2);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        arrayList.add(next);
                        arrayList2.add(next);
                        ((ArrayList) C2381231I3i.LJI).add(next);
                    }
                    HashMap<Integer, List<String>> map2 = C2381231I3i.LIZJ;
                    map2.put(10, arrayList);
                    map2.put(9, arrayList2);
                    C2381231I3i.LJFF = false;
                    return;
                }
                return;
            }
            return;
        }
        IPerfToolsService iPerfToolsService = C2381231I3i.LIZ;
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void updateNormalInfo(C2243731Cl6 c2243731Cl6) {
        C2381221I3h c2381221I3h;
        IPerfToolsService iPerfToolsService;
        C2381221I3h c2381221I3h2;
        if (c2243731Cl6 != null && !TextUtils.isEmpty(c2243731Cl6.LIZIZ) && (c2381221I3h = this.mPresenter) != null && c2381221I3h.LJIIJJI != null && c2381221I3h.LIZLLL()) {
            String str = c2243731Cl6.LIZ;
            IPerfToolsService iPerfToolsService2 = C2381231I3i.LIZ;
            if (!TextUtils.isEmpty(str) && (iPerfToolsService = C2381231I3i.LIZ) != null) {
                int currentEntrance = iPerfToolsService.getCurrentEntrance();
                if (currentEntrance == 1) {
                    if (C2381231I3i.LJIIIIZZ()) {
                        currentEntrance = 9;
                    } else {
                        currentEntrance = 10;
                    }
                } else {
                    if (currentEntrance == 2) {
                        if (!C2381231I3i.LIZ(str)) {
                            return;
                        }
                    }
                    c2381221I3h2 = this.mPresenter;
                    if (c2381221I3h2.LJIIJJI == null && c2381221I3h2.LIZLLL()) {
                        if (!C1804930wxc.LIZ()) {
                            c2381221I3h2.LJJII.post(new ARunnableS179S0200000_48(c2381221I3h2, c2243731Cl6, 6));
                            return;
                        } else {
                            c2381221I3h2.LJIIJJI.LLLLIL(c2243731Cl6);
                            return;
                        }
                    }
                    return;
                }
                List<String> list = C2381231I3i.LIZJ.get(Integer.valueOf(currentEntrance));
                if (list != null && !list.isEmpty()) {
                    Iterator<String> it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next().equals(str)) {
                            c2381221I3h2 = this.mPresenter;
                            if (c2381221I3h2.LJIIJJI == null) {
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void setDialog(Dialog dialog, boolean z) {
        C2381221I3h c2381221I3h = this.mPresenter;
        if (c2381221I3h == null) {
            return;
        }
        c2381221I3h.LJIJJ = dialog;
        c2381221I3h.LJIJJLI = z;
        if (c2381221I3h.LJII) {
            c2381221I3h.LIZLLL.setDialog(dialog);
        } else {
            if (!c2381221I3h.LJI) {
                return;
            }
            c2381221I3h.LIZJ.setDialog(dialog);
        }
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void setData(String str, String str2) {
        IPerfToolsService iPerfToolsService;
        IPerfToolsService iPerfToolsService2 = C2381231I3i.LIZ;
        if (!TextUtils.isEmpty(str) && str2 != null && (iPerfToolsService = C2381231I3i.LIZ) != null) {
            String strTrim = str2.trim();
            C2381241I3j c2381241I3j = new C2381241I3j();
            c2381241I3j.LIZ = strTrim;
            c2381241I3j.LIZLLL = 0;
            C2381231I3i.LIZIZ.put(str, c2381241I3j);
            if (iPerfToolsService.isContentVisible()) {
                int currentEntrance = iPerfToolsService.getCurrentEntrance();
                if (currentEntrance == 1) {
                    if (C2381231I3i.LJIIIIZZ()) {
                        currentEntrance = 9;
                    } else {
                        currentEntrance = 10;
                    }
                }
                List<String> list = C2381231I3i.LIZJ.get(Integer.valueOf(currentEntrance));
                if (list != null && !list.isEmpty() && list.contains(str)) {
                    if (currentEntrance == 2 && !C2381231I3i.LIZ(str)) {
                        return;
                    }
                    iPerfToolsService.updateNormalInfo(new C2243731Cl6(str, C2381231I3i.LIZJ(str), strTrim));
                }
            }
        }
    }

    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void setSceneInfo(String str, Map<String, String> map) {
        IPerfToolsService iPerfToolsService;
        String str2;
        IPerfToolsService iPerfToolsService2 = C2381231I3i.LIZ;
        if (!TextUtils.isEmpty(str) && map != null && (iPerfToolsService = C2381231I3i.LIZ) != null) {
            C2381241I3j c2381241I3j = new C2381241I3j();
            HashMap<String, String> map2 = new HashMap<>();
            c2381241I3j.LIZIZ = map2;
            map2.putAll(map);
            c2381241I3j.LIZLLL = 1;
            HashMap<String, C2381241I3j> map3 = C2381231I3i.LIZIZ;
            map3.put(str, c2381241I3j);
            C2381231I3i.LJIIJ(str, true);
            if ("link_mic".equals(str) && map.containsKey("stream_mix_on_client")) {
                String str3 = map.get("stream_mix_on_client");
                if (str3 != null && str3.equals(ProfileManager.VERSION)) {
                    str2 = "mixOnClient";
                } else {
                    str2 = "mixOnServer";
                }
                iPerfToolsService.updateNormalInfo(new C2243731Cl6("data_mix_type", C1621630sBy.LJJIII(R.string.__res_0x7f11a9fa), str2));
                C2381241I3j c2381241I3j2 = new C2381241I3j();
                c2381241I3j2.LIZLLL = 0;
                c2381241I3j2.LIZ = str2;
                map3.put("data_mix_type", c2381241I3j2);
            }
            List<String> list = C2381231I3i.LIZJ.get(Integer.valueOf(C2381231I3i.LIZLLL(str)));
            if (list != null && !list.isEmpty()) {
                for (String str4 : list) {
                    C2381231I3i.LIZ.updateNormalInfo(new C2243731Cl6(str4, C2381231I3i.LIZJ(str4), C2381231I3i.LJI(str4)));
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.android.live.performance.api.IPerfToolsService
    public void addPerformanceData(String str, double d) {
        IPerfToolsService iPerfToolsService;
        C2381241I3j c2381241I3j;
        IPerfToolsService iPerfToolsService2 = C2381231I3i.LIZ;
        if (!TextUtils.isEmpty(str) && (iPerfToolsService = C2381231I3i.LIZ) != null && iPerfToolsService.isContentVisible()) {
            if (!iPerfToolsService.isPerformanceViewVisible() && iPerfToolsService.isNormalViewVisible()) {
                if (!TextUtils.isEmpty("gift_effect")) {
                    if (((ArrayList) C2381231I3i.LIZLLL).contains(Integer.valueOf(C2381231I3i.LIZLLL("gift_effect")))) {
                        String strLJ = C2381231I3i.LJ("gift_effect", str);
                        str.getClass();
                        switch (str.hashCode()) {
                            case -1304311193:
                                if (str.equals("data_avg_fps")) {
                                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a9e5);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(d);
                                    sb.append("");
                                    iPerfToolsService.updateNormalInfo(new C2243731Cl6(strLJ, strLJJIII, StringBuilderCache.release(sb)));
                                    HashMap<String, C2381241I3j> map = C2381231I3i.LIZIZ;
                                    C2381241I3j c2381241I3j2 = map.get(strLJ);
                                    if (c2381241I3j2 == null) {
                                        c2381241I3j2 = new C2381241I3j();
                                        c2381241I3j2.LIZLLL = 0;
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(d);
                                    sb2.append("");
                                    c2381241I3j2.LIZ = StringBuilderCache.release(sb2);
                                    map.put(strLJ, c2381241I3j2);
                                    break;
                                }
                                break;
                            case -947329893:
                                if (str.equals("data_cpu_speed")) {
                                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a9d7);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(d);
                                    sb3.append("s");
                                    iPerfToolsService.updateNormalInfo(new C2243731Cl6(strLJ, strLJJIII2, StringBuilderCache.release(sb3)));
                                    HashMap<String, C2381241I3j> map2 = C2381231I3i.LIZIZ;
                                    C2381241I3j c2381241I3j3 = map2.get(strLJ);
                                    if (c2381241I3j3 == null) {
                                        c2381241I3j3 = new C2381241I3j();
                                        c2381241I3j3.LIZLLL = 0;
                                    }
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(d);
                                    sb4.append("s");
                                    c2381241I3j3.LIZ = StringBuilderCache.release(sb4);
                                    map2.put(strLJ, c2381241I3j3);
                                    break;
                                }
                                break;
                            case -816061345:
                                if (str.equals("data_temperature")) {
                                    String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11a9ce);
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(d);
                                    sb5.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a9d1));
                                    iPerfToolsService.updateNormalInfo(new C2243731Cl6(strLJ, strLJJIII3, StringBuilderCache.release(sb5)));
                                    HashMap<String, C2381241I3j> map3 = C2381231I3i.LIZIZ;
                                    C2381241I3j c2381241I3j4 = map3.get(strLJ);
                                    if (c2381241I3j4 == null) {
                                        c2381241I3j4 = new C2381241I3j();
                                        c2381241I3j4.LIZLLL = 0;
                                    }
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append(d);
                                    sb6.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a9d1));
                                    c2381241I3j4.LIZ = StringBuilderCache.release(sb6);
                                    map3.put(strLJ, c2381241I3j4);
                                    break;
                                }
                                break;
                            case 1077775884:
                                if (str.equals("data_cpu_rate")) {
                                    String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11a9d5);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    double d2 = 100.0d * d;
                                    sb7.append(d2);
                                    sb7.append("%");
                                    iPerfToolsService.updateNormalInfo(new C2243731Cl6(strLJ, strLJJIII4, StringBuilderCache.release(sb7)));
                                    HashMap<String, C2381241I3j> map4 = C2381231I3i.LIZIZ;
                                    C2381241I3j c2381241I3j5 = map4.get(strLJ);
                                    if (c2381241I3j5 == null) {
                                        c2381241I3j5 = new C2381241I3j();
                                        c2381241I3j5.LIZLLL = 0;
                                    }
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append(d2);
                                    sb8.append("%");
                                    c2381241I3j5.LIZ = StringBuilderCache.release(sb8);
                                    map4.put(strLJ, c2381241I3j5);
                                    break;
                                }
                                break;
                        }
                    }
                }
                if (!TextUtils.isEmpty("ktv")) {
                    if (((ArrayList) C2381231I3i.LIZLLL).contains(Integer.valueOf(C2381231I3i.LIZLLL("ktv")))) {
                        String strLJ2 = C2381231I3i.LJ("ktv", str);
                        if ("data_http_rtt".equals(str)) {
                            String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f11a9eb);
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append(d);
                            sb9.append("ms");
                            iPerfToolsService.updateNormalInfo(new C2243731Cl6(strLJ2, strLJJIII5, StringBuilderCache.release(sb9)));
                            HashMap<String, C2381241I3j> map5 = C2381231I3i.LIZIZ;
                            C2381241I3j c2381241I3j6 = map5.get(strLJ2);
                            if (c2381241I3j6 == null) {
                                c2381241I3j6 = new C2381241I3j();
                                c2381241I3j6.LIZLLL = 0;
                            }
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append(d);
                            sb10.append("ms");
                            c2381241I3j6.LIZ = StringBuilderCache.release(sb10);
                            map5.put(strLJ2, c2381241I3j6);
                        }
                    }
                }
            }
            HashMap<String, C2381241I3j> map6 = C2381231I3i.LIZIZ;
            if (!map6.containsKey(str)) {
                c2381241I3j = new C2381241I3j();
                ArrayList arrayList = new ArrayList();
                c2381241I3j.LIZJ = arrayList;
                arrayList.add(Double.valueOf(d));
                c2381241I3j.LIZLLL = 2;
            } else {
                c2381241I3j = map6.get(str);
                if (c2381241I3j != null && c2381241I3j.LIZLLL == 2) {
                    if (c2381241I3j.LIZJ == null) {
                        c2381241I3j.LIZJ = new ArrayList();
                    }
                    ((ArrayList) c2381241I3j.LIZJ).add(Double.valueOf(d));
                } else {
                    c2381241I3j = new C2381241I3j();
                    ArrayList arrayList2 = new ArrayList();
                    c2381241I3j.LIZJ = arrayList2;
                    arrayList2.add(Double.valueOf(d));
                    c2381241I3j.LIZLLL = 2;
                }
            }
            map6.put(str, c2381241I3j);
            if (iPerfToolsService.isPerformanceViewVisible()) {
                String str2 = C2381231I3i.LJII(iPerfToolsService.getCurrentPerformanceType()).get("data_performance_type");
                if (str2 != null && !str2.equals(str)) {
                    return;
                }
                iPerfToolsService.updatePerformanceChart(d);
            }
        }
    }
}

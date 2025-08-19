package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.property.BeautyModel;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.lens.VERhythmicMotionParam;
import com.ss.android.vesdk.lens.VETaintSceneDetectParams;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0RcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703690RcC implements C0R6J {
    public final C703820RcP LIZ;
    public final IEffectController LIZIZ;
    public FilterBean LIZJ;
    public float LIZLLL = 0.0f;
    public final HashMap<String, Integer> LJ = new HashMap<>();
    public final String LJFF = "";

    @Override // X.InterfaceC2352261Gvl
    public final void LIZ() {
        IEffectController iEffectController = this.LIZ.LIZ;
        if (iEffectController != null) {
            iEffectController.enableComposerMode(true);
        }
    }

    public final C695260R8v LJJ() {
        this.LIZ.getClass();
        return new C695260R8v();
    }

    @Override // X.InterfaceC2352261Gvl
    public final float LIZLLL() {
        return (C2268221DjV.LIZ().LJIJJLI().getUserBigEyeLevel(-1) * 1.0f) / 100.0f;
    }

    @Override // X.InterfaceC2352261Gvl
    public final float LJI() {
        return (C2268221DjV.LIZ().LJIJJLI().getUserSmoothSkinLevel(-1) * 1.0f) / 100.0f;
    }

    @Override // X.InterfaceC2352261Gvl
    public final float LJIIJJI() {
        return (C2268221DjV.LIZ().LJIJJLI().getUserShapeLevel(-1) * 1.0f) / 100.0f;
    }

    @Override // X.InterfaceC2352261Gvl
    public final float LJIILL() {
        int userBlushLevel;
        if (C1393350mFm.LIZIZ("3")) {
            userBlushLevel = C2268221DjV.LIZ().LJIJJLI().getUserBlushLevel(-1);
        } else {
            userBlushLevel = 0;
        }
        return (userBlushLevel * 1.0f) / 100.0f;
    }

    @Override // X.InterfaceC2352261Gvl
    public final float LJIJI() {
        int userLipLevel;
        if (C1393350mFm.LIZIZ("3")) {
            userLipLevel = C2268221DjV.LIZ().LJIJJLI().getUserLipLevel(-1);
        } else {
            userLipLevel = 0;
        }
        return (userLipLevel * 1.0f) / 100.0f;
    }

    @Override // X.InterfaceC2352261Gvl
    public final void closeCamera() {
        if (C703770RcK.LIZ == null) {
            synchronized (C703770RcK.class) {
                if (C703770RcK.LIZ == null) {
                    C703770RcK.LIZ = new C703770RcK();
                }
            }
        }
        C703770RcK.LIZ.LIZ();
    }

    @Override // X.InterfaceC2352261Gvl
    public final void f() {
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.LJJIL(25, false);
            this.LIZIZ.LJJIL(29, false);
        }
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LJIIZILJ(float f) {
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.LJIIZILJ(f);
        }
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LIZIZ(List<String> list) {
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.removeNodes(LJIJJLI(list, Collections.emptyList()));
        }
    }

    public C703690RcC(C703820RcP c703820RcP) {
        this.LIZ = c703820RcP;
        this.LIZIZ = c703820RcP.LIZ;
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LIZJ(List list) {
        List<ComposerInfo> listLJIJJLI = LJIJJLI(list, Collections.emptyList());
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.forceResetNodes(listLJIJJLI, 10000);
        }
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LJIIJ(final C2352341Gvt c2352341Gvt) {
        VETaintSceneDetectParams vETaintSceneDetectParams = new VETaintSceneDetectParams();
        vETaintSceneDetectParams.algorithmFlag = 21;
        this.LIZIZ.setLensParams(vETaintSceneDetectParams, new VERecorder.VERecorderLensCallback() { // from class: X.0RcM
            @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
            public final void onInfo(int i, int i2, int i3, String str) {
            }

            @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
            public final void onError(int i, int i2, String str) {
                InterfaceC703830RcQ interfaceC703830RcQ = c2352341Gvt;
                if (interfaceC703830RcQ != null) {
                    interfaceC703830RcQ.onError();
                }
            }

            @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
            public final void onSuccess(int i, float f, int i2) {
                InterfaceC703830RcQ interfaceC703830RcQ = c2352341Gvt;
                if (interfaceC703830RcQ != null) {
                    interfaceC703830RcQ.LIZ(f, i2);
                }
            }
        });
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LJII(float f) {
        int iLIZ;
        if (C1393350mFm.LIZIZ(ProfileManager.VERSION)) {
            float fLIZIZ = C703720RcF.LIZIZ(0);
            if (fLIZIZ >= 0.0f) {
                f *= fLIZIZ;
            }
        }
        this.LIZIZ.LJJLIIIJ(f);
        if (f - 0.0f < 0.001f) {
            this.LIZIZ.LJJLIIJ(0, "");
            return;
        }
        IEffectController iEffectController = this.LIZIZ;
        if (C1393350mFm.LIZIZ(ProfileManager.VERSION)) {
            iLIZ = 3;
        } else {
            iLIZ = BeautyModel.LIZ();
            if (iLIZ == 0) {
                iLIZ = 1;
            }
        }
        iEffectController.LJJLIIJ(iLIZ, this.LJFF);
    }

    public static List LJIL(FilterBean filterBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ComposerInfo(C1369560ldP.LIZIZ(filterBean, 0.0f), filterBean.getExtra(), String.valueOf(filterBean.getId()), ""));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(filterBean.getFilterFolder());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append("leftSlidePosition");
        arrayList.add(new ComposerInfo(StringBuilderCache.release(sb), filterBean.getExtra(), String.valueOf(filterBean.getId()), ""));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(filterBean.getFilterFolder());
        sb2.append(Constants.COLON_SEPARATOR);
        sb2.append("rightSlidePosition");
        arrayList.add(new ComposerInfo(StringBuilderCache.release(sb2), filterBean.getExtra(), String.valueOf(filterBean.getId()), ""));
        return arrayList;
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LL(JSONObject jSONObject) {
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.LJJIL(25, true);
            this.LIZIZ.LJJIL(29, true);
            if (jSONObject != null) {
                try {
                    VERhythmicMotionParam vERhythmicMotionParam = new VERhythmicMotionParam();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cropList");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        float[] fArr = new float[jSONArrayOptJSONArray.length()];
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            fArr[i] = (float) jSONArrayOptJSONArray.optDouble(i);
                        }
                        vERhythmicMotionParam.cropList = fArr;
                    }
                    vERhythmicMotionParam.maxAlpha = (float) jSONObject.optDouble("maxAlpha");
                    vERhythmicMotionParam.maxVelocity = (float) jSONObject.optDouble("maxVelocity");
                    this.LIZIZ.setLensParams(vERhythmicMotionParam, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rec1.vid212", "oplen1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LJIIIIZZ(float f, float f2) {
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.LJIIIIZZ(f, f2);
        }
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LJIIL(float f, float f2) {
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.LJIIL(f, f2);
        }
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LJIILIIL(float f, float f2) {
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.LJIILIIL(f, f2);
        }
    }

    @Override // X.InterfaceC2352261Gvl
    public final void processTouchEvent(float f, float f2) {
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.processTouchEvent(f, f2);
        }
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LJFF(List list, List list2) {
        List<ComposerInfo> listLJIJJLI = LJIJJLI(list, list2);
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.batchAddNodes(listLJIJJLI, 10000);
        }
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LJIJ(List list, List list2) {
        List<ComposerInfo> listLJIJJLI = LJIJJLI(list, list2);
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.forceResetNodes(listLJIJJLI, 10000);
        }
    }

    @Override // X.InterfaceC2352261Gvl
    public final int LJJLIIIJJI(String str, String str2) {
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            return iEffectController.animateImageToPreview(str, str2, false);
        }
        return -1;
    }

    public static List LJIJJ(FilterBean filterBean, float f) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ComposerInfo(C1369560ldP.LIZIZ(filterBean, f), filterBean.getExtra(), String.valueOf(filterBean.getId()), ""));
        return arrayList;
    }

    public static List LJIJJLI(List list, List list2) {
        String str;
        String str2;
        List listEmptyList = Collections.emptyList();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (i >= list2.size()) {
                str = "";
            } else {
                str = (String) list2.get(i);
            }
            if (i >= listEmptyList.size()) {
                str2 = "";
            } else {
                str2 = (String) listEmptyList.get(i);
            }
            arrayList.add(new ComposerInfo((String) list.get(i), str, str2, ""));
        }
        return arrayList;
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LJ(float f, float f2) {
        String strLIZ;
        if (C1393350mFm.LIZIZ("3")) {
            strLIZ = C1393350mFm.LIZ("3");
            float fLIZIZ = C703720RcF.LIZIZ(3);
            if (fLIZIZ >= 0.0f) {
                f *= fLIZIZ;
            }
            float fLIZIZ2 = C703720RcF.LIZIZ(4);
            if (fLIZIZ >= 0.0f) {
                f2 *= fLIZIZ2;
            }
        } else {
            strLIZ = "";
        }
        this.LIZIZ.LJJLIIIIJ(strLIZ, f, f2);
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LJIIIZ(float f, float f2) {
        if (f - 0.0f < 0.001f && f2 - 0.0f < 0.001f) {
            this.LIZIZ.LJJIJIL();
            return;
        }
        if (!C1393350mFm.LIZIZ("2")) {
            return;
        }
        String strLIZ = C1393350mFm.LIZ("2");
        float fLIZIZ = C703720RcF.LIZIZ(1);
        if (fLIZIZ >= 0.0f) {
            f2 *= fLIZIZ;
        }
        float fLIZIZ2 = C703720RcF.LIZIZ(2);
        if (fLIZIZ2 >= 0.0f) {
            f *= fLIZIZ2;
        }
        HashMap map = new HashMap();
        map.put(4, Float.valueOf(f));
        map.put(5, Float.valueOf(f2));
        map.put(30, Float.valueOf(f2));
        map.put(21, Float.valueOf(f2));
        map.put(24, Float.valueOf(f2));
        map.put(26, Float.valueOf(f2));
        map.put(29, Float.valueOf(f2));
        this.LIZIZ.LJJIZ(strLIZ, map);
    }

    public final void LJJI(FilterBean filterBean, float f) {
        if (filterBean != null) {
            if (C1369560ldP.LJ(filterBean)) {
                FilterBean filterBean2 = this.LIZJ;
                if (filterBean2 != null) {
                    this.LJ.remove(filterBean2.getFilterFolder());
                }
                String filterFolder = filterBean.getFilterFolder();
                if (filterFolder != null && this.LIZJ != null && this.LJ.containsKey(filterFolder)) {
                    Integer num = this.LJ.get(filterFolder);
                    if (num != null) {
                        if (num.intValue() == 1) {
                            LJJIFFI(filterBean.getFilterFolder(), 1.0f, this.LIZJ.getFilterFolder());
                        } else if (num.intValue() == 2) {
                            LJJIFFI(this.LIZJ.getFilterFolder(), 0.0f, filterBean.getFilterFolder());
                        }
                    }
                    this.LJ.remove(filterFolder);
                }
                if (!this.LJ.keySet().isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (String str : this.LJ.keySet()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(Constants.COLON_SEPARATOR);
                        sb.append("Filter_intensity");
                        arrayList.add(new ComposerInfo(StringBuilderCache.release(sb), "", "", ""));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(Constants.COLON_SEPARATOR);
                        sb2.append("leftSlidePosition");
                        arrayList.add(new ComposerInfo(StringBuilderCache.release(sb2), "", "", ""));
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(str);
                        sb3.append(Constants.COLON_SEPARATOR);
                        sb3.append("rightSlidePosition");
                        arrayList.add(new ComposerInfo(StringBuilderCache.release(sb3), "", "", ""));
                    }
                    this.LIZIZ.removeNodes(arrayList);
                    this.LJ.clear();
                }
                FilterBean filterBean3 = this.LIZJ;
                if (filterBean3 != null) {
                    this.LIZIZ.replaceNodes(LJIL(filterBean3), LJIJJ(filterBean, f), LivePhotoEditExperiments.DEFAULT);
                    this.LJ.put(filterBean.getFilterFolder(), 3);
                } else {
                    this.LIZIZ.replaceNodes(new ArrayList(), LJIJJ(filterBean, f), LivePhotoEditExperiments.DEFAULT);
                    this.LJ.put(filterBean.getFilterFolder(), 3);
                }
                this.LIZJ = filterBean;
                this.LIZLLL = f;
                return;
            }
            this.LIZ.LIZ.b6(f, filterBean.getFilterFolder());
        }
    }

    public final void LJJIFFI(String str, float f, String str2) {
        this.LIZIZ.updateMultiComposerNodes(2, new String[]{str, str2}, new String[]{"leftSlidePosition", "rightSlidePosition"}, new float[]{f, f});
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LJIILLIIL(float f, float f2, int i, int i2) {
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.LJIILLIIL(f, f2, i, i2);
        }
    }

    @Override // X.InterfaceC2352261Gvl
    public final void sendEffectMsg(int i, int i2, int i3, String str) {
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.LIZJ(i, i2, i3, str);
        }
    }

    @Override // X.InterfaceC2352261Gvl
    public final void LJIILJJIL(float f, float f2, float f3, float f4, float f5) {
        IEffectController iEffectController = this.LIZIZ;
        if (iEffectController != null) {
            iEffectController.LJIILJJIL(f, f2, f3, f4, f5);
        }
    }
}

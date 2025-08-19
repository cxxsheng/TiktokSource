package X;

import com.ss.android.ugc.aweme.player.sdk.api.ISmartVolumeAdjustService;
import com.ss.android.ugc.aweme.video.config.IPlayerExperiment;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.13MR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13MR {
    public List<C13MT> LIZ = new ArrayList();
    public final Map<String, C13MT> LIZIZ = new ConcurrentHashMap();
    public final C13MU LIZJ = PlayerSettingCenter.getAudioLoudnessFilterConfig();
    public final ISmartVolumeAdjustService LIZLLL = (ISmartVolumeAdjustService) InjectedConfigManager.getConfig(ISmartVolumeAdjustService.class);
    public final IPlayerExperiment LJ = (IPlayerExperiment) InjectedConfigManager.getConfig(IPlayerExperiment.class);

    public static List LIZJ(List list) {
        C13MT c13mt;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            C13MT c13mt2 = new C13MT();
            SimVideoUrlModel simVideoUrlModel = (SimVideoUrlModel) arrayList.get(i);
            if (i > 0) {
                c13mt = (C13MT) arrayList2.get(i - 1);
            } else {
                c13mt = null;
            }
            if (simVideoUrlModel != null) {
                c13mt2.LIZ = simVideoUrlModel.getSourceId();
                c13mt2.LIZIZ = new WeakReference<>(simVideoUrlModel);
            }
            if (c13mt != null) {
                c13mt.LJI = c13mt2;
                c13mt2.LJFF = c13mt;
            }
            arrayList2.add(c13mt2);
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LIZ(X.C13MT r9, float r10) {
        /*
            r8 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3 = 0
        L6:
            X.13MU r0 = r8.LIZJ
            int r0 = r0.LIZIZ
            r7 = 1203982336(0x47c35000, float:100000.0)
            if (r3 >= r0) goto L48
            X.13MT r0 = r9.LJI
            if (r0 == 0) goto L48
            r4.add(r0)
            X.13MT r6 = r9.LJI
            boolean r5 = r6.LIZLLL
            if (r5 != 0) goto L24
            boolean r0 = r6.LIZJ
            if (r0 != 0) goto L24
            int r3 = r3 + 1
            r9 = r6
            goto L6
        L24:
            X.13MU r2 = r8.LIZJ
            int r1 = r2.LIZLLL
            r0 = 1
            if (r1 != r0) goto L4e
            if (r5 == 0) goto L49
            float r1 = r2.LJ
            float[] r0 = r2.LJFF
        L31:
            int r2 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r2 == 0) goto L64
            if (r3 < 0) goto L48
        L37:
            if (r0 == 0) goto L48
            int r2 = r0.length
            if (r3 >= r2) goto L48
            int r2 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r2 == 0) goto L48
            r2 = r0[r3]
            float r1 = r1 * r2
            r0 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 - r2
            float r10 = r10 * r0
            float r10 = r10 + r1
        L48:
            return r10
        L49:
            float r1 = r2.LJI
            float[] r0 = r2.LJIIIIZZ
            goto L31
        L4e:
            r0 = 2
            if (r1 != r0) goto L63
            float r1 = r6.LJ
            X.13MT r0 = r9.LJI
            boolean r0 = r0.LIZLLL
            if (r0 == 0) goto L5e
            X.13MU r0 = r8.LIZJ
            float[] r0 = r0.LJFF
            goto L31
        L5e:
            X.13MU r0 = r8.LIZJ
            float[] r0 = r0.LJIIIIZZ
            goto L31
        L63:
            r0 = 0
        L64:
            if (r3 < 0) goto L48
            java.lang.Object r1 = r4.get(r3)
            X.13MT r1 = (X.C13MT) r1
            float r1 = r1.LJ
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13MR.LIZ(X.13MT, float):float");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r6, int r7) {
        /*
            r5 = this;
            java.util.List<X.13MT> r0 = r5.LIZ
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L9
            return
        L9:
            if (r6 > r7) goto La1
            java.util.List<X.13MT> r0 = r5.LIZ
            java.lang.Object r4 = r0.get(r6)
            X.13MT r4 = (X.C13MT) r4
            if (r4 == 0) goto L76
            java.lang.String r0 = r4.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L76
            java.util.Map<java.lang.String, X.13MT> r1 = r5.LIZIZ
            java.lang.String r0 = r4.LIZ
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            if (r0 != 0) goto L76
            java.lang.ref.WeakReference<com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel> r0 = r4.LIZIZ
            if (r0 == 0) goto L7b
            java.lang.Object r3 = r0.get()
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r3 = (com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel) r3
            if (r3 == 0) goto L7b
            int r0 = r3.getContentType()
            r2 = 0
            r1 = 1
            if (r0 != r1) goto L79
            r0 = 1
        L3e:
            r4.LIZJ = r0
            int r0 = r3.getScCategory()
            if (r0 != r1) goto L47
            r2 = 1
        L47:
            r4.LIZLLL = r2
            boolean r0 = r4.LIZJ
            if (r0 == 0) goto L7b
            java.util.Map<java.lang.String, X.13MT> r1 = r5.LIZIZ
            java.lang.String r0 = r4.LIZ
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            boolean r0 = r1.containsKey(r0)
            if (r0 != 0) goto L76
            java.util.Map<java.lang.String, X.13MT> r1 = r5.LIZIZ
            java.lang.String r0 = r4.LIZ
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            r1.put(r0, r4)
            java.lang.Class<com.ss.android.ugc.aweme.video.volume.IAudioLiveLoudness> r0 = com.ss.android.ugc.aweme.video.volume.IAudioLiveLoudness.class
            java.lang.Object r2 = com.ss.android.ugc.playerkit.injector.InjectedConfigManager.getConfig(r0)
            com.ss.android.ugc.aweme.video.volume.IAudioLiveLoudness r2 = (com.ss.android.ugc.aweme.video.volume.IAudioLiveLoudness) r2
            if (r2 == 0) goto L76
            X.13MU r0 = r5.LIZJ
            int r1 = r0.LIZLLL
            r0 = 2
            if (r1 != r0) goto L76
            r2.calculateLoudness(r4)
        L76:
            int r6 = r6 + 1
            goto L9
        L79:
            r0 = 0
            goto L3e
        L7b:
            java.util.Map<java.lang.String, X.13MT> r1 = r5.LIZIZ
            java.lang.String r0 = r4.LIZ
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            r1.put(r0, r4)
            com.ss.android.ugc.aweme.video.config.IPlayerExperiment r0 = r5.LJ
            float r0 = r0.getVolLoudUnity()
            r4.LJ = r0
            com.ss.android.ugc.aweme.player.sdk.api.ISmartVolumeAdjustService r3 = r5.LIZLLL
            java.lang.String r2 = r4.LIZ
            java.lang.String r1 = "normal"
            java.lang.String r0 = "preload"
            java.lang.Float r0 = r3.getTargetLoudnessBySmart(r2, r1, r0)
            if (r0 == 0) goto L76
            float r0 = r0.floatValue()
            r4.LJ = r0
            goto L76
        La1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13MR.LIZIZ(int, int):void");
    }
}

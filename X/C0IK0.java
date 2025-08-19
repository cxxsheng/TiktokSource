package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0IK0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IK0 {
    public C0IN1<Integer> LIZ;
    public final C0IK5 LIZIZ = new C0IK5();
    public int LIZJ = 1;
    public boolean LIZLLL = false;
    public int LJ = 0;
    public int LJFF = -1;
    public Map<Integer, List<Integer>> LJI = new HashMap();
    public final Map<String, Object> LJII = new HashMap();
    public boolean LJIIIIZZ = false;

    public final C0IK5 LIZ() {
        return this.LIZIZ;
    }

    public final Map<Integer, List<Integer>> LIZJ() {
        return this.LJI;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final boolean LJI() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        Boolean bool = this.LIZIZ.LIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void LJIIIIZZ() {
        C0IN1<Integer> c0in1;
        Integer num;
        if (this.LJIIIIZZ && (c0in1 = this.LIZ) != null && (num = c0in1.get()) != null) {
            this.LJFF = num.intValue();
        }
    }

    public final void LJIIIZ() {
        this.LIZIZ.LIZIZ();
        C0IK5 c0ik5 = this.LIZIZ;
        Boolean bool = Boolean.FALSE;
        c0ik5.LIZ = bool;
        c0ik5.LJIIJJI = bool;
        c0ik5.LJIIZILJ = bool;
        this.LIZJ = 1;
        this.LIZLLL = false;
        this.LJ = 0;
        this.LJFF = -1;
        ((HashMap) this.LJII).clear();
    }

    public C0IK0() {
        LJIIIZ();
        this.LJI.put(2, new ArrayList(Arrays.asList(3)));
    }

    public static int LIZIZ(VideoInfo videoInfo) {
        int index;
        Resolution resolution = videoInfo.getResolution();
        if (resolution != null) {
            index = resolution.getIndex();
        } else {
            index = -1;
        }
        String valueStr = videoInfo.getValueStr(32);
        if (valueStr != null) {
            try {
                index = Integer.parseInt(valueStr);
                return index;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.sup2.SRStrategy", "getResolutionIndex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return index;
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0135, code lost:
    
        if (r2.compareTo(java.lang.Integer.valueOf(r0.intValue() & r2.intValue())) != 0) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0172, code lost:
    
        if (r2.compareTo(java.lang.Integer.valueOf(r0.intValue() & r2.intValue())) != 0) goto L138;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(X.C0IK5 r8) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IK0.LJIIJJI(X.0IK5):void");
    }

    public final void LJII(int i, int i2) {
        int i3 = this.LJFF;
        if (i == i3) {
            return;
        }
        if (i == 0 && 2 == i3) {
            return;
        }
        this.LJFF = i;
        if (2 == i) {
            this.LJ = i2;
        }
    }

    public final void LJIIJ(Object obj, String str) {
        if (!TextUtils.isEmpty(str) && !((HashMap) this.LJII).containsKey(str)) {
            ((HashMap) this.LJII).put(str, obj);
        }
    }

    public final Boolean LJIIL(VideoInfo videoInfo, List<VideoInfo> list) {
        int iLIZIZ = LIZIZ(videoInfo);
        if (!((HashMap) this.LJI).containsKey(Integer.valueOf(iLIZIZ))) {
            return Boolean.FALSE;
        }
        Integer num = this.LIZIZ.LJJIFFI;
        List list2 = (List) ((HashMap) this.LJI).get(Integer.valueOf(iLIZIZ));
        if (list2 == null) {
            return Boolean.FALSE;
        }
        VideoInfo videoInfo2 = null;
        for (VideoInfo videoInfo3 : list) {
            int iLIZIZ2 = LIZIZ(videoInfo3);
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((Integer) it.next()).intValue() == iLIZIZ2 && (videoInfo2 == null || videoInfo2.getValueInt(3) < videoInfo3.getValueInt(3))) {
                    videoInfo2 = videoInfo3;
                    break;
                }
            }
        }
        if (videoInfo2 == null || (num != null && videoInfo2.getValueInt(1) <= num.intValue())) {
            return Boolean.FALSE;
        }
        return Boolean.TRUE;
    }
}

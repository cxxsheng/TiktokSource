package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.json.JSONObject;

/* renamed from: X.19je, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21663919je {
    public int LIZ;
    public int LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public final C21664919jo LJI;
    public final C21665019jp LJII;
    public long LJIIIIZZ;

    public final boolean LIZ(int i) {
        if (this.LIZ > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.LIZJ;
            long j2 = this.LJIIIIZZ;
            if (jCurrentTimeMillis < j + j2) {
                int i2 = this.LIZLLL;
                if (i2 >= this.LIZIZ) {
                    return true;
                }
                this.LIZLLL = i2 + 1;
            } else {
                this.LIZJ = j + (((jCurrentTimeMillis - j) / j2) * j2);
                this.LIZLLL = 1;
            }
        }
        int i3 = this.LIZ;
        if (i3 >= 10000) {
            return true;
        }
        if (i3 > 0 && new Random().nextInt(10000) < this.LIZ) {
            return true;
        }
        if ((this.LJ > 0 && 1 == i) || (this.LJFF > 0 && 3 == i)) {
            return true;
        }
        return false;
    }

    public C21663919je(C21664919jo c21664919jo, C21665019jp c21665019jp, long j) {
        this.LJI = c21664919jo;
        this.LJII = c21665019jp;
        this.LJIIIIZZ = j;
    }

    public final void LIZIZ(JSONObject jSONObject, long j, C21670419kh c21670419kh) {
        int i;
        int i2;
        C21664819jn c21664819jn;
        List<AbstractC21662819jT> list;
        int i3;
        this.LJIIIIZZ = j;
        int iOptInt = jSONObject.optInt("backoff_ratio", 0);
        this.LIZ = iOptInt;
        if (iOptInt < 0 || iOptInt > 10000) {
            this.LIZ = 0;
        }
        if (c21670419kh != null && -1 != (i3 = c21670419kh.LIZ)) {
            if (i3 == 0) {
                i = UserPublishActiveness.INVALID_VALUE;
            } else {
                i = 60;
            }
        } else {
            i = 12;
        }
        int iOptInt2 = jSONObject.optInt("max_request_frequency", i);
        this.LIZIZ = iOptInt2;
        if (iOptInt2 <= 0) {
            this.LIZIZ = 12;
        }
        int i4 = this.LIZ;
        if (i4 > 0) {
            if (this.LIZJ == 0) {
                this.LIZJ = System.currentTimeMillis();
                this.LIZLLL = 1;
            }
        } else if (i4 == 0) {
            this.LIZJ = 0L;
            this.LIZLLL = 0;
        }
        this.LJ = jSONObject.optInt("disable_session_start_request", 0);
        this.LJFF = jSONObject.optInt("disable_session_end_request", 0);
        if (this.LIZ == 0 && (i2 = this.LIZIZ) > 0 && (c21664819jn = this.LJII.LJIILL) != null && (list = c21664819jn.j) != null && !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) c21664819jn.j).iterator();
            while (it.hasNext()) {
                AbstractC21662819jT abstractC21662819jT = (AbstractC21662819jT) it.next();
                if (abstractC21662819jT instanceof C21663819jd) {
                    C21663819jd c21663819jd = (C21663819jd) abstractC21662819jT;
                    if (c21670419kh != null) {
                        if (c21670419kh == c21663819jd.LJII) {
                            Iterator<C21664019jf> it2 = c21663819jd.LJI.values().iterator();
                            while (it2.hasNext()) {
                                it2.next().LJIIIIZZ[0][2] = i2;
                            }
                        }
                    } else {
                        c21663819jd.getClass();
                    }
                }
            }
        }
        C21668519kO c21668519kO = this.LJI.LJJLIL;
        List<String> listSingletonList = Collections.singletonList("BackoffController");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parseBackoffControllerFromResp mEventInterval: ");
        sb.append(this.LJIIIIZZ);
        sb.append(", mBackoffRatio: ");
        sb.append(this.LIZ);
        sb.append(", mMaxRequestFrequency: ");
        sb.append(this.LIZIZ);
        sb.append(", mBackoffWindowStartTime: ");
        sb.append(this.LIZJ);
        sb.append(", mBackoffWindowSendCount: ");
        sb.append(this.LIZLLL);
        sb.append(", mDisableSessionStartRequest: ");
        sb.append(this.LJ);
        sb.append(", mDisableSessionEndRequest: ");
        sb.append(this.LJFF);
        c21668519kO.LJFF(0, listSingletonList, StringBuilderCache.release(sb), new Object[0]);
    }
}

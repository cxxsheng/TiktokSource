package X;

import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.live.core.cmc.setting.CMCSettings;
import com.bytedance.android.live.core.setting.SettingKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.1GvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2351921GvD {
    public final HashMap<String, Integer> LIZ = new HashMap<>();
    public final HashMap<Integer, C2351961GvH> LIZIZ;
    public final C2352001GvL LIZJ;
    public final AbstractC2351911GvC LIZLLL;
    public final C2351991GvK LJ;

    /* JADX WARN: Type inference failed for: r4v0, types: [X.1GvL] */
    public C2351921GvD(final HandlerC2267081Dhf handlerC2267081Dhf) {
        AbstractC2351911GvC c2351931GvE;
        final HashMap<Integer, C2351961GvH> map = new HashMap<>();
        this.LIZIZ = map;
        this.LIZJ = null;
        this.LJ = new C2351991GvK(this);
        SettingKey<C2351981GvJ> settingKey = CMCSettings.LIVE_CMC_CONFIG;
        settingKey.getValue();
        settingKey.getValue();
        final ?? r4 = new Object() { // from class: X.1GvL
        };
        this.LIZJ = r4;
        C2351981GvJ value = settingKey.getValue();
        int i = value.LJ;
        final long j = value.LJFF;
        if (i == 1) {
            c2351931GvE = new C2351931GvE(handlerC2267081Dhf, map, r4, j);
        } else if (i == 2) {
            c2351931GvE = new C2351931GvE(handlerC2267081Dhf, map, r4, j) { // from class: X.1GvI
                @Override // X.C2351931GvE
                public final void LJII(RunnableC2351951GvG runnableC2351951GvG) {
                    Message messageLIZ;
                    if (runnableC2351951GvG != null && (messageLIZ = LIZ(runnableC2351951GvG)) != null) {
                        getClass();
                        this.LJ = runnableC2351951GvG.hashCode();
                        this.LIZ.sendMessageDelayed(messageLIZ, this.LJFF);
                    }
                }
            };
        } else {
            c2351931GvE = new AbstractC2351911GvC(handlerC2267081Dhf, map, r4) { // from class: X.1GvF
                @Override // X.AbstractC2351911GvC
                public final void LIZIZ() {
                }

                @Override // X.AbstractC2351911GvC
                public final boolean LIZLLL(RunnableC2351951GvG runnableC2351951GvG) {
                    return false;
                }

                @Override // X.AbstractC2351911GvC
                public final void LJFF() {
                }

                @Override // X.AbstractC2351911GvC
                public final boolean LIZJ(RunnableC2351951GvG runnableC2351951GvG) {
                    if (!this.LIZLLL.contains(Integer.valueOf(runnableC2351951GvG.d))) {
                        Message messageLIZ = LIZ(runnableC2351951GvG);
                        if (messageLIZ != null) {
                            getClass();
                            this.LIZ.sendMessageAtTime(messageLIZ, runnableC2351951GvG.c);
                            return true;
                        }
                        return false;
                    }
                    getClass();
                    return true;
                }

                @Override // X.AbstractC2351911GvC
                public final void LJ(int i2) {
                    C2351961GvH c2351961GvH;
                    Message messageLIZ;
                    if (i2 == -1 || (c2351961GvH = this.LIZIZ.get(Integer.valueOf(i2))) == null) {
                        return;
                    }
                    ArrayList<RunnableC2351951GvG> arrayList = c2351961GvH.LIZJ;
                    if (C311760C3v.LIZ(arrayList)) {
                        return;
                    }
                    getClass();
                    Iterator<RunnableC2351951GvG> it = arrayList.iterator();
                    while (it.hasNext()) {
                        RunnableC2351951GvG next = it.next();
                        if (next != null && (messageLIZ = LIZ(next)) != null) {
                            this.LIZ.sendMessage(messageLIZ);
                        }
                    }
                    getClass();
                }
            };
        }
        this.LIZLLL = c2351931GvE;
    }

    public final int LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        Integer num = this.LIZ.get(str);
        if (num != null) {
            return num.intValue();
        }
        int iElapsedRealtime = (int) ((SystemClock.elapsedRealtime() * 100) + (str.hashCode() % 100));
        C2351961GvH c2351961GvH = new C2351961GvH(str, iElapsedRealtime, this.LJ);
        this.LIZ.put(str, Integer.valueOf(iElapsedRealtime));
        this.LIZIZ.put(Integer.valueOf(iElapsedRealtime), c2351961GvH);
        return iElapsedRealtime;
    }

    public final boolean LIZIZ(long j, Runnable runnable, String str) {
        getClass();
        if (runnable != null && !TextUtils.isEmpty(str)) {
            int iLIZ = LIZ(str);
            C2351961GvH c2351961GvH = this.LIZIZ.get(Integer.valueOf(iLIZ));
            if (iLIZ != -1 && c2351961GvH != null) {
                RunnableC2351951GvG runnableC2351951GvG = new RunnableC2351951GvG(c2351961GvH.LIZ, runnable, c2351961GvH.LIZIZ, j);
                int size = c2351961GvH.LIZJ.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    RunnableC2351951GvG runnableC2351951GvG2 = c2351961GvH.LIZJ.get(size);
                    if (runnableC2351951GvG2 != null && runnableC2351951GvG2.c <= runnableC2351951GvG.c) {
                        int i = size + 1;
                        if (i < 0 || i == c2351961GvH.LIZJ.size()) {
                            break;
                        }
                        c2351961GvH.LIZJ.add(i, runnableC2351951GvG);
                    } else {
                        size--;
                    }
                }
                c2351961GvH.LIZJ.add(runnableC2351951GvG);
                if (this.LIZLLL.LIZJ(runnableC2351951GvG)) {
                    return true;
                }
                c2351961GvH.LIZJ.remove(runnableC2351951GvG);
                return false;
            }
        }
        return false;
    }
}

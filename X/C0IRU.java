package X;

import com.bytedance.keva.Keva;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SessionInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IRU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRU {
    public final Keva LIZ;
    public final ArrayList<C0IRT> LIZIZ;
    public C0IRT LIZJ;

    public final void LIZIZ() {
        if (this.LIZIZ.size() > 32) {
            HashSet hashSet = new HashSet();
            synchronized (this.LIZIZ) {
                Iterator<C0IRT> it = this.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C0IRT next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C0IRT c0irt = next;
                    if (c0irt.LIZJ == 3) {
                        hashSet.add(c0irt);
                        if (hashSet.size() > 4) {
                            break;
                        }
                    }
                }
                if (!hashSet.isEmpty()) {
                    this.LIZIZ.removeAll(hashSet);
                }
            }
        }
    }

    public C0IRU(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        this.LIZ = keva;
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = new C0IRT();
    }

    public final void LIZJ(ArrayList<SessionInfo> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            synchronized (this.LIZIZ) {
                Iterator<C0IRT> it = this.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C0IRT next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C0IRT c0irt = next;
                    if (c0irt.LIZJ == 2) {
                        c0irt.LIZJ = 4;
                    }
                }
            }
            C19946012uF.LIZ(new C0IRR(this));
        }
    }

    public final void LIZLLL(ArrayList<SessionInfo> arrayList) {
        if (arrayList != null && !arrayList.isEmpty()) {
            synchronized (this.LIZIZ) {
                Iterator<C0IRT> it = this.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C0IRT next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    C0IRT c0irt = next;
                    if (c0irt.LIZJ == 2) {
                        c0irt.LIZJ = 3;
                    }
                }
            }
            C19946012uF.LIZ(new C0IRR(this));
        }
    }

    public final ArrayList<SessionInfo> LIZ(long j, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int iHashCode = type.hashCode();
        if (iHashCode != -1039745817) {
            if (iHashCode != 3237136) {
                if (iHashCode == 2035990113 && type.equals("terminate")) {
                    C0IRT c0irt = this.LIZJ;
                    if (c0irt.LIZJ == 1) {
                        c0irt.LIZIZ = j;
                        String currentSessionId = AppLog.getCurrentSessionId();
                        if (currentSessionId == null) {
                            currentSessionId = "unknown";
                        }
                        c0irt.LJ = currentSessionId;
                        C0IRT c0irt2 = this.LIZJ;
                        c0irt2.LIZJ("timestamp", Long.valueOf(c0irt2.LIZIZ));
                        synchronized (this.LIZIZ) {
                            this.LIZIZ.add(this.LIZJ);
                        }
                        LIZIZ();
                        this.LIZJ = new C0IRT();
                        C19946012uF.LIZ(new C0IRR(this));
                    }
                }
            } else if (type.equals("init")) {
                C0IRT c0irt3 = this.LIZJ;
                if (c0irt3.LIZJ == 0) {
                    c0irt3.LIZ = j;
                    c0irt3.LIZJ = 1;
                }
            }
        } else if (type.equals(LiveAudienceAvatarConfig.DEFAULT)) {
            return null;
        }
        ArrayList<SessionInfo> arrayList = new ArrayList<>();
        synchronized (this.LIZIZ) {
            int size = this.LIZIZ.size();
            Iterator<C0IRT> it = this.LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            int i = 0;
            while (it.hasNext()) {
                C0IRT next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C0IRT c0irt4 = next;
                int i2 = c0irt4.LIZJ;
                if (i2 == 1 || i2 == 4 || (i == size - 1 && Intrinsics.areEqual(type, "init"))) {
                    arrayList.add(new SessionInfo(c0irt4.LJ, c0irt4.LJ()));
                    c0irt4.LIZJ = 2;
                }
                i++;
            }
        }
        return arrayList;
    }
}

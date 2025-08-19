package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.DailyInfo;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IRQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRQ {
    public final Keva LIZ;
    public final ArrayList<C0IRN> LIZIZ;
    public C0IRN LIZJ;

    public C0IRQ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        this.LIZ = keva;
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = new C0IRN();
    }

    public final void LIZIZ(long j) {
        String strLIZIZ = C19952112vE.LIZIZ(j);
        if (!Intrinsics.areEqual(strLIZIZ, this.LIZJ.LJ)) {
            this.LIZJ.LIZIZ = j;
            synchronized (this.LIZIZ) {
                this.LIZIZ.add(this.LIZJ);
            }
            C0IRN c0irn = new C0IRN();
            this.LIZJ = c0irn;
            Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
            c0irn.LJ = strLIZIZ;
            C0IRN c0irn2 = this.LIZJ;
            c0irn2.LIZ = j;
            c0irn2.LIZJ = 1;
            C0IRZ c0irz = C0IRZ.LIZ;
            C0IRZ.LJ = 1;
            Keva keva = C0IRZ.LJI;
            keva.storeInt("daily_rpt_cnt", 1);
            keva.storeString("daily_rpt_date", strLIZIZ);
            C19946012uF.LIZ(new C0IRP(this));
        }
    }

    public final ArrayList<DailyInfo> LIZ(long j, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int iHashCode = type.hashCode();
        if (iHashCode != -1039745817) {
            if (iHashCode != 3237136) {
                if (iHashCode == 2035990113 && type.equals("terminate")) {
                    this.LIZJ.LIZIZ = j;
                    C19946012uF.LIZ(new C0IRP(this));
                    return null;
                }
            } else if (type.equals("init")) {
                LIZIZ(j);
            }
        } else if (type.equals(LiveAudienceAvatarConfig.DEFAULT)) {
            LIZIZ(j);
            return null;
        }
        ArrayList<DailyInfo> arrayList = new ArrayList<>();
        synchronized (this.LIZIZ) {
            Iterator<C0IRN> it = this.LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C0IRN next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C0IRN c0irn = next;
                int i = c0irn.LIZJ;
                if (i != 3 && i != 2) {
                    arrayList.add(new DailyInfo(c0irn.LJ, c0irn.LJ()));
                    c0irn.LIZJ = 2;
                }
            }
        }
        return arrayList;
    }
}

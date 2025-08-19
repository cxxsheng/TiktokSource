package X;

import android.content.Context;
import android.os.Build;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.Status;
import android.ss.com.vboost.VboostListener;
import android.ss.com.vboost.a;
import android.ss.com.vboost.c;
import android.ss.com.vboost.e;
import android.ss.com.vboost.f;
import android.ss.com.vboost.utils.RomUtils;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HmZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372041HmZ {
    public static final C2371921HmN LJ = new C2371871HmI<Context>() { // from class: X.1HmN
        @Override // X.C2371871HmI
        public final Context LIZIZ() {
            if (CapabilityScheduler.getInitialConfigProvider() != null) {
                C2371831HmE.LIZJ("c");
                return CapabilityScheduler.getInitialConfigProvider().getContext();
            }
            return null;
        }
    };
    public final RomUtils.a LIZ;
    public final C2372061Hmb LIZIZ;
    public final C2372051Hma LIZJ;
    public final C2371911HmM LIZLLL;

    public final boolean LIZ(C2371981HmT c2371981HmT) {
        C2372061Hmb c2372061Hmb = this.LIZIZ;
        return (c2372061Hmb != null && c2372061Hmb.LIZLLL(c2371981HmT.a)) || this.LIZJ.LIZJ(c2371981HmT.a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1Hmh, X.1Hmj] */
    public final Object LIZIZ(C2371981HmT c2371981HmT) {
        ?? r2;
        C2372091Hme c2372091HmeLIZJ = c2371981HmT.j ? c2371981HmT.f4996t : LIZJ(c2371981HmT);
        if (c2372091HmeLIZJ == null || (r2 = c2372091HmeLIZJ.LIZIZ) == 0) {
            return null;
        }
        C2372151Hmk c2372151Hmk = c2372091HmeLIZJ.LIZLLL;
        if (c2372151Hmk != null) {
            c2372151Hmk.LIZIZ = Status.END;
        }
        return r2.LIZIZ(c2372091HmeLIZJ);
    }

    public static C2372041HmZ LIZLLL() {
        if (LJ.LIZ() == null) {
            C2371831HmE.LJ("c");
            return null;
        }
        return C2372161Hml.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1HmM] */
    public C2372041HmZ() {
        C2372061Hmb c2372061Hmb;
        RomUtils.a aVar = RomUtils.a.UNKNOWN;
        this.LIZ = aVar;
        this.LIZLLL = new C2371871HmI<List<VboostListener.SystemListener>>() { // from class: X.1HmM
            @Override // X.C2371871HmI
            public final List<VboostListener.SystemListener> LIZIZ() {
                ArrayList arrayList = new ArrayList();
                if (CapabilityScheduler.getInitialConfigProvider() != null && CapabilityScheduler.getInitialConfigProvider().getSystemListener() != null) {
                    arrayList.add(CapabilityScheduler.getInitialConfigProvider().getSystemListener());
                }
                return arrayList;
            }
        };
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str) && str.contains("samsung")) {
            aVar = RomUtils.a.SS;
        } else if (a.a()) {
            aVar = RomUtils.a.CHRY;
        } else if (f.a()) {
            aVar = RomUtils.a.XM;
        } else if (c.a()) {
            aVar = RomUtils.a.OP;
        } else if (e.a()) {
            aVar = RomUtils.a.VO;
        }
        this.LIZ = aVar;
        C2372061Hmb c2372061Hmb2 = this.LIZIZ;
        C2371921HmN c2371921HmN = LJ;
        if (c2372061Hmb2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create ");
            sb.append(aVar);
            sb.append(" provider.");
            StringBuilderCache.release(sb);
            C2371831HmE.LIZJ("c");
            int i = C2372031HmY.LIZ[aVar.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3 && i != 4) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Not implement provider of this device ");
                    sb2.append(aVar);
                    sb2.append("!");
                    StringBuilderCache.release(sb2);
                    C2371831HmE.LJ("c");
                } else {
                    c2371921HmN.LIZ();
                }
            } else {
                c2372061Hmb = new C2372061Hmb(c2371921HmN.LIZ());
                if (!C2372121Hmh.LIZIZ) {
                }
                this.LIZIZ = c2372061Hmb;
            }
            c2372061Hmb = null;
            this.LIZIZ = c2372061Hmb;
        }
        this.LIZJ = new C2372051Hma(c2371921HmN.LIZ());
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01aa A[PHI: r6 r7
      0x01aa: PHI (r6v1 int) = (r6v0 int), (r6v2 int) binds: [B:104:0x01a8, B:95:0x017a] A[DONT_GENERATE, DONT_INLINE]
      0x01aa: PHI (r7v2 X.1Hmf) = (r7v1 X.1Hmf), (r7v5 X.1Hmf) binds: [B:104:0x01a8, B:95:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2372091Hme LIZJ(X.C2371981HmT r14) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2372041HmZ.LIZJ(X.1HmT):X.1Hme");
    }
}

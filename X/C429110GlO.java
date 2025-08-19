package X;

import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.0GlO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429110GlO {
    public final long LIZ;
    public final C426490GhA LIZIZ;
    public final DraftLoadFrom LIZJ;
    public List<C426470Gh8<InterfaceC426510GhC>> LIZLLL;
    public final List<C426470Gh8<InterfaceC426510GhC>> LJ;
    public final AtomicBoolean LJFF;
    public final Runnable LJI;
    public final Map<String, Integer> LJII;
    public final List<String> LJIIIIZZ;
    public final InterfaceC679930Qey LJIIIZ;
    public boolean LJIIJ;
    public final Job LJIIJJI;
    public final InterfaceC429150GlS LJIIL;
    public final HashMap<String, C429120GlP> LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C429110GlO)) {
            return false;
        }
        C429110GlO c429110GlO = (C429110GlO) obj;
        return this.LIZ == c429110GlO.LIZ && Intrinsics.areEqual(this.LIZIZ, c429110GlO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c429110GlO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c429110GlO.LIZLLL) && Intrinsics.areEqual(this.LJ, c429110GlO.LJ) && Intrinsics.areEqual(this.LJFF, c429110GlO.LJFF) && Intrinsics.areEqual(this.LJI, c429110GlO.LJI) && Intrinsics.areEqual(this.LJII, c429110GlO.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c429110GlO.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c429110GlO.LJIIIZ) && this.LJIIJ == c429110GlO.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c429110GlO.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c429110GlO.LJIIL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        Runnable runnable = this.LJI;
        int iHashCode2 = (((((iHashCode + (runnable == null ? 0 : runnable.hashCode())) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        InterfaceC679930Qey interfaceC679930Qey = this.LJIIIZ;
        int iHashCode3 = (((iHashCode2 + (interfaceC679930Qey == null ? 0 : interfaceC679930Qey.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        Job job = this.LJIIJJI;
        int iHashCode4 = (iHashCode3 + (job == null ? 0 : job.hashCode())) * 31;
        InterfaceC429150GlS interfaceC429150GlS = this.LJIIL;
        return iHashCode4 + (interfaceC429150GlS != null ? interfaceC429150GlS.hashCode() : 0);
    }

    public final String toString() {
        return "RestoreContext(startTime=" + this.LIZ + ", params=" + this.LIZIZ + ", from=" + this.LIZJ + ", handlers=" + this.LIZLLL + ", needToDownloadTask=" + this.LJ + ", hasCanceled=" + this.LJFF + ", nextAction=" + this.LJI + ", errorHandlerToErrCode=" + this.LJII + ", failedIds=" + this.LJIIIIZZ + ", dialog=" + this.LJIIIZ + ", containsRequisiteResource=" + this.LJIIJ + ", loadingJob=" + this.LJIIJJI + ", listener=" + this.LJIIL + ')';
    }

    public final void LIZ(C426470Gh8<InterfaceC426510GhC> handler, C429090GlM result) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(result, "result");
        List<String> list = result.LJ;
        if (list != null) {
            this.LJIIIIZZ.addAll(list);
        }
        int i = result.LIZ;
        if (i == 0) {
            this.LJII.remove(handler.LIZIZ);
        } else {
            this.LJII.put(handler.LIZIZ, Integer.valueOf(i));
        }
    }

    public static void LIZIZ(C429110GlO c429110GlO, C426470Gh8 handler, int i, long j, int i2, String str, String str2, List list, int i3) {
        C429120GlP c429120GlP;
        if ((i3 & 16) != 0) {
            str = null;
        }
        if ((i3 & 32) != 0) {
            str2 = null;
        }
        if ((i3 & 64) != 0) {
            list = null;
        }
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (!c429110GlO.LJIILIIL.containsKey(handler.LIZIZ)) {
            c429120GlP = new C429120GlP(handler.LIZIZ);
            c429110GlO.LJIILIIL.put(handler.LIZIZ, c429120GlP);
        } else {
            C429120GlP c429120GlP2 = c429110GlO.LJIILIIL.get(handler.LIZIZ);
            Intrinsics.checkNotNull(c429120GlP2);
            c429120GlP = c429120GlP2;
        }
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    c429120GlP.LJFF = Integer.valueOf(i);
                }
            } else {
                c429120GlP.LIZLLL = Integer.valueOf(i);
                c429120GlP.LJ = Long.valueOf(j);
                c429120GlP.LJII = str2;
            }
        } else {
            c429120GlP.LIZIZ = Integer.valueOf(i);
            c429120GlP.LIZJ = Long.valueOf(j);
        }
        if (list != null) {
            ((ArrayList) c429120GlP.LJIIIIZZ).addAll(list);
        }
        if (str != null && str.length() != 0) {
            c429120GlP.LJI = str;
        }
    }

    public C429110GlO(long j, C426490GhA params, DraftLoadFrom from, List handlers, List needToDownloadTask, AtomicBoolean hasCanceled, Map errorHandlerToErrCode, List failedIds, InterfaceC679930Qey interfaceC679930Qey, Job job, InterfaceC429150GlS interfaceC429150GlS) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        Intrinsics.checkNotNullParameter(needToDownloadTask, "needToDownloadTask");
        Intrinsics.checkNotNullParameter(hasCanceled, "hasCanceled");
        Intrinsics.checkNotNullParameter(errorHandlerToErrCode, "errorHandlerToErrCode");
        Intrinsics.checkNotNullParameter(failedIds, "failedIds");
        this.LIZ = j;
        this.LIZIZ = params;
        this.LIZJ = from;
        this.LIZLLL = handlers;
        this.LJ = needToDownloadTask;
        this.LJFF = hasCanceled;
        this.LJI = null;
        this.LJII = errorHandlerToErrCode;
        this.LJIIIIZZ = failedIds;
        this.LJIIIZ = interfaceC679930Qey;
        this.LJIIJ = false;
        this.LJIIJJI = job;
        this.LJIIL = interfaceC429150GlS;
        this.LJIILIIL = new HashMap<>();
    }
}

package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimQualityEnhancement;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13MY, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C13MY implements InterfaceC20039113Mc<C20038913Ma, C13MZ> {
    public final int LIZ;

    public abstract C13MZ LIZIZ(C20038913Ma c20038913Ma, C13MZ c13mz);

    public final String LIZJ() {
        int i = this.LIZ;
        if (i != 1) {
            if (i != 2) {
                return "InvalidHandler";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("锐化,");
            sb.append(getClass().getSimpleName());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("超分,");
        sb2.append(getClass().getSimpleName());
        return StringBuilderCache.release(sb2);
    }

    public C13MY(int i) {
        this.LIZ = i;
    }

    @Override // X.InterfaceC20039113Mc
    public final C13MZ LIZ(C20038913Ma request, Object obj) {
        Integer numValueOf;
        C13MZ c13mz = (C13MZ) obj;
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseHandler start ,handler = ");
        sb.append(LIZJ());
        sb.append(",sourceId = ");
        sb.append(request.LIZ);
        sb.append(", result sr code = ");
        Integer numValueOf2 = null;
        if (c13mz != null) {
            numValueOf = Integer.valueOf(c13mz.LIZJ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",sharpen code = ");
        if (c13mz != null) {
            numValueOf2 = Integer.valueOf(c13mz.LIZLLL);
        }
        sb.append(numValueOf2);
        StringBuilderCache.release(sb);
        if (c13mz == null) {
            c13mz = new C13MZ(request.LIZ, CollectionsKt___CollectionsKt.filterNotNull(request.LIZIZ));
        }
        int i = this.LIZ;
        if (i != 1) {
            if (i == 2) {
                if (c13mz.LIZLLL == 100) {
                    if (c13mz.LIZJ == 100) {
                        List<SimBitRate> list = c13mz.LIZIZ;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                SimQualityEnhancement videoQualityEnhancement = ((SimBitRate) it.next()).getVideoQualityEnhancement();
                                if (videoQualityEnhancement == null || videoQualityEnhancement.getType() != 1) {
                                }
                            }
                        }
                    }
                }
                return c13mz;
            }
        } else if (c13mz.LIZJ != 100) {
            return c13mz;
        }
        LIZIZ(request, c13mz);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BaseHandler end ,handler = ");
        sb2.append(LIZJ());
        sb2.append(",sourceId = ");
        sb2.append(request.LIZ);
        sb2.append(", result sr code = ");
        sb2.append(Integer.valueOf(c13mz.LIZJ));
        sb2.append(",sharpen code = ");
        sb2.append(Integer.valueOf(c13mz.LIZLLL));
        StringBuilderCache.release(sb2);
        return c13mz;
    }
}

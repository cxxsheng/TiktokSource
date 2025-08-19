package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.serviceimpl.voiceconversion.StreamVCHandler;
import com.ss.android.ugc.aweme.serviceimpl.voiceconversion.StreamVCLifecycle;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I1G, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I1G {
    public C1894850zIe LIZIZ;
    public StreamVCHandler LIZJ;
    public long LIZLLL;
    public boolean LJI;
    public final LinkedBlockingQueue<C1I1E> LIZ = new LinkedBlockingQueue<>();
    public final CopyOnWriteArrayList<String> LJ = new CopyOnWriteArrayList<>();
    public final ConcurrentHashMap<String, String> LJFF = new ConcurrentHashMap<>();
    public final C1I1H LJII = new StreamVCLifecycle() { // from class: X.1I1H
        @Override // com.ss.android.ugc.aweme.serviceimpl.voiceconversion.StreamVCLifecycle
        public final void LIZ(StreamVCLifecycle.StreamVCStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            int i = C0UNV.LIZ[status.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    C1I1G c1i1g = this.LIZ;
                    c1i1g.getClass();
                    ToolsLogUtil.d(ToolsLogBusiness.StreamVoiceConversion.INSTANCE, "manager realDestroy");
                    c1i1g.LJI = false;
                    c1i1g.LIZ.clear();
                    C1894850zIe c1894850zIe = c1i1g.LIZIZ;
                    if (c1894850zIe != null) {
                        c1894850zIe.cancel();
                    }
                    StreamVCHandler streamVCHandler = c1i1g.LIZJ;
                    if (streamVCHandler != null) {
                        streamVCHandler.LIZIZ = null;
                    }
                    c1i1g.LIZJ = null;
                    c1i1g.LIZLLL = 0L;
                    c1i1g.LJFF.clear();
                    c1i1g.LJ.clear();
                    return;
                }
                return;
            }
            this.LIZ.LIZLLL = 0L;
        }
    };

    public final boolean LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            return this.LJ.contains(str);
        }
        String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) this.LJ);
        if (str2 == null || str2.length() <= 0) {
            return false;
        }
        return true;
    }

    public final void LIZ(String str, boolean z) {
        ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeProcessing ");
        sb.append(z);
        sb.append(" filePath:");
        sb.append(str);
        ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
        String str2 = this.LJFF.get(str);
        if (z) {
            if (str2 != null && !this.LJ.contains(str2)) {
                this.LJ.add(str2);
                return;
            }
            return;
        }
        if (str2 == null || !this.LJ.contains(str2)) {
            return;
        }
        this.LJ.remove(str2);
    }
}

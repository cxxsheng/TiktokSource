package X;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0TK0, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TK0 implements InterfaceC744920T3v {
    public final InfiniClipOriginalData LIZ;
    public final /* synthetic */ C749120TJz LIZIZ;

    @Override // X.InterfaceC744920T3v
    public final int LJJIIJ() {
        return this.LIZ.getOriginWidth();
    }

    @Override // X.InterfaceC744920T3v
    public final int LJJIIJZLJL() {
        return this.LIZ.getOriginHeight();
    }

    @Override // X.InterfaceC744920T3v
    public final int LJJIIZ() {
        return (int) this.LIZ.getPlayDuration();
    }

    @Override // X.InterfaceC744920T3v
    public final int LJJIIZI() {
        return this.LIZ.getOriginBitrate();
    }

    @Override // X.InterfaceC744920T3v
    public final int fps() {
        return this.LIZ.getOriginFps();
    }

    @Override // X.InterfaceC744920T3v
    public final String LJJIII() {
        return ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) this.LIZIZ.LJIIIIZZ.getOriginDataList())).getDraftDirFilePath();
    }

    public C0TK0(C749120TJz c749120TJz) {
        this.LIZIZ = c749120TJz;
        this.LIZ = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) c749120TJz.LJIIIIZZ.getOriginDataList());
    }
}

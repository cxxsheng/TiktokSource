package X;

import android.graphics.Rect;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C652110PbC implements InterfaceC652200PbL, InterfaceC650870PYc {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final LyricsDisplayConfig LIZLLL;
    public final CompositeDisposable LJ;
    public Integer LJFF;
    public List<C652880PcR> LJI;
    public int LJII;
    public final CopyOnWriteArrayList<C652880PcR> LJIIIIZZ;
    public C652160PbH LJIIIZ;
    public final Map<String, Float> LJIIJ;
    public final Map<String, Rect> LJIIJJI;
    public final Map<String, Rect> LJIIL;

    public final boolean LIZ() {
        C652160PbH c652160PbH = this.LJIIIZ;
        if (c652160PbH != null) {
            float f = c652160PbH.LIZLLL;
            if (c652160PbH != null && c652160PbH.LIZ == this.LJIIIIZZ.size() - 1 && f >= 1.0f) {
                return true;
            }
            return false;
        }
        return false;
    }

    public String toString() {
        Integer numValueOf;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        stringBuffer.append("\n");
        stringBuffer.append(this.LIZ);
        stringBuffer.append("\n");
        stringBuffer.append(this.LIZIZ);
        stringBuffer.append("\n");
        stringBuffer.append(this.LIZJ);
        stringBuffer.append("\n\nsize:");
        List<C652880PcR> list = this.LJI;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        stringBuffer.append(numValueOf);
        stringBuffer.append("\n\ndrawNode:");
        stringBuffer.append(this.LJIIIZ);
        stringBuffer.append("\nsize:");
        stringBuffer.append(this.LJIIIIZZ.size());
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public void LIZLLL(C652110PbC request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.InterfaceC650870PYc
    public void LJIIIZ(C652110PbC request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.InterfaceC652200PbL
    public final void LJIIJ(C652110PbC request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // X.InterfaceC652200PbL
    public final void LJIIJJI(C652110PbC request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    public final boolean LIZIZ(C652110PbC request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (Intrinsics.areEqual(this.LIZ, request.LIZ) && this.LJII == request.LJII && Intrinsics.areEqual(this.LIZJ, request.LIZJ) && Intrinsics.areEqual(this.LIZIZ, request.LIZIZ)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC650870PYc
    public void LJII(C652110PbC request, String errorMsg) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }

    @Override // X.InterfaceC652200PbL
    public void LIZJ(C652110PbC c652110PbC, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }

    public C652110PbC(String url, String savePath, String fileName, LyricsDisplayConfig config) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = url;
        this.LIZIZ = savePath;
        this.LIZJ = fileName;
        this.LIZLLL = config;
        this.LJ = new CompositeDisposable();
        this.LJII = 3;
        this.LJIIIIZZ = new CopyOnWriteArrayList<>();
        this.LJIIJ = new LinkedHashMap();
        this.LJIIJJI = new LinkedHashMap();
        this.LJIIL = new LinkedHashMap();
    }
}

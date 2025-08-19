package X;

import O.O;
import com.bytedance.android.live.ktv.common.util.KtvCommonConfigParams;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PD7, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PD7 {
    public final C0C8C LIZ;
    public final CompositeDisposable LIZIZ = new CompositeDisposable();
    public DownloadTask LIZJ;
    public Integer LIZLLL;
    public C0PPQ LJ;
    public final String LJFF;

    public final IAudioFilterManager LIZ() {
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
        C0C8C c0c8c = this.LIZ;
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (interfaceC639450OvsLJIIIZ = c0cbiLJLJLJ.LJIIIZ()) != null) {
            return interfaceC639450OvsLJIIIZ.getAudioFilterMgr();
        }
        return null;
    }

    public C0PD7(C0C8C c0c8c) {
        this.LIZ = c0c8c;
        String strLIZ = KtvCommonConfigParams.LIZ();
        String str = File.separator;
        String strC = O.C(strLIZ, str, "ktv_tunings", str);
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        this.LJFF = strC;
    }
}

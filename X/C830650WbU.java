package X;

import com.bytedance.common.utility.collection.WeakContainer;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WbU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830650WbU {
    public static final WeakHashMap<InterfaceC830620WbR, C830650WbU> LIZLLL = new WeakHashMap<>();
    public final WeakReference<IDanmakuController> LIZ;
    public final InterfaceC830620WbR LIZIZ;
    public final WeakContainer<Object> LIZJ;

    public final void LIZ(Object panel) {
        IDanmakuController iDanmakuController;
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZJ.remove(panel);
        if (this.LIZJ.isEmpty() && (iDanmakuController = this.LIZ.get()) != null) {
            iDanmakuController.LIZJ(IDanmakuController.Command.RESUME, this.LIZIZ);
        }
    }

    public final void LIZIZ(Object panel) {
        IDanmakuController iDanmakuController;
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LIZJ.add(panel);
        if (this.LIZJ.size() == 1 && (iDanmakuController = this.LIZ.get()) != null) {
            iDanmakuController.LIZJ(IDanmakuController.Command.PAUSE, this.LIZIZ);
        }
    }

    public C830650WbU(WeakReference<IDanmakuController> _ctl, InterfaceC830620WbR data) {
        Intrinsics.checkNotNullParameter(_ctl, "_ctl");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = _ctl;
        this.LIZIZ = data;
        this.LIZJ = new WeakContainer<>();
    }
}

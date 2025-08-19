package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.ss.android.vesdk.VEEditor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717100Rxp implements InterfaceC717130Rxs {
    public final List<InterfaceC717120Rxr> LIZ = new ArrayList();

    @Override // X.InterfaceC717130Rxs
    public final C717020Rxh LIZ(InterfaceC714950RuM param, NLEEditor empty) {
        InterfaceC717120Rxr next;
        C717020Rxh c717020RxhLIZ;
        Intrinsics.checkNotNullParameter(empty, "empty");
        Intrinsics.checkNotNullParameter(param, "param");
        Iterator<InterfaceC717120Rxr> it = this.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZIZ(param) != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC717120Rxr interfaceC717120Rxr = next;
        if (interfaceC717120Rxr != null && (c717020RxhLIZ = interfaceC717120Rxr.LIZ(param, empty)) != null) {
            return c717020RxhLIZ;
        }
        return new InterfaceC717120Rxr() { // from class: X.0Rxo
            @Override // X.InterfaceC717120Rxr
            public final AbstractC717190Rxy LIZIZ(InterfaceC714950RuM params) {
                Intrinsics.checkNotNullParameter(params, "params");
                String[] videoPaths = params.getVideoPaths();
                if (videoPaths == null) {
                    videoPaths = new String[0];
                }
                C717080Rxn c717080Rxn = new C717080Rxn(videoPaths);
                c717080Rxn.LIZIZ(VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL);
                c717080Rxn.LJ = params.getAudioPaths();
                return c717080Rxn;
            }

            @Override // X.InterfaceC717120Rxr
            public final C717020Rxh LIZ(InterfaceC714950RuM params, NLEEditor empty2) {
                Intrinsics.checkNotNullParameter(empty2, "empty");
                Intrinsics.checkNotNullParameter(params, "params");
                C717080Rxn c717080Rxn = new C717080Rxn(params.getVideoPaths());
                c717080Rxn.LIZIZ(VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL);
                c717080Rxn.LJ = params.getAudioPaths();
                return C717030Rxi.LIZ(c717080Rxn, empty2);
            }
        }.LIZ(param, empty);
    }
}

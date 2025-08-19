package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6N, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U6N implements InterfaceC771450U7w {
    public final C0GNE LIZ;
    public final InfiniWindowsPreviewApi LIZIZ;
    public final InterfaceC732680Shr LIZJ;
    public final CreationData LIZLLL;

    @Override // X.InterfaceC771450U7w
    public final AbstractC771170U6u getScene() {
        return C0U6S.LJ;
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZ(C771410U7s config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZIZ(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w
    public final boolean LJI(C0U6I config) {
        MutableLiveData mutableLiveDataIB0;
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.LIZJ instanceof C0U7D) {
            InterfaceC732680Shr interfaceC732680Shr = this.LIZJ;
            if (interfaceC732680Shr == null || (mutableLiveDataIB0 = interfaceC732680Shr.iB0()) == null || mutableLiveDataIB0.getValue() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZLLL(C771410U7s c771410U7s, TaskStatus taskStatus) {
        C429880Gmd.LIZ(c771410U7s, taskStatus);
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJ(C771410U7s config, NPError nPError) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        if (config.LIZLLL.LIZJ instanceof C0U7D) {
            C0U6H.LIZ(this.LIZIZ, config);
        }
        C771150U6s.LIZ(this, "applySuccess end", config.LIZLLL.LIZJ, null);
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJFF(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZJ)) {
            return;
        }
        C0U6I c0u6i = config.LIZJ;
        if (c0u6i.LIZJ instanceof C0U7D) {
            InterfaceC741680SwN interfaceC741680SwN = c0u6i.LIZIZ;
            if (GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(config.LIZIZ)) {
                interfaceC741680SwN.getEditor().LJIJI();
                C0U6H.LIZIZ(this.LIZIZ, this.LIZLLL, config);
            }
        }
    }

    public C0U6N(C0GNE c0gne, InfiniWindowsPreviewApi infiniWindowsPreviewApi, InterfaceC732680Shr interfaceC732680Shr, CreationData creationData) {
        Intrinsics.checkNotNullParameter(infiniWindowsPreviewApi, "infiniWindowsPreviewApi");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = c0gne;
        this.LIZIZ = infiniWindowsPreviewApi;
        this.LIZJ = interfaceC732680Shr;
        this.LIZLLL = creationData;
    }
}

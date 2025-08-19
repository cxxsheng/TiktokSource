package X;

import com.ss.android.ugc.aweme.utils.PageLoadReporter;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20123513hm extends PageLoadReporter {
    public static final HashMap<String, InterfaceC20123613hn> LJJIJLIJ = new HashMap<>();

    @Override // com.ss.android.ugc.aweme.utils.PageLoadReporter
    public final void LJIJJ() {
        LJJIJLIJ.remove(this.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20123513hm(String scene) {
        super(scene, 269549585);
        Intrinsics.checkNotNullParameter(scene, "scene");
    }
}

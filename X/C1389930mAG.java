package X;

import com.ss.android.ugc.effectmanager.common.EffectRequest;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mAG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389930mAG extends C19785612Mp {
    public final List<InterfaceC1389940mAH> LIZLLL = new ArrayList();

    @Override // X.C19785612Mp, com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker
    public final InputStream execute(EffectRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        InputStream element = super.execute(request);
        for (InterfaceC1389940mAH interfaceC1389940mAH : this.LIZLLL) {
            Intrinsics.checkNotNullExpressionValue(element, "element");
            element = interfaceC1389940mAH.LIZ(request, element);
        }
        Intrinsics.checkNotNullExpressionValue(element, "element");
        return element;
    }
}

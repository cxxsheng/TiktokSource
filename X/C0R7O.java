package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.filter.RecordFilterPanelUiComponent;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R7O, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R7O {
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0R7Q] */
    public static final RecordFilterPanelUiComponent LIZ(AbstractC2274651Dts parentScene, ObjectContainer diContainer, ShortVideoContext shortVideoContext, boolean z) {
        C0RIT c0ritLJJZZI;
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        ?? r3 = new C0MB1() { // from class: X.0R7Q
            @Override // X.C0MB1
            public final C0GX3 LIZ(Object obj) {
                throw null;
            }
        };
        if (shortVideoContext == null || (c0ritLJJZZI = C0RE6.LIZ(shortVideoContext)) == null) {
            c0ritLJJZZI = C2268221DjV.LIZ().LJJZZI();
        }
        return new RecordFilterPanelUiComponent(parentScene, diContainer, new C1367220lZd(c0ritLJJZZI.getEffectPlatform(), c0ritLJJZZI.LJI()), c0ritLJJZZI.LJ().create(), z, new ALambdaS502S0200000_29((C0R7Q) r3, parentScene, 27));
    }
}

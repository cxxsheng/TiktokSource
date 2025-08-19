package X;

import com.bytedance.android.live.base.model.loginguide.LoginGuideScene;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06vB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1803806vB implements C07LA {
    public final LoginGuideScene LIZ;
    public final Map<String, String> LIZIZ;

    @Override // X.C07LA
    public final Map<String, String> getLogParams() {
        return this.LIZIZ;
    }

    @Override // X.C07LA
    public final LoginGuideScene getScene() {
        return this.LIZ;
    }

    public C1803806vB(C1803906vC builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LIZJ;
    }
}

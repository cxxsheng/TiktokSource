package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C686060Qor implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public ShortVideoContext b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C686060Qor(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    public List<InterfaceC687330Qqu> LIZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        return new ArrayList();
    }
}

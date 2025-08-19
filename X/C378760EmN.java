package X;

import com.ss.android.ugc.aweme.im.service.contact.model.IMUserDataElement;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378760EmN {
    public final List<InterfaceC375520Eh9> LIZ;
    public final List<IMUserDataElement> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C378760EmN(List<? extends InterfaceC375520Eh9> users, List<? extends IMUserDataElement> dataElements) {
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(dataElements, "dataElements");
        this.LIZ = users;
        this.LIZIZ = dataElements;
    }
}

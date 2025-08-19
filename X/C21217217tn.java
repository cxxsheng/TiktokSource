package X;

import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C21217217tn implements InterfaceC21216217td<String>, InterfaceC21216117tc<String> {
    public final InterfaceC21216217td<String> a;
    public InterfaceC21216117tc<String> b;

    public C21217217tn(C21216017tb c21216017tb) {
        this.a = c21216017tb;
    }

    @Override // X.InterfaceC21216217td
    public final void LIZ(C21215217tT request, InterfaceC21216117tc<String> consumer) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.b = consumer;
        InterfaceC21216217td<String> interfaceC21216217td = this.a;
        if (interfaceC21216217td != null) {
            interfaceC21216217td.LIZ(request, this);
        }
    }

    @Override // X.InterfaceC21216117tc
    public final void LJI(C21215217tT request, BaseGetResourceException error) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
        InterfaceC21216117tc<String> interfaceC21216117tc = this.b;
        if (interfaceC21216117tc != null) {
            interfaceC21216117tc.LJI(request, error);
        }
    }
}

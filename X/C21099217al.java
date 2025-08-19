package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17al, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21099217al implements InterfaceC21099117ak, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21099117ak
    public final C18RQ LIZ(int i, String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(repoName, i);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return new C18RQ(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo);
    }
}

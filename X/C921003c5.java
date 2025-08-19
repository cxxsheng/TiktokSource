package X;

import com.bytedance.kmp.kv.IKmpKVStorageService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.03c5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C921003c5 {
    public static final C0F9P LIZ(String repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        InterfaceC744602oj interfaceC744602ojLIZ = C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKmpKVStorageService.class));
        Intrinsics.checkNotNull(interfaceC744602ojLIZ);
        return ((IKmpKVStorageService) interfaceC744602ojLIZ).LIZ(repo);
    }
}

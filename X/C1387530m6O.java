package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;

/* renamed from: X.0m6O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387530m6O implements InterfaceC1387610m6W {
    @Override // X.InterfaceC1387610m6W
    public final int LIZ() {
        InterfaceC497690JWy accountService;
        User curUser;
        String secUid;
        Lazy<Keva> lazy = LocalMemoryHelperImpl.LIZLLL;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        boolean z = true;
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null && (curUser = accountService.getCurUser()) != null && (secUid = curUser.getSecUid()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("local_flashback_switch_");
            sb.append(secUid);
            z = C1387290m60.LIZIZ().getBoolean(StringBuilderCache.release(sb), true);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("userFlashbackEntranceExplainer userOpen:");
        sb2.append(z);
        sb2.append(". ");
        C1387700m6f.LJII("LocalMemoryHelperImpl", StringBuilderCache.release(sb2));
        if (z) {
            return 0;
        }
        return 2;
    }
}

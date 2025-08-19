package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16x7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20983016x7 {
    public static final long LIZ(InterfaceC20984416xL interfaceC20984416xL) {
        InterfaceC20984616xN config;
        if (interfaceC20984416xL == null || (config = interfaceC20984416xL.getConfig()) == null || config.getInviteLimitSec() <= 0) {
            return 10L;
        }
        return config.getInviteLimitSec();
    }

    public static final String LIZIZ(InterfaceC20984416xL interfaceC20984416xL) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(interfaceC20984416xL, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoMatchInfo{waitSec=");
        sb.append(interfaceC20984416xL.getWaitSec());
        sb.append(", accelerateLimit=");
        sb.append(interfaceC20984416xL.getAccelerateLimit());
        sb.append(", defaultWaitLimit=");
        sb.append(interfaceC20984416xL.getDefaultWaitLimit());
        sb.append(", inviteLimitSec=");
        InterfaceC20984616xN config = interfaceC20984416xL.getConfig();
        Long lValueOf2 = null;
        if (config != null) {
            lValueOf = Long.valueOf(config.getInviteLimitSec());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", pkAutoMatchIndex=");
        InterfaceC20984616xN config2 = interfaceC20984416xL.getConfig();
        if (config2 != null) {
            lValueOf2 = Long.valueOf(config2.getPkAutoMatchIndex());
        }
        sb.append(lValueOf2);
        sb.append(", mainTitle=");
        sb.append(interfaceC20984416xL.getMainTitle());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

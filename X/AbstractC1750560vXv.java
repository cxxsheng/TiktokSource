package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0vXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1750560vXv implements IPrivateConfig {
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public final boolean LIZLLL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public boolean LJFF() {
        return !(this instanceof C1750570vXw);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public final boolean LJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public final boolean LJII() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public boolean LJIIIZ(SessionInfo sessionInfo) {
        return !(this instanceof C1750570vXw);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public final boolean LJIIJ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public boolean LJIIJJI(int i) {
        return i != 1;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public final boolean LJIIL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public boolean LJIILIIL() {
        return !(this instanceof C1750570vXw);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public final boolean LJIILL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public boolean LJIILLIIL() {
        return this instanceof C1750580vXx;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public final Set<Long> LIZ() {
        return SetsKt__SetsKt.setOf((Object[]) new Long[]{6L, 5L, 12L, 13L, 14L});
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig
    public final boolean LJ(long j) {
        return LIZ().contains(Long.valueOf(j));
    }
}

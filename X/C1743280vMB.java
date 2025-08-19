package X;

import com.aweme.im.platform.host.basic.performance.wrapper.TriggerTypeStub;
import com.aweme.im.platform.host.basic.performance.wrapper.WorkTypeStub;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.smallemoji.online.OnlineSmallEmojiResManager;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;

/* renamed from: X.0vMB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743280vMB implements InterfaceC1237800iCt {
    public boolean LIZ;

    @Override // X.InterfaceC1237800iCt
    public final TriggerTypeStub triggerType() {
        return TriggerTypeStub.TASK_BOOT_FINISH;
    }

    @Override // X.InterfaceC1237800iCt
    public final WorkTypeStub type() {
        return WorkTypeStub.BACKGROUND;
    }

    @Override // X.InterfaceC1237800iCt
    public final int targetProcess() {
        PlatformAbility.LIZIZ.getLego().LIZ();
        return 1;
    }

    @Override // X.InterfaceC1237800iCt
    public final void run() {
        boolean z;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getPerfOpt().LJIIIIZZ() && !platformAbility.getPerfOpt().LJIL()) {
            C1739920vGl c1739920vGlLIZ = C1739920vGl.LIZ();
            c1739920vGlLIZ.getClass();
            if (System.currentTimeMillis() - c1739920vGlLIZ.LIZIZ.getLong("refresh_online_emoji_time", 0L) > 86400000) {
                z = true;
            } else {
                z = false;
            }
            if (!this.LIZ && z && !platformAbility.getAccount().isChildrenMode()) {
                OnlineSmallEmojiResManager.LJIILIIL.LJIILIIL(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.emoji.core.PreloadEmojiTask$run$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                });
                this.LIZ = true;
            }
        }
    }
}

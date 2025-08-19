package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.container.dynamic.ability.AiSupportAbility;

/* renamed from: X.0hKi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204210hKi implements InterfaceC1178520gfH {
    public final /* synthetic */ AiSupportAbility LIZ;

    public C1204210hKi(AiSupportAbility aiSupportAbility) {
        this.LIZ = aiSupportAbility;
    }

    @Override // X.InterfaceC1178520gfH
    public final void onWindowFocusChanged(boolean z) {
        if (z) {
            this.LIZ.LJIJI(0);
        } else {
            this.LIZ.LJIJI(1);
        }
    }
}

package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

/* loaded from: classes27.dex */
public final class ChangeAllMic extends GiftRepoAction {
    public final boolean allMic;
    public final boolean preAllMic;

    public final boolean getAllMic() {
        return this.allMic;
    }

    public final boolean getPreAllMic() {
        return this.preAllMic;
    }

    public ChangeAllMic(boolean z, boolean z2) {
        super("ChangeAllMic");
        this.preAllMic = z;
        this.allMic = z2;
    }
}

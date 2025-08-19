package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes27.dex */
public final class LynxTouchViewVisibleChange extends GiftRepoAction {
    public final boolean lynxTouchViewVisible;
    public final boolean topDetailVisible;

    public final boolean getLynxTouchViewVisible() {
        return this.lynxTouchViewVisible;
    }

    public final boolean getTopDetailVisible() {
        return this.topDetailVisible;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getTag());
        sb.append("{lynxTouch=");
        sb.append(this.lynxTouchViewVisible);
        sb.append(",topDetail=");
        sb.append(this.topDetailVisible);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public LynxTouchViewVisibleChange(boolean z, boolean z2) {
        super("LynxTouchViewVisibleChange");
        this.lynxTouchViewVisible = z;
        this.topDetailVisible = z2;
    }
}

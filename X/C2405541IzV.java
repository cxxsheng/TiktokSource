package X;

import com.bytedance.android.live.base.model.message.ITrayEffectMessageDelegate;

/* renamed from: X.1IzV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2405541IzV implements ITrayEffectMessageDelegate {
    public long a;

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessageDelegate
    public final long getShowTimestamp() {
        return this.a;
    }

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessageDelegate
    public final void setShowTimestamp(long j) {
        this.a = j;
    }
}

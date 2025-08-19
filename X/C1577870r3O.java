package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;

/* renamed from: X.0r3O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577870r3O {
    public final boolean LIZ;
    public IBaseLiveMessage LIZIZ;
    public long LIZJ;

    public final boolean LIZ() {
        IBaseLiveMessage iBaseLiveMessage;
        ICommonMessageData baseMessage;
        if (!this.LIZ || (iBaseLiveMessage = this.LIZIZ) == null || (baseMessage = iBaseLiveMessage.getBaseMessage()) == null) {
            return true;
        }
        long anchorFoldDuration = baseMessage.getAnchorFoldDuration();
        if (anchorFoldDuration <= 0 || this.LIZJ <= 0 || System.currentTimeMillis() - this.LIZJ >= anchorFoldDuration * 1000) {
            return true;
        }
        return false;
    }

    public C1577870r3O(boolean z) {
        this.LIZ = z;
    }
}

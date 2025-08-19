package X;

import android.os.Bundle;

/* renamed from: X.0VgJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC808160VgJ extends AbstractC808180VgL {
    public AbstractC808160VgJ(Bundle bundle) {
        super(bundle);
    }

    public AbstractC808160VgJ(String str) {
        super(str, "HOTSOON");
    }

    @Override // com.ss.android.ugc.sdk.communication.msg.base.Msg
    public void LIZIZ(Bundle bundle) {
        bundle.putString("KEY_MSG_ID", this.LIZ);
        bundle.putInt("KEY_MSG_TYPE", this.LIZIZ);
        bundle.putString("KEY_TARGET_PLATFORM", this.LIZJ);
        bundle.putInt("KEY_INTENT_TYPE", 0);
    }
}

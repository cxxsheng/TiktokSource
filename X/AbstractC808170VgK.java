package X;

import android.content.ComponentName;
import android.os.Bundle;

/* renamed from: X.0VgK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC808170VgK extends AbstractC808180VgL implements InterfaceC808300VgX {
    public final int LJ;
    public final String LJFF;

    @Override // com.ss.android.ugc.sdk.communication.msg.base.Msg
    public final ComponentName LIZ() {
        return new ComponentName(C808150VgI.LIZ(this.LIZJ), "com.ss.android.ugc.sdk.communication.EntryActivity");
    }

    public AbstractC808170VgK(Bundle bundle) {
        super(bundle);
        this.LJ = bundle.getInt("KEY_ERROR_CODE", 0);
        this.LJFF = bundle.getString("KEY_ERROR_MSG");
    }

    @Override // com.ss.android.ugc.sdk.communication.msg.base.Msg
    public final void LIZIZ(Bundle bundle) {
        bundle.putString("KEY_MSG_ID", this.LIZ);
        bundle.putInt("KEY_MSG_TYPE", this.LIZIZ);
        bundle.putString("KEY_TARGET_PLATFORM", this.LIZJ);
        bundle.putInt("KEY_INTENT_TYPE", 1);
        bundle.putInt("KEY_ERROR_CODE", this.LJ);
        bundle.putString("KEY_ERROR_MSG", this.LJFF);
    }

    public AbstractC808170VgK(String str, String str2, int i, String str3) {
        super(str, str2);
        this.LJ = i;
        this.LJFF = str3;
    }
}

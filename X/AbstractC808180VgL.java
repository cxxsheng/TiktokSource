package X;

import android.os.Bundle;
import com.ss.android.ugc.sdk.communication.msg.base.Msg;

/* renamed from: X.0VgL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC808180VgL implements Msg {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public AbstractC808180VgL(Bundle bundle) {
        this.LIZIZ = bundle.getInt("KEY_MSG_TYPE", -1);
        this.LIZJ = bundle.getString("KEY_TARGET_PLATFORM");
        this.LIZ = bundle.getString("KEY_MSG_ID");
        this.LIZLLL = bundle.getString("KEY_SOURCE_PLATFORM");
    }

    public AbstractC808180VgL(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = 0;
        this.LIZJ = str2;
    }
}

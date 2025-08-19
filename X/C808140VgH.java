package X;

import android.content.ComponentName;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.UUID;

/* renamed from: X.0VgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C808140VgH extends AbstractC808160VgJ {
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    @Override // com.ss.android.ugc.sdk.communication.msg.base.Msg
    public final ComponentName LIZ() {
        String strLIZ = C808150VgI.LIZ(this.LIZJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(".iesapi.AuthActivity");
        return new ComponentName(strLIZ, StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC808160VgJ, com.ss.android.ugc.sdk.communication.msg.base.Msg
    public void LIZIZ(Bundle bundle) {
        super.LIZIZ(bundle);
        bundle.putString("KEY_TOKEN", this.LJ);
        bundle.putString("KEY_USER_NAME", this.LJFF);
        bundle.putString("KEY_USER_AVATAR", this.LJI);
    }

    public C808140VgH(Bundle bundle) {
        super(bundle);
        this.LJ = bundle.getString("KEY_TOKEN");
        this.LJFF = bundle.getString("KEY_USER_NAME");
        this.LJI = bundle.getString("KEY_USER_AVATAR");
    }

    public C808140VgH(String str, String str2, String str3) {
        super(UUID.randomUUID().toString());
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
    }
}

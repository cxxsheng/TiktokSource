package X;

import android.os.Bundle;
import com.ss.android.ugc.playerkit.model.MetaInfo;

/* renamed from: X.13Z2, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13Z2 {
    public static final Bundle LIZ(String str) {
        boolean zIsNakedEye3D = MetaInfo.from(str).isNakedEye3D();
        Bundle bundle = new Bundle();
        bundle.putInt("use_effect", zIsNakedEye3D ? 1 : 0);
        return bundle;
    }
}

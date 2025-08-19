package X;

import android.text.TextUtils;
import com.ss.android.vesdk.runtime.persistence.VESP;

/* renamed from: X.0vpp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761660vpp {
    public String LIZ;
    public String LIZIZ;

    public final String LIZ() {
        if (TextUtils.isEmpty(this.LIZIZ)) {
            this.LIZIZ = (String) VESP.LIZIZ().LIZ("vesdk_models_dir_sp_key", "");
        }
        return this.LIZIZ;
    }
}

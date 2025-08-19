package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.geckox.OptionCheckUpdateParams;

/* renamed from: X.0q50, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540430q50 implements OptionCheckUpdateParams.CustomValue {
    static {
        new C1540430q50();
    }

    @Override // com.bytedance.geckox.OptionCheckUpdateParams.CustomValue
    public final Object getValue() {
        return ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getVersionName();
    }
}

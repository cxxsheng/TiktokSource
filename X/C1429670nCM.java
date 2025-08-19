package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.action.ActionMethod;

/* renamed from: X.0nCM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429670nCM {
    public final AbstractC1429590nCE LIZ;
    public final String LIZIZ;

    public C1429670nCM(AbstractC1429590nCE abstractC1429590nCE) {
        this.LIZ = abstractC1429590nCE;
        ActionMethod actionMethod = (ActionMethod) abstractC1429590nCE.getClass().getAnnotation(ActionMethod.class);
        String strValue = actionMethod.value();
        this.LIZIZ = strValue;
        if (!TextUtils.isEmpty(strValue)) {
            actionMethod.thread();
            return;
        }
        throw new IllegalArgumentException("action name can't be null");
    }
}

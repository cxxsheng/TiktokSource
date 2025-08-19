package X;

import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.LynxView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18f9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21381218f9 {
    public final IAppContextDepend LIZ;
    public final InterfaceC21381318fA LIZIZ;
    public final InterfaceC1095180eUr LIZJ;
    public LynxView LIZLLL;

    public final void LIZ(String str, JSONObject jSONObject) {
        if (str.length() > 0 && jSONObject != null) {
            JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
            C1516600pSZ.LIZ.getClass();
            javaOnlyArray.pushMap(C1516600pSZ.LIZIZ(jSONObject));
            LynxView lynxView = this.LIZLLL;
            if (lynxView != null) {
                lynxView.sendGlobalEvent(str, javaOnlyArray);
            }
        }
    }

    public C21381218f9(IAppContextDepend mContextDepend, InterfaceC21381318fA lynxViewCreateListener, InterfaceC1095180eUr mEventListener) {
        Intrinsics.checkNotNullParameter(mContextDepend, "mContextDepend");
        Intrinsics.checkNotNullParameter(lynxViewCreateListener, "lynxViewCreateListener");
        Intrinsics.checkNotNullParameter(mEventListener, "mEventListener");
        this.LIZ = mContextDepend;
        this.LIZIZ = lynxViewCreateListener;
        this.LIZJ = mEventListener;
    }
}

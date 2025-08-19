package X;

import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;

/* renamed from: X.1GZW, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GZW implements InterfaceC2343931GiK {
    public final /* synthetic */ Callback LIZ;

    public C1GZW(Callback callback) {
        this.LIZ = callback;
    }

    @Override // X.InterfaceC2343931GiK
    public final void LIZ(int i, C2350451Gsq c2350451Gsq, int i2, String str) {
        Integer numValueOf;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (i != 0) {
            javaOnlyMap.put("errorCode", Integer.valueOf(i2));
            javaOnlyMap.put("errorMsg", str);
        } else {
            if (c2350451Gsq != null) {
                numValueOf = Integer.valueOf(c2350451Gsq.LIZ());
            } else {
                numValueOf = null;
            }
            javaOnlyMap.put("duration", numValueOf);
        }
        this.LIZ.invoke(Integer.valueOf(i), javaOnlyMap);
    }
}

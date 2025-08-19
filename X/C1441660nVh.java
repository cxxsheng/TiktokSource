package X;

import com.bytedance.android.live.broadcast.api.model.component.ComponentDescription;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1441660nVh implements InterfaceC1443210nYC {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Map<Integer, ComponentDescription> LIZ;

    public C1441660nVh(Map<Integer, ComponentDescription> configMap) {
        Intrinsics.checkNotNullParameter(configMap, "configMap");
        this.LIZ = configMap;
    }

    @Override // X.InterfaceC1443210nYC
    public final boolean LIZ(int i) {
        Integer num;
        ComponentDescription componentDescription = this.LIZ.get(Integer.valueOf(i));
        if (componentDescription == null || (num = componentDescription.needHide) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }
}

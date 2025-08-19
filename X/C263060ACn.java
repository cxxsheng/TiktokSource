package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfoExtensionImpl;
import com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0ACn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263060ACn {
    public static final /* synthetic */ C263060ACn LIZ = new C263060ACn();
    public static final C21247817yj LIZIZ;

    public static C21247817yj LIZ() {
        return LIZIZ;
    }

    static {
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMultiChannelInfoExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.MultiChannelInfo");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IMultiChannelInfoBridge.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        LIZIZ = new C21247817yj(IMultiChannelInfoExtensionImpl.class, c21247617yh, arrayList, new ArrayList(), aObjectS332S0100000_43LIZIZ);
    }
}

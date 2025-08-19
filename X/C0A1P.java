package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSToolbarConfigData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainVSToolbarConfigDataExtensionImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0A1P, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A1P {
    public static final /* synthetic */ C0A1P LIZ = new C0A1P();
    public static final C21247917yk LIZIZ;
    public static final C21247817yj LIZJ;

    static {
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_EXTRA, 10, C260390A2g.LIZJ, null);
        LIZIZ = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainVSToolbarConfigDataExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ToolbarItemConfig");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IVSToolbarConfigData.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        LIZJ = new C21247817yj(IMainVSToolbarConfigDataExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

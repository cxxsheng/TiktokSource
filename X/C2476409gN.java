package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.model.IGiftUpdateMessage;
import com.bytedance.android.livesdk.message.model.extension.IMainGiftUpdateMessageExtensionImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.09gN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2476409gN {
    public static final /* synthetic */ C2476409gN LIZ = new C2476409gN();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("update_gift_ids", 3, new C1607280rop(c0a2z), null);
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("update_asset_ids", 4, new C1607280rop(c0a2z), null);
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainGiftUpdateMessageExtensionImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GiftUpdateMessage");
        ArrayList arrayList = new ArrayList();
        Class cls = new Class[]{IGiftUpdateMessage.class}[0];
        if (cls instanceof Class) {
            arrayList.add(cls);
        }
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(IMainGiftUpdateMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

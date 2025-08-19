package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.livedress.impl.ProfileAssetMetaSerialImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17ao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21099517ao {
    public static final /* synthetic */ C21099517ao LIZ = new C21099517ao();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247817yj LJ;

    static {
        int i = 0;
        C21247917yk c21247917yk = new C21247917yk("border_begin.webp", 0, new C21247617yh("__serializable_object__.com.bytedance.android.livedress.impl.ProfileImageMeta"), new AObjectS46S0000000_43(177));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("border_loop.webp", 1, new C21247617yh("__serializable_object__.com.bytedance.android.livedress.impl.ProfileImageMeta"), new AObjectS46S0000000_43(178));
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("exit_anim.webp", 2, new C21247617yh("__serializable_object__.com.bytedance.android.livedress.impl.ProfileImageMeta"), new AObjectS46S0000000_43(179));
        LIZLLL = c21247917yk3;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ProfileAssetMetaSerialImpl.class));
        C21247617yh c21247617yh = new C21247617yh("__serializable_object__.com.bytedance.android.livedress.impl.ProfileAssetMeta");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        LJ = new C21247817yj(ProfileAssetMetaSerialImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

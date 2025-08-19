package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.gift.model.AssetsListResultFlexImpl;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AKC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AKC {
    public static final /* synthetic */ C0AKC LIZ = new C0AKC();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    public static C21247817yj LIZ() {
        return LJII;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("assets", 1, new C1607280rop(new C21247617yh("webcast.data.AssetStruct")), new AObjectS15S0000000_5(154));
        LIZIZ = c21247917yk;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("delete_assets", 2, new C1607280rop(c0a2z), null);
        LIZJ = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("enable_effect_list_v2", 3, C260360A2d.LIZJ, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("asset_pools", 5, new C1607300ror(C260390A2g.LIZJ, new C21247617yh("webcast.api.gift.AssetPoolConfig")), new AObjectS15S0000000_5(158));
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("zip_sweep_mark_assets", 4, new C1607280rop(c0a2z), null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("image_template", 6, new C21247617yh("webcast.data.ImageTemplate"), new AObjectS15S0000000_5(163));
        LJI = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk, c21247917yk2, c21247917yk5, c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AssetsListResultFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.gift.AssetsEffectResponse.Data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        LJII = new C21247817yj(AssetsListResultFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

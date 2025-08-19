package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.profit.dress.config.IAvatarBorderConfigFlexImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17qb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21197417qb {
    public static final /* synthetic */ C21197417qb LIZ = new C21197417qb();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247817yj LIZLLL;

    static {
        C21247917yk c21247917yk = new C21247917yk("avatar_border", 1, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(196));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("thumb_avatar_border", 2, new C21247617yh("webcast.data.Image"), new AObjectS46S0000000_43(CameraPositionSearchWaitTime.DEFAULT));
        LIZJ = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IAvatarBorderConfigFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.dress.AvatarBorderConfig");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        LIZLLL = new C21247817yj(IAvatarBorderConfigFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}

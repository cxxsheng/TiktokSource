package com.bytedance.android.live.liveinteract.wrds;

import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import X.InterfaceC2479609gt;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface RoomLinkmicMicDisplayInfo extends FlexModel<RoomLinkmicMicDisplayInfo>, InterfaceC2479609gt {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getRoomId();

    Map<Long, IMicDress> get_micDressInfo();

    Map<String, IMicDress> get_micDressOpenInfo();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247817yj LJ;

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("room_id", 1, c0a2z, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("mic_dress_info", 2, new C1607300ror(c0a2z, new C21247617yh("webcast.data.MicDress")), AFLambdaS301S0000000_5.get$arr$(660));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("open_mic_dress_info", 5000, new C1607300ror(C260390A2g.LIZJ, new C21247617yh("webcast.data.MicDress")), AFLambdaS301S0000000_5.get$arr$(661));
            LIZLLL = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomLinkmicMicDisplayInfoFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.RoomLinkmicMicDisplayInfo");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            LJ = new C21247817yj(RoomLinkmicMicDisplayInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}

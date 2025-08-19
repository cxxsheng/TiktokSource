package com.bytedance.android.livesdk.interactivity.api.publicscreen.utils;

import X.C0AGY;
import X.C1590390rNa;
import X.C1591200rOt;
import X.C1591210rOu;
import X.C1592340rQj;
import X.C1592360rQl;
import X.C1592530rR2;
import X.C1592540rR3;
import X.C1592550rR4;
import X.C1593820rT7;
import X.C2498109js;
import X.C268630AXy;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IStreamUrlExtra;
import com.bytedance.android.livesdkapi.depend.model.live.RoomPublicScreenAttachments;
import com.bytedance.android.livesdkapi.depend.model.live.RoomPublicScreenInfo;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PublicScreenABHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(83));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(82));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(79));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(78));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(84));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(286));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(83));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(284));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(294));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(295));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(287));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(292));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(43));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(48));
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(44));
    public static final Boolean LJIILL = new SettingKey<Boolean>() { // from class: X.082D
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();
    public static final Boolean LJIILLIIL = new SettingKey<Boolean>() { // from class: X.082V
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();
    public static final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(47));
    public static final Lazy LJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(291));
    public static final Lazy LJIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(290));
    public static final Lazy LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(285));
    public static final Lazy LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(298));
    public static final Lazy LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(299));
    public static final Lazy LJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(297));
    public static final Lazy LJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(296));
    public static final Lazy LJJIFFI = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(41));
    public static final Lazy LJJII = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(42));
    public static final Lazy LJJIII = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(45));
    public static final boolean LJJIIJ;
    public static final C1591210rOu LJJIIJZLJL;
    public static final Lazy LJJIIZ;
    public static final Lazy LJJIIZI;
    public static final Lazy LJJIJ;
    public static final Lazy LJJIJIIJI;
    public static final Lazy LJJIJIIJIL;
    public static final Lazy LJJIJIL;
    public static final boolean LJJIJL;
    public static final Lazy LJJIJLIJ;
    public static final Lazy LJJIL;
    public static final Lazy LJJIZ;
    public static final Lazy LJJJ;

    public static float LJI() {
        return ((Number) LJJIJIL.getValue()).floatValue();
    }

    public static final C1593820rT7 LJII() {
        Object value = LJJIJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1593820rT7) value;
    }

    public static final C1592530rR2 LJIIJ() {
        Object value = LJJIIZI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C1592530rR2) value;
    }

    public static boolean LIZJ() {
        return !Float.valueOf(LJI()).equals(Float.valueOf(1.0f));
    }

    public static boolean LJ() {
        Object value = LJJIII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }

    static {
        Boolean value = new SettingKey<Boolean>() { // from class: X.0827
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LJJIIJ = value.booleanValue();
        C1591210rOu value2 = C1591200rOt.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        LJJIIJZLJL = value2;
        LJJIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(80));
        LJJIIZI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(301));
        LJJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(293));
        LJJIJIIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(302));
        LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(289));
        LJJIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(288));
        LJJIJL = C1592340rQj.LIZ.getValue().LIZ;
        LJJIJLIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(300));
        LJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(46));
        LJJIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(81));
        LJJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(77));
    }

    public static boolean LIZIZ(IRoom iRoom) {
        IRoomAuthStatus roomAuthStatus;
        if (!((Boolean) LJJIJIIJIL.getValue()).booleanValue() || iRoom == null || (roomAuthStatus = iRoom.getRoomAuthStatus()) == null || !roomAuthStatus.isEnableFusionEmoji()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final C1590390rNa LJIIIIZZ(boolean z) {
        if (z) {
            Object value = LJIIIIZZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (C1590390rNa) value;
        }
        Object value2 = LJIIIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        return (C1590390rNa) value2;
    }

    @JvmStatic
    public static final int LJFF(boolean z) {
        if (z) {
            Object value = LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return ((Number) value).intValue();
        }
        Object value2 = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        return ((Number) value2).intValue();
    }

    @JvmStatic
    public static final int LJIIIZ(boolean z) {
        if (z) {
            Object value = LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return ((Number) value).intValue();
        }
        Object value2 = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        return ((Number) value2).intValue();
    }

    @JvmStatic
    public static final boolean LJIIJJI(IRoom room) {
        IBaseStreamUrl streamUrl;
        Intrinsics.checkNotNullParameter(room, "room");
        Object value = LJIJJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C1592360rQl c1592360rQl = (C1592360rQl) value;
        if (!c1592360rQl.LIZIZ()) {
            return false;
        }
        if (c1592360rQl.LIZ() && ((streamUrl = room.getStreamUrl()) == null || streamUrl.getStreamOrientation() != 2)) {
            IStreamUrlExtra streamUrlExtraSafely = room.getStreamUrlExtraSafely();
            if (streamUrlExtraSafely.getWidth() <= streamUrlExtraSafely.getHeight()) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(IRoom iRoom) {
        IRoomContextService iRoomContextService;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162704Zy<ITemplateContext> templateContext;
        ITemplateContext value;
        RoomPublicScreenInfo roomPublicScreenInfoLIZIZ;
        RoomPublicScreenAttachments roomPublicScreenAttachments;
        if (iRoom == null || (iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) == null || (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) == null || (templateContext = roomDataContext.getTemplateContext()) == null || (value = templateContext.getValue()) == null || !C2498109js.LIZ().LIZIZ || !value.canUseTemplate() || (roomPublicScreenInfoLIZIZ = C0AGY.LIZIZ(iRoom)) == null || (roomPublicScreenAttachments = roomPublicScreenInfoLIZIZ.attachments) == null || roomPublicScreenAttachments.hotMessageTray != 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final C1592540rR3 LIZLLL(boolean z) {
        if (z) {
            Lazy lazy = LJII;
            Object value = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            List<C268630AXy> listLIZIZ = ((C1592540rR3) value).LIZIZ();
            if (listLIZIZ != null && listLIZIZ.isEmpty()) {
                return C1592550rR4.LIZ();
            }
            Object value2 = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            return (C1592540rR3) value2;
        }
        Lazy lazy2 = LJFF;
        Object value3 = lazy2.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        List<C268630AXy> listLIZIZ2 = ((C1592540rR3) value3).LIZIZ();
        if (listLIZIZ2 != null && listLIZIZ2.isEmpty()) {
            return C1592550rR4.LIZ();
        }
        Object value4 = lazy2.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        return (C1592540rR3) value4;
    }
}

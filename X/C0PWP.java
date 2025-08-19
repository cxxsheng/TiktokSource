package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PWP, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PWP {
    @JvmStatic
    public static boolean LJIIIIZZ() {
        Lazy lazy = KtvSettingHelper.LIZ;
        return KtvUtilsKt.LJFF();
    }

    @JvmStatic
    public static boolean LJIIIZ() {
        Lazy lazy = KtvSettingHelper.LIZ;
        return KtvUtilsKt.LJII();
    }

    @JvmStatic
    public static boolean LIZLLL() {
        return LJI().el1().getValue().booleanValue();
    }

    @JvmStatic
    public static int LJ() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtIl1;
        KtvContext ktvContextLJI = LJI();
        if (ktvContextLJI != null && (interfaceC1162204ZtIl1 = ktvContextLJI.il1()) != null) {
            return interfaceC1162204ZtIl1.getValue().intValue();
        }
        return 0;
    }

    @JvmStatic
    public static boolean LJIIJ() {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null && !value.isLiveTypeAudio()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LJII() {
        InterfaceC1162704Zy<Long> interfaceC1162704ZyHl1;
        InterfaceC1162704Zy<Long> interfaceC1162704ZyHl12;
        KtvContext ktvContextLJI = LJI();
        Long value = null;
        if (ktvContextLJI != null && (interfaceC1162704ZyHl1 = ktvContextLJI.hl1()) != null && interfaceC1162704ZyHl1.getValue() != null) {
            KtvContext ktvContextLJI2 = LJI();
            if (ktvContextLJI2 != null && (interfaceC1162704ZyHl12 = ktvContextLJI2.hl1()) != null) {
                value = interfaceC1162704ZyHl12.getValue();
            }
            if (!Intrinsics.areEqual(value, C0C07.LJIIJ.LIZ())) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0sLS] */
    @JvmStatic
    public static KtvContext LJI() {
        C1627510sLS value;
        C0C62 c0c62LJFF;
        InterfaceC1162704Zy<C1627510sLS> interfaceC1162704ZyLIZ;
        ViewModel viewModel;
        InterfaceC1162704Zy<C1627510sLS> interfaceC1162704ZyLIZ2;
        InterfaceC1162704Zy<C1627510sLS> interfaceC1162704ZyLIZ3;
        C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
        KtvContext ktvContext = null;
        if (c0c62LJFF2 != null && (interfaceC1162704ZyLIZ3 = c0c62LJFF2.LIZ()) != null) {
            value = interfaceC1162704ZyLIZ3.getValue();
        } else {
            value = null;
        }
        if ((value instanceof KtvContext) && value != null) {
            C0C62 c0c62LJFF3 = C309360Bxj.LJFF();
            if (c0c62LJFF3 != null && (interfaceC1162704ZyLIZ2 = c0c62LJFF3.LIZ()) != null) {
                viewModel = (C1627510sLS) interfaceC1162704ZyLIZ2.getValue();
            } else {
                viewModel = null;
            }
            if (viewModel instanceof KtvContext) {
                ktvContext = (KtvContext) viewModel;
            }
            Intrinsics.checkNotNull(ktvContext);
            return ktvContext;
        }
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(KtvContext.class);
        if ((c1627510sLSLJFF instanceof KtvContext) && c1627510sLSLJFF != null) {
            ?? LJFF = C183P.LJFF(KtvContext.class);
            if (LJFF instanceof KtvContext) {
                ktvContext = LJFF;
            }
            KtvContext ktvContext2 = ktvContext;
            Intrinsics.checkNotNull(ktvContext2);
            return ktvContext2;
        }
        KtvContext ktvContext3 = new KtvContext();
        try {
            Lazy lazy = KtvCommonSettingHelper.LIZ;
            if (((Boolean) C668970Q5s.LLLLZLLLI.getValue(null, C668970Q5s.LIZ[210])).booleanValue() && (c0c62LJFF = C309360Bxj.LJFF()) != null && (interfaceC1162704ZyLIZ = c0c62LJFF.LIZ()) != null) {
                interfaceC1162704ZyLIZ.setValue(ktvContext3);
            }
            C271360AdX ktvCommonInject = C271360AdX.LIZ;
            Intrinsics.checkNotNullParameter(ktvCommonInject, "ktvCommonInject");
            C269880Ab9.LIZ = ktvCommonInject;
            return ktvContext3;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.ktv20", "gktcon5", "java/lang/Exception", ProfileManager.VERSION);
            return ktvContext3;
        }
    }

    @JvmStatic
    public static boolean LIZJ(int i) {
        return C270180Abd.LIZ(LJ(), i);
    }

    public static long LJFF(C0PWP c0pwp) {
        C04W4 value;
        c0pwp.getClass();
        InterfaceC1162204Zt<C04W4> interfaceC1162204ZtQ9 = C309360Bxj.LJIILJJIL(0L, null).q9();
        if (interfaceC1162204ZtQ9 != null && (value = interfaceC1162204ZtQ9.getValue()) != null) {
            return value.LIZ + (System.currentTimeMillis() - value.LIZIZ);
        }
        return 0L;
    }

    @JvmStatic
    public static void LIZ(int i) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtIl1;
        int iLJ = LJ();
        int i2 = i | iLJ;
        if (i2 != iLJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addKtvState_change, curValue:");
            sb.append(iLJ);
            sb.append(",newValue:");
            sb.append(i2);
            String strRelease = StringBuilderCache.release(sb);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(C0PWP.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            KtvContext ktvContextLJI = LJI();
            if (ktvContextLJI != null && (interfaceC1162204ZtIl1 = ktvContextLJI.il1()) != null) {
                interfaceC1162204ZtIl1.setValue(Integer.valueOf(i2));
            }
        }
    }

    @JvmStatic
    public static void LJIIJJI(int i) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtIl1;
        int iLJ = LJ();
        int iLIZIZ = C270180Abd.LIZIZ(iLJ, i);
        if (iLIZIZ != iLJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeKtvState_change, curValue:");
            sb.append(iLJ);
            sb.append(",newValue:");
            sb.append(iLIZIZ);
            sb.append(",state:");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(C0PWP.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            KtvContext ktvContextLJI = LJI();
            if (ktvContextLJI != null && (interfaceC1162204ZtIl1 = ktvContextLJI.il1()) != null) {
                interfaceC1162204ZtIl1.setValue(Integer.valueOf(iLIZIZ));
            }
        }
    }

    @JvmStatic
    public static void LIZIZ(long j, String title) {
        List<String> list;
        Intrinsics.checkNotNullParameter(title, "title");
        KtvContext ktvContextLJI = LJI();
        if (ktvContextLJI != null && (list = ktvContextLJI.f6673J) != null && ((ArrayList) list).size() <= ((Number) C668970Q5s.LLLZZ.getValue(null, C668970Q5s.LIZ[218])).intValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(j);
            sb.append(", ");
            sb.append(title);
            sb.append(')');
            list.add(StringBuilderCache.release(sb));
        }
    }
}

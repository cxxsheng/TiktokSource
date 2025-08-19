package X;

import android.content.Context;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N3z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592080N3z {
    public static final Map<String, InterfaceC588280MvX> LIZ = new LinkedHashMap();

    public static InterfaceC588280MvX LIZIZ(String sceneID) {
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        return (InterfaceC588280MvX) ((LinkedHashMap) LIZ).get(sceneID);
    }

    public static void LIZJ(String sceneID) {
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        InterfaceC588280MvX interfaceC588280MvXRemove = LIZ.remove(sceneID);
        if (interfaceC588280MvXRemove != null) {
            interfaceC588280MvXRemove.release();
        }
    }

    public static InterfaceC588280MvX LIZ(Context context, String sceneID) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        C592360N5b c592360N5bLIZIZ = ECLynxBuildUtilKt.LIZIZ();
        if (c592360N5bLIZIZ != null && !c592360N5bLIZIZ.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C587430MuA.LIZIZ, "未命中白板settings配置,不创建白板");
            return null;
        }
        InterfaceC588280MvX interfaceC588280MvXLIZIZ = LIZIZ(sceneID);
        if (interfaceC588280MvXLIZIZ != null) {
            return interfaceC588280MvXLIZIZ;
        }
        LynxGroup lynxGroupLIZIZ = C595790NIg.LIZIZ(sceneID, true, false, false, false);
        if (lynxGroupLIZIZ == null) {
            return null;
        }
        LynxViewBuilder lynxViewBuilderBuilder = LynxView.builder();
        lynxViewBuilderBuilder.setLynxGroup(lynxGroupLIZIZ);
        LynxView lynxViewBuild = lynxViewBuilderBuilder.build(context);
        if (lynxViewBuild != null) {
            C0NFV c0nfv = new C0NFV(lynxViewBuild);
            LIZ.put(sceneID, c0nfv);
            return c0nfv;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZIZ(C587430MuA.LIZIZ, "白板创建失败");
        return null;
    }
}

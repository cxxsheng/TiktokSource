package X;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.im.core.proto.ImDynamicPatch;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323051Fpk {
    public static void LIZ(HunterBindParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public static void LIZJ(HunterCreateViewParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public static void LIZLLL(HunterCreateViewParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public static void LJ(HunterLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Deprecated(message = "废弃，不建议使用")
    public static void LJI(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    public static void LJII(HunterProcessParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public static void LJIIIIZZ(HunterProcessParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public static void LIZIZ(InterfaceC2323091Fpo interfaceC2323091Fpo, HunterBindParams params) {
        Object obj;
        HunterDynamicData hunterDynamicData;
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(params, "params");
        HunterContext hunterContext = interfaceC2323091Fpo.getHunterContext();
        ImDynamicPatch imDynamicPatch = null;
        if (hunterContext != null && (hunterDynamicData = hunterContext.LJIILIIL) != null && (map = hunterDynamicData.LJ) != null) {
            obj = map.get("imDynamicPatch");
        } else {
            obj = null;
        }
        if (obj instanceof ImDynamicPatch) {
            imDynamicPatch = (ImDynamicPatch) obj;
        }
        interfaceC2323091Fpo.onLoadBusinessStart(imDynamicPatch);
    }

    public static void LJFF(InterfaceC2323091Fpo interfaceC2323091Fpo, HunterLoadParams params) {
        Uri uri;
        Intrinsics.checkNotNullParameter(params, "params");
        interfaceC2323091Fpo.onLoadBulletStart(params.LIZ.getType());
        String type = params.LIZ.getType();
        HunterContext hunterContext = interfaceC2323091Fpo.getHunterContext();
        if (hunterContext != null) {
            uri = hunterContext.LIZIZ;
        } else {
            uri = null;
        }
        interfaceC2323091Fpo.onLoadBulletStart(type, uri);
    }
}

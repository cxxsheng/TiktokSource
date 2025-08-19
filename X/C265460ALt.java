package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.PairUser_LinkmicAudiencePairUserInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265460ALt {
    public static InterfaceC21248117ym LIZIZ() {
        return PairUser_LinkmicAudiencePairUserInfo__ProtoDecoder.META;
    }

    public static C265450ALs LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C265450ALs c265450ALs = new C265450ALs();
        PairUser_LinkmicAudiencePairUserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = PairUser_LinkmicAudiencePairUserInfo__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            c265450ALs.LIZ = (IBaseUser) dataNode.get(interfaceC21252217zR);
        }
        return c265450ALs;
    }
}

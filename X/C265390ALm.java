package X;

import com.bytedance.android.livesdkapi.depend.model.live.BattleMultipleMatchesUserInfo__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265390ALm {
    public static InterfaceC21248117ym LIZIZ() {
        return BattleMultipleMatchesUserInfo__ProtoDecoder.META;
    }

    public static C265380ALl LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C265380ALl c265380ALl = new C265380ALl();
        BattleMultipleMatchesUserInfo__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = BattleMultipleMatchesUserInfo__ProtoDecoder.meta_win_count;
        if (dataNode.contains(interfaceC21252217zR)) {
            c265380ALl.LIZ = ((Long) dataNode.get(interfaceC21252217zR)).longValue();
        }
        return c265380ALl;
    }
}

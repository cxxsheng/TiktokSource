package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.Contributor;
import com.bytedance.android.livesdkapi.depend.message.Contributor__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266250AOu {
    public static InterfaceC21248117ym LIZIZ() {
        return Contributor__ProtoDecoder.META;
    }

    public static Contributor LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        Contributor contributor = new Contributor();
        Contributor__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = Contributor__ProtoDecoder.meta_user;
        if (dataNode.contains(interfaceC21252217zR)) {
            contributor.mUser = (User) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = Contributor__ProtoDecoder.meta_score;
        if (dataNode.contains(interfaceC21252217zR2)) {
            contributor.mScore = ((Long) dataNode.get(interfaceC21252217zR2)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR3 = Contributor__ProtoDecoder.meta_rank;
        if (dataNode.contains(interfaceC21252217zR3)) {
            contributor.mRank = ((Long) dataNode.get(interfaceC21252217zR3)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR4 = Contributor__ProtoDecoder.meta_delta;
        if (dataNode.contains(interfaceC21252217zR4)) {
            contributor.mDelta = ((Long) dataNode.get(interfaceC21252217zR4)).longValue();
        }
        InterfaceC21252217zR interfaceC21252217zR5 = Contributor__ProtoDecoder.meta_is_hidden;
        if (dataNode.contains(interfaceC21252217zR5)) {
            contributor.isHidden = ((Boolean) dataNode.get(interfaceC21252217zR5)).booleanValue();
        }
        InterfaceC21252217zR interfaceC21252217zR6 = Contributor__ProtoDecoder.meta_score_description;
        if (dataNode.contains(interfaceC21252217zR6)) {
            contributor.scoreDescription = (String) dataNode.get(interfaceC21252217zR6);
        }
        InterfaceC21252217zR interfaceC21252217zR7 = Contributor__ProtoDecoder.meta_exactly_score;
        if (dataNode.contains(interfaceC21252217zR7)) {
            contributor.exactlyScore = (String) dataNode.get(interfaceC21252217zR7);
        }
        return contributor;
    }
}

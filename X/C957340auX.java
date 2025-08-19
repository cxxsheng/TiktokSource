package X;

import com.bytedance.android.live.base.model.user.ProfileText;
import com.bytedance.android.live.base.model.user.ProfileTextPiece;
import com.bytedance.android.live.base.model.user.ProfileText__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0auX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957340auX {
    public static ProfileText LIZ(FlexDataNode dataNode) {
        List<ProfileTextPiece> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        ProfileText profileText = new ProfileText();
        ProfileText__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = ProfileText__ProtoDecoder.meta_pieces;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (profileText.pieces == null) {
                arrayList = new ArrayList<>();
            }
            return profileText;
        }
        profileText.pieces = arrayList;
        return profileText;
    }
}

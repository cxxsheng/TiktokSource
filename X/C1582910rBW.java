package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunctionList;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunctionList__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582910rBW {
    public static InputFunctionList LIZ(FlexDataNode dataNode) {
        List<InputFunction> arrayList;
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        InputFunctionList inputFunctionList = new InputFunctionList();
        InputFunctionList__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = InputFunctionList__ProtoDecoder.meta_carrier_list;
        if (dataNode.contains(interfaceC21252217zR)) {
            arrayList = (List) dataNode.get(interfaceC21252217zR);
        } else {
            if (inputFunctionList.list == null) {
                arrayList = new ArrayList<>();
            }
            return inputFunctionList;
        }
        inputFunctionList.list = arrayList;
        return inputFunctionList;
    }
}

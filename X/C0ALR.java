package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerViolationReminderContent__ProtoDecoder;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ALR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ALR {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerViolationReminderContent__ProtoDecoder.META;
    }

    public static C262090A8u LIZ(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        C262090A8u c262090A8u = new C262090A8u();
        LinkerViolationReminderContent__ProtoDecoder.Companion.getClass();
        InterfaceC21252217zR interfaceC21252217zR = LinkerViolationReminderContent__ProtoDecoder.meta_title;
        if (dataNode.contains(interfaceC21252217zR)) {
            c262090A8u.LIZ = (String) dataNode.get(interfaceC21252217zR);
        }
        InterfaceC21252217zR interfaceC21252217zR2 = LinkerViolationReminderContent__ProtoDecoder.meta_content;
        if (dataNode.contains(interfaceC21252217zR2)) {
            c262090A8u.LIZIZ = (String) dataNode.get(interfaceC21252217zR2);
        }
        return c262090A8u;
    }
}

package X;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ryq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717730Ryq {
    public static final PackEditorRuntime LIZ(InfiniWindowsPreviewApi previewApi, String str) {
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        return LIZIZ(previewApi, str).getEditor();
    }

    public static final InterfaceC741680SwN LIZIZ(InfiniWindowsPreviewApi previewApi, String str) {
        Object next;
        Intrinsics.checkNotNullParameter(previewApi, "previewApi");
        if (str != null && str.length() != 0) {
            Iterator<T> it = previewApi.Ae().LJJIJLIJ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String uuid = ((InterfaceC741680SwN) next).getData().getUuid();
                    Intrinsics.checkNotNull(str);
                    if (Intrinsics.areEqual(uuid, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) next;
            if (interfaceC741680SwN == null) {
                return previewApi.r5();
            }
            return interfaceC741680SwN;
        }
        return previewApi.r5();
    }
}

package X;

import com.bytedance.common.utility.collection.WeakHandler;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Kyq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC539370Kyq extends WeakHandler.IHandler {
    void cancelMultiUpload();

    void multiUploadImages(List<String> list, Function0<Unit> function0);

    void releaseListener();
}

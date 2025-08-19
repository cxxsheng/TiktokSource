package X;

import com.bytedance.creationkit.jni.INPPreprocessAIGCCallback;
import com.bytedance.creationkit.jni.NPAIGCRequestInfo;
import com.bytedance.creationkit.jni.NPAIGCSlotInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428460GkL {
    public final NPAIGCRequestInfo LIZ;
    public final ArrayList<NPAIGCSlotInfo> LIZIZ;
    public final INPPreprocessAIGCCallback LIZJ;

    public C428460GkL(NPAIGCRequestInfo requestInfo, ArrayList<NPAIGCSlotInfo> arrayList, INPPreprocessAIGCCallback requestCallback) {
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        this.LIZ = requestInfo;
        this.LIZIZ = arrayList;
        this.LIZJ = requestCallback;
    }
}

package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GOp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419080GOp {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(AigcGenerationStruct oldTask, AigcGenerationStruct newTask) {
        Intrinsics.checkNotNullParameter(oldTask, "oldTask");
        Intrinsics.checkNotNullParameter(newTask, "newTask");
        if (Intrinsics.areEqual(oldTask.getModelIdImpl(), newTask.getModelIdImpl()) && Intrinsics.areEqual(oldTask.m807getTaskIdImpl(), newTask.m807getTaskIdImpl())) {
            return true;
        }
        return false;
    }
}

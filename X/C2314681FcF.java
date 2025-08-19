package X;

import com.ss.ugc.effectplatform.model.algorithm.ExtendedUrlModel;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FcF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314681FcF {
    public static final String LIZ(ModelInfo modelInfo) {
        Intrinsics.checkNotNullParameter(modelInfo, "<this>");
        ExtendedUrlModel file_url = modelInfo.getFile_url();
        if (file_url == null) {
            return null;
        }
        return file_url.getUri();
    }
}

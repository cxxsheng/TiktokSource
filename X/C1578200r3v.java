package X;

import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578200r3v {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(AbstractC1587520rIx<?> message) {
        C261490A6m personalizedInfo;
        Intrinsics.checkNotNullParameter(message, "message");
        IPublicAreaCommon iPublicAreaCommonLJJ = message.LJJ();
        if (iPublicAreaCommonLJJ != null && (personalizedInfo = iPublicAreaCommonLJJ.getPersonalizedInfo()) != null && Intrinsics.areEqual(personalizedInfo.b, Boolean.TRUE)) {
            return "个性化";
        }
        return "非个性化";
    }
}

package X;

import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562950Lvm extends C531980Kmv<String> {
    /* JADX WARN: Illegal instructions before constructor call */
    public C562950Lvm(String key, boolean z) {
        Function1<String, String> convertRules = GroupOwnerABConstantsKt.LIZJ;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(convertRules, "convertRules");
        super(key, z, "0", convertRules);
    }
}

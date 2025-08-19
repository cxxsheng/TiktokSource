package X;

import com.bytedance.android.ec.common.api.abilities.ECShareResources;
import com.bytedance.android.ec.common.api.abilities.ShareCallback;
import com.bytedance.android.ec.common.api.abilities.ShareOptional;
import com.bytedance.android.ec.common.api.abilities.ShareRequired;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337730D5s {
    public final ECShareResources LIZ;
    public final ShareRequired LIZIZ;
    public final ShareOptional LIZJ;
    public final ShareCallback LIZLLL;

    public C337730D5s(ECShareResources ecShareResources, ShareRequired required, ShareOptional optional, ShareCallback callback) {
        Intrinsics.checkNotNullParameter(ecShareResources, "ecShareResources");
        Intrinsics.checkNotNullParameter(required, "required");
        Intrinsics.checkNotNullParameter(optional, "optional");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = ecShareResources;
        this.LIZIZ = required;
        this.LIZJ = optional;
        this.LIZLLL = callback;
    }
}

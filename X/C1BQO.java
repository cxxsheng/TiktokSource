package X;

import com.ss.android.ugc.aweme.push.IPushParamsManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BQO, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BQO {
    public static final C1737150vCI LIZ(IPushParamsManager.Params params) {
        Intrinsics.checkNotNullParameter(params, "<this>");
        return new C1737150vCI(params.getGdLabel(), params.getOriginUri(), params.isFromPush(), params.isFromMultiAccountPush(), params.getPushType(), params.getScene());
    }
}

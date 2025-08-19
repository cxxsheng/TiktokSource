package X;

import com.ss.android.ugc.aweme.openplatform.auth.RelationAuthFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15e9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20610615e9 {
    public static RelationAuthFragment LIZ(C20847416bF relationAuthParams, InterfaceC20610815eB service, C05GI listener, C0WXF backPressCallback, boolean z) {
        Intrinsics.checkNotNullParameter(relationAuthParams, "relationAuthParams");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(backPressCallback, "backPressCallback");
        RelationAuthFragment relationAuthFragment = new RelationAuthFragment();
        relationAuthFragment.relationAuthParams = relationAuthParams;
        relationAuthFragment.service = service;
        relationAuthFragment.listener = listener;
        relationAuthFragment.callback = backPressCallback;
        relationAuthFragment.isHorizontal = z;
        return relationAuthFragment;
    }
}

package X;

import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.vs.model.message.VSMessageDescriptor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06gP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1712206gP {
    public static final AnonymousClass0755 LIZIZ() {
        Object objProvideService = VSScopeUtil.INSTANCE.provideService(AnonymousClass0755.class);
        Intrinsics.checkNotNull(objProvideService);
        return (AnonymousClass0755) objProvideService;
    }

    public static final String LIZ(VSMessageDescriptor vSMessageDescriptor) {
        Intrinsics.checkNotNullParameter(vSMessageDescriptor, "<this>");
        return vSMessageDescriptor.getMainMethod();
    }
}

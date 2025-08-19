package X;

import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* renamed from: X.172l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC210072172l extends InterfaceC21248317yo<InterfaceC210072172l> {
    public static final C17TY LLILL = C17TY.LIZ;

    int getAccelerateLimit();

    int getDefaultWaitLimit();

    int getInviteLimitSec();

    int getPkAutoMatchIndex();

    long getWaitSec();
}

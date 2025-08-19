package X;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842280xvr {
    public int LIZ;
    public final Bundle LIZIZ = new Bundle();

    public final String LIZ() {
        return this.LIZIZ.getString("conversation_id");
    }

    public final void LIZIZ(String conversationCreateType) {
        Intrinsics.checkNotNullParameter(conversationCreateType, "conversationCreateType");
        this.LIZIZ.putString("group_create_type", conversationCreateType);
    }

    public final void LIZJ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZIZ.putString("conversation_id", conversationId);
    }

    public final void LIZLLL(String conversationName) {
        Intrinsics.checkNotNullParameter(conversationName, "conversationName");
        this.LIZIZ.putString("conversation_name", conversationName);
    }

    public final void LJ(String conversationShortId) {
        Intrinsics.checkNotNullParameter(conversationShortId, "conversationShortId");
        this.LIZIZ.putString("conversation_short_id", conversationShortId);
    }
}

package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hOY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206590hOY {
    public AiChatVoiceBroadcastStateValue LIZ;
    public String LIZIZ;
    public Integer LIZJ;

    public final String toString() {
        String strName;
        AiChatVoiceBroadcastStateValue aiChatVoiceBroadcastStateValue = this.LIZ;
        if (aiChatVoiceBroadcastStateValue == null || (strName = aiChatVoiceBroadcastStateValue.name()) == null) {
            return String.valueOf(hashCode());
        }
        return strName;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1206590hOY)) {
            return false;
        }
        C1206590hOY c1206590hOY = (C1206590hOY) obj;
        if (c1206590hOY.LIZ != this.LIZ || !Intrinsics.areEqual(c1206590hOY.LIZIZ, this.LIZIZ) || !Intrinsics.areEqual(c1206590hOY.LIZJ, this.LIZJ)) {
            return false;
        }
        return true;
    }
}

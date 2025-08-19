package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.AiChatEntityStateValue;

/* renamed from: X.0UNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775530UNo {
    public AiChatEntityStateValue LIZ;

    public final String toString() {
        String strName;
        AiChatEntityStateValue aiChatEntityStateValue = this.LIZ;
        if (aiChatEntityStateValue == null || (strName = aiChatEntityStateValue.name()) == null) {
            return String.valueOf(hashCode());
        }
        return strName;
    }
}

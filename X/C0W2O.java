package X;

import com.ss.android.ugc.aweme.interaction.api.mention.AllowMentionToMeScope;

/* renamed from: X.0W2O, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W2O {
    public static final /* synthetic */ int LIZ = 0;

    public static AllowMentionToMeScope LIZ(Integer num) {
        for (AllowMentionToMeScope allowMentionToMeScope : AllowMentionToMeScope.values()) {
            int value = allowMentionToMeScope.getValue();
            if (num != null && value == num.intValue()) {
                return allowMentionToMeScope;
            }
        }
        return AllowMentionToMeScope.UNKNOWN;
    }
}

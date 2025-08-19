package X;

import com.bytedance.android.livesdk.interactivity.api.emoji.FusionEmoji;
import java.util.Comparator;

/* renamed from: X.0r1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576890r1o<T> implements Comparator {
    public static final C1576890r1o<T> a = new C1576890r1o<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return (int) (((FusionEmoji) obj2).a - ((FusionEmoji) obj).a);
    }
}

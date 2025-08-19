package X;

import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21117717dk {
    public static final void LIZ(MVIState mVIState, MVIState mVIState2) {
        for (Map.Entry<String, AbstractC21117617dj<?, ?>> entry : mVIState2.properties.entrySet()) {
            String key = entry.getKey();
            AbstractC21117617dj<?, ?> value = entry.getValue();
            AbstractC21117617dj<?, ?> abstractC21117617dj = mVIState.properties.get(key);
            if (abstractC21117617dj != null) {
                AbstractC21117617dj<?, ?> abstractC21117617dj2 = abstractC21117617dj;
                if (abstractC21117617dj2 instanceof SubStatePropertyImpl) {
                    abstractC21117617dj2.LIZ(value.LIZJ());
                } else if (!Intrinsics.areEqual(abstractC21117617dj2.LIZJ(), value.LIZJ())) {
                    abstractC21117617dj2.LIZ(value.LIZJ());
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.internal.BasePropertyImpl<STATE, kotlin.Any>");
            }
        }
    }
}

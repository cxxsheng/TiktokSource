package X;

import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11uY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19693111uY {
    public static final C19693111uY LIZ = new C19693111uY();
    public static final ConcurrentHashMap<String, CardAnimationControllerPreView> LIZIZ = new ConcurrentHashMap<>();

    public final synchronized CardAnimationControllerPreView LIZ(String roomId, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source) {
        CardAnimationControllerPreView cardAnimationControllerPreView;
        CardAnimationControllerPreView cardAnimationControllerPreViewPutIfAbsent;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(roomId);
        sb.append('-');
        sb.append(uniqueKey);
        sb.append('-');
        sb.append(source);
        String strRelease = StringBuilderCache.release(sb);
        ConcurrentHashMap<String, CardAnimationControllerPreView> concurrentHashMap = LIZIZ;
        cardAnimationControllerPreView = concurrentHashMap.get(strRelease);
        if (cardAnimationControllerPreView == null && (cardAnimationControllerPreViewPutIfAbsent = concurrentHashMap.putIfAbsent(strRelease, (cardAnimationControllerPreView = new CardAnimationControllerPreView(roomId, uniqueKey, source, new C19693211uZ())))) != null) {
            cardAnimationControllerPreView = cardAnimationControllerPreViewPutIfAbsent;
        }
        return cardAnimationControllerPreView;
    }
}

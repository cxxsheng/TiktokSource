package X;

import com.ss.android.ugc.aweme.friends.friendlist.v2.FriendListFileCache;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lPO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1360870lPO<T> implements SingleOnSubscribe {
    public static final C1360870lPO<T> LIZ = new C1360870lPO<>();

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter<List<String>> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.onSuccess(FriendListFileCache.LIZLLL());
    }
}

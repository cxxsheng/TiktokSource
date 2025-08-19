package X;

import com.ss.android.ugc.aweme.follow.gson.GsonGetter;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20221313xY<T> implements ObservableOnSubscribe {
    public static final C20221313xY<T> LIZ = new C20221313xY<>();

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Unit> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        GsonGetter.LIZ();
    }
}

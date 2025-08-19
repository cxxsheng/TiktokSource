package X;

import Y.AFunctionS469S0100000_37;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zSH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900820zSH implements InterfaceC1900510zRm {
    public static final C1900820zSH LIZ = new C1900820zSH();

    @Override // X.InterfaceC1900510zRm
    public final Observable LIZIZ() {
        Observable map = C2317371Fga.LJII.LJJJJJL().LIZ(10, 2, null, null, false).map(new AFunctionS469S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(62), 9));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1900510zRm
    public final Observable LIZJ(String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Observable map = C2317371Fga.LJII.LJJI(musicId).map(new AFunctionS469S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(61), 9));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1900510zRm
    public final String LIZ(UrlModel urlModel, String musicId) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        return C2317371Fga.LJII.LIZ(urlModel, musicId);
    }
}

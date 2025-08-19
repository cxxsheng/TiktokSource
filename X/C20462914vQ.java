package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "ChangeToPartSeeData.build()", imports = {""}))
/* renamed from: X.14vQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20462914vQ {
    public final Aweme LIZ;
    public final C2255091D8e LIZIZ;
    public Function1<? super Integer, Unit> LIZJ;
    public Function0<Unit> LIZLLL;
    public Function1<? super Integer, Unit> LJ;
    public int LJFF;

    public C20462914vQ(Aweme aweme, C2255091D8e partSeeRequest) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(partSeeRequest, "partSeeRequest");
        this.LIZ = aweme;
        this.LIZIZ = partSeeRequest;
        this.LJFF = -1;
    }
}

package X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ag5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948380ag5 {
    public final Function0<C948400ag7> LIZ;
    public final Function0<? extends ArrayList<String>> LIZIZ;
    public final Function0<? extends ArrayList<C948400ag7>> LIZJ;
    public final Function0<String> LIZLLL;
    public final Function0<String> LJ;

    public C948380ag5(Function0<C948400ag7> data, Function0<? extends ArrayList<String>> awemeListIds, Function0<? extends ArrayList<C948400ag7>> onTopAwemeList, Function0<String> checkedId, Function0<String> checkedChallengeName) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(awemeListIds, "awemeListIds");
        Intrinsics.checkNotNullParameter(onTopAwemeList, "onTopAwemeList");
        Intrinsics.checkNotNullParameter(checkedId, "checkedId");
        Intrinsics.checkNotNullParameter(checkedChallengeName, "checkedChallengeName");
        this.LIZ = data;
        this.LIZIZ = awemeListIds;
        this.LIZJ = onTopAwemeList;
        this.LIZLLL = checkedId;
        this.LJ = checkedChallengeName;
    }
}

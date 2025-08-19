package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FZu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2313231FZu extends AbstractC2313241FZv {
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2313231FZu(String enterFrom, String fromEntrance, String shootPositionId, String groupId, String fromAuthorId) {
        super(enterFrom, fromEntrance);
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(fromEntrance, "fromEntrance");
        Intrinsics.checkNotNullParameter(shootPositionId, "shootPositionId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(fromAuthorId, "fromAuthorId");
        this.LIZJ = shootPositionId;
        this.LIZLLL = groupId;
        this.LJ = fromAuthorId;
        this.LJFF = "shoot_position";
        this.LJI = "aweme_user_add";
        this.LJII = "sicily_cm";
    }
}

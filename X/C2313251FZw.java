package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2313251FZw extends AbstractC2313241FZv {
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2313251FZw(String creationId, String shootPositionId, String str) {
        super("shoot_position_tag_page", "photo_tag");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(shootPositionId, "shootPositionId");
        this.LIZJ = "video_edit_page";
        this.LIZLLL = creationId;
        this.LJ = shootPositionId;
        this.LJFF = str;
    }
}

package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04pN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1258204pN {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;

    public C1258204pN(Function0<Unit> onBackClick, Function0<Unit> onCancelPublishClick, Function0<Unit> onCancelEditClick, Function0<Unit> onPublishClick, Function0<Unit> onPublishPreviewClick, Function0<Unit> onPublishPreviewV2Click, Function0<Unit> onPublishFriendsStory, Function0<Unit> onPublishFriendsCloseStory) {
        Intrinsics.checkNotNullParameter(onBackClick, "onBackClick");
        Intrinsics.checkNotNullParameter(onCancelPublishClick, "onCancelPublishClick");
        Intrinsics.checkNotNullParameter(onCancelEditClick, "onCancelEditClick");
        Intrinsics.checkNotNullParameter(onPublishClick, "onPublishClick");
        Intrinsics.checkNotNullParameter(onPublishPreviewClick, "onPublishPreviewClick");
        Intrinsics.checkNotNullParameter(onPublishPreviewV2Click, "onPublishPreviewV2Click");
        Intrinsics.checkNotNullParameter(onPublishFriendsStory, "onPublishFriendsStory");
        Intrinsics.checkNotNullParameter(onPublishFriendsCloseStory, "onPublishFriendsCloseStory");
        this.LIZ = onBackClick;
        this.LIZIZ = onCancelPublishClick;
        this.LIZJ = onCancelEditClick;
        this.LIZLLL = onPublishClick;
        this.LJ = onPublishPreviewClick;
        this.LJFF = onPublishPreviewV2Click;
        this.LJI = onPublishFriendsStory;
        this.LJII = onPublishFriendsCloseStory;
    }
}

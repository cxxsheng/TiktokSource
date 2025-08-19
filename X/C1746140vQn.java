package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746140vQn extends C1746120vQl {
    public /* synthetic */ C1746140vQn(StoryPictureContent.MicroGameData microGameData) {
        this(microGameData, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1746140vQn(StoryPictureContent.MicroGameData gameData, String from) {
        super("hamlet_world_click", gameData, from);
        Intrinsics.checkNotNullParameter(gameData, "gameData");
        Intrinsics.checkNotNullParameter(from, "from");
    }
}

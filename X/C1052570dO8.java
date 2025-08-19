package X;

import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dO8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052570dO8 {
    public static final String LIZ(CommentPublishScene commentPublishScene) {
        Intrinsics.checkNotNullParameter(commentPublishScene, "<this>");
        String lowerCase = commentPublishScene.name().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}

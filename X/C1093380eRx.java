package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "LongPressCheckPanelParams.build()", imports = {""}))
/* renamed from: X.0eRx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093380eRx {
    public final Aweme LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;

    public final C1093390eRy LIZ() {
        return new C1093390eRy(this);
    }

    public C1093380eRx(Aweme aweme, String sceneDescription) {
        Intrinsics.checkNotNullParameter(sceneDescription, "sceneDescription");
        this.LIZ = aweme;
        this.LIZIZ = sceneDescription;
    }
}

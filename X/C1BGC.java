package X;

import android.view.View;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimConfig;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "废弃", replaceWith = @ReplaceWith(expression = "DetailCoverScaleUpConfig", imports = {""}))
/* renamed from: X.1BGC, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BGC extends DetailFeedAnimConfig {
    public final View LIZ;
    public final UrlModel LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final String LJ;
    public final boolean LJFF;

    public /* synthetic */ C1BGC(View view, UrlModel urlModel, float f, float f2, String str) {
        this(view, urlModel, f, f2, str, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BGC(View viewToAnim, UrlModel coverUrl, float f, float f2, String aid, boolean z) {
        super(0);
        Intrinsics.checkNotNullParameter(viewToAnim, "viewToAnim");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = viewToAnim;
        this.LIZIZ = coverUrl;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = aid;
        this.LJFF = z;
    }
}

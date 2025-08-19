package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "RelationTitleViewConfig.build()", imports = {""}))
/* renamed from: X.105W, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C105W {
    public boolean LIZ;
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public int LJIIIIZZ;

    public final C105V LIZ() {
        return new C105V(this);
    }

    public C105W() {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1173c6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.LIZIZ = string;
        this.LIZLLL = 13;
        this.LJI = -1;
        this.LJII = true;
    }
}

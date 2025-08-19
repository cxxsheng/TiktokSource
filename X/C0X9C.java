package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X9C, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X9C {
    public static final /* synthetic */ int LJJI = 0;
    public final Aweme LIZ;
    public String LIZIZ;
    public CharSequence LJ;
    public boolean LJIIIZ;
    public Function0<Unit> LJIIJJI;
    public Function0<Unit> LJIIL;
    public Function1<? super String, Unit> LJIILIIL;
    public C0X96 LJIILJJIL;
    public String LJIILL;
    public String LJIJ;
    public Integer LJIJI;
    public InterfaceC848240X9f LJIJJ;
    public Map<String, String> LJIJJLI;
    public Function2<? super String, Object, Boolean> LJIL;
    public boolean LJJ;
    public int LIZJ = 1;
    public CharSequence LIZLLL = "发一条友好的弹幕吧";
    public String LJFF = "表达你的态度再发弹幕吧";
    public final String LJI = "已超出最大字数限制";
    public final String LJII = "发送频率过快，等待5秒后可再次发送";
    public boolean LJIIIIZZ = true;
    public String LJIIJ = "作者仅允许自己发弹幕";
    public final boolean LJIILLIIL = true;
    public boolean LJIIZILJ = true;

    public final void LIZIZ(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<set-?>");
        this.LIZLLL = charSequence;
    }

    public C0X9C(Aweme aweme) {
        this.LIZ = aweme;
    }

    public final void LIZ(String hint, String toast) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.LJIIIZ = true;
        this.LJIIJ = toast;
        this.LJFF = toast;
        this.LIZLLL = hint;
        this.LIZIZ = null;
    }
}

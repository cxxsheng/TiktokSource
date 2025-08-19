package X;

import android.content.Context;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15YB, reason: invalid class name */
/* loaded from: classes38.dex */
public class C15YB extends C15YR implements InterfaceC20580815Yl {
    public String LIZJ;
    public final boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public C15YX LJII;
    public String LJIIIIZZ;
    public C15Z0 LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public Function0<? extends List<String>> LJIILIIL;
    public String LJIILJJIL;
    public List<String> LJIILL;

    public final List<String> LIZLLL() {
        List<String> listLIZLLL;
        List<String> listInvoke;
        Function0<? extends List<String>> function0 = this.LJIILIIL;
        if (function0 == null || (listInvoke = function0.invoke()) == null) {
            C15YX c15yx = this.LJII;
            if (c15yx == null || (listLIZLLL = c15yx.LIZLLL()) == null) {
                return new ArrayList();
            }
            return listLIZLLL;
        }
        return listInvoke;
    }

    @Override // X.InterfaceC20580815Yl
    public final boolean LIZ() {
        if (this.LIZ) {
            int i = this.LJIIL;
            if (i != 0) {
                if (i != 1) {
                    String str = this.LJIIIIZZ;
                    if (str == null || str.length() <= 0) {
                        return true;
                    }
                } else {
                    if (C15YV.LJ(100, this.LJIIIIZZ) > 0) {
                        return false;
                    }
                    return true;
                }
            } else {
                if (C15YV.LJ(1, this.LJIIIIZZ) > 0) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public String LIZJ(Context context) {
        String strString;
        if (context == null || (strString = PluginResourcesKt.string(context, R.string.__res_0x7f112829, this.LIZIZ)) == null) {
            return "";
        }
        return strString;
    }

    @Override // X.InterfaceC20580815Yl
    public final String LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!this.LIZLLL) {
            return PluginResourcesKt.string(context, R.string.__res_0x7f112853, this.LIZIZ);
        }
        return PluginResourcesKt.string(context, R.string.__res_0x7f112851, this.LIZIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15YB(String label, String hint, boolean z) {
        super(label);
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(hint, "hint");
        this.LIZJ = hint;
        this.LIZLLL = z;
        this.LJIIJ = 20;
        this.LJIIJJI = Integer.MIN_VALUE;
        this.LJIIL = 2;
        this.LJIILL = CollectionsKt__CollectionsKt.emptyList();
    }
}

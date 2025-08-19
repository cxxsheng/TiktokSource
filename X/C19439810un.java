package X;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "RelationUsernameConfig.build()", imports = {""}))
/* renamed from: X.10un, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19439810un {
    public Function1<? super View, Unit> LIZLLL;
    public LifecycleOwner LJ;
    public String LJI;
    public boolean LIZ = true;
    public final Map<String, Boolean> LIZIZ = new LinkedHashMap();
    public final String LIZJ = "";
    public final String LJFF = "";

    public final C19439710um LIZ() {
        return new C19439710um(this);
    }
}

package com.bytedance.android.accessibilityLib_Core.config.bean;

import X.C563140Lw5;
import X.C563180Lw9;
import X.C563190LwA;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.ClassType;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.ConfigType;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.LabelMode;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.SelectMode;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes6.dex */
public final class ViewVirtualNode {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public Integer LIZ;
    public Integer LIZIZ;
    public C563180Lw9 LJ;
    public List<C563190LwA> LJFF;
    public C563140Lw5[] LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public ConfigType LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;
    public ClassType LJIILLIIL;
    public final int LIZJ = -1;
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(4));
    public SelectMode LJIIIZ = SelectMode.Default;

    public ViewVirtualNode() {
        LabelMode labelMode = LabelMode.Append;
        this.LJIIL = ConfigType.Normal;
        this.LJIILIIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = ClassType.Default;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("viewid = ");
        sb.append(this.LIZIZ);
        sb.append(" ,layoutId = ");
        sb.append(this.LIZ);
        sb.append(", nextviewid = ");
        sb.append((Object) null);
        sb.append(",viewidentify = ");
        sb.append((String) null);
        sb.append(", sAppModeStr = ");
        sb.append(this.LJIILL);
        sb.append(",sClassType = ");
        sb.append(this.LJIILLIIL.getValue());
        return StringBuilderCache.release(sb);
    }
}

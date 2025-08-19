package X;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992610bpQ {
    public long LIZ;
    public SparseArray<BulletContainerView> LIZIZ = new SparseArray<>();
    public Map<String, WeakReference<View>> LIZJ = new LinkedHashMap();
    public InterfaceC993180bqL LIZLLL;
    public InterfaceC830800Wbj LJ;
    public AbsElement<?> LJFF;
    public Map<String, ? extends AbsElement<?>> LJI;

    public static String LIZ(AbsElement element) {
        Intrinsics.checkNotNullParameter(element, "element");
        int iLJI = element.LJI();
        String str = (String) element.LJ("schema");
        if (str == null) {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iLJI);
        sb.append('-');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(AbsElement<?> element, View v) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(v, "v");
        String strLIZ = LIZ(element);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("更新缓存 id=");
        sb.append(strLIZ);
        StringBuilderCache.release(sb);
        this.LIZJ.put(strLIZ, new WeakReference<>(v));
    }
}

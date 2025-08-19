package X;

import android.content.Context;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0pO5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513820pO5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ContextProviderFactory contextProviderFactory, IBulletContainer iBulletContainer, C1548480qHz c1548480qHz) {
        IHostContextDepend iHostContextDepend;
        IHostContextDepend iHostContextDepend2;
        Context applicationContext;
        if (c1548480qHz == null && (iHostContextDepend = C1544500qBZ.LIZLLL) != null && iHostContextDepend.isDebuggable() && (iHostContextDepend2 = C1544500qBZ.LIZLLL) != null && (applicationContext = iHostContextDepend2.getApplicationContext()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("extraParams为空\n");
            sb.append("contextProviderFactory#keys：");
            sb.append(contextProviderFactory.keys());
            sb.append('\n');
            sb.append("iBulletContainer：");
            sb.append(iBulletContainer);
            C1543300q9d.LJ(applicationContext, StringBuilderCache.release(sb), 0);
        }
    }
}

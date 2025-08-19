package X;

import android.content.Context;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IWebScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qL1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550360qL1 extends AbstractC1550400qL5 {
    public boolean LJIIJ;
    public BaseBulletActivityDelegate LJIIJJI;
    public OnContainerCloseCallback LJIIL;
    public BaseUriLoadDelegate LJIILIIL;
    public C0W87 LJIILJJIL;
    public IBulletLoadLifeCycle LJIILL;
    public BaseLynxInnerViewScrollListener LJIILLIIL;
    public IWebScrollListener LJIIZILJ;
    public BulletWebChromeClient LJIJ;
    public Map<String, ? extends Object> LJIJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1550360qL1(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIJI = new LinkedHashMap();
    }
}

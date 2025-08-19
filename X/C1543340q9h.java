package X;

import android.view.View;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsBottomBarContentProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsTitleBarIconResIdProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.IDisableSwipeHandler;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILynxInnerViewTouchListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.IOverScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.IRifleUrlInterceptor;
import com.bytedance.ies.android.rifle.initializer.depend.business.IWebScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import java.util.Map;
import kotlin.Lazy;
import kotlin.reflect.KProperty;

/* renamed from: X.0q9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543340q9h implements InterfaceC1542060q7d {
    public final Map<String, String> LIZ;
    public final IWebScrollListener LIZIZ;
    public final boolean LIZJ;
    public final IOverScrollListener LIZLLL;
    public final IBulletLifeCycle LJ;
    public final BaseLynxClientDelegate LJFF;
    public final IBulletLoadLifeCycle LJI;
    public final boolean LJII;
    public final View.OnTouchListener LJIIIIZZ;
    public final IOpenUrlHintConfig LJIIIZ;
    public final IDisableSwipeHandler LJIIJ;
    public final AbsDownloadStatusBarProvider LJIIJJI;
    public final ILynxInnerViewTouchListener LJIIL;
    public final BaseLynxInnerViewScrollListener LJIILIIL;
    public final AbsBottomBarContentProvider LJIILJJIL;
    public final AbsTitleBarIconResIdProvider LJIILL;
    public final IRifleUrlInterceptor LJIILLIIL;
    public final BulletWebViewClient LJIIZILJ;
    public final BulletWebChromeClient LJIJ;

    @Override // X.InterfaceC1542060q7d
    public final void LJ() {
    }

    @Override // X.InterfaceC1542060q7d
    public final BaseLynxClientDelegate LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1542060q7d
    public final BulletWebViewClient LIZIZ() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC1542060q7d
    public final IBulletLoadLifeCycle LIZJ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1542060q7d
    public final BaseLynxInnerViewScrollListener LIZLLL() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1542060q7d
    public final ILynxInnerViewTouchListener LJFF() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1542060q7d
    public final BulletWebChromeClient LJI() {
        return this.LJIJ;
    }

    public C1543340q9h(RifleLoaderBuilder rifleLoaderBuilder, C0W86 c0w86, C1543370q9k c1543370q9k) {
        this.LJIIZILJ = c0w86;
        this.LJIJ = c1543370q9k;
        rifleLoaderBuilder.getClass();
        Lazy lazy = rifleLoaderBuilder.LIZJ;
        KProperty[] kPropertyArr = RifleLoaderBuilder.LJJJIL;
        this.LIZ = (Map) lazy.getValue();
        this.LIZIZ = rifleLoaderBuilder.LJIILLIIL;
        this.LIZJ = rifleLoaderBuilder.LJIJJ;
        this.LIZLLL = rifleLoaderBuilder.LJIIZILJ;
        this.LJ = rifleLoaderBuilder.LIZLLL;
        this.LJFF = rifleLoaderBuilder.LJII;
        this.LJI = rifleLoaderBuilder.LJIIIIZZ;
        this.LJII = rifleLoaderBuilder.LJIJ;
        this.LJIIIIZZ = rifleLoaderBuilder.LJIJI;
        this.LJIIIZ = rifleLoaderBuilder.LJIJJLI;
        this.LJIIJ = rifleLoaderBuilder.LJIL;
        this.LJIIJJI = rifleLoaderBuilder.LJJ;
        this.LJIIL = rifleLoaderBuilder.LJJI;
        this.LJIILIIL = rifleLoaderBuilder.LJJIFFI;
        this.LJIILJJIL = rifleLoaderBuilder.LJJIIZI;
        this.LJIILL = rifleLoaderBuilder.LJJIJ;
        this.LJIILLIIL = rifleLoaderBuilder.LJJIIZ;
    }
}

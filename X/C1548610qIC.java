package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;

/* renamed from: X.0qIC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1548610qIC implements InterfaceC1543920qAd {
    public View LIZ;
    public TextView LIZIZ;
    public ContextProviderFactory LIZJ;
    public final Context LIZLLL;
    public final C1544560qBf LJ;
    public final BDXWebKitModel LJFF;
    public final BDXLynxKitModel LJI;
    public final AbsDownloadStatusBarProvider LJII;

    public C1548610qIC(Context context, C1544560qBf c1544560qBf, BDXWebKitModel bDXWebKitModel, BDXLynxKitModel bDXLynxKitModel, AbsDownloadStatusBarProvider absDownloadStatusBarProvider) {
        this.LIZLLL = context;
        this.LJ = c1544560qBf;
        this.LJFF = bDXWebKitModel;
        this.LJI = bDXLynxKitModel;
        this.LJII = absDownloadStatusBarProvider;
    }
}

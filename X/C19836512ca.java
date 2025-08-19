package X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.onecard.view.OneCardViewService;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.ImageInterceptor;

/* renamed from: X.12ca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19836512ca implements OneCardViewService {
    @Override // com.bytedance.bdp.app.onecard.view.OneCardViewService
    public final ImageInterceptor createLynxImageInterceptor(Uri uri) {
        C1893670zGk c1893670zGk = new C1893670zGk();
        c1893670zGk.a = uri;
        return c1893670zGk;
    }

    @Override // com.bytedance.bdp.app.onecard.view.OneCardViewService
    public final C19836412cZ createOneCardView(Context context, LynxViewBuilder lynxViewBuilder, LynxViewClient lynxViewClient, ImageInterceptor imageInterceptor) {
        C19836412cZ c19836412cZ = new C19836412cZ(context);
        c19836412cZ.setLynxViewBuilder(lynxViewBuilder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c19836412cZ, new ViewGroup.LayoutParams(-1, -1));
        c19836412cZ.LIZ().addLynxViewClient(lynxViewClient);
        if (imageInterceptor != null) {
            c19836412cZ.setImageInterceptor(imageInterceptor);
        }
        return c19836412cZ;
    }
}

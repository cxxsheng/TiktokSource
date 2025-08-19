package X;

import android.net.Uri;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.webkit.AbsWebKitDelegate;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0paw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1521790paw {
    public final AbsWebKitDelegate LIZ;

    public C1521790paw(AnnieXWebModel webViewModel, WebKitService kitService) {
        C1511970pL6 c1511970pL6;
        ISchemaData iSchemaData;
        Uri originUrl;
        Intrinsics.checkNotNullParameter(webViewModel, "webViewModel");
        Intrinsics.checkNotNullParameter(kitService, "kitService");
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        AbsWebKitDelegate absWebKitDelegateProvideDelegate = kitService.provideDelegate(webViewModel);
        this.LIZ = absWebKitDelegateProvideDelegate;
        Intrinsics.checkNotNull(absWebKitDelegateProvideDelegate, "null cannot be cast to non-null type com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate");
        DefaultWebKitDelegate defaultWebKitDelegate = (DefaultWebKitDelegate) absWebKitDelegateProvideDelegate;
        BulletContext bulletContext = webViewModel.l;
        defaultWebKitDelegate.getClass();
        Intrinsics.checkNotNullParameter(bulletContext, "<set-?>");
        defaultWebKitDelegate.d = bulletContext;
        defaultWebKitDelegate.getBulletContext().getMonitorCallback().LJI(defaultWebKitDelegate.getBulletContext());
        SchemaModelUnion schemaModelUnion = webViewModel.h;
        if (schemaModelUnion != null && (iSchemaData = schemaModelUnion.LIZ) != null && (originUrl = iSchemaData.getOriginUrl()) != null) {
            c1511970pL6 = new C1511970pL6(originUrl);
        } else {
            c1511970pL6 = null;
        }
        contextProviderFactory.registerHolder(C1511970pL6.class, c1511970pL6);
        defaultWebKitDelegate.getClass();
        defaultWebKitDelegate.e = contextProviderFactory;
    }
}

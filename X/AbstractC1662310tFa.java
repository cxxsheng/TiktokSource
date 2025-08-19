package X;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1662310tFa extends AbstractC1662280tFX implements InterfaceC20091213cZ {
    public final Context k;

    @Override // X.AbstractC1662280tFX, X.InterfaceC1661750tEg
    public View LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public /* synthetic */ boolean isUseTextureViewDirectly() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1662310tFa(View view, C1661240tDr params, ISlidesContext slidesContext) {
        super(view, params, slidesContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(slidesContext, "slidesContext");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.k = context;
    }
}

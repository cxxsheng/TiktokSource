package X;

import com.bytedance.live.dynamicresource.client.ResourceClientContext;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.17G3, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17G3<EntranceModel, LayoutConfig, RouterKey> {
    Disposable LIZ(RouterKey routerkey, ResourceClientContext<EntranceModel, LayoutConfig, RouterKey> resourceClientContext, Function1<? super LayoutConfig, Unit> function1, Function1<? super Throwable, Unit> function12);

    void LIZIZ(RouterKey routerkey, ResourceClientContext<EntranceModel, LayoutConfig, RouterKey> resourceClientContext, LayoutConfig layoutconfig);

    LayoutConfig LIZJ(RouterKey routerkey, ResourceClientContext<EntranceModel, LayoutConfig, RouterKey> resourceClientContext);
}

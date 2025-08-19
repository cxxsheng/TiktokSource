package X;

import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.publicscreen.AbsPublicScreenBottomWidget;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s5S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617590s5S extends AbstractC1617620s5V {
    public final AbsPublicScreenBottomWidget a;
    public final long b;
    public final long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        return this.a.getView();
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onLoad() {
        if (this.e) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a.getBusinessName());
        sb.append(" onLoad");
        ALogger.i("PSBottomWidget", StringBuilderCache.release(sb));
        this.a.onLoad();
        this.e = true;
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onUnload() {
        if (this.g) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a.getBusinessName());
        sb.append(" onUnload");
        ALogger.i("PSBottomWidget", StringBuilderCache.release(sb));
        this.a.onUnload();
        this.g = true;
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onViewDetached() {
        if (this.f) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a.getBusinessName());
        sb.append(" onViewDetached");
        ALogger.i("PSBottomWidget", StringBuilderCache.release(sb));
        this.a.onViewDetached();
        this.f = true;
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onViewWillDetach() {
        if (this.f) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a.getBusinessName());
        sb.append(" onViewWillDetach");
        ALogger.i("PSBottomWidget", StringBuilderCache.release(sb));
        this.a.onViewWillDetach();
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a.getBusinessName());
        sb.append(" onViewAttached,current container height:");
        sb.append(viewContainerLayoutParam.getHeight());
        sb.append(",width:");
        sb.append(viewContainerLayoutParam.getWidth());
        ALogger.i("PSBottomWidget", StringBuilderCache.release(sb));
        this.a.onViewAttached(viewContainerLayoutParam);
    }

    @Override // X.AbstractC1617620s5V, X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a.getBusinessName());
        sb.append(" onViewWillAttach");
        ALogger.i("PSBottomWidget", StringBuilderCache.release(sb));
        this.a.onViewWillAttach(viewContainerLayoutParam);
    }

    public C1617590s5S(AbsPublicScreenBottomWidget widget, long j, long j2) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.a = widget;
        this.b = j;
        this.c = j2;
    }
}

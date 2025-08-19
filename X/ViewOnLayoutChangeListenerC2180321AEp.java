package X;

import X.C2180301AEn;
import android.view.View;
import androidx.recyclerview.widget.OrientationHelper;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class ViewOnLayoutChangeListenerC2180321AEp implements View.OnLayoutChangeListener {
    public final /* synthetic */ C2180301AEn.b a;
    public final /* synthetic */ OrientationHelper b;
    public final /* synthetic */ View c;
    public final /* synthetic */ int d;
    public final /* synthetic */ C2180301AEn e;
    public final /* synthetic */ int f;

    public ViewOnLayoutChangeListenerC2180321AEp(C2180301AEn.b bVar, OrientationHelper orientationHelper, View view, int i, C2180301AEn c2180301AEn, int i2) {
        this.a = bVar;
        this.b = orientationHelper;
        this.c = view;
        this.d = i;
        this.e = c2180301AEn;
        this.f = i2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.removeOnLayoutChangeListener(this);
        if (!this.a.LIZ) {
            int decoratedStart = this.b.getDecoratedStart(this.c);
            int decoratedEnd = this.b.getDecoratedEnd(this.c);
            int startAfterPadding = this.b.getStartAfterPadding();
            int endAfterPadding = this.b.getEndAfterPadding();
            if (decoratedStart <= startAfterPadding) {
                this.a.getClass();
                if (this.d > 0) {
                    C2180301AEn.b bVar = this.a;
                    bVar.getClass();
                    bVar.getClass();
                    throw null;
                }
            }
            if (decoratedEnd >= endAfterPadding) {
                int i9 = this.d + 1;
                this.a.getClass();
                if (i9 < 0) {
                    C2180301AEn.b bVar2 = this.a;
                    bVar2.getClass();
                    bVar2.getClass();
                    throw null;
                }
            }
            boolean zLIZ = this.a.LIZ();
            LogConfig<Item> logConfig = this.e.LIZJ;
            if (logConfig != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UI 层监控，onPostRender，position: ");
                sb.append(this.d);
                sb.append(", type: ");
                sb.append(this.f);
                sb.append(", start: ");
                this.a.getClass();
                sb.append(0);
                sb.append(", end: ");
                this.a.getClass();
                sb.append(0);
                sb.append(", rendered: ");
                this.a.getClass();
                sb.append((Object) null);
                sb.append(", childStart: ");
                sb.append(decoratedStart);
                sb.append(", childEnd: ");
                sb.append(decoratedEnd);
                sb.append(", containerStart: ");
                sb.append(startAfterPadding);
                sb.append(", containerEnd: ");
                sb.append(endAfterPadding);
                logConfig.LIZ("FluentRenderManager", StringBuilderCache.release(sb));
            }
            if (zLIZ) {
                this.e.LIZ.LIZIZ();
                C2180301AEn c2180301AEn = this.e;
                int i10 = this.f;
                c2180301AEn.LIZLLL.remove(Integer.valueOf(i10));
                c2180301AEn.LIZJ(1, Integer.valueOf(i10));
            }
        }
    }
}

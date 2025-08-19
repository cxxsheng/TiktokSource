package X;

import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementView;
import com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementViewManager;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323870Cg2 extends SlcTextElementViewManager {
    public C327710CmE Z4;
    public long a5;
    public final C323750Cfq b5;

    public final void LJIJ() {
        long j;
        long jElapsedRealtime = this.a5 - SystemClock.elapsedRealtime();
        long j2 = 0;
        if (jElapsedRealtime > 0) {
            j2 = jElapsedRealtime / 60000;
            j = (jElapsedRealtime % 60000) / 1000;
        } else {
            j = 0;
        }
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        getView().setSlcText(str);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final /* bridge */ /* synthetic */ void onAfterCreateView(View view) {
        onAfterCreateView((SlcTextElementView) view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Cfq] */
    public C323870Cg2(SlcTemplateContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a5 = SystemClock.elapsedRealtime();
        this.b5 = new C0CSL() { // from class: X.0Cfq
            @Override // X.C0CSL
            public final void LIZ() {
                this.LIZ.LJIJ();
            }
        };
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementViewManager
    public final void onAfterCreateView(final SlcTextElementView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onAfterCreateView(view);
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Cfp
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C323870Cg2 c323870Cg2 = this.a;
                C327710CmE c327710CmE = c323870Cg2.Z4;
                if (c327710CmE != null) {
                    C323750Cfq listener = c323870Cg2.b5;
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    c327710CmE.LJ.remove(listener);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C323870Cg2 c323870Cg2 = this.a;
                if (c323870Cg2.Z4 == null) {
                    c323870Cg2.Z4 = C323730Cfo.LIZ(view);
                }
                C323870Cg2 c323870Cg22 = this.a;
                C327710CmE c327710CmE = c323870Cg22.Z4;
                if (c327710CmE != null) {
                    C323750Cfq listener = c323870Cg22.b5;
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    boolean zIsEmpty = c327710CmE.LJ.isEmpty();
                    if (!c327710CmE.LJ.contains(listener)) {
                        c327710CmE.LJ.add(listener);
                        if (zIsEmpty) {
                            c327710CmE.LIZ(c327710CmE.LIZ);
                        }
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> props) {
        Intrinsics.checkNotNullParameter(props, "props");
        this.a5 = (SystemClock.elapsedRealtime() + (C0DZ4.LJIIJ(System.currentTimeMillis() / 1000, props.get("expire")) * 1000)) - (C0DZ4.LJIIJ(System.currentTimeMillis() / 1000, props.get("current_time")) * 1000);
        LJIJ();
    }
}

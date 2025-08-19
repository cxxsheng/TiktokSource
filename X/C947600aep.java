package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.lynx.animax.UIAnimaX;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.BehaviorBundle;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.XElementBehavior;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.ui.image.LynxImage;
import com.relax.relaxui.behaviors.scroll.UIScrollView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947600aep<T> {
    public final T LIZ;
    public C949970aie LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C947600aep(final Context context, C949280ahX c949280ahX) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = c949280ahX;
        AnnieX annieX = AnnieX.INSTANCE;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        annieX.getClass();
        AnnieX.LIZJ((Application) applicationContext);
        C947650aeu c947650aeu = new C947650aeu();
        c947650aeu.LIZ.addBehaviors(new BehaviorBundle(context) { // from class: X.0aeo
            public final List<Behavior> LIZ;

            @Override // com.lynx.tasm.behavior.BehaviorBundle
            public final List<Behavior> create() {
                List<Behavior> list = this.LIZ;
                List<Behavior> listCreate = LynxImage.imageBehaviorBundle().create();
                Intrinsics.checkNotNullExpressionValue(listCreate, "create(...)");
                ((ArrayList) list).addAll(listCreate);
                List<Behavior> list2 = this.LIZ;
                List<Behavior> listCreate2 = new XElementBehavior().create();
                Intrinsics.checkNotNullExpressionValue(listCreate2, "create(...)");
                ((ArrayList) list2).addAll(listCreate2);
                ((ArrayList) this.LIZ).add(new Behavior() { // from class: X.0aen
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        return new UIAnimaX(context2);
                    }
                });
                ((ArrayList) this.LIZ).add(new Behavior() { // from class: X.0aeq
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext context2) {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        return new UIScrollView(context2);
                    }
                });
                return this.LIZ;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullExpressionValue(context.getApplicationContext(), "getApplicationContext(...)");
                this.LIZ = new ArrayList();
            }
        }.create());
        this.LIZIZ = new C949970aie(context, c947650aeu);
    }
}

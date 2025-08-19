package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.shopping.new_cart.container.NewCartActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0Dyk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC360950Dyk {
    public final C360930Dyi LIZ;

    public void LJI() {
    }

    public void LJII() {
    }

    public void LJIIIIZZ() {
    }

    public void LJIIIZ() {
    }

    public void LJIIJ() {
    }

    public void LJIIJJI() {
    }

    public final Context LIZLLL() {
        return this.LIZ.LIZJ();
    }

    public final LifecycleOwner LJ() throws Exception {
        C360930Dyi c360930Dyi = this.LIZ;
        NewCartActivity newCartActivity = c360930Dyi.LJFF;
        if (newCartActivity != null) {
            return newCartActivity;
        }
        Fragment fragment = c360930Dyi.LIZJ;
        if (fragment != null) {
            return fragment;
        }
        throw new Exception("访问了不存在了lifecycle");
    }

    public AbstractC360950Dyk(C360930Dyi objectContainer) {
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZ = objectContainer;
    }

    public final <T extends AbstractC360950Dyk> T LJFF(KClass<? extends AbstractC360950Dyk> className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return (T) this.LIZ.LIZ(className);
    }
}

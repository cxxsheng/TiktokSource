package X;

import com.bytedance.scene.ui.ScenePageAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719930S5s extends ScenePageAdapter {
    public final List<AbstractC2201941Azt> a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return 2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        return i == 0 ? "首页" : "双列";
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter
    public final AbstractC2201941Azt getItem(int i) {
        if (i == 0) {
            return this.a.get(0);
        }
        return this.a.get(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C719930S5s(AbstractC2274651Dts groupScene, C0S08 params, List<? extends AbstractC2201941Azt> pages) {
        super(groupScene);
        Intrinsics.checkNotNullParameter(groupScene, "groupScene");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pages, "pages");
        this.a = pages;
    }
}

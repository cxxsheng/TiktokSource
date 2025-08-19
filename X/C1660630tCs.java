package X;

import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.presenter.IHorizonViewPresenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tCs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1660630tCs implements IHorizonViewPresenter {
    public final List<IHorizonViewPresenter> a;
    public boolean b;
    public final HorizonParams c;

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public final boolean hasBind() {
        return this.b;
    }

    @Override // com.bytedance.android.horizon.base.HorizonItemViewModelOwner
    public final String getUniqueKey() {
        String uniqueKey;
        IHorizonView iHorizonView = this.c.LJIIIZ;
        if (iHorizonView == null || (uniqueKey = iHorizonView.getUniqueKey()) == null) {
            return "";
        }
        return uniqueKey;
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public void onConfigChanged() {
        int size = ((ArrayList) this.a).size();
        for (int i = 0; i < size; i++) {
            ((IHorizonViewPresenter) ((ArrayList) this.a).get(i)).onConfigChanged();
        }
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public void onDestroy() {
        int size = ((ArrayList) this.a).size();
        for (int i = 0; i < size; i++) {
            ((IHorizonViewPresenter) ((ArrayList) this.a).get(i)).onDestroy();
        }
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public void reset() {
        int size = ((ArrayList) this.a).size();
        for (int i = 0; i < size; i++) {
            ((IHorizonViewPresenter) ((ArrayList) this.a).get(i)).reset();
        }
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public void unbind() {
        int size = ((ArrayList) this.a).size();
        for (int i = 0; i < size; i++) {
            ((IHorizonViewPresenter) ((ArrayList) this.a).get(i)).unbind();
        }
        this.b = false;
    }

    public C1660630tCs(HorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.c = params;
        this.a = new ArrayList();
    }

    public final void LIZ(IHorizonViewPresenter presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        if (!((ArrayList) this.a).contains(presenter)) {
            ((ArrayList) this.a).add(presenter);
        }
    }

    public final void LIZIZ(IHorizonViewPresenter presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        if (((ArrayList) this.a).contains(presenter)) {
            ((ArrayList) this.a).remove(presenter);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
        int size = ((ArrayList) this.a).size();
        for (int i2 = 0; i2 < size; i2++) {
            ((ViewPager.OnPageChangeListener) ((ArrayList) this.a).get(i2)).onPageScrollStateChanged(i);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        int size = ((ArrayList) this.a).size();
        for (int i2 = 0; i2 < size; i2++) {
            ((ViewPager.OnPageChangeListener) ((ArrayList) this.a).get(i2)).onPageSelected(i);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public void onSelected(boolean z) {
        int size = ((ArrayList) this.a).size();
        for (int i = 0; i < size; i++) {
            ((IHorizonViewPresenter) ((ArrayList) this.a).get(i)).onSelected(z);
        }
    }

    @Override // com.bytedance.android.horizon.presenter.IHorizonViewPresenter
    public void bind(HorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        int size = ((ArrayList) this.a).size();
        for (int i = 0; i < size; i++) {
            ((IHorizonViewPresenter) ((ArrayList) this.a).get(i)).bind(model);
        }
        this.b = true;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
        int size = ((ArrayList) this.a).size();
        for (int i3 = 0; i3 < size; i3++) {
            ((ViewPager.OnPageChangeListener) ((ArrayList) this.a).get(i3)).onPageScrolled(i, f, i2);
        }
    }
}

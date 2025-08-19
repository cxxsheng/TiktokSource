package X;

import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosModel;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tEJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661520tEJ implements InterfaceC1661560tEN {
    public final ISlidesContext a;
    public final List<InterfaceC1661560tEN> b;

    @Override // X.InterfaceC1661490tEG
    public final String getUniqueKey() {
        return this.a.getUniqueKey();
    }

    @Override // X.InterfaceC1661560tEN
    public final void onConfigChanged() {
        int size = ((ArrayList) this.b).size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC1661560tEN) ((ArrayList) this.b).get(i)).onConfigChanged();
        }
    }

    @Override // X.InterfaceC1661560tEN
    public final void onDestroy() {
        int size = ((ArrayList) this.b).size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC1661560tEN) ((ArrayList) this.b).get(i)).onDestroy();
        }
    }

    @Override // X.InterfaceC1661560tEN
    public final void reset() {
        int size = ((ArrayList) this.b).size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC1661560tEN) ((ArrayList) this.b).get(i)).reset();
        }
    }

    @Override // X.InterfaceC1661560tEN
    public final void unbind() {
        int size = ((ArrayList) this.b).size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC1661560tEN) ((ArrayList) this.b).get(i)).unbind();
        }
    }

    public final void LIZ(AbstractC1661480tEF presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        ((ArrayList) this.b).add(presenter);
    }

    public C1661520tEJ(ISlidesContext slidesContext) {
        Intrinsics.checkNotNullParameter(slidesContext, "slidesContext");
        this.a = slidesContext;
        this.b = new ArrayList();
    }

    @Override // X.InterfaceC1661560tEN
    public final void onClipProgressFull(int i) {
        int size = ((ArrayList) this.b).size();
        for (int i2 = 0; i2 < size; i2++) {
            ((InterfaceC1661560tEN) ((ArrayList) this.b).get(i2)).onClipProgressFull(i);
        }
    }

    @Override // X.InterfaceC1661560tEN
    public final void onPageScrollStateChanged(int i) {
        int size = ((ArrayList) this.b).size();
        for (int i2 = 0; i2 < size; i2++) {
            ((InterfaceC1661560tEN) ((ArrayList) this.b).get(i2)).onPageScrollStateChanged(i);
        }
    }

    @Override // X.InterfaceC1661560tEN
    public final void onPageSelected(int i) {
        int size = ((ArrayList) this.b).size();
        for (int i2 = 0; i2 < size; i2++) {
            ((InterfaceC1661560tEN) ((ArrayList) this.b).get(i2)).onPageSelected(i);
        }
    }

    @Override // X.InterfaceC1661560tEN
    public final void onSelected(boolean z) {
        int size = ((ArrayList) this.b).size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC1661560tEN) ((ArrayList) this.b).get(i)).onSelected(z);
        }
    }

    @Override // X.InterfaceC1661560tEN
    public final void bind(SlidesPhotosModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        int size = ((ArrayList) this.b).size();
        for (int i = 0; i < size; i++) {
            ((InterfaceC1661560tEN) ((ArrayList) this.b).get(i)).bind(model);
        }
    }

    @Override // X.InterfaceC1661560tEN
    public final void onPageScrolled(int i, float f, int i2) {
        int size = ((ArrayList) this.b).size();
        for (int i3 = 0; i3 < size; i3++) {
            ((InterfaceC1661560tEN) ((ArrayList) this.b).get(i3)).onPageScrolled(i, f, i2);
        }
    }
}

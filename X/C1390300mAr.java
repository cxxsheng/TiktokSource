package X;

import android.view.ViewGroup;
import com.bytedance.scene.ui.ScenePageAdapter;
import com.ss.android.ugc.aweme.openplatform.cardmanagement.peview.PreviewVideoPageScene;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390300mAr extends ScenePageAdapter {
    public final List<C0BOG> a;
    public final C05YL b;
    public final Map<Integer, C1EJJ> c;
    public int d;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        if (this.d != this.a.size()) {
            this.d = this.a.size();
            notifyDataSetChanged();
        }
        return this.a.size();
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter
    public final AbstractC2201941Azt getItem(int i) {
        PreviewVideoPageScene previewVideoPageScene = new PreviewVideoPageScene(this.a.get(i));
        C05YL controller = this.b;
        Intrinsics.checkNotNullParameter(controller, "controller");
        previewVideoPageScene.j = controller;
        this.c.put(Integer.valueOf(i), previewVideoPageScene);
        return previewVideoPageScene;
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        super.destroyItem(container, i, obj);
        this.c.remove(Integer.valueOf(i));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1390300mAr(AbstractC2274651Dts groupScene, List openVideoList, C1EJC controller) {
        super(groupScene);
        Intrinsics.checkNotNullParameter(groupScene, "groupScene");
        Intrinsics.checkNotNullParameter(openVideoList, "openVideoList");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.a = openVideoList;
        this.b = controller;
        this.c = new LinkedHashMap();
        this.d = ((ArrayList) openVideoList).size();
    }
}

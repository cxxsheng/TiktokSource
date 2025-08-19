package X;

import android.view.ViewGroup;
import com.bytedance.scene.ui.ScenePageAdapter;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.image.ImageEditItemScene;
import com.ss.android.ugc.gamora.editor.image.ImageEditItemSceneV2;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719830S5i extends ScenePageAdapter implements C0S4I {
    public final List<ImageEditBean> a;
    public final AbstractC2274651Dts b;
    public VideoPublishEditModel c;
    public final InterfaceC720500S7x d;
    public final InterfaceC726790SWc e;
    public final C0SCU f;
    public final Map<Integer, AbstractC2274651Dts> g;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public final ImageEditItemScene getCurrentScene() {
        AbstractC2201941Azt currentScene = super.getCurrentScene();
        if (currentScene instanceof ImageEditItemScene) {
            return (ImageEditItemScene) currentScene;
        }
        return null;
    }

    @Override // X.C0S4I
    public final void LJJJJLL() {
        ImageEditItemScene currentScene = getCurrentScene();
        if (currentScene != null) {
            currentScene.LJJJJLL();
        }
    }

    @Override // X.C0S4I
    public final void i8() {
        ImageEditItemScene currentScene = getCurrentScene();
        if (currentScene != null) {
            currentScene.LLJLLIL();
        }
    }

    @Override // X.C0S4I
    public final Integer getCurrentPosition() {
        ImageEditingRootScene imageEditingRootScene;
        AbstractC2274651Dts abstractC2274651Dts = this.b;
        if (!(abstractC2274651Dts instanceof ImageEditingRootScene) || (imageEditingRootScene = (ImageEditingRootScene) abstractC2274651Dts) == null) {
            return null;
        }
        return Integer.valueOf(imageEditingRootScene.C);
    }

    @Override // X.C0S4I
    public final Boolean h8(int i) {
        ImageEditItemScene imageEditItemScene;
        Object obj = ((LinkedHashMap) this.g).get(Integer.valueOf(i));
        if (!(obj instanceof ImageEditItemScene) || (imageEditItemScene = (ImageEditItemScene) obj) == null) {
            return null;
        }
        return Boolean.valueOf(imageEditItemScene.LLLILZ());
    }

    @Override // X.C0S4I
    public final void g8(boolean z) {
        ImageEditItemScene imageEditItemScene;
        Iterator it = ((LinkedHashMap) this.g).entrySet().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if ((value instanceof ImageEditItemScene) && (imageEditItemScene = (ImageEditItemScene) value) != null) {
                imageEditItemScene.g8(true);
            }
        }
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter
    public final AbstractC2201941Azt getItem(int i) {
        ImageEditItemSceneV2 imageEditItemSceneV2 = new ImageEditItemSceneV2(this.c, this.d, this.e, this.f, !this.g.isEmpty());
        imageEditItemSceneV2.LLLZIIL(i, this.a.get(i));
        this.g.put(Integer.valueOf(i), imageEditItemSceneV2);
        return imageEditItemSceneV2;
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        super.destroyItem(container, i, object);
        this.g.remove(Integer.valueOf(i));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C719830S5i(List items, ImageEditingRootScene groupScene, VideoPublishEditModel model, InterfaceC720500S7x editFilterIndicatorApi, C732490ShY gestureService, C0S49 callback) {
        super(groupScene);
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(groupScene, "groupScene");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(editFilterIndicatorApi, "editFilterIndicatorApi");
        Intrinsics.checkNotNullParameter(gestureService, "gestureService");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = items;
        this.b = groupScene;
        this.c = model;
        this.d = editFilterIndicatorApi;
        this.e = gestureService;
        this.f = callback;
        this.g = new LinkedHashMap();
    }
}

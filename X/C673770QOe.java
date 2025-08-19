package X;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.bytedance.scene.ui.ScenePageAdapter;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C673770QOe extends ScenePageAdapter {
    public final AbstractC2274651Dts a;
    public final InterfaceC676270QXu b;
    public final Map<Integer, C0QOR> c;
    public List<MyMediaModel> d;
    public Function0<Unit> e;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.d.size();
    }

    public final C0QOR LJJ(int i) {
        Object obj = ((LinkedHashMap) this.c).get(Integer.valueOf(i));
        if (obj == null) {
            obj = null;
        }
        return (C0QOR) obj;
    }

    public final void LJJI(MyMediaModel myMediaModel) {
        PreviewLivePhotoScene previewLivePhotoScene;
        Intrinsics.checkNotNullParameter(myMediaModel, "myMediaModel");
        int i = 0;
        for (Object obj : this.d) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MyMediaModel myMediaModel2 = (MyMediaModel) obj;
            if (Intrinsics.areEqual(myMediaModel2.getFileLocalUriPath(), myMediaModel.getFileLocalUriPath()) && TextUtils.equals(myMediaModel2.LIZIZ(), myMediaModel.LIZIZ())) {
                C0QOR c0qorLJJ = LJJ(i);
                if ((c0qorLJJ instanceof PreviewLivePhotoScene) && (previewLivePhotoScene = (PreviewLivePhotoScene) c0qorLJJ) != null) {
                    previewLivePhotoScene.LLLJIL();
                }
            }
            i = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene] */
    @Override // com.bytedance.scene.ui.ScenePageAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC2201941Azt getItem(int r5) {
        /*
            r4 = this;
            java.util.List<com.ss.android.ugc.aweme.album.model.MyMediaModel> r0 = r4.d
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r5)
            com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r1 = (com.ss.android.ugc.aweme.mediachoose.helper.MediaModel) r1
            r2 = 1
            if (r1 == 0) goto L65
            boolean r0 = r1.isVideoType()
            if (r0 != r2) goto L30
            com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene r3 = new com.ss.android.ugc.aweme.album.preview.AsyncPreviewVideoScene
            r3.<init>()
        L16:
            X.0QXu r0 = r4.b
            r3.LJJL(r5, r0)
            java.util.List<com.ss.android.ugc.aweme.album.model.MyMediaModel> r0 = r4.d
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r5)
            com.ss.android.ugc.aweme.album.model.MyMediaModel r0 = (com.ss.android.ugc.aweme.album.model.MyMediaModel) r0
            r3.LJLLILLLL(r0)
            java.util.Map<java.lang.Integer, X.0QOR> r1 = r4.c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r1.put(r0, r3)
            return r3
        L30:
            boolean r0 = r1.isLivePhotoType()
            if (r0 != r2) goto L65
            X.0QXu r0 = r4.b
            com.ss.android.ugc.aweme.album.model.AvAlbumModel r1 = r0.getAvAlbumModel()
            if (r1 == 0) goto L65
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt.LIZ
            boolean r0 = r1.x
            if (r0 != r2) goto L65
            com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene r3 = new com.ss.android.ugc.aweme.album.preview.PreviewLivePhotoScene
            r3.<init>()
            boolean r0 = com.ss.android.ugc.aweme.album.settings.AlbumChangeLivePhotoState.LIZ()
            if (r0 == 0) goto L16
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r4.e
            r3.p = r0
            X.1Dts r2 = r4.a
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.album.preview.PreviewRootScene
            r0 = 0
            if (r1 == 0) goto L62
            com.ss.android.ugc.aweme.album.preview.PreviewRootScene r2 = (com.ss.android.ugc.aweme.album.preview.PreviewRootScene) r2
            if (r2 == 0) goto L62
            android.view.View r0 = r2.LLL()
        L62:
            r3.h = r0
            goto L16
        L65:
            com.ss.android.ugc.aweme.album.preview.PreviewImageScene r3 = new com.ss.android.ugc.aweme.album.preview.PreviewImageScene
            r3.<init>()
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C673770QOe.getItem(int):X.1Azt");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C673770QOe(AbstractC2274651Dts groupScene, InterfaceC676270QXu controller) {
        super(groupScene);
        Intrinsics.checkNotNullParameter(groupScene, "groupScene");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.a = groupScene;
        this.b = controller;
        this.c = new LinkedHashMap();
        this.d = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.scene.ui.ScenePageAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        super.destroyItem(container, i, obj);
        if (obj instanceof C0QOR) {
            this.c.remove(Integer.valueOf(i));
        }
    }
}

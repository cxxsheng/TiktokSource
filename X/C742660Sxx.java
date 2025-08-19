package X;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.android.ugc.aweme.tag.main.TagStickerScene;
import com.ss.android.ugc.aweme.tag.main.TagStickerViewModel;
import com.ss.android.ugc.aweme.tag.widget.panel.TagStickerPanel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sxx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742660Sxx extends UiComponent<TagStickerViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final C743150Syk j;
    public final Lazy k;
    public final Function1<Lifecycle, TagStickerViewModel> l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, TagStickerViewModel> x0() {
        return this.l;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        ((TagStickerScene) this.k.getValue()).LLJJIJIIJIL().LJJI();
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        if (!this.h.isAdded((Scene) this.k.getValue())) {
            this.h.add(this.i, (Scene) this.k.getValue(), "TagStickerScene");
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        ViewGroup viewGroup;
        TagStickerScene tagStickerScene = (TagStickerScene) this.k.getValue();
        if (tagStickerScene.LLJJIJIIJIL().LJIJJLI().getParent() == null) {
            Scene parentScene = tagStickerScene.getParentScene();
            View view = null;
            if (parentScene != null) {
                view = parentScene.getView();
            }
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                viewGroup.addView(tagStickerScene.LLJJIJIIJIL().LJIJJLI());
            }
        }
        final TagStickerController tagStickerControllerLLJJIJIIJIL = tagStickerScene.LLJJIJIIJIL();
        tagStickerControllerLLJJIJIIJIL.LJJIJLIJ();
        if (tagStickerControllerLLJJIJIIJIL.B) {
            tagStickerControllerLLJJIJIIJIL.B = false;
            InterfaceC716520Rwt interfaceC716520Rwt = tagStickerControllerLLJJIJIIJIL.v;
            if (interfaceC716520Rwt != null) {
                interfaceC716520Rwt.tc(false, false, false);
            }
            tagStickerControllerLLJJIJIIJIL.LJJIJLIJ();
        }
        TagStickerPanel tagStickerPanelLJIJJLI = tagStickerControllerLLJJIJIIJIL.LJIJJLI();
        tagStickerPanelLJIJJLI.f12887m = false;
        C2311471FTa c2311471FTa = tagStickerPanelLJIJJLI.g;
        if (c2311471FTa != null) {
            c2311471FTa.startTransition(new C696830REw());
        }
        C1375690lnI c1375690lnI = tagStickerPanelLJIJJLI.j;
        if (c1375690lnI != null) {
            c1375690lnI.LIZ(true);
        }
        String strLJIJ = tagStickerControllerLLJJIJIIJIL.LJIJ();
        if (!TextUtils.isEmpty(strLJIJ) && !tagStickerControllerLLJJIJIIJIL.z.containsKey(strLJIJ)) {
            C0T0M<C2318551FiU> c0t0m = new C0T0M<C2318551FiU>() { // from class: X.0Sxy
                @Override // X.C0T0M
                public final void onFailed(int i, String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                }

                @Override // X.C0T0M
                public final void onSuccess(C2318551FiU c2318551FiU) {
                    C2318551FiU tagsInfo = c2318551FiU;
                    Intrinsics.checkNotNullParameter(tagsInfo, "tagsInfo");
                    tagStickerControllerLLJJIJIIJIL.LJJII(tagsInfo);
                    List<C1396610mL2> listLIZ = tagsInfo.LIZ();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                    Iterator<T> it = listLIZ.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C1396610mL2) it.next()).LJ());
                    }
                }
            };
            InterfaceC742690Sy0<C1385200m2d, C2318551FiU> interfaceC742690Sy0 = tagStickerControllerLLJJIJIIJIL.w;
            if (interfaceC742690Sy0 != null) {
                interfaceC742690Sy0.Hq("", "recommend", c0t0m);
            }
        }
    }

    public C742660Sxx(ObjectContainer diContainer, AbstractC2274651Dts parentScene, C743150Syk config) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(config, "config");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.ojy;
        this.j = config;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 326));
        this.l = new ALambdaS901S0100000_17(this, 243);
    }
}

package X;

import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S5Z, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S5Z implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ImageEditingRootScene a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;

    public C0S5Z(ImageEditingRootScene imageEditingRootScene, boolean z, int i) {
        this.a = imageEditingRootScene;
        this.b = z;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        InterfaceC719760S5b interfaceC719760S5bLLLII;
        if (this.a.getItems().size() <= 1 && (interfaceC719760S5bLLLII = this.a.LLLII()) != null) {
            interfaceC719760S5bLLLII.hide();
        }
        InterfaceC719760S5b interfaceC719760S5bLLLII2 = this.a.LLLII();
        if (interfaceC719760S5bLLLII2 != null) {
            interfaceC719760S5bLLLII2.se(this.a.getItems().size(), this.b);
        }
        InterfaceC719760S5b interfaceC719760S5bLLLII3 = this.a.LLLII();
        if (interfaceC719760S5bLLLII3 != null) {
            int i = this.c;
            if (this.b) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            interfaceC719760S5bLLLII3.J7(f, i);
        }
        ImageEditingRootScene imageEditingRootScene = this.a;
        if (C0S7M.LIZ(imageEditingRootScene.LLLIIL())) {
            VideoPublishEditModel model = imageEditingRootScene.LLLIIL();
            Intrinsics.checkNotNullParameter(model, "model");
            InterfaceC719750S5a interfaceC719750S5a = (InterfaceC719750S5a) imageEditingRootScene.j.getValue();
            if (interfaceC719750S5a != null) {
                List<ImageEditBean> imageAlbumItems = model.getImageAlbumData().getImageAlbumItems();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageAlbumItems, 10));
                Iterator<T> it = imageAlbumItems.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ImageEditBean) it.next()).getOriginalImageInfo().getFilePath());
                }
                interfaceC719750S5a.rV0(arrayList);
            }
            InterfaceC719750S5a interfaceC719750S5a2 = (InterfaceC719750S5a) imageEditingRootScene.j.getValue();
            if (interfaceC719750S5a2 != null) {
                interfaceC719750S5a2.show();
            }
        }
    }
}

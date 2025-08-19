package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.ui.fragment.ChoosePhotoFragment;
import com.ss.android.ugc.aweme.album.ui.fragment.folder.AlbumFolderPage;
import com.ss.android.ugc.aweme.album.ui.fragment.folder.v2.ChooseAlbumFragmentV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C673090QLo {
    public final LifecycleOwner LIZ;
    public final InterfaceC694490R5w LIZIZ;

    public ChoosePhotoFragment LIZIZ() {
        Scene scene;
        ChoosePhotoFragment choosePhotoFragment = new ChoosePhotoFragment();
        LifecycleOwner lifecycleOwner = this.LIZ;
        if (lifecycleOwner instanceof Scene) {
            scene = (Scene) lifecycleOwner;
        } else {
            scene = null;
        }
        choosePhotoFragment.u = scene;
        return choosePhotoFragment;
    }

    public AlbumFolderPage LIZ(AvAlbumModel avAlbumModel) {
        Scene scene;
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        ChooseAlbumFragmentV2 chooseAlbumFragmentV2 = new ChooseAlbumFragmentV2();
        LifecycleOwner lifecycleOwner = this.LIZ;
        Fragment fragment = null;
        if (lifecycleOwner instanceof Scene) {
            scene = (Scene) lifecycleOwner;
        } else {
            scene = null;
        }
        Object obj = this.LIZIZ;
        if (obj instanceof Fragment) {
            fragment = (Fragment) obj;
        }
        chooseAlbumFragmentV2.k = scene;
        chooseAlbumFragmentV2.l = fragment;
        return chooseAlbumFragmentV2;
    }

    public C673090QLo(LifecycleOwner lifecycleOwner, InterfaceC694490R5w interfaceC694490R5w) {
        this.LIZ = lifecycleOwner;
        this.LIZIZ = interfaceC694490R5w;
    }
}

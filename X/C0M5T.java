package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.ToolsLoader;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M5T, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M5T {
    public C0M5U LIZ;

    public static void LIZ(C0M5T c0m5t, MediaAlbum2 album) {
        Intrinsics.checkNotNullParameter(album, "album");
        C0M5U c0m5u = c0m5t.LIZ;
        if (c0m5u != null) {
            c0m5u.LJFF(album, 2);
        }
    }

    public C0M5T(FragmentActivity fragmentActivity, boolean z, MediaChooseViewModel2 vm) {
        C0M5U c567330M6u;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (ImAlbumRefactorExp.LIZ()) {
            c567330M6u = new ToolsLoader(fragmentActivity, z, vm);
        } else {
            c567330M6u = new C567330M6u(fragmentActivity, z, vm);
        }
        this.LIZ = c567330M6u;
    }
}

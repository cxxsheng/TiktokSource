package X;

import androidx.fragment.app.Fragment;
import com.bd.im.model.share.MobParams;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eMG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089850eMG {
    public SharePackage LIZIZ;
    public boolean LIZLLL;
    public IImShareCallback LJ;
    public PadBubbleDialogAnchorConfig LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public ITipParams LJIIIZ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public MobParams LJIILL;
    public Map<String, String> LJIIZILJ;
    public User LJIJ;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public Fragment LJJ;
    public InterfaceC2238708j8<C21629419e5> LJJI;
    public boolean LJJIFFI;
    public boolean LJJII;
    public String LIZ = "";
    public boolean LIZJ = true;
    public List<String> LJFF = new ArrayList();
    public int LJIIJ = -1;
    public int LJIILLIIL = -1;
    public boolean LJIJI = true;
    public InterfaceC1082590eAY LJIL = SceneType.initial;

    public final C1089860eMH LIZ() {
        C1089860eMH c1089860eMH = new C1089860eMH();
        c1089860eMH.LIZ = this.LIZ;
        c1089860eMH.LIZIZ = this.LIZIZ;
        c1089860eMH.LIZJ = this.LIZJ;
        c1089860eMH.LJ = this.LJ;
        c1089860eMH.LIZLLL = this.LIZLLL;
        c1089860eMH.LJII = this.LJII;
        c1089860eMH.LJFF = this.LJFF;
        c1089860eMH.LJI = this.LJI;
        c1089860eMH.LJIIIIZZ = this.LJIIIIZZ;
        c1089860eMH.LJIIIZ = this.LJIIIZ;
        c1089860eMH.LJIIJ = this.LJIIJ;
        c1089860eMH.LJIIL = this.LJIIJJI;
        c1089860eMH.LJIILIIL = this.LJIIL;
        c1089860eMH.LJIILJJIL = this.LJIILIIL;
        c1089860eMH.LJIILL = this.LJIILJJIL;
        c1089860eMH.LJIILLIIL = this.LJIILL;
        c1089860eMH.LJIIZILJ = this.LJIILLIIL;
        c1089860eMH.LJIJ = this.LJIIZILJ;
        c1089860eMH.LJIJI = this.LJIJ;
        c1089860eMH.LJIJJLI = this.LJIJI;
        c1089860eMH.LJIL = this.LJIJJ;
        c1089860eMH.LJJ = this.LJIJJLI;
        c1089860eMH.LJJI = this.LJIL;
        c1089860eMH.LJJIFFI = this.LJJ;
        c1089860eMH.LJJII = this.LJJI;
        c1089860eMH.LJJIII = this.LJJIFFI;
        c1089860eMH.LJJIIJ = this.LJJII;
        return c1089860eMH;
    }

    public final void LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
    }
}

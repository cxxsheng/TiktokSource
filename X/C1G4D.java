package X;

import android.content.res.Resources;
import android.widget.EditText;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.rpc.model.ShootPositionCommon;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.PoiTagInteractionStickerStruct;
import com.ss.ugc.aweme.ProductTagInteractionStickerStruct;
import com.ss.ugc.aweme.ShootPositionTagInteractionStickerStruct;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import com.ss.ugc.aweme.UserTagInteractionStickerStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1G4D, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G4D implements C1G4O {
    public final /* synthetic */ C1G45 LIZ;

    @Override // X.C1G4O
    public final void LIZLLL() {
        this.LIZ.d.LIZLLL();
    }

    @Override // X.C1G4O
    public final String LIZIZ() {
        return this.LIZ.d.LIZIZ();
    }

    @Override // X.C1G4O
    public final HashMap<String, C2318551FiU> LIZJ() {
        return this.LIZ.d.LIZJ();
    }

    @Override // X.C1G4O
    public final InfiniPackData LJ() {
        return this.LIZ.d.LJ();
    }

    @Override // X.C1G4O
    public final boolean LJFF() {
        return this.LIZ.d.LJFF();
    }

    public final LifecycleOwner LJIILIIL() {
        return this.LIZ.d.getLifecycleOwner();
    }

    @Override // X.C1G4O
    public final int LJJJJLI() {
        return this.LIZ.d.LJJJJLI();
    }

    @Override // X.C1G4O
    public final CreationData getCreationData() {
        return this.LIZ.d.getCreationData();
    }

    @Override // X.C1G4O
    public final void LIZ() {
        C1378105Ku c1378105Ku = this.LIZ.n;
        if (c1378105Ku != null) {
            c1378105Ku.LIZJ("");
        }
        this.LIZ.i = "custom";
    }

    @Override // X.C1G4O
    public final void LJI() {
        this.LIZ.d.LJI();
        C1G45 c1g45 = this.LIZ;
        c1g45.d.LJIILIIL(c1g45.i);
    }

    public C1G4D(C1G45 c1g45) {
        this.LIZ = c1g45;
    }

    @Override // X.C1G4O
    public final void LJIIJJI(C1396660mL7 user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ.LIZIZ(user.LJFF(), true);
    }

    @Override // X.C1G4O
    public final void LJIIIIZZ(C1396610mL2 product) {
        Intrinsics.checkNotNullParameter(product, "product");
        C1G4F c1g4f = this.LIZ.d;
        TagInteractionStickerStruct tagInteractionStickerStruct = new TagInteractionStickerStruct();
        tagInteractionStickerStruct.productTag = new ProductTagInteractionStickerStruct(product.LIZIZ(), product.LIZLLL());
        tagInteractionStickerStruct.title = product.LJ();
        tagInteractionStickerStruct.type = 4;
        tagInteractionStickerStruct.orientation = 0;
        c1g4f.LJIIL(tagInteractionStickerStruct);
        final C1G45 c1g45 = this.LIZ;
        TimonTransmit.android_view_View_post(c1g45.b, new Runnable() { // from class: X.1G4B
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1g45.d.LJI();
            }
        });
    }

    @Override // X.C1G4O
    public final void LJIIIZ(PoiStruct poiStruct) {
        Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
        C1G4F c1g4f = this.LIZ.d;
        TagInteractionStickerStruct tagInteractionStickerStruct = new TagInteractionStickerStruct();
        tagInteractionStickerStruct.poiTag = new PoiTagInteractionStickerStruct(poiStruct.poiId);
        tagInteractionStickerStruct.title = poiStruct.poiName;
        tagInteractionStickerStruct.type = 3;
        tagInteractionStickerStruct.orientation = 0;
        c1g4f.LJIIL(tagInteractionStickerStruct);
        final C1G45 c1g45 = this.LIZ;
        TimonTransmit.android_view_View_post(c1g45.b, new Runnable() { // from class: X.1G4A
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1g45.d.LJI();
            }
        });
    }

    @Override // X.C1G4O
    public final void LJIIJ(C1396660mL7 userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        C1G4F c1g4f = this.LIZ.d;
        TagInteractionStickerStruct tagInteractionStickerStruct = new TagInteractionStickerStruct();
        tagInteractionStickerStruct.userTag = new UserTagInteractionStickerStruct(userInfo.LIZJ(), userInfo.LJ());
        tagInteractionStickerStruct.title = userInfo.LJFF();
        tagInteractionStickerStruct.type = 2;
        tagInteractionStickerStruct.orientation = userInfo.LIZLLL();
        c1g4f.LJIIL(tagInteractionStickerStruct);
        final C1G45 c1g45 = this.LIZ;
        TimonTransmit.android_view_View_post(c1g45.b, new Runnable() { // from class: X.1G4C
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1g45.d.LJI();
            }
        });
    }

    @Override // X.C1G4O
    public final void LJIIL(ShootPositionCommon.ShootPosition data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C1G4F c1g4f = this.LIZ.d;
        TagInteractionStickerStruct tagInteractionStickerStruct = new TagInteractionStickerStruct();
        tagInteractionStickerStruct.shootPositionTag = new ShootPositionTagInteractionStickerStruct(data.id, "");
        tagInteractionStickerStruct.title = data.name;
        tagInteractionStickerStruct.type = 8;
        tagInteractionStickerStruct.orientation = 0;
        c1g4f.LJIIL(tagInteractionStickerStruct);
        final C1G45 c1g45 = this.LIZ;
        TimonTransmit.android_view_View_post(c1g45.b, new Runnable() { // from class: X.1G49
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1g45.d.LJI();
            }
        });
    }

    @Override // X.C1G4O
    public final void onTextChange(String str) {
        C1G45 c1g45 = this.LIZ;
        if (!c1g45.j) {
            ViewPager viewPager = c1g45.k;
            if (viewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager = null;
            }
            if (viewPager.getCurrentItem() == this.LIZ.LIZLLL(1)) {
                this.LIZ.d.onTextChange(str);
            }
        }
    }

    @Override // X.C1G4O
    public final void LJII(final String keyword, String enterType) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        int iLIZLLL = this.LIZ.LIZLLL(1);
        ViewPager viewPager = this.LIZ.k;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        viewPager.setCurrentItem(iLIZLLL, false);
        C1G45 c1g45 = this.LIZ;
        if (c1g45.c) {
            ViewPager viewPager3 = c1g45.k;
            if (viewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            } else {
                viewPager2 = viewPager3;
            }
            final C1G45 c1g452 = this.LIZ;
            TimonTransmit.android_view_View_post(viewPager2, new Runnable() { // from class: X.0lkn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EditText editText = c1g452.o.LJII;
                    if (editText == null) {
                        return;
                    }
                    editText.getText().replace(0, editText.getText().length(), keyword);
                    editText.requestFocus();
                    WindowInsetsControllerCompat windowInsetsController = ViewCompat.getWindowInsetsController(editText);
                    if (windowInsetsController != null) {
                        windowInsetsController.show(WindowInsetsCompat.Type.ime());
                    }
                }
            });
        }
        C1378105Ku c1378105Ku = this.LIZ.n;
        if (c1378105Ku != null) {
            c1378105Ku.LIZJ(keyword);
        }
        this.LIZ.i = enterType;
    }
}

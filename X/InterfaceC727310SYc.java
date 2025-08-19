package X;

import android.content.Context;
import android.content.Intent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;

/* renamed from: X.0SYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC727310SYc {
    String LIZ(Effect effect);

    void LIZIZ(Context context);

    boolean LIZJ(Effect effect);

    C1375450lmu LIZLLL(AppCompatActivity appCompatActivity, C0GX3 c0gx3, FrameLayout frameLayout, VideoPublishEditModel videoPublishEditModel);

    C742240SxH LJ(Context context, InteractStickerStruct interactStickerStruct);

    boolean LJFF(C0S1H c0s1h, C0SFV c0sfv, InfoStickerModel infoStickerModel, ArrayList<InterfaceC741650SwK> arrayList);

    C740440SuN LJI();

    String LJII();

    void LJIIIIZZ(InterfaceC727030SXa interfaceC727030SXa);

    C742900SyL LJIIIZ(Context context, InteractStickerStruct interactStickerStruct);

    void LJIIJ(Intent intent, VideoPublishEditModel videoPublishEditModel);

    String LJIIJJI(Effect effect, String str);

    void LJIIL(VideoPublishEditModel videoPublishEditModel);

    void LJIILIIL(FragmentActivity fragmentActivity);

    void LJIILJJIL(InterfaceC727030SXa interfaceC727030SXa);

    void LJIILL(VideoPublishEditModel videoPublishEditModel, boolean z);

    void LJIILLIIL(FragmentActivity fragmentActivity, Intent intent);

    boolean LJIIZILJ(FragmentActivity fragmentActivity);

    boolean LJIJ(AppCompatActivity appCompatActivity);

    C742880SyJ LJIJI(Context context, InteractStickerStruct interactStickerStruct);

    C742910SyM LJIJJ(Context context, InteractStickerStruct interactStickerStruct);

    boolean LJJZ(Effect effect);
}

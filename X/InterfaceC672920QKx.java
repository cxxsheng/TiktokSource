package X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewStub;
import android.widget.CheckBox;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.widget.DuxCheckBox;
import com.ss.android.ugc.aweme.album.extra.CutSameVideoImageExtraData;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.mixed.VideoImageMixedConfig;
import com.ss.android.ugc.aweme.album.ui.mixed.api.VideoImageMixedBaseAdapter;
import com.ss.android.ugc.aweme.services.composer.flow.result.ECCommentModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0QKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC672920QKx {
    void LIZ(int i, int i2);

    boolean LIZIZ(MyMediaModel myMediaModel);

    boolean LIZJ(MyMediaModel myMediaModel);

    View LIZLLL();

    View LJ();

    void LJFF(int i);

    View LJI();

    CutSameVideoImageExtraData LJII();

    void LJIIIIZZ(ViewStub viewStub, Function0<Boolean> function0, Function0<Unit> function02, Function2<? super View, ? super Intent, Unit> function2, Function0<Unit> function03);

    void LJIIIZ(MyMediaModel myMediaModel);

    void LJIIJ(boolean z);

    void LJIIJJI(MyMediaModel myMediaModel);

    List<MyMediaModel> LJIIL();

    int LJIILIIL(MyMediaModel myMediaModel, boolean z);

    InterfaceC673550QNi LJIILJJIL();

    DuxCheckBox LJIILL();

    View LJIILLIIL();

    List<MyMediaModel> LJIIZILJ();

    VideoImageMixedBaseAdapter LJIJ();

    void LJIJI(VideoImageMixedConfig videoImageMixedConfig);

    void LJIJJ(boolean z);

    View LJIJJLI(int i);

    void LJIL();

    void LJJ(Context context, LifecycleOwner lifecycleOwner, Function0 function0);

    void LJJI(ECCommentModel eCCommentModel);

    CheckBox getCheckBoxOrigin();

    View getSureTextView();

    void setVisibility(int i);
}

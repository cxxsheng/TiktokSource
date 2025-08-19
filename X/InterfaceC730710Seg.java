package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Seg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC730710Seg extends InterfaceC383470Ety {
    void Aq0(View view, float f, float f2, float f3);

    void At(Effect effect, String str, StickerMobParams stickerMobParams, String str2);

    LiveData<String> B3();

    void B71();

    MutableLiveData<Pair<TextStickerV2, Boolean>> BT0();

    void Ba1();

    void ER(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2);

    void Ed(BaseSticker baseSticker);

    void Gl0(boolean z);

    boolean IT();

    boolean LJJIJLIJ();

    void LLZILL();

    boolean M60();

    C731040SfD OA();

    void QK();

    void TP(C737260SpF c737260SpF);

    boolean Ua();

    void ZS0(boolean z);

    void a2();

    void aW0();

    void bO(String str);

    void bp0(boolean z);

    LiveData<Function0<InterfaceC733950Sju>> ce();

    boolean f10(String str);

    void fb0(float f, float f2, float f3, View view, int i, boolean z);

    void hc1();

    InterfaceC737140Sp3 hf0();

    void i90(Context context, CustomSticker customSticker, String str, StickerMobParams stickerMobParams, String str2);

    void init();

    void k61(int i);

    boolean mx();

    MutableLiveData<Boolean> n51();

    void nK();

    boolean ne();

    void oQ(List<String> list);

    boolean oa1();

    void qi1();

    void qr0(boolean z);

    void xW0(C737920SqJ c737920SqJ);
}

package X;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.sticker.text.NewRecordTextStickerInputLayout;
import com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0SBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC721330SBc {
    void LIZ(AppCompatActivity appCompatActivity, C744080T0p c744080T0p, FragmentManager fragmentManager);

    void LIZIZ(BaseShortVideoContext baseShortVideoContext, int i, int i2, boolean z, String str, int i3, Function1<? super String, Unit> function1);

    EffectTextMgr LIZJ();

    void LIZLLL(AppCompatActivity appCompatActivity, C744080T0p c744080T0p);

    NewRecordTextStickerInputLayout LJ(int i, Context context);

    void LJFF(BaseShortVideoContext baseShortVideoContext, int i, int i2, boolean z, Function1<? super String, Unit> function1);

    void LJI(Function1 function1, boolean z);

    void init();
}

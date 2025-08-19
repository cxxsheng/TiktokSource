package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.tools.sticker.ab.StickerHelpBoxBtnOpt;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.Pair;

/* renamed from: X.0SYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727340SYf<T> implements C08VT {
    public static final C727340SYf<T> a = new C727340SYf<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Pair pair = (Pair) obj;
        C727480SYt c727480SYt = C727480SYt.LIZ;
        C727480SYt.LIZJ = ((C731310Sfe) pair.getSecond()).LIZLLL;
        if (!StickerHelpBoxBtnOpt.LIZ()) {
            BaseSticker.I = TypedValue.applyDimension(1, BaseSticker.H, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) / ((C731310Sfe) pair.getSecond()).LIZLLL;
            BaseSticker.f14093J = TypedValue.applyDimension(1, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) / ((C731310Sfe) pair.getSecond()).LIZLLL;
        }
    }
}

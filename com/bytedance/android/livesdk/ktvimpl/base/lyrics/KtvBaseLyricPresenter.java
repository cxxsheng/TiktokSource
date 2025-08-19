package com.bytedance.android.livesdk.ktvimpl.base.lyrics;

import X.C0PWP;
import X.C0PYH;
import X.C0PYK;
import X.C0PYL;
import X.C0PYO;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public abstract class KtvBaseLyricPresenter {
    public C0PYO a;

    public KtvBaseLyricPresenter(C0PYO lyricView) {
        Intrinsics.checkNotNullParameter(lyricView, "lyricView");
        this.a = lyricView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ KtvBaseLyricPresenter(KtvSingAndListenerLyricViewV2 ktvSingAndListenerLyricViewV2) {
        this((C0PYO) ktvSingAndListenerLyricViewV2);
        KtvContext.L1.getClass();
        C0PWP.LJI();
    }

    public void LIZ(C0PYK lyricsChangeEvent) {
        View view;
        Intrinsics.checkNotNullParameter(lyricsChangeEvent, "lyricsChangeEvent");
        if (lyricsChangeEvent instanceof C0PYL) {
            this.a.getDisplayConfig().LJIILIIL = ((C0PYL) lyricsChangeEvent).LIZJ;
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS540S0200000_15(this, lyricsChangeEvent, 46));
        } else {
            if (!(lyricsChangeEvent instanceof C0PYH)) {
                return;
            }
            Object obj = this.a;
            if (!(obj instanceof View) || (view = (View) obj) == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
    }
}

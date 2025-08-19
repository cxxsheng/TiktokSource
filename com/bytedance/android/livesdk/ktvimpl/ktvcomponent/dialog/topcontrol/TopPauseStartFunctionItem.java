package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.topcontrol;

import X.C05F3;
import X.C0PVZ;
import X.C0PWA;
import X.C0PWB;
import X.C649230PRu;
import X.InterfaceC649360PSh;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class TopPauseStartFunctionItem {
    public final LifecycleOwner LIZ;
    public final InterfaceC649360PSh LIZIZ;
    public final C649230PRu LIZJ;
    public final String LIZLLL;
    public ImageView LJ;

    public final void LIZ() {
        C0PVZ curState;
        InterfaceC649360PSh interfaceC649360PSh = this.LIZIZ;
        C0PVZ curState2 = null;
        if (interfaceC649360PSh != null) {
            curState = interfaceC649360PSh.getCurState();
        } else {
            curState = null;
        }
        boolean z = curState instanceof C0PWA;
        InterfaceC649360PSh interfaceC649360PSh2 = this.LIZIZ;
        if (interfaceC649360PSh2 != null) {
            curState2 = interfaceC649360PSh2.getCurState();
        }
        boolean z2 = curState2 instanceof C0PWB;
        if (!z && !z2) {
            ImageView imageView = this.LJ;
            if (imageView != null) {
                imageView.setAlpha(0.5f);
            }
            ImageView imageView2 = this.LJ;
            if (imageView2 != null) {
                imageView2.setEnabled(false);
            }
            ImageView imageView3 = this.LJ;
            if (imageView3 != null) {
                imageView3.setTag(Boolean.FALSE);
                return;
            }
            return;
        }
        ImageView imageView4 = this.LJ;
        if (imageView4 != null) {
            imageView4.setAlpha(1.0f);
        }
        ImageView imageView5 = this.LJ;
        if (imageView5 != null) {
            imageView5.setEnabled(true);
        }
        ImageView imageView6 = this.LJ;
        if (imageView6 != null) {
            imageView6.setTag(Boolean.TRUE);
        }
        ImageView imageView7 = this.LJ;
        if (imageView7 != null) {
            UtilityKotlinExtentionsKt.LJI(imageView7);
        }
        if (z2) {
            ImageView imageView8 = this.LJ;
            if (imageView8 != null) {
                imageView8.setBackgroundResource(this.LIZJ.LIZIZ);
            }
        } else {
            ImageView imageView9 = this.LJ;
            if (imageView9 != null) {
                imageView9.setBackgroundResource(this.LIZJ.LIZ);
            }
        }
        ImageView imageView10 = this.LJ;
        if (imageView10 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView10, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 544)));
    }

    public TopPauseStartFunctionItem(LifecycleOwner lifecycleOwner, InterfaceC649360PSh interfaceC649360PSh, C649230PRu iconRes, String requestPage) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(iconRes, "iconRes");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = interfaceC649360PSh;
        this.LIZJ = iconRes;
        this.LIZLLL = requestPage;
    }
}

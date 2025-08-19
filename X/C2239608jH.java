package X;

import Y.ACListenerS42S0100000_4;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import kotlin.jvm.internal.ALambdaS888S0100000_4;

/* renamed from: X.08jH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2239608jH extends AbstractC2239808jJ {
    public BubblePopupWindow a;
    public boolean b = true;

    @Override // X.AbstractC2239808jJ, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.AbstractC2239808jJ
    public final void U() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(V(), new ACListenerS42S0100000_4(this, 220));
    }

    @Override // X.AbstractC2239808jJ
    public final void onPause() {
        BubblePopupWindow bubblePopupWindow = this.a;
        if (bubblePopupWindow != null) {
            bubblePopupWindow.LJ();
        }
        this.a = null;
    }

    public final CheckableImageView V() {
        return (CheckableImageView) getQuery().find(R.id.mrv).view();
    }

    @Override // X.AbstractC2239808jJ
    public final void T() {
        ((C2239508jG) getQContext().vmOfActivity(C2239508jG.class)).b.observe(getQContext().lifecycleOwner(), new C1169204b1(new ALambdaS888S0100000_4(this, 174)));
        ((C1355705Ce) getQContext().vmOfActivity(C1355705Ce.class)).b.observe(getQContext().lifecycleOwner(), new C1169204b1(new ALambdaS888S0100000_4(this, 175)));
    }
}

package X;

import Y.ATListenerS653S0100000_49;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Emo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295751Emo {
    public final Context LIZ;
    public final ViewGroup LIZIZ;
    public final View LIZJ;

    public final void LIZIZ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZJ.clearAnimation();
        this.LIZJ.setVisibility(8);
        callback.invoke();
    }

    public final void LIZ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZJ.setVisibility(0);
        if (this.LIZJ.getAnimation() == null) {
            this.LIZJ.startAnimation(AnimationUtils.loadAnimation(this.LIZ, R.anim.detail_base_start_recode_scale));
        }
        callback.invoke();
    }

    public C2295751Emo(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.LIZ = context;
        this.LIZIZ = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.yy_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new ATListenerS653S0100000_49(this, 17));
    }
}

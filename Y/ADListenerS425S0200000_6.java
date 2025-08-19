package Y;

import X.C0C79;
import X.C0C7D;
import X.C1621630sBy;
import X.C269880Ab9;
import X.C297850BfA;
import android.animation.AnimatorSet;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ToolbarVideoInteractBehavior;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.KSongOrderSongDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ADListenerS425S0200000_6 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$2(ADListenerS425S0200000_6 aDListenerS425S0200000_6, DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener = ((C297850BfA) aDListenerS425S0200000_6.l0).LJIIIIZZ;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        Animation animation = ((LiveDialog) aDListenerS425S0200000_6.l1).mLoadingAnimation;
        if (animation != null && !animation.hasEnded()) {
            ((LiveDialog) aDListenerS425S0200000_6.l1).mLoadingAnimation.cancel();
        }
    }

    public static final void onDismiss$0(ADListenerS425S0200000_6 aDListenerS425S0200000_6, DialogInterface dialogInterface) {
        ToolbarVideoInteractBehavior toolbarVideoInteractBehavior = (ToolbarVideoInteractBehavior) aDListenerS425S0200000_6.l0;
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a6dc);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        toolbarVideoInteractBehavior.LJIIIZ(strLJJIII);
        View view = ((ToolbarVideoInteractBehavior) aDListenerS425S0200000_6.l0).b;
        boolean z = false;
        if (view != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(AnimatorUtilsKt.scaleAnimatorOf(view, 0.1f).setDuration(500L), AnimatorUtilsKt.scaleAnimatorOf(view, 1.0f).setDuration(500L));
            animatorSet.start();
        }
        ScopeManager scopeManager = ScopeManager.LIZ;
        BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
        scopeManager.getClass();
        C0C79 c0c79 = (C0C79) ScopeManager.LJFF(companion, C0C79.class);
        if (c0c79 != null && c0c79.isOpen()) {
            z = true;
        }
        if (z) {
            C0C7D c0c7d = (C0C7D) ScopeManager.LJFF(companion, C0C7D.class);
            if (c0c7d != null) {
                c0c7d.markPopupShown(19);
                return;
            }
            return;
        }
        ((IMiddlewareBroadcastService) aDListenerS425S0200000_6.l1).markPopupShown(19);
    }

    public static final void onDismiss$1(ADListenerS425S0200000_6 aDListenerS425S0200000_6, DialogInterface dialog) {
        Fragment fragmentFindFragmentByTag;
        View view;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KSongOrderSongDialog dismiss");
        sb.append(", invoke class :");
        sb.append(ADListenerS425S0200000_6.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        if (((Boolean) ((KtvComponentUIWidget) aDListenerS425S0200000_6.l0).r.getValue()).booleanValue() && (fragmentFindFragmentByTag = ((KSongOrderSongDialog) aDListenerS425S0200000_6.l1).requireActivity().getSupportFragmentManager().findFragmentByTag("KSongOrderSongDialog")) != null && (view = fragmentFindFragmentByTag.getView()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nzj)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    public ADListenerS425S0200000_6(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}

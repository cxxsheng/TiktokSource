package Y;

import X.AbstractActivityC2192071Ajy;
import X.C0S1H;
import X.C1362130lRQ;
import X.C1AM7;
import X.C2192411AkW;
import X.C2192911AlK;
import X.C2193501AmH;
import X.C2194581Ao1;
import android.content.DialogInterface;
import androidx.lifecycle.Lifecycle;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.MusicLunaActivity;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog;
import com.ss.android.ugc.aweme.dsp.luna.DirectlyGuideState;
import com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDPlayQueueDialog;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDQueueDialogContainer;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.miniluna.playpage.MDLunaMainPlayerFragment;
import com.ss.android.ugc.aweme.player.player.PageContext;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ADListenerS725S0100000_46 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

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
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$0(ADListenerS725S0100000_46 aDListenerS725S0100000_46, DialogInterface dialogInterface) {
        ((AbstractActivityC2192071Ajy) aDListenerS725S0100000_46.l0).finish();
    }

    public static final void onDismiss$3(ADListenerS725S0100000_46 aDListenerS725S0100000_46, DialogInterface dialogInterface) {
        ((MusicLunaActivity) aDListenerS725S0100000_46.l0).finish();
    }

    public ADListenerS725S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$2(ADListenerS725S0100000_46 aDListenerS725S0100000_46, DialogInterface dialogInterface) {
        MDQueueDialogContainer mDQueueDialogContainer = ((MDPlayQueueDialog) aDListenerS725S0100000_46.l0).mRootView;
        if (mDQueueDialogContainer != null) {
            mDQueueDialogContainer.b = null;
        }
    }

    public static final void onDismiss$5(ADListenerS725S0100000_46 aDListenerS725S0100000_46, DialogInterface dialogInterface) {
        C1AM7 c1am7 = (C1AM7) aDListenerS725S0100000_46.l0;
        c1am7.LJIIJ = true;
        C0S1H c0s1h = c1am7.LIZ;
        if (c0s1h != null) {
            Intrinsics.checkNotNull(c0s1h);
            c0s1h.LJLIIIL(c1am7.LIZLLL);
        }
        QmiHandler.removeCallbacksAndMessages2(c1am7.LJIIL, null);
    }

    public static final void onDismiss$4(ADListenerS725S0100000_46 aDListenerS725S0100000_46, DialogInterface dialogInterface) {
        IPlayable lunaOriginData;
        DiversionEntranceParam diversionEntranceParam;
        if (C2192411AkW.LIZ()) {
            C2192911AlK c2192911AlK = ((MDLunaMainPlayerFragment) aDListenerS725S0100000_46.l0).W;
            C2194581Ao1 current = null;
            if (c2192911AlK != null) {
                current = c2192911AlK.getCurrent();
            }
            if (current instanceof MDLunaDataSource) {
                MDLunaDataSource mDLunaDataSource = (MDLunaDataSource) current;
                boolean z = true;
                if (mDLunaDataSource != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null && C2193501AmH.LIZJ(lunaOriginData)) {
                    MDLunaMainPlayerFragment mDLunaMainPlayerFragment = (MDLunaMainPlayerFragment) aDListenerS725S0100000_46.l0;
                    PageContext pageContext = mDLunaMainPlayerFragment.e;
                    if (pageContext == null || (diversionEntranceParam = pageContext.e) == null || !diversionEntranceParam.LIZ()) {
                        z = false;
                    }
                    mDLunaMainPlayerFragment.IV(z);
                }
            }
        }
        ((MDLunaMainPlayerFragment) aDListenerS725S0100000_46.l0).VV();
    }

    public static final void onDismiss$1(ADListenerS725S0100000_46 aDListenerS725S0100000_46, DialogInterface dialogInterface) {
        Function0<Unit> onDestroyAction;
        if (((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getConfirmTypes().contains(((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getClickType()) && ((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getDirectlyGuideState() == DirectlyGuideState.DISABLE_AND_CHECKED) {
            ((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).setDirectlyGuideState(DirectlyGuideState.ENABLE);
        }
        if (((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getDirectlyGuideState() != DirectlyGuideState.UNUSED) {
            Lazy lazy = MusicKVUtils.LIZ;
            MusicKVUtils.LJI(Integer.valueOf(((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getDirectlyGuideState().ordinal()), "guide_use_luna_dialog_v2_directly_guide");
        }
        if (Intrinsics.areEqual(((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getClickType(), "blank")) {
            BaseGuideUseLunaNewStyleDialog baseGuideUseLunaNewStyleDialog = (BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0;
            baseGuideUseLunaNewStyleDialog.handleLogTrackLunaGuideDialogClick(baseGuideUseLunaNewStyleDialog.getConfig().LJIIIZ, ((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getClickType());
        }
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadUtils.LJIIZILJ(((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getBackgroundListener());
        MusicLoggerUtil.LJJIJLIJ(((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getConfig().LJIIIZ, ((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getConfig().LJIJJ, ((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getClickType(), null);
        Function1<String, Unit> function1 = ((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getConfig().LJII;
        if (function1 != null) {
            function1.invoke(((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getClickType());
        }
        C1362130lRQ c1362130lRQ = DirectlyGuideState.Companion;
        Boolean bool = Boolean.FALSE;
        c1362130lRQ.getClass();
        DirectlyGuideState.hasShownDirectlyGuideRadioButton = bool;
        LunaDownloadButton mDownloadButton = ((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getMDownloadButton();
        if (mDownloadButton != null && (onDestroyAction = mDownloadButton.getOnDestroyAction()) != null) {
            onDestroyAction.invoke();
        }
        ((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        ((BaseGuideUseLunaNewStyleDialog) aDListenerS725S0100000_46.l0).onDismiss();
    }
}

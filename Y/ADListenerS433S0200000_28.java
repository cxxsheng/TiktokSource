package Y;

import X.C1301240jrD;
import X.C1315920kEt;
import X.C1338230kos;
import X.C1348760l5r;
import X.InterfaceC1301220jrB;
import android.app.Activity;
import android.content.DialogInterface;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.NewUpdatedTeenGuideDialogV2;
import com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.main.uiApiImpl.HomePageUIFrameServiceImpl;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractStickerViewNew;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes22.dex */
public class ADListenerS433S0200000_28 implements DialogInterface.OnDismissListener {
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

    public static final void onDismiss$0(ADListenerS433S0200000_28 aDListenerS433S0200000_28, DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) aDListenerS433S0200000_28.l0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss((NewUpdatedTeenGuideDialogV2) aDListenerS433S0200000_28.l1);
        }
        C1315920kEt.LIZ.getClass();
        C1315920kEt.LIZJ = null;
    }

    public static final void onDismiss$1(ADListenerS433S0200000_28 aDListenerS433S0200000_28, DialogInterface dialogInterface) {
        HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).setTitleTabVisibility(true, "FlashMobDetailDefaultPresenter");
        ((Ref.ObjectRef) aDListenerS433S0200000_28.l0).element = null;
        CompositeDisposable disposes = ((AbsFlashMobDetailBottomSheet) aDListenerS433S0200000_28.l1).getDisposes();
        if (disposes != null) {
            disposes.dispose();
        }
    }

    public static final void onDismiss$2(ADListenerS433S0200000_28 aDListenerS433S0200000_28, DialogInterface dialogInterface) {
        ListenAwemeFragmentVM listenAwemeFragmentVM;
        MutableLiveData<AudioPlayMode> mutableLiveData;
        ListenAwemeNewPlayer listenAwemeNewPlayer = (ListenAwemeNewPlayer) aDListenerS433S0200000_28.l0;
        if (listenAwemeNewPlayer != null && (listenAwemeFragmentVM = listenAwemeNewPlayer.LJII) != null && (mutableLiveData = listenAwemeFragmentVM.r) != null) {
            mutableLiveData.removeObserver(new C1348760l5r((Function1) aDListenerS433S0200000_28.l1));
        }
    }

    public static final void onDismiss$5(ADListenerS433S0200000_28 aDListenerS433S0200000_28, DialogInterface dialogInterface) {
        HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).setTitleTabVisibility(true, "XOpenFlashMobPanelMethod");
        ((C1338230kos) aDListenerS433S0200000_28.l0).c = null;
        CompositeDisposable disposes = ((AbsFlashMobDetailBottomSheet) aDListenerS433S0200000_28.l1).getDisposes();
        if (disposes != null) {
            disposes.dispose();
        }
    }

    public static final void onDismiss$3(ADListenerS433S0200000_28 aDListenerS433S0200000_28, DialogInterface dialogInterface) {
        Activity activity = (Activity) ((WeakReference) aDListenerS433S0200000_28.l0).get();
        if (activity != null) {
            activity.finish();
        }
        Iterator<InterfaceC1301220jrB> it = ((C1301240jrD) aDListenerS433S0200000_28.l1).LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onDismiss();
        }
        ((C1301240jrD) aDListenerS433S0200000_28.l1).LIZ = null;
    }

    public static final void onDismiss$4(ADListenerS433S0200000_28 aDListenerS433S0200000_28, DialogInterface dialogInterface) {
        InteractStickerParams interactStickerParams = ((AbsFlashMobDetailBottomSheet) aDListenerS433S0200000_28.l0).getInteractStickerParams();
        if (interactStickerParams == null || !interactStickerParams.LJIIL) {
            HomePageUIFrameServiceImpl.createHomePageUIFrameServicebyMonsterPlugin(false).setTitleTabVisibility(true, "FlashMobInteractStickerViewNew");
        }
        ((FlashMobInteractStickerViewNew) aDListenerS433S0200000_28.l1).getClass();
    }

    public ADListenerS433S0200000_28(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}

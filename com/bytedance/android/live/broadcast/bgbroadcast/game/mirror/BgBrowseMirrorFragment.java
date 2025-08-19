package com.bytedance.android.live.broadcast.bgbroadcast.game.mirror;

import X.AbstractBinderC1450780nkP;
import X.C04YA;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C2359291HGy;
import X.C301360Bkp;
import X.C301380Bkr;
import X.C301570BlA;
import X.InterfaceC301470Bl0;
import X.InterfaceC819210Vy8;
import X.InterfaceC918970Zue;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.IMirrorState;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateBrowse;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateBrowseRequest;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateError;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateErrorBrowse;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateErrorNetwork;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateErrorNetworkBrowse;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateMirroring;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.view.StateRequest;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.StopMirrorDialog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class BgBrowseMirrorFragment extends C04YA implements InterfaceC819210Vy8, InterfaceC301470Bl0 {
    public static final /* synthetic */ int l = 0;
    public IMirrorState e;
    public Disposable f;
    public long h;
    public Map<Integer, View> c = new LinkedHashMap();
    public final ArrayList<IMirrorState> d = new ArrayList<>();
    public int g = -1;
    public final TokenCert j = TokenCert.Companion.with("bpea-live_anchor_preview_camera_and_audio_permission");
    public final Lazy k = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS837S0100000_6(this, 18));

    @Override // X.InterfaceC819210Vy8
    public final Bundle Fn(Bundle bundle) {
        return null;
    }

    @Override // X.InterfaceC301470Bl0
    public final void IF(AbstractBinderC1450780nkP abstractBinderC1450780nkP) {
    }

    @Override // X.InterfaceC819210Vy8
    public final void finish() {
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/bgbroadcast/game/mirror/BgBrowseMirrorFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BgBrowseMirrorFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        Iterator<IMirrorState> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.InterfaceC819210Vy8
    public final boolean onBackPressed() {
        IBroadcastService iBroadcastService;
        IBroadcastService iBroadcastService2;
        hg(true);
        if (C301360Bkp.LIZ.getValue().booleanValue()) {
            if (LiveFlavorUtils.isDouyin && (iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
                iBroadcastService2.stopPoll("new");
            }
        } else if (LiveFlavorUtils.isDouyinOnly && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
            iBroadcastService.stopPoll("old");
            return true;
        }
        return true;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        IBroadcastService iBroadcastService;
        IBroadcastService iBroadcastService2;
        super.onDestroyView();
        if (C301360Bkp.LIZ.getValue().booleanValue()) {
            if (LiveFlavorUtils.isDouyin && (iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
                iBroadcastService2.stopPoll("new");
            }
        } else if (LiveFlavorUtils.isDouyinOnly && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
            iBroadcastService.stopPoll("old");
        }
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        ((LinkedHashMap) this.c).clear();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void onMirrorEvent(C301380Bkr c301380Bkr) {
        boolean z;
        switch (c301380Bkr.LIZ) {
            case 1:
                uV(2);
                String.valueOf(SystemClock.elapsedRealtime() - this.h);
                break;
            case 2:
                uV(3);
                String.valueOf(SystemClock.elapsedRealtime() - this.h);
                break;
            case 3:
                uV(5);
                break;
            case 4:
                uV(5);
                break;
            case 5:
                Bundle bundle = c301380Bkr.LIZIZ;
                if (bundle != null) {
                    z = bundle.getBoolean("by_user");
                } else {
                    z = false;
                }
                hg(z);
                break;
            case 6:
                uV(4);
                break;
            case 7:
                uV(5);
                break;
            case 8:
                uV(6);
                break;
            case 9:
                uV(7);
                break;
            case 10:
                uV(8);
                break;
        }
    }

    public final void uV(int i) {
        this.g = i;
        ArrayList<IMirrorState> arrayList = this.d;
        ArrayList arrayList2 = new ArrayList();
        Iterator<IMirrorState> it = arrayList.iterator();
        while (it.hasNext()) {
            IMirrorState next = it.next();
            if (next.getType() != i) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((IMirrorState) it2.next()).hide();
        }
        ArrayList<IMirrorState> arrayList3 = this.d;
        ArrayList arrayList4 = new ArrayList();
        Iterator<IMirrorState> it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            IMirrorState next2 = it3.next();
            if (next2.getType() == i) {
                arrayList4.add(next2);
            }
        }
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            IMirrorState iMirrorState = (IMirrorState) it4.next();
            iMirrorState.show();
            this.e = iMirrorState;
        }
    }

    public final void hg(boolean z) {
        IBroadcastService iBroadcastService;
        String str;
        IBroadcastService iBroadcastService2;
        if (this.g == 2 && z) {
            StopMirrorDialog.Builder builder = new StopMirrorDialog.Builder(getContext(), 2);
            builder.setLayouId(R.layout.__res_0x7f0d3a2b);
            builder.setContentGravity(17);
            builder.setContent(C1621630sBy.LJJIII(R.string.__res_0x7f11b38c));
            builder.setCanceledOnTouchOutside(false);
            builder.setLeftButtonStyle(R.style.__res_0x7f120c12);
            builder.setLeftButton(C1621630sBy.LJJIII(R.string.__res_0x7f11b38d), new DialogInterface.OnClickListener() { // from class: X.0Bks
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            builder.setRightButton(C1621630sBy.LJJIII(R.string.__res_0x7f11b38e), new ACListenerS535S0100000_6(this, 4));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.create());
            C2359291HGy.LIZLLL().sendLog("livesdk_wireless_cast_screen_end_confirm_show");
            return;
        }
        if (C301360Bkp.LIZ.getValue().booleanValue()) {
            if (LiveFlavorUtils.isDouyin && (iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
                iBroadcastService2.stopBrowseMirror();
            }
        } else if (LiveFlavorUtils.isDouyinOnly && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
            iBroadcastService.stopWirelessMirror("old");
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        switch (this.g) {
            case 1:
                str = "loading";
                break;
            case 2:
                str = "cast_success";
                break;
            case 3:
                str = "cast_fail";
                break;
            case 4:
                str = "cast_fail_different_network";
                break;
            case 5:
                str = "browse_request";
                break;
            case 6:
                str = "browse";
                break;
            case 7:
                str = "browse_fail";
                break;
            case 8:
                str = "browse_fail_different_network";
                break;
            default:
                str = "";
                break;
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_wireless_cast_screen_page_close", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_page", str)), new Object[0]);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        IBroadcastService iBroadcastService;
        IBroadcastService iBroadcastService2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d.add(new StateRequest(this, view));
        this.d.add(new StateMirroring(this, view));
        this.d.add(new StateError(view));
        this.d.add(new StateErrorNetwork(view));
        this.d.add(new StateBrowse(view));
        this.d.add(new StateBrowseRequest(view));
        this.d.add(new StateErrorBrowse(view));
        this.d.add(new StateErrorNetworkBrowse(view));
        this.f = ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C301380Bkr.class).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 12), 4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.rcv), new ACListenerS43S0100000_6(this, 30));
        float screenWidth = UIUtils.getScreenWidth(getContext()) / UIUtils.getScreenHeight(getContext());
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && iUserService.user() != null && iUserService.user().getCurrentUser() != null) {
            ImageModel avatarMedium = iUserService.user().getCurrentUser().getAvatarMedium();
            if (avatarMedium == null) {
                String avatarUrl = iUserService.user().getCurrentUser().getAvatarUrl();
                if (!TextUtils.isEmpty(avatarUrl)) {
                    ArrayList arrayList = new ArrayList();
                    Intrinsics.checkNotNull(avatarUrl);
                    arrayList.add(avatarUrl);
                    avatarMedium = new ImageModel(null, arrayList);
                }
            }
            ImageLoader.LJIIIZ((HSImageView) _$_findCachedViewById(R.id.rcs), avatarMedium, new LiveBlurProcessor(5, screenWidth, null));
        }
        this.h = SystemClock.elapsedRealtime();
        if (C301360Bkp.LIZ.getValue().booleanValue()) {
            if (LiveFlavorUtils.isDouyin && (iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
                iBroadcastService2.tryInitBrowseCastService((C301570BlA) this.k.getValue());
            }
        } else if (LiveFlavorUtils.isDouyinOnly && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
            iBroadcastService.tryInitCastService(null, (C301570BlA) this.k.getValue());
        }
        uV(5);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3837, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        if (C301360Bkp.LIZ.getValue().booleanValue()) {
            if (LiveFlavorUtils.isDouyin) {
                ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).onActivityResult(i, i2, intent, "browse");
            }
        } else if (LiveFlavorUtils.isDouyinOnly) {
            ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).onActivityResult(i, i2, intent, "old");
        }
        super.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }
}

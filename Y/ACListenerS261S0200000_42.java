package Y;

import X.C0HDD;
import X.C0OY9;
import X.C0OYD;
import X.C15LU;
import X.C15LY;
import X.C20545615Kx;
import X.C20588415aZ;
import X.C20595515bi;
import X.C20596715bu;
import X.C20597215bz;
import X.C20796316Ji;
import X.C562240Lud;
import X.InterfaceC1902420zUr;
import X.InterfaceC19884712kM;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveRoomCouponListFragment;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback.basicpanel.CreatorFeedbackPanelViewHolder;
import com.ss.android.ugc.aweme.im.service.model.FansDiggInfoResponse;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.bottom.BottomAppointBtnPresenter;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog;
import com.ss.ugc.aweme.large_font_mode_impl.view.opt.LargeFontSettingsFragmentOpt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ACListenerS261S0200000_42 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onClick$5(ACListenerS261S0200000_42 aCListenerS261S0200000_42, DialogInterface dialogInterface, int i) {
        ((BaseQRCodeShareDialog) aCListenerS261S0200000_42.l0).lambda$gotoOtherApp$8((OnMicroShareEventListener) aCListenerS261S0200000_42.l1, dialogInterface, i);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS261S0200000_42(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l0 = obj2;
    }

    public static final void onClick$2(ACListenerS261S0200000_42 aCListenerS261S0200000_42, DialogInterface dialogInterface, int i) {
        ((BottomAppointBtnPresenter) aCListenerS261S0200000_42.l0).b0("click");
        C0HDD.LIZLLL((Context) aCListenerS261S0200000_42.l1);
    }

    public static final void onClick$3(ACListenerS261S0200000_42 aCListenerS261S0200000_42, DialogInterface dialogInterface, int i) {
        C15LY.LIZJ("location_inapp_serve_click", (C20545615Kx) aCListenerS261S0200000_42.l0, "later", null);
        dialogInterface.dismiss();
        C15LU c15lu = (C15LU) aCListenerS261S0200000_42.l1;
        if (c15lu != null) {
            c15lu.LIZ(BuildConfig.VERSION_CODE, "用户在打开定位服务的inapp弹窗中点击取消");
        }
    }

    public static final void onClick$4(ACListenerS261S0200000_42 aCListenerS261S0200000_42, DialogInterface dialogInterface, int i) {
        C15LY.LIZJ("location_inapp_permission_click", (C20545615Kx) aCListenerS261S0200000_42.l0, "later", null);
        dialogInterface.dismiss();
        C15LU c15lu = (C15LU) aCListenerS261S0200000_42.l1;
        if (c15lu != null) {
            c15lu.LIZ(10004, "在永久拒绝权限时，在弹起的inapp弹窗上，用户点击取消");
        }
    }

    public static final void onClick$1(ACListenerS261S0200000_42 aCListenerS261S0200000_42, DialogInterface dialogInterface, int i) {
        File file;
        C20588415aZ c20588415aZ = ((CreatorFeedbackPanelViewHolder) aCListenerS261S0200000_42.l0).LIZIZ().d;
        if (c20588415aZ != null && (file = c20588415aZ.LIZIZ.LJFF) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder = (CreatorFeedbackPanelViewHolder) aCListenerS261S0200000_42.l0;
        creatorFeedbackPanelViewHolder.LJJIIJZLJL = null;
        creatorFeedbackPanelViewHolder.LJIIJJI().getSeekBarAudioProgress().setProgress(0);
        ((CreatorFeedbackPanelViewHolder) aCListenerS261S0200000_42.l0).LJIILJJIL(5, (FansDiggInfoResponse) aCListenerS261S0200000_42.l1);
    }

    public static final void onClick$6(ACListenerS261S0200000_42 aCListenerS261S0200000_42, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "large_font_mode_settings_page");
        ((LargeFontSettingsFragmentOpt) aCListenerS261S0200000_42.l0).c.startElderModeActivity((FragmentActivity) aCListenerS261S0200000_42.l1, bundle);
        ((FragmentActivity) aCListenerS261S0200000_42.l1).finish();
    }

    public static final void onClick$7(ACListenerS261S0200000_42 aCListenerS261S0200000_42, DialogInterface dialogInterface, int i) {
        C20796316Ji c20796316Ji = (C20796316Ji) aCListenerS261S0200000_42.l0;
        Activity activity = (Activity) aCListenerS261S0200000_42.l1;
        c20796316Ji.getClass();
        Intent intent = new Intent();
        intent.setAction("android.settings.LOCATION_SOURCE_SETTINGS");
        if (intent.resolveActivityInfo(activity.getPackageManager(), 0) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        }
        C20796316Ji.LJII("confirm");
        c20796316Ji.u = 1;
    }

    public static final void onClick$0(ACListenerS261S0200000_42 aCListenerS261S0200000_42, DialogInterface dialogInterface, int i) {
        final boolean z;
        dialogInterface.dismiss();
        final C20595515bi viewModel = ((LiveRoomCouponListFragment) aCListenerS261S0200000_42.l1).getViewModel();
        final Context context = ((LiveRoomCouponListFragment) aCListenerS261S0200000_42.l1).getContext();
        C562240Lud c562240Lud = (C562240Lud) aCListenerS261S0200000_42.l0;
        viewModel.getClass();
        viewModel.u = new InterfaceC1902420zUr<C20597215bz>() { // from class: X.15bp
            @Override // X.InterfaceC1902420zUr
            public final void onError(Throwable th) {
                viewModel.bl1().postValue(null);
                C20595515bi c20595515bi = viewModel;
                c20595515bi.A = null;
                c20595515bi.Zk1().postValue(null);
                viewModel.u = null;
            }

            @Override // X.InterfaceC1902420zUr
            public final void onSuccess(C20597215bz c20597215bz) {
                C20595515bi c20595515bi = viewModel;
                if (c20595515bi.s == null) {
                    c20595515bi.s = new MutableLiveData<>();
                }
                c20595515bi.s.postValue(c20597215bz);
                viewModel.bl1().postValue(null);
                viewModel.cl1();
                viewModel.u = null;
            }
        };
        C20596715bu c20596715bu = viewModel.f4197t;
        InterfaceC1902420zUr<C20597215bz> interfaceC1902420zUr = viewModel.u;
        c20596715bu.getClass();
        c20596715bu.LIZIZ = new WeakReference<>(interfaceC1902420zUr);
        final C20596715bu c20596715bu2 = viewModel.f4197t;
        final String str = viewModel.x;
        final String str2 = c562240Lud.LJIIJ;
        final String str3 = c562240Lud.LJIILJJIL;
        final int i2 = c562240Lud.LJIILIIL;
        final String str4 = viewModel.I;
        if (c20596715bu2.LIZ == 1) {
            c20596715bu2.LIZ = 2;
            String str5 = C0OY9.LIZ;
            final String strLIZ = C0OY9.LIZ(C0OYD.LJIJJLI);
            C0OY9.LIZIZ(strLIZ, new InterfaceC19884712kM<C20597215bz>() { // from class: X.12kg
                @Override // X.InterfaceC19884712kM
                public final C21386718g2<C20597215bz> execute() {
                    FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                    filterNullArrayList.add(C19884912kO.LIZ("room_id", str));
                    filterNullArrayList.add(C19884912kO.LIZ("meta_id", str2));
                    filterNullArrayList.add(C19884912kO.LIZ("enter_from", str4));
                    return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LJFF(strLIZ, filterNullArrayList), C20597215bz.class), C19884412kJ.LIZ(filterNullArrayList), null);
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.15bm
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    InterfaceC1902420zUr<C20597215bz> interfaceC1902420zUr2;
                    C20596715bu c20596715bu3 = c20596715bu2;
                    String str6 = str;
                    String str7 = str2;
                    String str8 = str3;
                    int i3 = i2;
                    Context context2 = context;
                    C20597215bz c20597215bz = (C20597215bz) obj;
                    WeakReference<InterfaceC1902420zUr<C20597215bz>> weakReference = c20596715bu3.LIZIZ;
                    if (weakReference != null) {
                        interfaceC1902420zUr2 = weakReference.get();
                    } else {
                        interfaceC1902420zUr2 = null;
                    }
                    c20596715bu3.LIZ = 1;
                    if (c20597215bz.statusCode == 0) {
                        new ECEventV3(str6, str7, str8, i3) { // from class: X.15be
                            {
                                super("livesdk_present_coupon");
                                LIZLLL("room_id", str6);
                                LIZLLL("coupon_id", str7);
                                LIZLLL("shop_id", str8);
                                LIZLLL("self_shop", String.valueOf(i3));
                            }
                        }.LJII();
                        if (interfaceC1902420zUr2 != null) {
                            interfaceC1902420zUr2.onSuccess(c20597215bz);
                        }
                        c20596715bu3.LJ = c20597215bz.c;
                        return;
                    }
                    if (interfaceC1902420zUr2 != null) {
                        interfaceC1902420zUr2.onError(null);
                    }
                    if (context2 == null) {
                        return;
                    }
                    C0OP7.LJIILLIIL(context2, c20597215bz.statusMessage);
                }
            }, new AConsumerS287S0200000_42(context, c20596715bu2, 0));
            viewModel.al1().postValue(null);
            final String str6 = c562240Lud.LJIIJ;
            final String str7 = viewModel.x;
            final String str8 = viewModel.y;
            final int i3 = c562240Lud.LIZ;
            if (c562240Lud.LJIJ == 1) {
                z = true;
            } else {
                z = false;
            }
            new ECEventV3(str6, str7, str8, i3, z) { // from class: X.15bf
                {
                    super("livesdk_send_coupons");
                    LIZLLL("coupon_id", str6);
                    LIZLLL("anchor_id", str7);
                    LIZLLL("room_id", str8);
                    LIZIZ(i3, "coupon_type");
                    LIZIZ(z ? 1 : 0, "fans_coupon");
                }
            }.LJII();
            viewModel.F = SystemClock.elapsedRealtime();
        }
        if (((LiveRoomCouponListFragment) aCListenerS261S0200000_42.l1).isFromIm()) {
            ((LiveRoomCouponListFragment) aCListenerS261S0200000_42.l1).logSendCouponEvent((C562240Lud) aCListenerS261S0200000_42.l0);
        }
    }
}

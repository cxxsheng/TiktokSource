package X;

import Y.ACListenerS206S0000000_30;
import Y.ACListenerS30S1100000_3;
import Y.ACListenerS548S0100000_22;
import Y.ACListenerS554S0100000_30;
import Y.AObjectS167S0100000_30;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.LiveBroadcastBaseClientCopy;
import com.bytedance.android.live.broadcast.api.BroadcastUserApi;
import com.bytedance.android.live.broadcast.api.IBroadcastDialogManager;
import com.bytedance.android.live.broadcast.api.UpdateRoomInfoApi;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nmE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451910nmE implements InterfaceC1519505qQ, InterfaceC1480980oX7 {
    public final long a;
    public final String b;
    public final Context c;
    public final C0Q7I d;
    public RoomCenterDialog f;
    public RoomCenterDialog g;
    public BaseWebDialogFragment h;
    public HybridDialog i;
    public final Fragment j;
    public final CompositeDisposable e = new CompositeDisposable();
    public final ACListenerS548S0100000_22 k = new ACListenerS548S0100000_22(this, 0);

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onCustomEmojiPicked(String str, int i) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onCustomPanelPicked(String str, String str2, String str3) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onError(String str) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onVipEmojiTemplatePicked(Drawable drawable, String str) {
    }

    @Override // X.InterfaceC1480980oX7
    public final void onCanceled() {
        ((C1480900oWz) this.d).LIZIZ();
        this.e.dispose();
    }

    public final HashMap<String, String> LJFF() {
        HashMap<String, String> map = new HashMap<>();
        map.put("room_id", String.valueOf(this.a));
        map.put("anchor_id", String.valueOf(this.b));
        return map;
    }

    @Override // X.InterfaceC1519505qQ
    public final void destroy() {
        this.e.dispose();
        C0Q7I c0q7i = this.d;
        if (c0q7i != null) {
            ((C1480900oWz) c0q7i).LIZIZ();
        }
        LJ();
    }

    public final void LJ() {
        RoomCenterDialog roomCenterDialog = this.g;
        if (roomCenterDialog != null) {
            roomCenterDialog.dismiss();
        }
        RoomCenterDialog roomCenterDialog2 = this.f;
        if (roomCenterDialog2 != null) {
            roomCenterDialog2.dismiss();
        }
        if (!SettingKeyUtils.LIZJ()) {
            BaseWebDialogFragment baseWebDialogFragment = this.h;
            if (baseWebDialogFragment != null) {
                baseWebDialogFragment.dismiss();
                return;
            }
            return;
        }
        HybridDialog hybridDialog = this.i;
        if (hybridDialog == null) {
            return;
        }
        hybridDialog.dismiss();
    }

    public final void LIZJ(boolean z) {
        String str;
        HashMap<String, String> mapLJFF = LJFF();
        mapLJFF.put("room_id", "confirm");
        mapLJFF.put("anchor_id", "confirm");
        if (z) {
            str = "none";
        } else {
            str = "verify_failed";
        }
        mapLJFF.put("popup", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_room_cover_upload_click", mapLJFF, new Object[0]);
    }

    public final void LIZLLL(boolean z) {
        String str;
        HashMap<String, String> mapLJFF = LJFF();
        mapLJFF.put("room_id", "confirm");
        mapLJFF.put("anchor_id", "confirm");
        if (z) {
            str = "none";
        } else {
            str = "verify_failed";
        }
        mapLJFF.put("popup", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_room_cover_popup_show", mapLJFF, new Object[0]);
    }

    public final void LJI(Throwable th) {
        String string;
        if (th instanceof FileNotFoundException) {
            string = this.c.getString(R.string.__res_0x7f11aa34);
        } else if (th instanceof ApiServerException) {
            string = ((ApiServerException) th).getErrorMsg();
        } else {
            string = this.c.getString(R.string.__res_0x7f11b1c7);
        }
        ((C1480900oWz) this.d).LIZIZ();
        ToastUtil.centerToast(string);
    }

    @Override // X.InterfaceC1519505qQ
    public final void LIZ(C2537109qA c2537109qA) {
        if (this.g == null) {
            C1456850nuC c1456850nuC = new C1456850nuC(this.c, 2);
            c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3aa9;
            c1456850nuC.LJII(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086938));
            c1456850nuC.LIZ.LJIJJ = false;
            c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f11b1b5), new ACListenerS554S0100000_30(this, 22));
            c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f11b1b4), new ACListenerS206S0000000_30(9));
            c1456850nuC.LIZ.LJIL = R.style.__res_0x7f120c12;
            this.g = c1456850nuC.LIZ();
        }
        if (!this.g.isShowing()) {
            Spannable spannableLJII = C1596160rWt.LJII(c2537109qA.LJIJI(), c2537109qA.LJIJI().getDefaultPattern(), false);
            Spannable spannableLJII2 = C1596160rWt.LJII(c2537109qA.LJIILJJIL(), c2537109qA.LJIILJJIL().getDefaultPattern(), false);
            Spannable spannableLJII3 = C1596160rWt.LJII(c2537109qA.LJIILLIIL(), c2537109qA.LJIILLIIL().getDefaultPattern(), false);
            String strLJIJ = c2537109qA.LJIJ();
            this.g.updateTitle(spannableLJII);
            this.g.updateMessage(spannableLJII2);
            this.g.updateBottomTips(spannableLJII3, new ACListenerS30S1100000_3(this, strLJIJ, 1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.g);
            LIZLLL(true);
        }
    }

    public C1451910nmE(Fragment fragment, Room room) {
        this.c = fragment.getContext();
        this.a = room.getId();
        this.b = room.getOwnerUserIdString();
        this.j = fragment;
        this.d = ((ILiveSDKService) ServiceManager.getService(ILiveSDKService.class)).createImagePicker(fragment.getActivity(), fragment, "cover", 1, 1, 750, 750, this, null, null);
    }

    @Override // X.InterfaceC1519505qQ
    public final void LIZIZ(C1481430oXq c1481430oXq, LiveMode liveMode) {
        if (this.f == null) {
            C1456850nuC c1456850nuC = new C1456850nuC(this.c, 2);
            c1456850nuC.LIZ.LIZJ = R.layout.__res_0x7f0d3a9b;
            c1456850nuC.LJII(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086aa4));
            c1456850nuC.LIZ.LJIJJ = false;
            c1456850nuC.LIZLLL(C1621630sBy.LJJIII(R.string.__res_0x7f11b1b3), new ACListenerS554S0100000_30(this, 19));
            c1456850nuC.LJFF(C1621630sBy.LJJIII(R.string.__res_0x7f11b1b4), new ACListenerS206S0000000_30(8));
            c1456850nuC.LIZ.LJIL = R.style.__res_0x7f120c12;
            this.f = c1456850nuC.LIZ();
        }
        if (!this.f.isShowing()) {
            try {
                Text text = c1481430oXq.g;
                Spannable spannableLJII = C1596160rWt.LJII(text, text.getDefaultPattern(), false);
                Text text2 = c1481430oXq.j;
                Spannable spannableLJII2 = C1596160rWt.LJII(text2, text2.getDefaultPattern(), false);
                this.f.updateTitle(spannableLJII);
                this.f.updateMessage(spannableLJII2);
                if (liveMode == LiveMode.SCREEN_RECORD) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this.f, new DialogInterface.OnDismissListener() { // from class: X.0nmF
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            IBroadcastDialogManager iBroadcastDialogManager = (IBroadcastDialogManager) ServiceManager.getService(IBroadcastDialogManager.class);
                            if (iBroadcastDialogManager != null) {
                                iBroadcastDialogManager.promoteTasks();
                            }
                        }
                    });
                    IBroadcastDialogManager iBroadcastDialogManager = (IBroadcastDialogManager) ServiceManager.getService(IBroadcastDialogManager.class);
                    if (iBroadcastDialogManager != null) {
                        iBroadcastDialogManager.addToShow(1, this.j, new AObjectS167S0100000_30(this, 35));
                        return;
                    }
                    return;
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this.f, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.f);
                LIZLLL(false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.liv243", "sucovdibemp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1519505qQ
    public final void onActivityResult(int i, int i2, Intent intent) {
        ((C1480900oWz) this.d).LJIILJJIL(i, i2, intent);
    }

    @Override // X.InterfaceC1480980oX7
    public final void onPicked(final String str, String str2, IThemeShowArea iThemeShowArea, C0QAJ c0qaj, int i) throws Throwable {
        File file = new File(str);
        if (!file.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("avatar file don't exists in path");
            sb.append(str);
            LJI(new FileNotFoundException(StringBuilderCache.release(sb)));
        } else {
            MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
            multipartTypedOutput.addPart("file", new TypedFile("multipart/form-data", file));
            Lazy lazy = LiveBroadcastBaseClientCopy.LIZ;
            Single<C941030aUE<C945150aas>> singleUploadAvatar = ((BroadcastUserApi) LiveBroadcastBaseClientCopy.LIZ(BroadcastUserApi.class)).uploadAvatar(multipartTypedOutput);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            singleUploadAvatar.compose(new C945080aal()).subscribe(new SingleObserver<C941030aUE<C945150aas>>() { // from class: X.0ab0
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                    this.b.e.add(disposable);
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable th) throws JSONException {
                    this.b.LJI(th);
                    JSONObject jSONObject = new JSONObject();
                    BaseMonitor.LJIILJJIL(jSONObject, "error_code", ProfileManager.VERSION);
                    BaseMonitor.LJIILJJIL(jSONObject, "error_msg", th.toString());
                    C936910aNa.LJIIIIZZ("ttlive_upload_cover_all", 1, jSONObject);
                    C936910aNa.LJIIIIZZ("ttlive_upload_cover_error", 1, jSONObject);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C941030aUE<C945150aas> c941030aUE) throws JSONException {
                    C945150aas c945150aas = c941030aUE.data;
                    c945150aas.LIZJ = str;
                    final C1451910nmE c1451910nmE = this.b;
                    c1451910nmE.getClass();
                    C2359291HGy.LIZLLL().sendLog("livesdk_upload_cover_success", c1451910nmE.LJFF(), new Object[0]);
                    ((C1480900oWz) c1451910nmE.d).LIZIZ();
                    ToastUtil.centerToast(c1451910nmE.c.getString(R.string.__res_0x7f11a40c));
                    Lazy lazy2 = LiveBroadcastBaseClientCopy.LIZ;
                    Observable<C1906107Rw> observableUpdateRoomInfo = ((UpdateRoomInfoApi) LiveBroadcastBaseClientCopy.LIZ(UpdateRoomInfoApi.class)).updateRoomInfo(c1451910nmE.a, c945150aas.LIZ(), 0, 0, 0);
                    C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                    observableUpdateRoomInfo.compose(new C945080aal()).subscribe(new Observer<C1906107Rw>() { // from class: X.0ab1
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable th) {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable disposable) {
                            c1451910nmE.e.add(disposable);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // io.reactivex.Observer
                        public final void onNext(C1906107Rw c1906107Rw) {
                            C1906107Rw c1906107Rw2 = c1906107Rw;
                            C1451910nmE c1451910nmE2 = c1451910nmE;
                            c1451910nmE2.getClass();
                            if (c1906107Rw2 != null) {
                                try {
                                    if (((Boolean) c1906107Rw2.data).booleanValue()) {
                                        C2359291HGy.LIZLLL().sendLog("livesdk_cover_pass_audit", c1451910nmE2.LJFF(), new Object[0]);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.liv243", "ouroi", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }
                    });
                    C936910aNa.LJIIIIZZ("ttlive_upload_cover_all", 0, null);
                }
            });
        }
        LJ();
    }
}

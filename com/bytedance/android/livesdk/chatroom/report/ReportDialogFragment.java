package com.bytedance.android.livesdk.chatroom.report;

import X.C04YG;
import X.C0WW3;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C1624780sH3;
import X.C1624790sH4;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C21244117y8;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1256404p5;
import X.InterfaceC1774330wAG;
import X.InterfaceC918970Zue;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS119S0100000_32;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes27.dex */
public final class ReportDialogFragment extends DialogFragment implements SceneInterface {
    public static final C1624790sH4 Companion = new Object() { // from class: X.0sH4
    };
    public static final TokenCert cert = TokenCert.Companion.with("bpea-reportdialog_request_permission");
    public InterfaceC1256404p5 callback;
    public TextView cancelBtn;
    public ImageView checkBox;
    public boolean checked = true;
    public TextView confirmBtn;
    public TextView confirmHint;
    public LiveDoubleColorBallAnimationView loadingView;
    public View maskView;
    public ImageView previewImage;
    public ViewGroup previewRow;
    public EditText reasonEditor;
    public Disposable reportDisposable;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/report/ReportDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ReportDialogFragment";
    }

    private final boolean reportByScreenShot() {
        if (getScreenShotFile() != null) {
            return true;
        }
        return false;
    }

    private final Bitmap getScreenShotBitmap() {
        File screenShotFile = getScreenShotFile();
        if (screenShotFile == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(screenShotFile.getAbsolutePath());
    }

    public final File getScreenShotFile() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("extra_screen_shot_file")) != null) {
            File file = new File(string);
            if (file.exists()) {
                return file;
            }
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.reportDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.loadingView;
        if (liveDoubleColorBallAnimationView != null && liveDoubleColorBallAnimationView.getVisibility() == 0) {
            ToastUtil.centerToast("取消上传");
        }
        showLoading(false);
    }

    public final void updateCheckBoxImage() {
        int i;
        if (this.checked) {
            i = R.drawable.__res_0x7f086b51;
        } else {
            i = R.drawable.__res_0x7f086b52;
        }
        ImageView imageView = this.checkBox;
        if (imageView != null) {
            imageView.setImageDrawable(C1621630sBy.LJIIJJI(i));
        }
    }

    public final void setReportCallback(InterfaceC1256404p5 interfaceC1256404p5) {
        this.callback = interfaceC1256404p5;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(C1621630sBy.LIZJ(280.0f), C1621630sBy.LIZJ(200.0f));
        }
    }

    public final void showLoading(boolean z) {
        if (z) {
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.loadingView;
            if (liveDoubleColorBallAnimationView != null) {
                UtilityKotlinExtentionsKt.LJIL(liveDoubleColorBallAnimationView);
            }
            View view = this.maskView;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
                return;
            }
            return;
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = this.loadingView;
        if (liveDoubleColorBallAnimationView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(liveDoubleColorBallAnimationView2);
        }
        View view2 = this.maskView;
        if (view2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(view2);
    }

    public final void reportRoom(final List<? extends File> list) {
        String[] strArr;
        if (Build.VERSION.SDK_INT >= 33) {
            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
        } else {
            strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
        }
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        new C21244117y8(activityLIZ).LIZIZ(new InterfaceC1774330wAG() { // from class: X.0sH2
            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                this.LIZ.doReportRoom(list);
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                InterfaceC1256404p5 interfaceC1256404p5 = this.LIZ.callback;
                if (interfaceC1256404p5 != null) {
                    interfaceC1256404p5.LIZIZ("没有读写文件权限", false);
                }
            }
        }, null, cert, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final void doReportRoom(List<? extends File> list) {
        String ownerUserIdString;
        String string;
        Editable text;
        InterfaceC1162204Zt<Room> room;
        Room value;
        String string2;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        String str = GeckoXAdapter.INVALID_BUCKET_ID;
        if (roomContextLIZLLL == null || (room2 = roomContextLIZLLL.getRoom()) == null || (value2 = room2.getValue()) == null || (ownerUserIdString = value2.getOwnerUserIdString()) == null) {
            ownerUserIdString = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null && (string2 = Long.valueOf(value.getRoomId()).toString()) != null) {
            str = string2;
        }
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);
        builder.addFormDataPart("anchor_id", ownerUserIdString);
        builder.addFormDataPart("room_id", str);
        builder.addFormDataPart("reporter_uid", currentUserIdStr);
        builder.addFormDataPart("report_timestamp", strValueOf);
        builder.addFormDataPart("capture_live_streaming", String.valueOf(this.checked));
        EditText editText = this.reasonEditor;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        builder.addFormDataPart("report_reason", string);
        for (File file : list) {
            builder.addFormDataPart("files", file.getName(), RequestBody.create((MediaType) null, file));
        }
        showLoading(true);
        IReportRetrofitApi iReportRetrofitApi = (IReportRetrofitApi) LiveClient.get().getService(IReportRetrofitApi.class);
        MultipartBody multipartBodyBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(multipartBodyBuild, "build(...)");
        Observable<C1624780sH3> observableReportRoom = iReportRetrofitApi.reportRoom(multipartBodyBuild);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.reportDisposable = ((InterfaceC918970Zue) observableReportRoom.compose(new C945080aal()).as(C1634230sWI.LIZLLL(this))).LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 179), 117), new AConsumerS119S0100000_32((Function1) new ALambdaS886S0100000_2(this, 78), 117));
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setCancelable(false);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0sH1
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i != 4) {
                        return false;
                    }
                    if (keyEvent.getAction() == 1) {
                        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.a.loadingView;
                        if (liveDoubleColorBallAnimationView != null && liveDoubleColorBallAnimationView.getVisibility() == 0) {
                            Disposable disposable = this.a.reportDisposable;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            this.a.showLoading(false);
                            ToastUtil.centerToast("取消上传");
                        } else {
                            Dialog dialog2 = this.a.getDialog();
                            if (dialog2 != null) {
                                dialog2.cancel();
                            }
                        }
                    }
                    return true;
                }
            });
        }
        ImageView imageView = this.checkBox;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 582));
        }
        TextView textView = this.cancelBtn;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 583));
        }
        TextView textView2 = this.confirmBtn;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 584));
        }
    }

    @JvmStatic
    public static final ReportDialogFragment newInstance(String str, ArrayList<String> arrayList, InterfaceC1256404p5 interfaceC1256404p5) {
        Companion.getClass();
        ReportDialogFragment reportDialogFragment = new ReportDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("extra_screen_shot_file", str);
        bundle.putStringArrayList("extra_files", arrayList);
        reportDialogFragment.setArguments(bundle);
        reportDialogFragment.callback = interfaceC1256404p5;
        return reportDialogFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (bundle != null) {
            this.checked = bundle.getBoolean("state_checked");
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a87, viewGroup, false);
        this.confirmHint = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ewx);
        this.reasonEditor = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vhv);
        if (reportByScreenShot()) {
            this.checkBox = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.checkbox);
            updateCheckBoxImage();
            Bitmap screenShotBitmap = getScreenShotBitmap();
            if (screenShotBitmap != null) {
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v24);
                this.previewImage = imageView;
                if (imageView != null) {
                    imageView.setImageBitmap(screenShotBitmap);
                }
            }
        } else {
            TextView textView = this.confirmHint;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIL(textView);
            }
            ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ukm);
            this.previewRow = viewGroup2;
            if (viewGroup2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
            }
        }
        this.cancelBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.btn_cancel);
        this.confirmBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.be9);
        this.loadingView = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.loading_view);
        this.maskView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mask_view);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}

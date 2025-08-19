package com.bytedance.android.live.room.share.ui;

import X.C0WW3;
import X.C0XNL;
import X.C1261570ipE;
import X.C1295704vQ;
import X.C1427140n8H;
import X.C1456880nuF;
import X.C1621630sBy;
import X.C1873907Fm;
import X.C197309121o;
import X.C20675715oe;
import X.C21244117y8;
import X.C439950H6w;
import X.C818860VxZ;
import X.InterfaceC1450010njA;
import X.InterfaceC1774330wAG;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class LiveScreenShotShareDialog extends Dialog implements View.OnClickListener {
    public static final C1456880nuF Companion = new Object() { // from class: X.0nuF
    };
    public static final TokenCert LIVE_SCREENSHOT_SHARE_DIALOG_PERMISSION_CERT = TokenCert.Companion.with("bpea-livescreenshotsharedialog_request_permission");
    public CallContext callContext;
    public CompositeDisposable compositeDisposable;
    public String imageLocalPath;
    public boolean isScreenShoting;
    public final InterfaceC1450010njA listener;
    public int screenShotHeight;
    public int screenShotWidth;
    public int screenShotX;
    public int screenShotY;

    public void com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws FileNotFoundException {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    private final void initActionUIItems() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.ej);
        if (C439950H6w.LIZ(getContext(), "com.tencent.mobileqq")) {
            viewGroup.addView(getActionView(3));
            viewGroup.addView(getActionView(4));
        }
        if (C439950H6w.LIZ(getContext(), "com.tencent.mm")) {
            viewGroup.addView(getActionView(1));
            viewGroup.addView(getActionView(2));
        }
        viewGroup.addView(getActionView(5));
    }

    private final void shareTCChannel(String str) throws FileNotFoundException {
        checkAndSaveImage(str);
    }

    @Deprecated(message = "后续不要使用这个方法，使用checkAndSaveImage(channel: String,cert: Cert) 这个方法")
    private final void checkAndSaveImage(String str) throws FileNotFoundException {
        checkAndSaveImage(str, LIVE_SCREENSHOT_SHARE_DIALOG_PERMISSION_CERT);
    }

    public static void INVOKESPECIAL_com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveScreenShotShareDialog liveScreenShotShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveScreenShotShareDialog, false);
        }
        liveScreenShotShareDialog.com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog__hide$___twin___();
    }

    public static void com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveScreenShotShareDialog liveScreenShotShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveScreenShotShareDialog, true);
        }
        liveScreenShotShareDialog.com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveScreenShotShareDialog liveScreenShotShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveScreenShotShareDialog, false);
        }
        liveScreenShotShareDialog.com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog__onStop$___twin___();
    }

    public final void screenShotAndSaveImage(String str) throws FileNotFoundException {
        if (StringUtils.isEmpty(this.imageLocalPath)) {
            screenShotAndSaveTmpImage(str);
        } else {
            saveImage(str);
        }
    }

    private final void share(final String str) throws Throwable {
        C20675715oe c20675715oeBuilder = ShareParams.builder();
        c20675715oeBuilder.LIZ = str;
        ShareParams shareParamsLIZ = c20675715oeBuilder.LIZ();
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
        C1873907Fm c1873907Fm = new C1873907Fm(null);
        c1873907Fm.LIZLLL = shareParamsLIZ;
        c1873907Fm.LIZIZ = activityLIZ;
        Single<C1427140n8H> singleShare = iLiveShareService.share(c1873907Fm.LIZ(), "LiveScreenShotShareDialog", LiveShareType.SHARE_THIRD, null);
        if (singleShare != null) {
            singleShare.subscribe(new SingleObserver<C1427140n8H>() { // from class: X.0nj9
                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.a.listener.LIZJ(str);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    CompositeDisposable compositeDisposable = this.a.compositeDisposable;
                    if (compositeDisposable != null) {
                        compositeDisposable.add(d);
                    }
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C1427140n8H c1427140n8H) {
                    C1427140n8H shareResult = c1427140n8H;
                    Intrinsics.checkNotNullParameter(shareResult, "shareResult");
                    InterfaceC1450010njA interfaceC1450010njA = this.a.listener;
                    String str2 = shareResult.LIZ;
                    if (str2 == null) {
                        str2 = "";
                    }
                    interfaceC1450010njA.LIZ(str2, "", "", "");
                }
            });
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d4167);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        initActionUIItems();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), this);
        this.compositeDisposable = new CompositeDisposable();
    }

    private final void afterSaveImage(String str) {
        String str2;
        String strLJJIII = "";
        if (!StringUtils.isEmpty(str) && !Intrinsics.areEqual("picture_save", str)) {
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11ae77);
            if (!Intrinsics.areEqual("weixin", str) && !Intrinsics.areEqual("weixin_moment", str)) {
                if (!Intrinsics.areEqual("qq", str) && !Intrinsics.areEqual("qzone", str)) {
                    str2 = "";
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a94f);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    str2 = "com.tencent.mobileqq";
                }
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a952);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                str2 = "com.tencent.mm";
            }
            InterfaceC1450010njA interfaceC1450010njA = this.listener;
            Intrinsics.checkNotNull(strLJJIII2);
            interfaceC1450010njA.LIZ(str, strLJJIII2, strLJJIII, str2);
        } else {
            UIToastUtil.showTextToast$default(UIToastUtil.LIZ, getContext(), R.string.__res_0x7f11ae77, 0, true, false, 16, (Object) null);
            this.listener.LIZ(str, "", "", "");
        }
        dismiss();
    }

    private final View getActionView(int i) {
        int i2;
        int i3;
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d42e0, (ViewGroup) null);
        viewInflate.setTag(Integer.valueOf(i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, this);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.image);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            i2 = R.drawable.__res_0x7f086a49;
                            i3 = R.string.__res_0x7f11a2fb;
                        }
                        Intrinsics.checkNotNull(viewInflate);
                        return viewInflate;
                    }
                    i2 = R.drawable.__res_0x7f086cc8;
                    i3 = R.string.__res_0x7f11a2fa;
                } else {
                    i2 = R.drawable.__res_0x7f086cc6;
                    i3 = R.string.__res_0x7f11a2f9;
                }
            } else {
                i2 = R.drawable.__res_0x7f086cd0;
                i3 = R.string.__res_0x7f11a2f8;
            }
        } else {
            i2 = R.drawable.__res_0x7f086ccf;
            i3 = R.string.__res_0x7f11a2fc;
        }
        imageView.setImageResource(i2);
        if (i3 != -1) {
            textView.setText(i3);
        }
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    private final void saveImage(String str) throws FileNotFoundException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("douyin_");
        sb.append(System.currentTimeMillis());
        sb.append(".jpeg");
        String strRelease = StringBuilderCache.release(sb);
        Context context = getContext();
        String str2 = this.imageLocalPath;
        try {
            MediaStore.Images.Media.insertImage(context.getContentResolver(), str2, strRelease, (String) null);
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.liv251", "saimtgal", "java/io/FileNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.parse("file://" + str2)));
        afterSaveImage(str);
    }

    public void com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog__onClick$___twin___(View view) throws FileNotFoundException {
        Object tag;
        if (view != null && R.id.b5b == view.getId()) {
            this.listener.LIZIZ();
            dismiss();
            return;
        }
        Object tag2 = null;
        if (view != null) {
            tag = view.getTag();
        } else {
            tag = null;
        }
        if (!(tag instanceof Integer)) {
            return;
        }
        if (view != null) {
            tag2 = view.getTag();
        }
        Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) tag2).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    if (iIntValue != 4) {
                        if (iIntValue == 5) {
                            checkAndSaveImage("picture_save");
                            return;
                        }
                        return;
                    }
                    shareTCChannel("qzone");
                    return;
                }
                shareTCChannel("qq");
                return;
            }
            shareTCChannel("weixin_moment");
            return;
        }
        shareTCChannel("weixin");
    }

    private final void screenShotAndSaveTmpImage(String str) throws FileNotFoundException {
        String absolutePath;
        String str2 = "";
        if (this.isScreenShoting) {
            return;
        }
        this.isScreenShoting = true;
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        if (activityLIZ != null && !activityLIZ.isFinishing()) {
            View hybridView = this.callContext.getHybridView();
            if (hybridView == null) {
                hybridView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLIZ.getWindow());
                Intrinsics.checkNotNullExpressionValue(hybridView, "getDecorView(...)");
            }
            hybridView.setDrawingCacheEnabled(true);
            hybridView.buildDrawingCache();
            Bitmap drawingCache = hybridView.getDrawingCache();
            if (drawingCache == null) {
                return;
            }
            int width = this.screenShotWidth;
            if (this.screenShotX + width > drawingCache.getWidth()) {
                width = drawingCache.getWidth() - this.screenShotX;
            }
            int height = this.screenShotHeight;
            if (this.screenShotY + height > drawingCache.getHeight()) {
                height = drawingCache.getHeight() - this.screenShotY;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawingCache, this.screenShotX, this.screenShotY, width, height);
            hybridView.destroyDrawingCache();
            hybridView.setDrawingCacheEnabled(false);
            try {
                try {
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(activityLIZ);
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
                        absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
                    } else {
                        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(activityLIZ, "");
                        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
                            absolutePath = "";
                        } else {
                            absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.r.sha.ui.liv110", "scrsho6andsatmpim", "java/lang/Exception", ProfileManager.VERSION);
                    drawingCache.recycle();
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    }
                }
                if (StringUtils.isEmpty(absolutePath)) {
                    UIToastUtil.showTextToast$default(UIToastUtil.LIZ, getContext(), R.string.__res_0x7f11ae76, 0, true, false, 16, (Object) null);
                    this.isScreenShoting = false;
                    drawingCache.recycle();
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                        return;
                    }
                    return;
                }
                Intrinsics.checkNotNull(absolutePath);
                if (StringsKt__StringsKt.contains$default((CharSequence) absolutePath, (CharSequence) "../", false, 2, (Object) null)) {
                    UIToastUtil.showTextToast$default(UIToastUtil.LIZ, getContext(), R.string.__res_0x7f11ae76, 0, true, false, 16, (Object) null);
                    this.isScreenShoting = false;
                    drawingCache.recycle();
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(absolutePath);
                sb.append("/temp_screen.jpeg");
                String strRelease = StringBuilderCache.release(sb);
                if (StringsKt__StringsKt.contains$default((CharSequence) strRelease, (CharSequence) "../", false, 2, (Object) null)) {
                    UIToastUtil.showTextToast$default(UIToastUtil.LIZ, getContext(), R.string.__res_0x7f11ae76, 0, true, false, 16, (Object) null);
                    this.isScreenShoting = false;
                    drawingCache.recycle();
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                        return;
                    }
                    return;
                }
                FileOutputStream fileOutputStream = new FileOutputStream(strRelease);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.JPEG, 50, fileOutputStream);
                }
                fileOutputStream.close();
                drawingCache.recycle();
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                }
                str2 = strRelease;
                this.isScreenShoting = false;
                if (StringUtils.isEmpty(str2)) {
                    UIToastUtil.showTextToast$default(UIToastUtil.LIZ, getContext(), R.string.__res_0x7f11ae76, 0, true, false, 16, (Object) null);
                    return;
                } else {
                    this.imageLocalPath = str2;
                    saveImage(str);
                    return;
                }
            } catch (Throwable th) {
                drawingCache.recycle();
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                }
                throw th;
            }
        }
        this.isScreenShoting = false;
        UIToastUtil.showTextToast$default(UIToastUtil.LIZ, getContext(), R.string.__res_0x7f11ae76, 0, true, false, 16, (Object) null);
    }

    public static void com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LiveScreenShotShareDialog liveScreenShotShareDialog, View view) throws FileNotFoundException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveScreenShotShareDialog, view);
        } else {
            OperateMonitor.onClick(view, liveScreenShotShareDialog.getClass().getName());
            com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveScreenShotShareDialog, view);
        }
    }

    private final void checkAndSaveImage(final String str, Cert cert) throws FileNotFoundException {
        List<String> listListOf;
        if (Build.VERSION.SDK_INT >= 29) {
            listListOf = null;
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"});
        }
        if (C197309121o.LIZLLL(getContext(), listListOf)) {
            screenShotAndSaveImage(str);
            return;
        }
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        new C21244117y8(activityLIZ).LIZ(new InterfaceC1774330wAG() { // from class: X.0nuE
            @Override // X.InterfaceC1774330wAG
            public final void LIZJ(String... permissions) throws FileNotFoundException {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                this.LIZ.screenShotAndSaveImage(str);
            }

            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, this.LIZ.getContext(), R.string.__res_0x7f11ae76, 0, true, false, 16, (Object) null);
            }
        }, cert, listListOf);
    }

    public static void com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LiveScreenShotShareDialog liveScreenShotShareDialog, View view) throws FileNotFoundException {
        String simpleName;
        liveScreenShotShareDialog.com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(liveScreenShotShareDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.sha.ui.liv110", "com_bytedance_android_live_room_share_ui_LiveScreenShotShareDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveScreenShotShareDialog(CallContext callContext, int i, int i2, int i3, int i4, InterfaceC1450010njA callback) {
        super(callContext.getContext(), R.style.__res_0x7f120b9b);
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callContext = callContext;
        this.imageLocalPath = "";
        this.screenShotX = i;
        this.screenShotY = i2;
        this.screenShotWidth = i3;
        this.screenShotHeight = i4;
        this.listener = callback;
    }
}

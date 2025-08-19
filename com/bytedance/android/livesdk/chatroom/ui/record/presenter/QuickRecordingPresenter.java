package com.bytedance.android.livesdk.chatroom.ui.record.presenter;

import X.AbstractC1959207f9;
import X.AnonymousClass0701;
import X.C07JV;
import X.C1481360oXj;
import X.C1647406Qj;
import X.C2220611Bou;
import X.C2308711FIk;
import X.InterfaceC1162204Zt;
import X.InterfaceC1647606Ql;
import X.InterfaceC1959607fD;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.ui.record.presenter.QuickRecordingPresenter;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickRecordWidget;
import com.bytedance.android.livesdk.record.ILiveRecordController;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.live.IQuickRecordPopupWindow;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.io.File;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS8S1100100_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class QuickRecordingPresenter extends AbstractC1959207f9 {
    public final Widget k;
    public Intent l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6365m;
    public String n;
    public ILiveRecordController o;
    public final Lazy p;
    public final Lazy q;

    @Override // X.InterfaceC1770506po
    public final void onStop() {
        IQuickRecordPopupWindow iQuickRecordPopupWindow = this.f;
        if (iQuickRecordPopupWindow != null) {
            iQuickRecordPopupWindow.dismiss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ() {
        /*
            r12 = this;
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r12.b
            java.lang.String r1 = "data_game_screen_cast_tv"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r2.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 0
            if (r0 == 0) goto L19
            java.lang.String r0 = "投屏中暂不支持该功能"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return r3
        L19:
            X.07fD r1 = X.AnonymousClass0701.LJIIZILJ()
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r12.b
            boolean r0 = r1.LJIIIIZZ(r0)
            if (r0 != 0) goto Laf
            boolean r0 = r12.f6365m
            if (r0 != 0) goto Laf
            java.io.File r0 = android.os.Environment.getDataDirectory()
            long r0 = r0.getFreeSpace()
            double r4 = (double) r0
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r4 = r4 * r0
            r0 = 1048576(0x100000, float:1.469368E-39)
            double r0 = (double) r0
            double r4 = r4 / r0
            float r1 = (float) r4
            r0 = 1103626240(0x41c80000, float:25.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L46
            java.lang.String r0 = "屏幕录制失败，请检查存储空间是否充足"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return r3
        L46:
            X.07fD r0 = X.AnonymousClass0701.LJIIZILJ()
            android.content.Intent r1 = r0.LIZ()
            r12.l = r1
            r0 = 1
            if (r1 != 0) goto Lae
            android.content.Context r1 = r12.a
            java.lang.String r0 = "media_projection"
            java.lang.Object r8 = r1.getSystemService(r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.media.projection.MediaProjectionManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r0)
            android.media.projection.MediaProjectionManager r8 = (android.media.projection.MediaProjectionManager) r8
            com.bytedance.ies.sdk.widgets.Widget r2 = r12.k
            r1 = 102100(0x18ed4, float:1.43073E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8)
            if (r0 != 0) goto La9
            java.lang.Object[] r9 = new java.lang.Object[r3]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8, r9)
            if (r0 != 0) goto La9
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Landroid/content/Intent;"
            r11.<init>(r3, r0)
            r0 = 1293103802(0x4d1332ba, float:1.54348448E8)
            r11.setHashTokenValue(r0)
            r11.psm = r3
            r5 = 102100(0x18ed4, float:1.43073E-40)
            java.lang.String r6 = "android/media/projection/MediaProjectionManager"
            java.lang.String r7 = "createScreenCaptureIntent"
            java.lang.String r10 = "android.content.Intent"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto La9
            java.lang.Object r0 = r1.getReturnValue()
            android.content.Intent r0 = (android.content.Intent) r0
        La2:
            r1 = 42342(0xa566, float:5.9334E-41)
            r2.startActivityForResult(r0, r1)
            return r3
        La9:
            android.content.Intent r0 = r8.createScreenCaptureIntent()
            goto La2
        Lae:
            return r0
        Laf:
            java.lang.String r0 = "当前正在录屏，请稍后再操作"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.ui.record.presenter.QuickRecordingPresenter.LJIIJ():boolean");
    }

    @Override // X.AbstractC1959207f9
    public final void LJII(long j) {
        if (LJIIJ()) {
            LJIIJJI(j);
        }
    }

    @Override // X.AbstractC1959207f9, X.InterfaceC1770506po
    public final void LIZ(long j) {
        String[] strArr;
        this.e.LLLLILI();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.c, this.g);
        if (Build.VERSION.SDK_INT >= 29) {
            strArr = new String[]{"android.permission.RECORD_AUDIO"};
        } else {
            strArr = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO"};
        }
        LJI(j, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // X.AbstractC1959207f9
    public final void LJIIIIZZ(ILiveRecordService.RecordStatus status) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIL;
        C07JV c07jvLJIJI;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIL2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIL3;
        Intrinsics.checkNotNullParameter(status, "status");
        AnonymousClass0701.LJIIZILJ().LIZIZ(status);
        if (!C2308711FIk.LIZ) {
            if (status == ILiveRecordService.RecordStatus.READY) {
                this.f6365m = true;
                C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(this.b, null);
                if (c07jvLJIJI2 != null && (interfaceC1162204ZtLJIL3 = c07jvLJIJI2.LJIL()) != null) {
                    interfaceC1162204ZtLJIL3.setValue(Boolean.TRUE);
                }
            } else if (status == ILiveRecordService.RecordStatus.FINISH) {
                this.f6365m = false;
                this.b.lambda$put$1("data_screen_record_is_open", Boolean.FALSE);
            }
        }
        if (status != ILiveRecordService.RecordStatus.READY && status != ILiveRecordService.RecordStatus.RECORDING) {
            if (status == ILiveRecordService.RecordStatus.FINISH && (c07jvLJIJI = AnonymousClass0701.LJIJI(this.b, null)) != null && (interfaceC1162204ZtLJIL2 = c07jvLJIJI.LJIL()) != null) {
                interfaceC1162204ZtLJIL2.setValue(Boolean.FALSE);
                return;
            }
            return;
        }
        C07JV c07jvLJIJI3 = AnonymousClass0701.LJIJI(this.b, null);
        if (c07jvLJIJI3 == null || (interfaceC1162204ZtLJIL = c07jvLJIJI3.LJIL()) == null) {
            return;
        }
        interfaceC1162204ZtLJIL.setValue(Boolean.TRUE);
    }

    public final void LJIIJJI(final long j) {
        ILiveRecordController.Config defaultConfig;
        Activity activity;
        String nickName;
        Activity activity2;
        Window window;
        IRoom iRoom;
        IBaseUser owner;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(".mp4");
        String strLJFF = AnonymousClass0701.LJIIZILJ().LJFF(this.a, StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(strLJFF)) {
            ToastUtil.centerToast("缓存文件创建失败");
            return;
        }
        if (strLJFF == null) {
            return;
        }
        this.n = strLJFF;
        VSScopeUtil vSScopeUtil = VSScopeUtil.INSTANCE;
        Object objProvideService = vSScopeUtil.provideService(InterfaceC1647606Ql.class);
        Intrinsics.checkNotNull(objProvideService);
        final C1647406Qj c1647406QjLIZIZ = ((InterfaceC1647606Ql) objProvideService).LIZIZ(this.a);
        Object objProvideService2 = vSScopeUtil.provideService(InterfaceC1647606Ql.class);
        Intrinsics.checkNotNull(objProvideService2);
        C1481360oXj c1481360oXjLIZ = ((InterfaceC1647606Ql) objProvideService2).LIZ(this.l, this.a, c1647406QjLIZIZ);
        this.o = c1481360oXjLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        if (c1481360oXjLIZ != null) {
            defaultConfig = c1481360oXjLIZ.getDefaultConfig();
        } else {
            defaultConfig = null;
        }
        if (defaultConfig != null) {
            defaultConfig.havaVideo = true;
            defaultConfig.haveAudio = true;
            defaultConfig.useMediaMuxer = true;
            defaultConfig.videoWidth = ((Number) this.p.getValue()).intValue();
            defaultConfig.videoHeight = ((Number) this.q.getValue()).intValue();
            defaultConfig.videoBitrate = 2097152L;
            defaultConfig.audioBitrate = 73728L;
            defaultConfig.videoFps = 24;
        }
        if (defaultConfig != null) {
            defaultConfig.videoProfileHigh = false;
        }
        ILiveRecordController iLiveRecordController = this.o;
        if (iLiveRecordController != null) {
            iLiveRecordController.setConfig(defaultConfig);
        }
        try {
            LJIIIZ(false);
            ILiveRecordController iLiveRecordController2 = this.o;
            if (iLiveRecordController2 != null) {
                iLiveRecordController2.setRecordListener(new ILiveRecordController.IRecorderListener() { // from class: X.07fJ
                    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                    public final void onRecorderInfo(int i, int i2, int i3) {
                    }

                    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                    public final void onRecorderInfoError(int i, int i2, Exception exc) {
                    }

                    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                    public final void onRecorderStarted() {
                    }

                    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                    public final void onStartRecorder() {
                        c1647406QjLIZIZ.startAudioCapture();
                    }

                    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                    public final void onRecorderStoped(String str) {
                        c1647406QjLIZIZ.stopAudioCapture();
                        if (!TextUtils.isEmpty(str)) {
                            if (!TextUtils.isEmpty(str) && new File(str).exists()) {
                                if (str != null) {
                                    QuickRecordingPresenter quickRecordingPresenter = this;
                                    long j2 = j;
                                    quickRecordingPresenter.getClass();
                                    AsyncTaskHook.execute(new C0IES((WeakHandler) quickRecordingPresenter.h.getValue()), str);
                                    if (!quickRecordingPresenter.j) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(quickRecordingPresenter.c, quickRecordingPresenter.g);
                                        C903740ZQr.LIZ(new ALambdaS8S1100100_3(quickRecordingPresenter, j2, str, 1));
                                    }
                                    AnonymousClass0701.LJIIL().logQuickRecordFinish();
                                    AnonymousClass0701.LJIIL().logQuickRecordTaskFinish(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_time", String.valueOf(j2)), TuplesKt.to("is_success", ProfileManager.VERSION)));
                                    return;
                                }
                                return;
                            }
                            ToastUtil.centerToast("屏幕录制失败");
                        }
                    }

                    @Override // com.bytedance.android.livesdk.record.ILiveRecordController.IRecorderListener
                    public final void onRecorderError(int i, Exception exc) {
                        String message;
                        StackTraceElement[] stackTrace;
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("click_time", String.valueOf(j));
                        pairArr[1] = TuplesKt.to("is_success", "0");
                        StringBuilder sb2 = StringBuilderCache.get();
                        if (exc == null || (message = exc.getMessage()) == null) {
                            message = "";
                        }
                        sb2.append(message);
                        sb2.append(" stackTrace:");
                        Gson gson = GsonHelper.get();
                        if (exc != null) {
                            stackTrace = exc.getStackTrace();
                        } else {
                            stackTrace = null;
                        }
                        sb2.append(GsonProtectorUtils.toJson(gson, stackTrace));
                        pairArr[2] = TuplesKt.to("error_msg", StringBuilderCache.release(sb2));
                        pairArr[3] = TuplesKt.to("error_code", String.valueOf(i));
                        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                        if (i == -201) {
                            ILiveRecordController iLiveRecordController3 = this.o;
                            if (iLiveRecordController3 != null) {
                                iLiveRecordController3.stopRecord();
                            }
                            AnonymousClass0701.LJIIL().logQuickRecordTaskFinish201(mapMutableMapOf);
                            return;
                        }
                        c1647406QjLIZIZ.stopAudioCapture();
                        AnonymousClass0701.LJIIL().logQuickRecordTaskFinish(mapMutableMapOf);
                    }
                });
            }
            LJIIIIZZ(ILiveRecordService.RecordStatus.READY);
            ILiveRecordController iLiveRecordController3 = this.o;
            if (iLiveRecordController3 != null) {
                iLiveRecordController3.startRecord(this.n);
            }
            LJIIIIZZ(ILiveRecordService.RecordStatus.RECORDING);
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.c, iArr);
            Context context = this.a;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                InterfaceC1959607fD interfaceC1959607fDLJIIZILJ = AnonymousClass0701.LJIIZILJ();
                DataCenter dataCenter = this.b;
                if (dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room")) == null || (owner = iRoom.getOwner()) == null || (nickName = owner.getNickName()) == null) {
                    nickName = "";
                }
                C2220611Bou c2220611BouLJII = interfaceC1959607fDLJIIZILJ.LJII(activity, nickName);
                this.f = c2220611BouLJII;
                if (c2220611BouLJII != null) {
                    c2220611BouLJII.setDismissListener(new ALambdaS887S0100000_3(this, 536));
                }
                IQuickRecordPopupWindow iQuickRecordPopupWindow = this.f;
                if (iQuickRecordPopupWindow != null) {
                    Context context2 = this.a;
                    if ((context2 instanceof Activity) && (activity2 = (Activity) context2) != null && (window = activity2.getWindow()) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                    }
                    iQuickRecordPopupWindow.showAtLocation(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 0, iArr[0], iArr[1]);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.rec.pre.qui22", "strec", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("QuickRecordingPresenter", e);
            LJIIIIZZ(ILiveRecordService.RecordStatus.FINISH);
            ILiveRecordController iLiveRecordController4 = this.o;
            if (iLiveRecordController4 != null) {
                iLiveRecordController4.stopRecord();
            }
            LJIIIZ(true);
        }
    }

    @Override // X.AbstractC1959207f9, X.InterfaceC1770506po
    public final void onActivityResult(int i, int i2, Intent data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (i != 42342) {
            return;
        }
        if (i2 == 0) {
            ToastUtil.centerToast(R.string.__res_0x7f11a43c);
            return;
        }
        this.l = data;
        AnonymousClass0701.LJIIZILJ().LIZLLL(data);
        TimonTransmit.android_view_View_postDelayed(this.c, new Runnable() { // from class: X.07fK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJIIJ()) {
                    this.a.LJIIJJI(System.currentTimeMillis());
                }
            }
        }, 300L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickRecordingPresenter(Context context, DataCenter dataCenter, View anchorView, LandscapeQuickRecordWidget widget, LandscapeQuickRecordWidget listener, boolean z) {
        super(context, dataCenter, anchorView, z, listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k = widget;
        this.n = "";
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(186));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(185));
        listener.Jg();
    }
}

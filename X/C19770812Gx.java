package X;

import X.C19816712Yo;
import X.InterfaceC1790950wb4;
import Y.ADListenerS720S0100000_39;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.ab.UpdateDialogStyleSetting;
import com.ss.android.ugc.aweme.update.ab.UpdateDialogUsePopViewExp;
import com.ss.android.ugc.aweme.update.dialog.ui.NewStyleUpdateDialogs;
import com.ss.android.ugc.aweme.update.dialog.ui.UpdateNotifyDialog;
import com.ss.android.ugc.aweme.update.popview.UpdateDialogTrigger;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS40S1101000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Gx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19770812Gx {
    public final InterfaceC1790950wb4 LIZ;

    public C19770812Gx(InterfaceC1790950wb4 interfaceC1790950wb4) {
        this.LIZ = interfaceC1790950wb4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(Activity activity, int i, String enterFrom) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (((Boolean) UpdateDialogUsePopViewExp.LIZ.getValue()).booleanValue()) {
            if (!(activity instanceof LifecycleOwner)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Activity ");
                sb.append(activity);
                sb.append(" is not LifecycleOwner, can't show update dialog");
                UpdateLogKt.LJFF(StringBuilderCache.release(sb));
                return;
            }
            LifecycleOwner lifecycleOwner = (LifecycleOwner) activity;
            UpdateDialogTrigger updateDialogTrigger = UpdateDialogTrigger.LIZ;
            updateDialogTrigger.getClass();
            PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{C0LNW.LIZ(updateDialogTrigger)}, new ALambdaS40S1101000_39(i, enterFrom, this, 5));
            PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, activity, lifecycleOwner), updateDialogTrigger);
            return;
        }
        if (!(activity instanceof Activity) || activity.isFinishing()) {
            return;
        }
        UpdateManager.LIZ.getClass();
        LIZ(activity, UpdateManager.LJII, i, enterFrom, null, null, null);
    }

    public final void LIZ(final Context context, final boolean z, final int i, final String enterFrom, final Runnable runnable, final Runnable runnable2, final Runnable runnable3) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        final Runnable runnable4 = new Runnable() { // from class: X.12GO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IHomepageService iHomepageServiceLJII;
                C12GR c12grLJFF;
                UpdateLogKt.LJFF("update dialog show");
                UpdateManager updateManager = UpdateManager.LIZ;
                String enterFrom2 = enterFrom;
                updateManager.getClass();
                Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
                UpdateManager.LJIIIIZZ = enterFrom2;
                Runnable runnable5 = runnable;
                if (runnable5 != null) {
                    runnable5.run();
                }
                C19770812Gx c19770812Gx = this;
                boolean z2 = z;
                int i2 = i;
                c19770812Gx.getClass();
                if (UpdateManager.LIZIZ(i2, z2) && (iHomepageServiceLJII = HomepageCommonService.LJII()) != null && (c12grLJFF = iHomepageServiceLJII.LJFF()) != null) {
                    c12grLJFF.LIZ(c19770812Gx.LIZ);
                }
                UpdateManager.LJIIIZ = true;
                HashMap map = new HashMap();
                String strLJFF = UpdateManager.LJFF();
                if (strLJFF == null) {
                    strLJFF = "";
                }
                map.put("download_url", strLJFF);
                UpdateManager.LJIILLIIL(i2, "show", map);
            }
        };
        final Runnable runnable5 = new Runnable() { // from class: X.12GP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IHomepageService iHomepageServiceLJII;
                C12GR c12grLJFF;
                UpdateLogKt.LJFF("update dialog dismiss");
                Runnable runnable6 = runnable2;
                if (runnable6 != null) {
                    runnable6.run();
                }
                C19770812Gx c19770812Gx = this;
                boolean z2 = z;
                int i2 = i;
                c19770812Gx.getClass();
                UpdateManager.LIZ.getClass();
                if (UpdateManager.LIZIZ(i2, z2) && (iHomepageServiceLJII = HomepageCommonService.LJII()) != null && (c12grLJFF = iHomepageServiceLJII.LJFF()) != null) {
                    c12grLJFF.LIZLLL(c19770812Gx.LIZ);
                }
                UpdateManager.LJIIIZ = false;
            }
        };
        final C19816712Yo c19816712Yo = (C19816712Yo) UpdateDialogStyleSetting.LIZIZ.getValue();
        if (c19816712Yo != null && !z && !TeenModeServiceProxy.INSTANCE.isTeenModeON()) {
            final InterfaceC1790950wb4 interfaceC1790950wb4 = this.LIZ;
            if (StringExtKt.isNotNullOrEmpty(c19816712Yo.LJIIJ)) {
                final Function1<Bitmap, Unit> function1 = new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.aweme.update.dialog.UpdateDialogManager$showNewStyleUpdateDialog$showDialogAfterLoadImage$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                        final Bitmap bitmap2 = bitmap;
                        final Context context2 = context;
                        final int i2 = i;
                        final String str = enterFrom;
                        final C19816712Yo c19816712Yo2 = c19816712Yo;
                        final InterfaceC1790950wb4 interfaceC1790950wb42 = interfaceC1790950wb4;
                        final Runnable runnable6 = runnable4;
                        final Runnable runnable7 = runnable5;
                        final Runnable runnable8 = runnable3;
                        ThreadUtils.LIZIZ(new Runnable() { // from class: X.12GS
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws Resources.NotFoundException {
                                Activity activity;
                                Activity activity2;
                                AppMonitor appMonitor = AppMonitor.INSTANCE;
                                Boolean boolValueOf = null;
                                if (Intrinsics.areEqual(appMonitor.getCurrentActivity(), context2)) {
                                    Context context3 = context2;
                                    if ((context3 instanceof Activity) && (activity2 = (Activity) context3) != null && !activity2.isFinishing()) {
                                        NewStyleUpdateDialogs.LIZIZ(context2, i2, str, c19816712Yo2, bitmap2, interfaceC1790950wb42, runnable6, runnable7, null);
                                        return;
                                    }
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("show dialog failed after load image. current Activity ");
                                sb.append(appMonitor.getCurrentActivity());
                                sb.append(". isFinish ");
                                Context context4 = context2;
                                if ((context4 instanceof Activity) && (activity = (Activity) context4) != null) {
                                    boolValueOf = Boolean.valueOf(activity.isFinishing());
                                }
                                sb.append(boolValueOf);
                                UpdateLogKt.LJFF(StringBuilderCache.release(sb));
                                Runnable runnable9 = runnable8;
                                if (runnable9 == null) {
                                    return;
                                }
                                runnable9.run();
                            }
                        });
                        return Unit.INSTANCE;
                    }
                };
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) c19816712Yo.LJIIJ);
                lightenImageRequestBuilderLoad.with(context);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0Jdr
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        function1.invoke(bitmap);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                        String message;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("preload bitmap fail ");
                        if (th != null) {
                            message = th.getMessage();
                        } else {
                            message = null;
                        }
                        sb.append(message);
                        UpdateLogKt.LJFF(StringBuilderCache.release(sb));
                        function1.invoke(null);
                    }
                });
                return;
            }
            NewStyleUpdateDialogs.LIZIZ(context, i, enterFrom, c19816712Yo, null, interfaceC1790950wb4, runnable4, runnable5, runnable3);
            return;
        }
        UpdateNotifyDialog updateNotifyDialog = new UpdateNotifyDialog(context, z, true, enterFrom, i);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(updateNotifyDialog, new ADListenerS720S0100000_39(runnable5, 7));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(updateNotifyDialog);
        runnable4.run();
    }
}

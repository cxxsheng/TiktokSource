package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data;

import X.C18581079k;
import X.InterfaceC18579079i;
import X.InterfaceC18594079x;
import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatCallback;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AudienceLandTopToolbarMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.AudiencePortToolbarMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.android.livesdk.utils.IDataCenterInject;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AudienceMoreDialogManagerService {
    public final DataCenter LIZ;
    public final Context LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public CommonStandardBottomDialog LJ;
    public final CompositeDisposable LJFF;
    public final AudienceMoreDialogDataManagerImpl LJI;

    public boolean LIZLLL() {
        return false;
    }

    public InterfaceC18579079i LIZIZ() {
        return this.LJI;
    }

    public String LIZJ() {
        return this.LIZJ;
    }

    public CommonStandardBottomDialog LIZ() {
        if (this.LIZLLL) {
            return new AudiencePortToolbarMoreDialog(this.LIZIZ);
        }
        return new AudienceLandTopToolbarMoreDialog(this.LIZIZ);
    }

    public final void LJ() {
        if (!LIZLLL() && C18581079k.LIZIZ()) {
            MorePanelDynamicControllerViewModel.w.initOnce(this.LIZ);
        }
        Object obj = this.LIZ.get("data_is_portrait", (String) Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.LIZLLL = ((Boolean) obj).booleanValue();
        LIZIZ().init(new AudienceMoreDialogManagerService$onCreate$1(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF() {
        Activity activity;
        CommonStandardBottomDialog commonStandardBottomDialogLIZ = LIZ();
        if (commonStandardBottomDialogLIZ.getContext() instanceof Activity) {
            Context context = commonStandardBottomDialogLIZ.getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null && activity.isFinishing()) {
                return;
            }
        }
        if (commonStandardBottomDialogLIZ instanceof InterfaceC18594079x) {
            ((IDataCenterInject) commonStandardBottomDialogLIZ).setDataCenter(this.LIZ);
            LIZIZ().onDialogShow();
            ALogger.i(LIZJ(), "on dialog show");
            ((InterfaceC18594079x) commonStandardBottomDialogLIZ).updateButton(LIZIZ().getData(), false);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonStandardBottomDialogLIZ);
        this.LJ = commonStandardBottomDialogLIZ;
    }

    public final void LJI(String str) {
        CommonStandardBottomDialog commonStandardBottomDialog;
        InterfaceC18594079x interfaceC18594079x;
        Context context = this.LIZIZ;
        if ((!(context instanceof Activity) || !((Activity) context).isFinishing()) && (commonStandardBottomDialog = this.LJ) != null && commonStandardBottomDialog.isShowing()) {
            String strLIZJ = LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Updating started by ");
            sb.append(str);
            ALogger.i(strLIZJ, StringBuilderCache.release(sb));
            AppCompatCallback appCompatCallback = this.LJ;
            if ((appCompatCallback instanceof InterfaceC18594079x) && (appCompatCallback instanceof InterfaceC18594079x) && (interfaceC18594079x = (InterfaceC18594079x) appCompatCallback) != null) {
                interfaceC18594079x.updateButton(LIZIZ().getData(), true);
            }
        }
    }

    public AudienceMoreDialogManagerService(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = dataCenter;
        this.LIZIZ = context;
        this.LIZJ = "AudienceMoreDialogManagerService";
        this.LJFF = new CompositeDisposable();
        this.LJI = new AudienceMoreDialogDataManagerImpl(context, dataCenter);
    }
}

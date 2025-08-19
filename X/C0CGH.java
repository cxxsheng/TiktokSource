package X;

import android.content.Context;
import android.content.DialogInterface;
import android.view.MenuItem;
import android.widget.PopupMenu;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarBottomRecognitionModeDialog;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarRecognitionDialog;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0CGH, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CGH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Context context, final FragmentManager fragmentManager, final DataCenter dataCenter, final boolean z, final Function0 function0) {
        String str;
        if (context != null && fragmentManager != null && dataCenter != null) {
            final boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new DigitAvatarBottomRecognitionModeDialog(context, new PopupMenu.OnMenuItemClickListener() { // from class: X.0CGJ
                @Override // android.widget.PopupMenu.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isCurrentUserIsSinger()) {
                        ToastUtil.centerToast(R.string.__res_0x7f119d7f);
                        return true;
                    }
                    C310700Bzt.LIZ(UGCMonitor.TYPE_PHOTO, zIsMiddlewareAnchor, z);
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    final FragmentManager fragmentManager2 = fragmentManager;
                    final DataCenter dataCenter2 = dataCenter;
                    schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0CG5
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C314890CFw.LIZ(fragmentManager2, DigitAvatarRecognitionDialog.RecognitionType.PHOTO, dataCenter2);
                        }
                    });
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    return true;
                }
            }, new PopupMenu.OnMenuItemClickListener() { // from class: X.0CGG
                @Override // android.widget.PopupMenu.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isCurrentUserIsSinger()) {
                        ToastUtil.centerToast(R.string.__res_0x7f119d7f);
                        return true;
                    }
                    C310700Bzt.LIZ("camera", zIsMiddlewareAnchor, z);
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    final FragmentManager fragmentManager2 = fragmentManager;
                    final DataCenter dataCenter2 = dataCenter;
                    schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0CG6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C314890CFw.LIZ(fragmentManager2, DigitAvatarRecognitionDialog.RecognitionType.CAMERA, dataCenter2);
                        }
                    });
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    return true;
                }
            }, new PopupMenu.OnMenuItemClickListener() { // from class: X.0CGI
                @Override // android.widget.PopupMenu.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isCurrentUserIsSinger()) {
                        ToastUtil.centerToast(R.string.__res_0x7f119d7f);
                        return true;
                    }
                    C310700Bzt.LIZ("default", zIsMiddlewareAnchor, z);
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    final FragmentManager fragmentManager2 = fragmentManager;
                    final DataCenter dataCenter2 = dataCenter;
                    schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0CG7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C314890CFw.LIZ(fragmentManager2, DigitAvatarRecognitionDialog.RecognitionType.DEFAULT, dataCenter2);
                        }
                    });
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    return true;
                }
            }, new PopupMenu.OnMenuItemClickListener() { // from class: X.0CGK
                @Override // android.widget.PopupMenu.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    LiveDialog.Builder builder = new LiveDialog.Builder(context, 0);
                    builder.LIZ.LIZ = 4;
                    builder.LJFF(R.string.__res_0x7f119542);
                    builder.LIZIZ(0, R.string.__res_0x7f118da2, new DialogInterface.OnClickListener() { // from class: X.0CGM
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    });
                    C297850BfA c297850BfA = builder.LIZ;
                    c297850BfA.LJIIJ = false;
                    c297850BfA.LJIIJJI = false;
                    builder.LJII();
                    return false;
                }
            }, new PopupMenu.OnMenuItemClickListener() { // from class: X.0CGL
                @Override // android.widget.PopupMenu.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    C310700Bzt.LIZ("cancel", zIsMiddlewareAnchor, z);
                    return true;
                }
            }, dataCenter));
            boolean zIsMiddlewareAnchor2 = DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C310700Bzt.LJ(linkedHashMap, zIsMiddlewareAnchor2);
            if (z) {
                str = "reset";
            } else {
                str = "panel";
            }
            linkedHashMap.put("request_page", str);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audinece_connection_avatar_set_mode_show", linkedHashMap, C274780Aj3.class, IRoom.class);
        }
    }
}

package X;

import Y.ADListenerS722S0100000_42;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusDialog;
import com.ss.android.ugc.aweme.live.hostbusiness.LiveRenQiBaoDialog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.15vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20721115vy implements ILiveRenQiBaoService {
    @Override // com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService
    public final void showDialogContent(Dialog renQiBaoDialog, boolean z) {
        LiveDouPlusDialog liveDouPlusDialog;
        Intrinsics.checkNotNullParameter(renQiBaoDialog, "renQiBaoDialog");
        if ((renQiBaoDialog instanceof LiveDouPlusDialog) && (liveDouPlusDialog = (LiveDouPlusDialog) renQiBaoDialog) != null && liveDouPlusDialog.isShowing()) {
            liveDouPlusDialog.showDialogContent(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService
    public final void renQiBaoMonitor(String str, int i, JSONObject jSONObject) {
        TerminalMonitor.monitorStatusRate(str, i, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService
    public final Dialog showRenQiBaoDialog(Context ctx, final Map<String, String> params, String schemaPath, final InterfaceC20721315w0 interfaceC20721315w0) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(schemaPath, "schemaPath");
        if (!StringsKt__StringsJVMKt.startsWith$default(schemaPath, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(schemaPath, "https://", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            String str = C119E.LIZ;
            sb.append("https://aweme.snssdk.com");
            sb.append(schemaPath);
            schemaPath = StringBuilderCache.release(sb);
        }
        LiveRenQiBaoDialog liveRenQiBaoDialog = new LiveRenQiBaoDialog(ctx, schemaPath);
        liveRenQiBaoDialog.setFixWebView(true);
        liveRenQiBaoDialog.setIsOriginDialog(true);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        liveRenQiBaoDialog.setPageStateCallback(new InterfaceC20308814Rv() { // from class: X.14Ru
            @Override // X.InterfaceC20308814Rv
            public final void LIZ() {
                Map<String, String> map = params;
                if (map != null) {
                    String str2 = map.get("is_live");
                    if (str2 == null) {
                        str2 = "0";
                    }
                    String str3 = params.get(Scene.SCENE_SERVICE);
                    if (str3 == null) {
                        str3 = "renqibao";
                    }
                    String str4 = params.get("live_type");
                    if (str4 == null) {
                        str4 = "video_live";
                    }
                    String strValueOf = String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("isLive:");
                    sb2.append(str2);
                    sb2.append(",scene:");
                    sb2.append(str3);
                    sb2.append(",liveType:");
                    sb2.append(str4);
                    sb2.append(",duration:");
                    sb2.append(strValueOf);
                    C1EWD.LIZJ(4, "livesdk_performance_renqibao_dialog_monitor", StringBuilderCache.release(sb2));
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(liveRenQiBaoDialog, new ADListenerS722S0100000_42(interfaceC20721315w0, 13));
        liveRenQiBaoDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.15vz
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                InterfaceC20721315w0 interfaceC20721315w02 = interfaceC20721315w0;
                if (interfaceC20721315w02 != null) {
                    interfaceC20721315w02.onShow();
                }
            }
        });
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveRenQiBaoDialog);
            return liveRenQiBaoDialog;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.liv349", "sren2qibaodi", "java/lang/Exception", ProfileManager.VERSION);
            if (!Logger.debug()) {
                ExceptionMonitor.ensureNotReachHere("RenQibao showDouPlusDialog failed");
            }
            Logger.throwException(e);
            return liveRenQiBaoDialog;
        }
    }
}

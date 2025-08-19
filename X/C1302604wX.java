package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.following.group.view.CreateGroupDialog;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04wX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1302604wX {
    public static final C1302604wX LIZ = new C1302604wX();

    public static void LIZ(Context context, String defaultInput, String enterFrom, int i, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(defaultInput, "defaultInput");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CreateGroupDialog createGroupDialog = new CreateGroupDialog(context);
        createGroupDialog.setDefaultInput(defaultInput);
        createGroupDialog.setEnterFrom(enterFrom);
        createGroupDialog.setCallback(callback);
        createGroupDialog.setTitleType(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(createGroupDialog);
    }
}

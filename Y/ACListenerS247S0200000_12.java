package Y;

import X.C0HAM;
import X.InterfaceC536340Ktx;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.MediaDownloadController;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostFilePicker;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader;
import com.ss.android.ugc.aweme.im.filescan.FileDownloadAndScanActivity;
import com.ss.android.ugc.aweme.im.filescan.FileDownloadAndScanViewModel;
import com.ss.android.ugc.aweme.im.filescan.FileScanMenuMoreDialog;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS633S0200000_12;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ACListenerS247S0200000_12 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS247S0200000_12(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onClick$0(ACListenerS247S0200000_12 aCListenerS247S0200000_12, DialogInterface dialogInterface, int i) {
        CompletionBlock.DefaultImpls.onFailure$default((CompletionBlock) aCListenerS247S0200000_12.l0, 0, "Storage permission denied.", null, 4, null);
        dialogInterface.dismiss();
        ((MediaDownloadController) aCListenerS247S0200000_12.l1).LJ = null;
    }

    public static final void onClick$1(ACListenerS247S0200000_12 aCListenerS247S0200000_12, DialogInterface dialogInterface, int i) {
        C0HAM.LJFF((Activity) aCListenerS247S0200000_12.l0);
        dialogInterface.dismiss();
        ((MediaDownloadController) aCListenerS247S0200000_12.l1).LJ = null;
    }

    public static final void onClick$2(ACListenerS247S0200000_12 aCListenerS247S0200000_12, DialogInterface dialogInterface, int i) {
        C0HAM.LJFF((FragmentActivity) aCListenerS247S0200000_12.l0);
        dialogInterface.dismiss();
        ((ClassroomHostFilePicker) aCListenerS247S0200000_12.l1).LIZLLL = null;
    }

    public static final void onClick$3(ACListenerS247S0200000_12 aCListenerS247S0200000_12, DialogInterface dialogInterface, int i) {
        Function0 function0 = (Function0) aCListenerS247S0200000_12.l0;
        if (function0 != null) {
            function0.invoke();
        }
        ((Ref.BooleanRef) aCListenerS247S0200000_12.l1).element = true;
    }

    public static final void onClick$4(ACListenerS247S0200000_12 aCListenerS247S0200000_12, DialogInterface dialogInterface, int i) {
        FileDownloader.Downloader downloader = (FileDownloader.Downloader) aCListenerS247S0200000_12.l0;
        downloader.getClass();
        PlatformAbility.LIZIZ.getDownload().pause(downloader.LJII);
        dialogInterface.dismiss();
        ((FragmentActivity) aCListenerS247S0200000_12.l1).finish();
    }

    public static final void onClick$7(ACListenerS247S0200000_12 aCListenerS247S0200000_12, DialogInterface dialogInterface, int i) {
        if (i == -1) {
            ((AtomicBoolean) aCListenerS247S0200000_12.l0).set(true);
            Function0 function0 = (Function0) aCListenerS247S0200000_12.l1;
            if (function0 != null) {
                function0.invoke();
            }
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$8(ACListenerS247S0200000_12 aCListenerS247S0200000_12, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        CreativePermissionManager.LJJ((Context) aCListenerS247S0200000_12.l0, null);
        ((Function0) aCListenerS247S0200000_12.l1).invoke();
    }

    public static final void onClick$9(ACListenerS247S0200000_12 aCListenerS247S0200000_12, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        CreativePermissionManager.LJJ((Context) aCListenerS247S0200000_12.l0, null);
        ((Function0) aCListenerS247S0200000_12.l1).invoke();
    }

    public static final void onClick$6(ACListenerS247S0200000_12 aCListenerS247S0200000_12, DialogInterface dialogInterface, int i) {
        Intent intentLIZIZ = PlatformAbility.LIZIZ.getPermission().LIZIZ();
        if (intentLIZIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Context) aCListenerS247S0200000_12.l0, intentLIZIZ);
        } else {
            FactoryPermissionUtils.openSettingActivity((Context) aCListenerS247S0200000_12.l0);
        }
        Function0 function0 = (Function0) aCListenerS247S0200000_12.l1;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$5(ACListenerS247S0200000_12 aCListenerS247S0200000_12, DialogInterface dialogInterface, int i) {
        if (i != 1) {
            if (i == 2) {
                FileDownloadAndScanViewModel fileDownloadAndScanViewModelH4 = ((FileDownloadAndScanActivity) aCListenerS247S0200000_12.l0).h4();
                fileDownloadAndScanViewModelH4.getClass();
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                InterfaceC536340Ktx permission = PlatformAbility.LIZIZ.getPermission();
                Intrinsics.checkNotNull(validTopActivity);
                permission.LIZLLL(validTopActivity, new ALambdaS941S0100000_4(validTopActivity, 60), new ALambdaS633S0200000_12(fileDownloadAndScanViewModelH4, validTopActivity, 4));
                ((FileScanMenuMoreDialog) aCListenerS247S0200000_12.l1).dismiss();
                return;
            }
            return;
        }
        ((FileDownloadAndScanActivity) aCListenerS247S0200000_12.l0).h4().al1((FileDownloadAndScanActivity) aCListenerS247S0200000_12.l0);
    }
}

package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Rx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20563815Rx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentManager fragmentManager) {
        Fragment fragmentFindFragmentByTag;
        if (fragmentManager != null && (fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("PRODUCT_COMMENT")) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            EventBusWrapper.post(new C0O6J(false));
        }
    }

    public static boolean LIZIZ(Context context, FragmentManager fragmentManager) {
        Object value;
        Fragment fragmentFindFragmentByTag;
        Object value2;
        Intrinsics.checkNotNullParameter(context, "context");
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_comment_back_press_adapt", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_comment_back_press_adapt", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_comment_back_press_adapt", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (((Boolean) hostSettings).booleanValue()) {
            CommentService.LIZ.getClass();
            if (CommentServiceImpl.LLLL().LJJLJ(context)) {
                return false;
            }
        }
        if (fragmentManager != null && (fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("PRODUCT_COMMENT")) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            EventBusWrapper.post(new C0O6J(false));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x046d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x055f  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(int r37, com.bytedance.android.shopping.anchorv3.comment.model.CommentParams r38, androidx.fragment.app.FragmentManager r39, boolean r40, android.content.Context r41) {
        /*
            Method dump skipped, instructions count: 1491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20563815Rx.LIZJ(int, com.bytedance.android.shopping.anchorv3.comment.model.CommentParams, androidx.fragment.app.FragmentManager, boolean, android.content.Context):void");
    }
}

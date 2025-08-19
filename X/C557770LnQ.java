package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMShootTogetherCardDetailDialog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LnQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557770LnQ {
    public static IMShootTogetherCardDetailDialog LIZ(Message message, String enterFrom, String enterMethod, int i) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMShootTogetherCardDetailDialog, messageId=");
        sb.append(message.getMsgId());
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        IMShootTogetherCardDetailDialog iMShootTogetherCardDetailDialog = new IMShootTogetherCardDetailDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable(PushMessageHelper.KEY_MESSAGE, message);
        bundle.putSerializable("key_enter_from", enterFrom);
        bundle.putSerializable("key_enter_method", enterMethod);
        bundle.putSerializable("key_from_panel", Integer.valueOf(i));
        iMShootTogetherCardDetailDialog.setArguments(bundle);
        return iMShootTogetherCardDetailDialog;
    }

    public static void LIZIZ(Message message, String enterFrom, String enterMethod, int i) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMShootTogetherCardDetailDialog, messageId=");
        sb.append(message.getMsgId());
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNull(topActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        IMShootTogetherCardDetailDialog.Companion.getClass();
        IMShootTogetherCardDetailDialog iMShootTogetherCardDetailDialogLIZ = LIZ(message, enterFrom, enterMethod, i);
        FragmentManager supportFragmentManager = ((FragmentActivity) topActivity).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        C1389640m9n.LIZ(supportFragmentManager, iMShootTogetherCardDetailDialogLIZ, "ShootTogetherViewHolder");
    }
}

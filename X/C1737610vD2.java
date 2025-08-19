package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiXEmojiEnableExperiment;
import com.ss.android.ugc.aweme.emoji.experiment.EmojiXEmojiSetting;
import com.ss.android.ugc.aweme.emoji.model.XEmojiRawData;
import com.ss.android.ugc.aweme.emoji.xemoji.generate.XEmojiComposeActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737610vD2 {
    public static final C1737610vD2 LIZ = new C1737610vD2();

    public final XEmojiRawData LIZJ() {
        return C1741630vJW.LIZIZ.getValue();
    }

    public final boolean LIZLLL() {
        if (EmojiXEmojiSetting.LIZ().LJ() == 1) {
            return true;
        }
        return false;
    }

    public final void LIZ() {
        ReentrantReadWriteLock reentrantReadWriteLock = C1741630vJW.LIZ;
        IMLog.i("EmoticonSourceManager", "清理自拍表情数据");
        C1741630vJW.LIZIZ.postValue(null);
        C1741630vJW.LIZIZ = new MutableLiveData<>();
    }

    public final boolean LJ() {
        if (((Number) EmojiXEmojiEnableExperiment.LIZ.getValue()).intValue() != 1) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PlatformAbility.LIZIZ.getEmoji().LIZLLL(context, "click_im_anchor", false, null);
    }

    public final void LJFF(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intent intent = new Intent(activity, (Class<?>) XEmojiComposeActivity.class);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}

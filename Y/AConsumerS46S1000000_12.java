package Y;

import android.app.Activity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApi;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.functions.Consumer;

/* loaded from: classes5.dex */
public class AConsumerS46S1000000_12 implements Consumer {
    public final int $t;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public AConsumerS46S1000000_12(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final void accept$0(AConsumerS46S1000000_12 aConsumerS46S1000000_12, Object obj) {
        String str = aConsumerS46S1000000_12.s0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("copyFileAndUploadNew, copy image success, srcPath:");
        sb.append(str);
        ALog.i("HostUploadMultiFileWithProgressAbility", StringBuilderCache.release(sb));
    }

    public static final void accept$1(AConsumerS46S1000000_12 aConsumerS46S1000000_12, Object obj) {
        String str = aConsumerS46S1000000_12.s0;
        CommonNetApi commonNetApi = CommonNetApiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMixPhotoShareInfo successful: ");
        sb.append(str);
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
    }

    public static final void accept$2(AConsumerS46S1000000_12 aConsumerS46S1000000_12, Object obj) {
        Long lValueOf;
        String errorMsg;
        Activity topActivity;
        String str = aConsumerS46S1000000_12.s0;
        Throwable th = (Throwable) obj;
        CommonNetApi commonNetApi = CommonNetApiUtil.LIZ;
        if (th instanceof ApiServerException) {
            lValueOf = Long.valueOf(r5.getErrorCode());
            errorMsg = ((ApiServerException) th).getErrorMsg();
            if (errorMsg != null && !errorMsg.isEmpty() && (topActivity = ActivityStack.getTopActivity()) != null) {
                DuxToastV2.INSTANCE.LJIIIIZZ(topActivity, errorMsg);
            }
        } else {
            lValueOf = null;
            errorMsg = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMixPhotoShareInfo failed: ");
        sb.append(lValueOf);
        sb.append(" : ");
        sb.append(errorMsg);
        sb.append(" : ");
        sb.append(str);
        ShootTogetherHelper.LJIILL(StringBuilderCache.release(sb));
    }
}

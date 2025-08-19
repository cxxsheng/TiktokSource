package Y;

import X.C0HDD;
import X.C0L29;
import X.C0L2A;
import X.C0L2B;
import X.C536980Kuz;
import android.app.Activity;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileWithProgressAbility;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeLongLinkServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AConsumerS179S0000000_12 implements Consumer {
    public final int $t;

    public static final void accept$8(AConsumerS179S0000000_12 aConsumerS179S0000000_12, Object obj) {
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                C536980Kuz.p1;
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                HostUploadMultiFileWithProgressAbility.LJJIJIIJIL;
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
        }
    }

    public AConsumerS179S0000000_12(int i) {
        this.$t = i;
    }

    public static final void accept$3(AConsumerS179S0000000_12 aConsumerS179S0000000_12, Object obj) {
        ALog.e("HostUploadMultiFileAbility", (Throwable) obj);
    }

    public static final void accept$6(AConsumerS179S0000000_12 aConsumerS179S0000000_12, Object obj) {
        ALog.e("HostUploadMultiFileWithProgressAbility", (Throwable) obj);
    }

    public static final void accept$0(AConsumerS179S0000000_12 aConsumerS179S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("copyFileAndUploadNew, copy image failed, error msg:");
        sb.append(((Throwable) obj).getMessage());
        ALog.i("HostUploadMultiFileWithProgressAbility", StringBuilderCache.release(sb));
    }

    public static final void accept$2(AConsumerS179S0000000_12 aConsumerS179S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("copyFileAndUploadNew, copy image failed, error msg: ");
        sb.append(((Throwable) obj).getMessage());
        ALog.i("HostUploadMultiFileWithProgressAbility", StringBuilderCache.release(sb));
    }

    public static final void accept$4(AConsumerS179S0000000_12 aConsumerS179S0000000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("copyFileAndUpload, copy failed, error msg: ");
        sb.append(((Throwable) obj).getMessage());
        ALog.i("HostUploadMultiFileWithProgressAbility", StringBuilderCache.release(sb));
    }

    public static final void accept$9(AConsumerS179S0000000_12 aConsumerS179S0000000_12, Object obj) {
        Throwable illegalStateException = (Throwable) obj;
        if (illegalStateException == null) {
            illegalStateException = new IllegalStateException("unknown error");
        }
        CrashlyticsWrapper.log("Live", Log.getStackTraceString(illegalStateException));
    }

    public static final void accept$7(AConsumerS179S0000000_12 aConsumerS179S0000000_12, Object obj) {
        Activity context = (Activity) obj;
        DowngradeLongLinkServiceImpl.LIZJ().LIZIZ();
        Intrinsics.checkNotNullParameter(context, "context");
        if (C0L29.LIZ) {
            C0L29.LIZ = false;
            C0L2B c0l2b = ((C0L2A) ViewModelProviders.of((FragmentActivity) context).get(C0L2A.class)).a;
            if (c0l2b != null) {
                if (C0HDD.LIZJ(context)) {
                    c0l2b.onPermissionGranted();
                } else {
                    c0l2b.onPermissionDenied();
                }
            }
        }
    }
}

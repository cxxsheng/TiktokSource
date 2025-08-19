package Y;

import X.C1579790r6U;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.android.livesdk.utils.FileUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class AOSubscribeS35S1000000_15 implements ObservableOnSubscribe {
    public final int $t;
    public String s0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<String> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS35S1000000_15(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final void subscribe$1(AOSubscribeS35S1000000_15 aOSubscribeS35S1000000_15, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Bitmap bitmapFromSD = BitmapUtils.getBitmapFromSD(aOSubscribeS35S1000000_15.s0);
        if (bitmapFromSD != null) {
            it.onNext(C1579790r6U.LIZ(bitmapFromSD));
            it.onComplete();
        }
        it.onComplete();
    }

    public static final void subscribe$0(AOSubscribeS35S1000000_15 aOSubscribeS35S1000000_15, ObservableEmitter observableEmitter) {
        if (!TextUtils.isEmpty(aOSubscribeS35S1000000_15.s0)) {
            File file = new File(aOSubscribeS35S1000000_15.s0);
            if (file.exists()) {
                String parent = file.getParent();
                try {
                    FileUtil.unZipFolder(file.getPath(), parent);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv107.LiveResourceDownloadService$1", "sub1", "java/io/IOException", ProfileManager.VERSION);
                    parent = "IOException";
                }
                observableEmitter.onNext(parent);
                return;
            }
            observableEmitter.onNext("");
            return;
        }
        observableEmitter.onNext("");
    }
}

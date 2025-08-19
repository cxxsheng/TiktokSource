package X;

import Y.AConsumerS92S0100000_4;
import com.ss.android.ugc.aweme.ml.video.setting.UserSettings;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S1001000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09CK, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09CK {
    public final String LIZ = "long_video_play_skip";
    public int LIZIZ;

    public C09CK() {
        UserSettings.Api api = UserSettings.LIZ;
        this.LIZIZ = UserSettings.LIZ().getInt("long_video_play_skip", 0);
    }

    public final void LIZ(int i) {
        if (i == this.LIZIZ) {
            return;
        }
        this.LIZIZ = i;
        UserSettings.Api api = UserSettings.LIZ;
        String field = this.LIZ;
        Intrinsics.checkNotNullParameter(field, "field");
        UserSettings.LIZ().storeInt(field, i);
        String field2 = this.LIZ;
        Intrinsics.checkNotNullParameter(field2, "field");
        UserSettings.LIZ.setItem(field2, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS10S1001000_4(field2, i, 3), 28), new AConsumerS92S0100000_4((Function1) new ALambdaS10S1001000_4(field2, i, 4), 28));
    }
}

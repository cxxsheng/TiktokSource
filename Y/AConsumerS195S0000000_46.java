package Y;

import com.ss.android.ugc.aweme.profile.ui.UpdateAvatarDialog;
import io.reactivex.functions.Consumer;

/* loaded from: classes42.dex */
public class AConsumerS195S0000000_46 implements Consumer {
    public final int $t;

    public static final void accept$0(AConsumerS195S0000000_46 aConsumerS195S0000000_46, Object obj) {
        UpdateAvatarDialog.lambda$updateUserInfo$7((Throwable) obj);
    }

    public static final void accept$1(AConsumerS195S0000000_46 aConsumerS195S0000000_46, Object obj) {
        UpdateAvatarDialog.lambda$updateUserInfo$4((Throwable) obj);
    }

    public static final void accept$2(AConsumerS195S0000000_46 aConsumerS195S0000000_46, Object obj) {
    }

    public static final void accept$3(AConsumerS195S0000000_46 aConsumerS195S0000000_46, Object obj) {
    }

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
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public AConsumerS195S0000000_46(int i) {
        this.$t = i;
    }
}

package Y;

import X.InterfaceC1754890veu;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.share.ImageSharePackage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public class AObjectS324S0100000_34 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public AObjectS324S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$1(AObjectS324S0100000_34 aObjectS324S0100000_34, Object obj) {
        ((InterfaceC1754890veu) aObjectS324S0100000_34.l0).LIZ((IMUser) obj);
        return null;
    }

    public static final Object invoke$2(AObjectS324S0100000_34 aObjectS324S0100000_34, Object obj) {
        ((Runnable) aObjectS324S0100000_34.l0).run();
        return null;
    }

    public static final Object invoke$3(AObjectS324S0100000_34 aObjectS324S0100000_34, Object obj) {
        ((Runnable) aObjectS324S0100000_34.l0).run();
        return null;
    }

    public static final Object invoke$4(AObjectS324S0100000_34 aObjectS324S0100000_34, Object obj) {
        ((InterfaceC1754890veu) aObjectS324S0100000_34.l0).LIZ((IMUser) obj);
        return null;
    }

    public static final Object invoke$0(AObjectS324S0100000_34 aObjectS324S0100000_34, Object obj) {
        boolean z;
        Callback callback = (Callback) aObjectS324S0100000_34.l0;
        if (obj == null) {
            z = true;
        } else {
            z = false;
        }
        callback.run(Boolean.valueOf(z));
        return null;
    }

    public static final Object invoke$5(AObjectS324S0100000_34 aObjectS324S0100000_34, Object obj) {
        String str = (String) obj;
        if (!TextUtils.isEmpty(str)) {
            IMLog.i("live as StoryPictureContent");
            ((BaseContent[]) aObjectS324S0100000_34.l0)[0] = StoryPictureContent.fromSharePackage(ImageSharePackage.a.LIZ(str, "", ""));
        }
        return Unit.INSTANCE;
    }
}

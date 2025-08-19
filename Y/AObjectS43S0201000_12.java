package Y;

import X.C540020Kzt;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class AObjectS43S0201000_12 implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    public static final Object invoke$2(AObjectS43S0201000_12 aObjectS43S0201000_12, Object obj) {
        return H5UploadFileMethod.lambda$startGalleryActivityReal$2((Activity) aObjectS43S0201000_12.l0, (Bundle) aObjectS43S0201000_12.l1, aObjectS43S0201000_12.i2, (IExternalService) obj);
    }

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
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS43S0201000_12 aObjectS43S0201000_12, Object obj) {
        ((IExternalService) obj).albumService().startChooseMediaActivityForResult((Fragment) aObjectS43S0201000_12.l0, (Bundle) aObjectS43S0201000_12.l1, aObjectS43S0201000_12.i2);
        return null;
    }

    public static final Object invoke$1(AObjectS43S0201000_12 aObjectS43S0201000_12, Object obj) {
        ((IExternalService) obj).albumService().startChooseMediaActivityForResult((Activity) aObjectS43S0201000_12.l0, (Bundle) aObjectS43S0201000_12.l1, aObjectS43S0201000_12.i2);
        return null;
    }

    public static final Object invoke$3(AObjectS43S0201000_12 aObjectS43S0201000_12, Object obj) {
        ((IExternalService) obj).albumService().startChooseMediaActivityForResult((Activity) aObjectS43S0201000_12.l0, (Bundle) aObjectS43S0201000_12.l1, aObjectS43S0201000_12.i2);
        return null;
    }

    public static final Object invoke$4(AObjectS43S0201000_12 aObjectS43S0201000_12, Object obj) {
        C540020Kzt c540020Kzt = (C540020Kzt) aObjectS43S0201000_12.l0;
        Bundle bundle = (Bundle) aObjectS43S0201000_12.l1;
        int i = aObjectS43S0201000_12.i2;
        IExternalService iExternalService = (IExternalService) obj;
        if (c540020Kzt.LJ != null) {
            iExternalService.albumService().startChooseMediaActivityForResult(c540020Kzt.LJ, bundle, i);
            return null;
        }
        iExternalService.albumService().startChooseMediaActivityForResult(c540020Kzt.LIZJ, bundle, i);
        return null;
    }

    public AObjectS43S0201000_12(Activity activity, Bundle bundle, int i) {
        this.$t = i;
        this.l0 = activity;
        this.l1 = bundle;
        this.i2 = 10003;
    }

    public AObjectS43S0201000_12(Fragment fragment, Bundle bundle, int i) {
        this.$t = i;
        this.l0 = fragment;
        this.l1 = bundle;
        this.i2 = 10003;
    }

    public AObjectS43S0201000_12(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj2;
        this.l1 = obj;
        this.i2 = i;
    }
}

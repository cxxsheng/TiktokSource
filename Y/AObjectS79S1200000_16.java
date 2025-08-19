package Y;

import X.C2268221DjV;
import X.C702060RYz;
import X.InterfaceC676180QXl;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.ui.fragment.MvImageChooseAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public class AObjectS79S1200000_16 implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS79S1200000_16 aObjectS79S1200000_16) {
        C702060RYz.LJIILJJIL((Activity) aObjectS79S1200000_16.l1, (Intent) aObjectS79S1200000_16.l2, aObjectS79S1200000_16.s0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS79S1200000_16 aObjectS79S1200000_16) {
        MvImageChooseAdapter mvImageChooseAdapter = (MvImageChooseAdapter) aObjectS79S1200000_16.l1;
        MyMediaModel myMediaModel = (MyMediaModel) aObjectS79S1200000_16.l2;
        String str = aObjectS79S1200000_16.s0;
        mvImageChooseAdapter.getClass();
        InterfaceC676180QXl interfaceC676180QXlLJJL = C2268221DjV.LIZ().LJJL();
        Context context = mvImageChooseAdapter.g;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(myMediaModel.getFileLocalUriPath());
        sb.append(" : ");
        sb.append(str);
        interfaceC676180QXlLJJL.LIZ(context, StringBuilderCache.release(sb));
        return null;
    }

    public AObjectS79S1200000_16(Activity activity, Intent intent, String str, int i) {
        this.$t = i;
        this.l1 = activity;
        this.l2 = intent;
        this.s0 = str;
    }

    public AObjectS79S1200000_16(MvImageChooseAdapter mvImageChooseAdapter, MyMediaModel myMediaModel, String str, int i, int i2) {
        this.$t = i2;
        this.l1 = mvImageChooseAdapter;
        this.l2 = myMediaModel;
        this.s0 = str;
    }
}

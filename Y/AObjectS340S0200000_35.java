package Y;

import android.content.Context;
import com.bytedance.android.live.core.utils.TTLiveFileProvider;
import java.io.File;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class AObjectS340S0200000_35 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$0(AObjectS340S0200000_35 aObjectS340S0200000_35) {
        return TTLiveFileProvider.lambda$getUri$0((Context) aObjectS340S0200000_35.l0, (File) aObjectS340S0200000_35.l1);
    }

    public static final Object invoke$1(AObjectS340S0200000_35 aObjectS340S0200000_35) {
        return TTLiveFileProvider.lambda$getUri$1((Context) aObjectS340S0200000_35.l0, (File) aObjectS340S0200000_35.l1);
    }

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

    public AObjectS340S0200000_35(Context context, File file, int i) {
        this.$t = i;
        this.l0 = context;
        this.l1 = file;
    }
}

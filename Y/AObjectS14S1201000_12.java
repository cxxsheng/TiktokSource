package Y;

import X.C536860Kun;
import android.app.Activity;
import android.content.Context;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class AObjectS14S1201000_12 implements Function1 {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    public static final Object invoke$0(AObjectS14S1201000_12 aObjectS14S1201000_12, Object obj) {
        return ((H5UploadFileMethod) aObjectS14S1201000_12.l1).lambda$call$0((Context) aObjectS14S1201000_12.l2, aObjectS14S1201000_12.i3, aObjectS14S1201000_12.s0, (IExternalService) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS14S1201000_12 aObjectS14S1201000_12, Object obj) {
        final C536860Kun c536860Kun = (C536860Kun) aObjectS14S1201000_12.l1;
        final Context context = (Context) aObjectS14S1201000_12.l2;
        final int i = aObjectS14S1201000_12.i3;
        final String str = aObjectS14S1201000_12.s0;
        c536860Kun.getClass();
        ((IExternalService) obj).asyncService("take_photo_or_pick_images", new IExternalService.ServiceLoadCallback() { // from class: X.0Kur
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                c536860Kun.L = new JSONObject();
                c536860Kun.f1631O = new ArrayList<>();
                c536860Kun.Q = new ArrayList<>();
                C536860Kun c536860Kun2 = c536860Kun;
                int i2 = 0;
                c536860Kun2.P = 0;
                boolean z = c536860Kun2.B;
                IRecordService iRecordServiceRecordService = asyncAVService.uiService().recordService();
                Activity activity = (Activity) context;
                C536860Kun c536860Kun3 = c536860Kun;
                int i3 = c536860Kun3.f;
                int i4 = c536860Kun3.K;
                if (i != 0) {
                    i2 = 3;
                }
                iRecordServiceRecordService.startRecordAndChooseMediaFromGallery(activity, BuildConfig.VERSION_CODE, i3, i4, z ? 1 : 0, i2, str, UGCMonitor.TYPE_VIDEO.equals(c536860Kun3.R));
            }
        });
        return null;
    }

    public AObjectS14S1201000_12(Object obj, Object obj2, int i, String str, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.l2 = obj2;
        this.i3 = i;
        this.s0 = str;
    }
}

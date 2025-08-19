package Y;

import com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveTaskServiceImpl;
import com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;

/* loaded from: classes19.dex */
public class AActionS588S0100000_25 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$1(AActionS588S0100000_25 aActionS588S0100000_25) {
        Disposable disposable = ((UploadStrokeTaskComponent) aActionS588S0100000_25.l0).d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$0(AActionS588S0100000_25 aActionS588S0100000_25) {
        Disposable disposable;
        Disposable disposable2 = ((WidgetIncentiveTaskServiceImpl) aActionS588S0100000_25.l0).LIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = ((WidgetIncentiveTaskServiceImpl) aActionS588S0100000_25.l0).LIZ) != null) {
            disposable.dispose();
        }
    }

    public AActionS588S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}

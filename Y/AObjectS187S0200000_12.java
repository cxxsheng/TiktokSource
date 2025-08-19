package Y;

import X.C536860Kun;
import X.C536980Kuz;
import Y.ACallableS397S0100000_10;
import android.app.Activity;
import android.os.Bundle;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.media.i;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class AObjectS187S0200000_12 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$2(AObjectS187S0200000_12 aObjectS187S0200000_12, Object obj) {
        return ((H5UploadFileMethod) aObjectS187S0200000_12.l0).lambda$compressUploadImageTask$6((TaskCompletionSource) aObjectS187S0200000_12.l1, (IExternalService) obj);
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
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS187S0200000_12 aObjectS187S0200000_12, Object obj) {
        ((C536980Kuz) aObjectS187S0200000_12.l0).LJFF((List) obj, (Function0) aObjectS187S0200000_12.l1);
        return null;
    }

    public static final Object invoke$4(AObjectS187S0200000_12 aObjectS187S0200000_12, Object obj) {
        ACListenerS540S0100000_12 aCListenerS540S0100000_12 = (ACListenerS540S0100000_12) aObjectS187S0200000_12.l0;
        final Activity activity = (Activity) aObjectS187S0200000_12.l1;
        aCListenerS540S0100000_12.getClass();
        ((IExternalService) obj).asyncService(activity, "LiveWallPaperUtil", new SimpleServiceLoadCallback() { // from class: X.0Jcy
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j) {
                Task.callInBackground(new ACallableS397S0100000_10(activity, 16));
            }
        });
        return null;
    }

    public static final Object invoke$0(AObjectS187S0200000_12 aObjectS187S0200000_12, Object obj) {
        C536980Kuz c536980Kuz = (C536980Kuz) aObjectS187S0200000_12.l0;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aObjectS187S0200000_12.l1;
        c536980Kuz.getClass();
        IAVProcessService iAVProcessServiceProcessService = ((IExternalService) obj).abilityService().processService();
        String str = c536980Kuz.c;
        Objects.requireNonNull(taskCompletionSource);
        iAVProcessServiceProcessService.compressPhoto(str, 216, 384, new IAVProcessService.IProcessCallback() { // from class: X.0Kv7
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
            public final void finish(Object obj2) {
                taskCompletionSource.trySetResult(obj2);
            }
        });
        return null;
    }

    public static final Object invoke$3(AObjectS187S0200000_12 aObjectS187S0200000_12, Object obj) {
        C536860Kun c536860Kun = (C536860Kun) aObjectS187S0200000_12.l0;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aObjectS187S0200000_12.l1;
        c536860Kun.getClass();
        IAVProcessService iAVProcessServiceProcessService = ((IExternalService) obj).abilityService().processService();
        String str = c536860Kun.d;
        Objects.requireNonNull(taskCompletionSource);
        iAVProcessServiceProcessService.compressPhoto(str, 216, 384, new IAVProcessService.IProcessCallback() { // from class: X.0Kuv
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
            public final void finish(Object obj2) {
                taskCompletionSource.trySetResult(obj2);
            }
        });
        return null;
    }

    public static final Object invoke$6(AObjectS187S0200000_12 aObjectS187S0200000_12, Object obj) {
        i iVar = (i) aObjectS187S0200000_12.l0;
        Bundle bundle = (Bundle) aObjectS187S0200000_12.l1;
        IExternalService iExternalService = (IExternalService) obj;
        if (iVar.LIZIZ != null) {
            iExternalService.albumService().startChooseMediaActivityForResult(iVar.LIZIZ, bundle, 10013);
            return null;
        }
        iExternalService.albumService().startChooseMediaActivityForResult(iVar.LIZ, bundle, 10013);
        return null;
    }

    public static final Object invoke$5(AObjectS187S0200000_12 aObjectS187S0200000_12, Object obj) {
        i iVar = (i) aObjectS187S0200000_12.l0;
        Creation creation = (Creation) aObjectS187S0200000_12.l1;
        if (iVar.LIZIZ != null) {
            IExternalService.Companion.getOrDefault().composerService().startAlbum(iVar.LIZIZ, creation.getAlbum(), creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return null;
        }
        IExternalService.Companion.getOrDefault().composerService().startAlbum(iVar.LIZ, creation.getAlbum(), creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
        return null;
    }

    public AObjectS187S0200000_12(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}

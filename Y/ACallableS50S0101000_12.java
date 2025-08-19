package Y;

import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseActivity;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS116S0101000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public class ACallableS50S0101000_12 implements Callable {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.List] */
    public static final Object call$0(ACallableS50S0101000_12 aCallableS50S0101000_12) {
        System.currentTimeMillis();
        ((ImageChooseActivity) aCallableS50S0101000_12.l0).p = true;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt__CollectionsKt.emptyList();
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS116S0101000_12((ImageChooseActivity) aCallableS50S0101000_12.l0, aCallableS50S0101000_12.i1, 7)).onComplete(new ALambdaS485S0200000_12(objectRef, (Ref.ObjectRef<List<MediaModel>>) aCallableS50S0101000_12.l0, (ImageChooseActivity) 110));
        return objectRef.element;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.List] */
    public static final Object call$1(ACallableS50S0101000_12 aCallableS50S0101000_12) {
        System.currentTimeMillis();
        ((ImageChooseUploadActivity) aCallableS50S0101000_12.l0).q = true;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CollectionsKt__CollectionsKt.emptyList();
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS116S0101000_12((ImageChooseUploadActivity) aCallableS50S0101000_12.l0, aCallableS50S0101000_12.i1, 8)).onComplete(new ALambdaS485S0200000_12(objectRef, (Ref.ObjectRef<List<MediaModel>>) aCallableS50S0101000_12.l0, (ImageChooseUploadActivity) 111));
        return objectRef.element;
    }

    public ACallableS50S0101000_12(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}

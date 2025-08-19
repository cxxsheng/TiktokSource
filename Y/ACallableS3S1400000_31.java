package Y;

import android.net.Uri;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import java.io.InputStream;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes26.dex */
public class ACallableS3S1400000_31 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS3S1400000_31 aCallableS3S1400000_31) {
        ((LynxKitView) aCallableS3S1400000_31.l1).LJIIIIZZ(aCallableS3S1400000_31.s0, (ResourceInfo) aCallableS3S1400000_31.l2, (TaskConfig) aCallableS3S1400000_31.l3, (IBulletLifeCycle) aCallableS3S1400000_31.l4);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS3S1400000_31 aCallableS3S1400000_31) {
        ((LynxKitView) aCallableS3S1400000_31.l1).LJIIIIZZ(aCallableS3S1400000_31.s0, (ResourceInfo) aCallableS3S1400000_31.l2, (TaskConfig) aCallableS3S1400000_31.l3, (IBulletLifeCycle) aCallableS3S1400000_31.l4);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS3S1400000_31 aCallableS3S1400000_31) throws Throwable {
        ((LynxKitView) aCallableS3S1400000_31.l1).getDelegate().setDebugInitialData(new String(ByteStreamsKt.readBytes((InputStream) aCallableS3S1400000_31.l2), Charsets.UTF_8));
        LynxKitView lynxKitView = (LynxKitView) aCallableS3S1400000_31.l1;
        Uri uri = (Uri) aCallableS3S1400000_31.l3;
        Intrinsics.checkNotNullExpressionValue(uri, "uri");
        lynxKitView.LJII(uri, aCallableS3S1400000_31.s0, (IBulletLifeCycle) aCallableS3S1400000_31.l4);
        return Unit.INSTANCE;
    }

    public ACallableS3S1400000_31(Object obj, Object obj2, Object obj3, String str, Object obj4, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.s0 = str;
        this.l4 = obj4;
    }
}

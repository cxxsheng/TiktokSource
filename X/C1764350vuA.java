package X;

import com.bytedance.creativex.camerakit.camera.recorder.bizapi.BizApiRecorderCallbackRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VERecorderCommonCallBack;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0vuA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764350vuA implements VERecorderCommonCallBack {
    public final /* synthetic */ BizApiRecorderCallbackRegistry a;

    public C1764350vuA(BizApiRecorderCallbackRegistry bizApiRecorderCallbackRegistry) {
        this.a = bizApiRecorderCallbackRegistry;
    }

    @Override // com.ss.android.vesdk.VERecorderCommonCallBack
    public final void onError(int i, int i2, double d, String str) {
        Function1<? super Integer, Unit> function1 = this.a.LJI;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(i2));
        }
        this.a.LJIIL(i, i2, str);
    }

    @Override // com.ss.android.vesdk.VERecorderCommonCallBack
    public final void onInfo(int i, int i2, double d, String str, Object obj) {
        Function1<? super Integer, Unit> function1;
        int i3;
        int i4 = VEInfo.TE_RECORD_INFO_VIDEO_HW_ENCODER_INIT;
        if (i == i4) {
            BizApiRecorderCallbackRegistry bizApiRecorderCallbackRegistry = this.a;
            if (i2 == 0) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            Iterator<InterfaceC1764440vuJ> it = bizApiRecorderCallbackRegistry.LJIIJJI().iterator();
            while (it.hasNext()) {
                InterfaceC1764440vuJ next = it.next();
                if (bizApiRecorderCallbackRegistry.LIZIZ.LJIIL().invoke().booleanValue()) {
                    next.LIZ(i3 ^ 1);
                } else {
                    next.LIZ(i3);
                }
            }
        } else if (i == VEInfo.TE_RECORD_INFO_ENGINE_START) {
            BizApiRecorderCallbackRegistry bizApiRecorderCallbackRegistry2 = this.a;
            bizApiRecorderCallbackRegistry2.getClass();
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VEListener: CameraKit & VEBusinessApi, veOnNativeInit, ret=");
            sb.append(i2);
            sb.append(", nativeInitListeners: ");
            sb.append(bizApiRecorderCallbackRegistry2.LJIIJJI().isEmpty());
            c705580RfF.logD(StringBuilderCache.release(sb));
            Iterator<InterfaceC1764440vuJ> it2 = bizApiRecorderCallbackRegistry2.LJIIJJI().iterator();
            while (it2.hasNext()) {
                it2.next().LIZIZ(i2);
            }
        } else if (i == i4 && i2 != 0 && (function1 = this.a.LJI) != null) {
            function1.invoke(Integer.valueOf(i2));
        }
        this.a.LJIIL(i, i2, str);
    }
}

package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.android.live.ai.impl.recognition.vision.task.DetectTaskException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.bean.PTYCvMat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Zm6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC913670Zm6 extends AbstractC913640Zm3 {
    public CallbackRunnable _d_p;
    public final long f;

    public abstract Triple<C0UVG, C912420Zk5, String> LIZ(PTYCvMat pTYCvMat);

    @Override // X.AbstractC913640Zm3, java.lang.Runnable
    public final void run() {
        PTYCvMat pTYCvMat;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.e.LIZIZ = jCurrentTimeMillis - this.f;
        this.d.LIZJ(this);
        if (this.c != null) {
            pTYCvMat = new PTYCvMat(this.c, null);
        } else {
            byte[] bArr = this.b;
            if (bArr != null) {
                this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, bArr.length);
                pTYCvMat = new PTYCvMat(this.c, null);
            } else {
                pTYCvMat = null;
            }
        }
        this.e.LIZ = System.currentTimeMillis() - jCurrentTimeMillis;
        if (pTYCvMat == null) {
            this.d.LIZ(this, new DetectTaskException("cvmat is null"), new AlgorithmPackageInfo((String) null, (String) null, 7));
            return;
        }
        Triple<C0UVG, C912420Zk5, String> tripleLIZ = LIZ(pTYCvMat);
        C912500ZkD.LIZ().LIZ(tripleLIZ.getThird(), tripleLIZ.getFirst(), tripleLIZ.getSecond(), new InterfaceC912490ZkC() { // from class: X.0Zm4
            @Override // X.InterfaceC912490ZkC
            public final void LIZ(boolean z, C912200Zjj error, C912190Zji outputData, AlgorithmPackageInfo packageInfo, boolean z2) {
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(outputData, "outputData");
                Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
                this.LIZ.e.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
                if (z) {
                    JSONObject jSONObject = outputData.LIZ;
                    if (jSONObject == null) {
                        AbstractC913670Zm6 abstractC913670Zm6 = this.LIZ;
                        abstractC913670Zm6.d.LIZ(abstractC913670Zm6, new DetectTaskException("jsonObject is null"), packageInfo);
                        return;
                    } else {
                        AbstractC913670Zm6 abstractC913670Zm62 = this.LIZ;
                        abstractC913670Zm62.d.LIZIZ(abstractC913670Zm62, jSONObject, packageInfo);
                        return;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("image detect failed, msg= ");
                sb.append(error.LIZJ);
                DetectTaskException detectTaskException = new DetectTaskException(StringBuilderCache.release(sb));
                AbstractC913670Zm6 abstractC913670Zm63 = this.LIZ;
                abstractC913670Zm63.d.LIZ(abstractC913670Zm63, detectTaskException, packageInfo);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC913670Zm6(int i, Bitmap bitmap, C913630Zm2 callback, byte[] bArr) {
        super(i, bitmap, callback, bArr);
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f = System.currentTimeMillis();
    }
}

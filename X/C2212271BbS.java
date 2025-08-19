package X;

import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.api.IBindSdkInfoListener;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;

/* renamed from: X.1BbS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2212271BbS implements IBindSdkInfoListener {
    public final /* synthetic */ IBindSdkInfoListener LIZ;
    public final /* synthetic */ C2212041Bb5 LIZIZ;

    @Override // com.byted.cast.common.api.IBindSdkInfoListener
    public final void onByteCastSuccess() throws JSONException {
        this.LIZ.onByteCastSuccess();
        ContextManager.getMonitor(this.LIZIZ.LJJIL).sendSinkEvent("ByteCast_BindSdk_Info_Success", "");
    }

    @Override // com.byted.cast.common.api.IBindSdkInfoListener
    public final void onLelinkSuccess() throws JSONException {
        this.LIZ.onLelinkSuccess();
        ContextManager.getMonitor(this.LIZIZ.LJJIL).sendSinkEvent("ByteCast_BindSdk_Lelink_Success", "");
    }

    public C2212271BbS(C2212041Bb5 c2212041Bb5, IBindSdkInfoListener iBindSdkInfoListener) {
        this.LIZIZ = c2212041Bb5;
        this.LIZ = iBindSdkInfoListener;
    }

    @Override // com.byted.cast.common.api.IBindSdkInfoListener
    public final void onByteCastFail(int i, String str, Exception exc) throws JSONException {
        this.LIZ.onByteCastFail(i, str, exc);
        CastMonitor monitor = ContextManager.getMonitor(this.LIZIZ.LJJIL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errCode:");
        sb.append(i);
        sb.append(", errMsg:");
        sb.append(str);
        sb.append(", e:");
        sb.append(exc);
        monitor.sendSinkEvent("ByteCast_BindSdk_Info_Failure", StringBuilderCache.release(sb));
    }

    @Override // com.byted.cast.common.api.IBindSdkInfoListener
    public final void onLelinkFail(int i, String str, Exception exc) throws JSONException {
        this.LIZ.onLelinkFail(i, str, exc);
        CastMonitor monitor = ContextManager.getMonitor(this.LIZIZ.LJJIL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errCode:");
        sb.append(i);
        sb.append(", errMsg:");
        sb.append(str);
        sb.append(", e:");
        sb.append(exc);
        monitor.sendSinkEvent("ByteCast_BindSdk_Lelink_Failure", StringBuilderCache.release(sb));
    }
}

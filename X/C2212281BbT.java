package X;

import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.api.IBindSdkInfoListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.source.ByteCastSourceImpl;
import org.json.JSONException;

/* renamed from: X.1BbT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2212281BbT implements IBindSdkInfoListener {
    public final /* synthetic */ IBindSdkInfoListener LIZ;
    public final /* synthetic */ ByteCastSourceImpl LIZIZ;

    @Override // com.byted.cast.common.api.IBindSdkInfoListener
    public final void onByteCastSuccess() throws JSONException {
        this.LIZ.onByteCastSuccess();
        this.LIZIZ.LIZJ.sendSourceEvent("ByteCast_BindSdk_Info_Success", "");
    }

    @Override // com.byted.cast.common.api.IBindSdkInfoListener
    public final void onLelinkSuccess() throws JSONException {
        this.LIZ.onLelinkSuccess();
        this.LIZIZ.LIZJ.sendSourceEvent("ByteCast_BindSdk_Lelink_Success", "");
    }

    public C2212281BbT(ByteCastSourceImpl byteCastSourceImpl, IBindSdkInfoListener iBindSdkInfoListener) {
        this.LIZIZ = byteCastSourceImpl;
        this.LIZ = iBindSdkInfoListener;
    }

    @Override // com.byted.cast.common.api.IBindSdkInfoListener
    public final void onByteCastFail(int i, String str, Exception exc) throws JSONException {
        this.LIZ.onByteCastFail(i, str, exc);
        CastMonitor castMonitor = this.LIZIZ.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errCode:");
        sb.append(i);
        sb.append(", errMsg:");
        sb.append(str);
        sb.append(", e:");
        sb.append(exc);
        castMonitor.sendSourceEvent("ByteCast_BindSdk_Info_Failure", StringBuilderCache.release(sb));
    }

    @Override // com.byted.cast.common.api.IBindSdkInfoListener
    public final void onLelinkFail(int i, String str, Exception exc) throws JSONException {
        this.LIZ.onLelinkFail(i, str, exc);
        CastMonitor castMonitor = this.LIZIZ.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errCode:");
        sb.append(i);
        sb.append(", errMsg:");
        sb.append(str);
        sb.append(", e:");
        sb.append(exc);
        castMonitor.sendSourceEvent("ByteCast_BindSdk_Lelink_Failure", StringBuilderCache.release(sb));
    }
}

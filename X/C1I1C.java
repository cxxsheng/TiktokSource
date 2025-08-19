package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.OnTEAudioStreamVCDataReceivedListener;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.serviceimpl.voiceconversion.StreamVCHandler;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1I1C, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I1C implements OnTEAudioStreamVCDataReceivedListener {
    public Function1<? super Integer, Boolean> LIZ;
    public final /* synthetic */ StreamVCHandler LIZIZ;

    public C1I1C(StreamVCHandler streamVCHandler) {
        this.LIZIZ = streamVCHandler;
    }

    @Override // com.ss.android.ttve.nativePort.OnTEAudioStreamVCDataReceivedListener
    public final void onDataReceived(long j, int i, int i2, String str, long j2, String str2, long j3) {
        boolean z;
        String str3 = str2;
        Function1<? super Integer, Boolean> function1 = this.LIZ;
        if (function1 != null && function1.invoke(Integer.valueOf(i)).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDataReceived--> handle:");
            sb.append(j);
            sb.append(" status:");
            sb.append(i);
            sb.append(" thread:");
            sb.append(ThreadMethodProxy.currentThread().getName());
            sb.append(" statusCode:");
            sb.append(i2);
            sb.append(" currentFilepath:");
            sb.append(str);
            sb.append(" currentDownloadTimeMS:");
            sb.append(j2);
            sb.append(" totalFilepath:");
            sb.append(str3);
            sb.append(" totalDownloadTimeMS:");
            sb.append(j3);
            sb.append(" handleInner:");
            sb.append(true);
            ToolsLogUtil.d(streamVoiceConversion, StringBuilderCache.release(sb));
            return;
        }
        ToolsLogBusiness.StreamVoiceConversion streamVoiceConversion2 = ToolsLogBusiness.StreamVoiceConversion.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onDataReceived--> handle:");
        sb2.append(j);
        sb2.append(" status:");
        sb2.append(i);
        sb2.append(" thread:");
        sb2.append(ThreadMethodProxy.currentThread().getName());
        sb2.append(" statusCode:");
        sb2.append(i2);
        sb2.append(" currentFilepath:");
        sb2.append(str);
        sb2.append(" currentDownloadTimeMS:");
        sb2.append(j2);
        sb2.append(" totalFilepath:");
        sb2.append(str3);
        sb2.append(" totalDownloadTimeMS:");
        sb2.append(j3);
        sb2.append(" handleInner:");
        sb2.append(false);
        ToolsLogUtil.d(streamVoiceConversion2, StringBuilderCache.release(sb2));
        C1I1D c1i1d = this.LIZIZ.LIZIZ;
        if (c1i1d == null) {
            return;
        }
        if (str3 == null) {
            str3 = "";
        }
        c1i1d.LIZ(i, str3, "", j2, j3, i2);
    }
}

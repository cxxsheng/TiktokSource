package X;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttvideoengine.TTVideoEngineImpl;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;

/* renamed from: X.0IK4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IK4 extends TransmitHandler {
    public final /* synthetic */ TTVideoEngineImpl r;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public final void LJI(Message message) {
        C2378381Hwn c2378381Hwn;
        String str;
        String str2;
        super.handleMessage(message);
        if (message.what == 10) {
            String str3 = (String) message.obj;
            long j = message.arg1;
            int i = message.arg2;
            String str4 = this.r.Td.get(UGCMonitor.TYPE_VIDEO);
            String str5 = this.r.Td.get("audio");
            if (this.r.o3.LIZIZ == 5) {
                return;
            }
            if (!TextUtils.isEmpty(str5) && str5.equals(str3)) {
                C2378381Hwn c2378381Hwn2 = this.r.z7;
                if (c2378381Hwn2 != null) {
                    C2378391Hwo c2378391Hwo = c2378381Hwn2.LIZIZ;
                    if (c2378391Hwo != null) {
                        c2378391Hwo.LLLIL = j;
                    }
                    c2378381Hwn2.LJJZZI(183, i);
                }
            } else if (!TextUtils.isEmpty(str4) && str4.equals(str3) && (c2378381Hwn = this.r.z7) != null) {
                C2378391Hwo c2378391Hwo2 = c2378381Hwn.LIZIZ;
                if (c2378391Hwo2 != null) {
                    c2378391Hwo2.LLLIILIL = j;
                }
                c2378381Hwn.LJJZZI(182, i);
            }
            ArrayList<String> arrayList = this.r.b9;
            String str6 = "";
            if (arrayList != null && arrayList.contains(str3)) {
                TTVideoEngineImpl tTVideoEngineImpl = this.r;
                long j2 = tTVideoEngineImpl.Gb + j;
                tTVideoEngineImpl.Gb = j2;
                C2378381Hwn c2378381Hwn3 = tTVideoEngineImpl.z7;
                if (c2378381Hwn3 != null) {
                    C2378391Hwo c2378391Hwo3 = c2378381Hwn3.LIZIZ;
                    if (c2378391Hwo3 != null) {
                        c2378391Hwo3.LLLIIL = j2;
                    }
                    c2378381Hwn3.LJJZZI(181, i);
                }
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    String strLJ = this.r.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("using mdl cache, key :");
                    sb.append(str3);
                    sb.append(" size = ");
                    sb.append(j);
                    sb.append(" vid = ");
                    if (TextUtils.isEmpty(this.r.e7)) {
                        str2 = "";
                    } else {
                        str2 = this.r.e7;
                    }
                    sb.append(str2);
                    sb.append(" groupid = ");
                    if (!TextUtils.isEmpty(this.r.Mg)) {
                        str6 = this.r.Mg;
                    }
                    sb.append(str6);
                    sb.append(" miss reason = ");
                    sb.append(i);
                    TTVideoEngineLog.i(strLJ, StringBuilderCache.release(sb));
                }
                if ((this.r.Td.size() < 2 || this.r.Td.containsValue(str3)) && this.r.o7 != null) {
                    VideoEngineInfos videoEngineInfos = new VideoEngineInfos();
                    videoEngineInfos.setKey("mdlfilepathhitcachesize");
                    videoEngineInfos.mUsingMDLPlayFilePath = str3;
                    videoEngineInfos.mHitCacheSize = j;
                    this.r.LLJL(videoEngineInfos, true);
                    return;
                }
                return;
            }
            ArrayList<String> arrayList2 = this.r.a9;
            if (arrayList2 == null || !arrayList2.contains(str3)) {
                return;
            }
            TTVideoEngineImpl tTVideoEngineImpl2 = this.r;
            long j3 = tTVideoEngineImpl2.Gb + j;
            tTVideoEngineImpl2.Gb = j3;
            C2378381Hwn c2378381Hwn4 = tTVideoEngineImpl2.z7;
            if (c2378381Hwn4 != null) {
                C2378391Hwo c2378391Hwo4 = c2378381Hwn4.LIZIZ;
                if (c2378391Hwo4 != null) {
                    c2378391Hwo4.LLLIIL = j3;
                }
                c2378381Hwn4.LJJZZI(181, i);
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                String strLJ2 = this.r.LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("using mdl cache, key :");
                sb2.append(str3);
                sb2.append(" size = ");
                sb2.append(j);
                sb2.append(" vid = ");
                if (TextUtils.isEmpty(this.r.e7)) {
                    str = "";
                } else {
                    str = this.r.e7;
                }
                sb2.append(str);
                sb2.append(" groupid = ");
                if (!TextUtils.isEmpty(this.r.Mg)) {
                    str6 = this.r.Mg;
                }
                sb2.append(str6);
                sb2.append(" miss reason = ");
                sb2.append(i);
                TTVideoEngineLog.i(strLJ2, StringBuilderCache.release(sb2));
            }
            if ((this.r.Td.size() >= 2 && !this.r.Td.containsValue(str3)) || this.r.o7 == null) {
                return;
            }
            VideoEngineInfos videoEngineInfos2 = new VideoEngineInfos();
            videoEngineInfos2.setKey("mdlhitcachesize");
            videoEngineInfos2.mUsingMDLPlayTaskKey = str3;
            videoEngineInfos2.mHitCacheSize = j;
            this.r.LLJL(videoEngineInfos2, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0IK4(TTVideoEngineImpl tTVideoEngineImpl, Looper looper) {
        super(looper);
        this.r = tTVideoEngineImpl;
    }
}

package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadConstants$ConsumeStatus;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18q2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21448718q2 implements C14U2 {
    public final int LIZ;
    public volatile int LIZIZ;
    public volatile int LIZJ;
    public Exception LIZLLL;
    public final byte[] LJ;
    public volatile ConcurrentUploadConstants$ConsumeStatus LJFF;
    public final /* synthetic */ C21448618q1 LJI;

    @Override // X.C14U2
    public final void execute() throws IOException {
        C21449118q6 c21449118q6;
        long j;
        Iterator<C21449118q6> it = this.LJI.LJIIL.iterator();
        do {
            c21449118q6 = null;
            if (!it.hasNext()) {
                break;
            } else {
                c21449118q6 = it.next();
            }
        } while (this.LIZ != c21449118q6.LIZ);
        if (c21449118q6 == null) {
            if (this.LJI.LJIIL.isEmpty()) {
                C21448618q1 c21448618q1 = this.LJI;
                c21448618q1.LJIIJJI("[SliceConsume] createSliceIfNeed mMp4HeaderSize:%d", Integer.valueOf(c21448618q1.LJI));
                if (this.LJI.LJI > 0) {
                    j = this.LJI.LJI;
                } else {
                    this.LJI.LJIIJJI("[SliceConsume] sliceModel=null consume wait", new Object[0]);
                    this.LJFF = ConcurrentUploadConstants$ConsumeStatus.CONSUME_WAIT_DATA;
                    return;
                }
            } else {
                j = r0.LIZJ + this.LJI.LJIIL.getLast().LIZIZ;
                if (this.LJI.LJII) {
                    if (this.LIZ == 0) {
                        this.LIZIZ = this.LJI.LJI;
                    } else if (j >= this.LJI.LJIILIIL.length()) {
                        this.LIZIZ = 0;
                    }
                    j = 0;
                }
            }
            c21449118q6 = new C21449118q6(this.LIZ, j, this.LIZIZ);
        }
        final long length = this.LJI.LJIILIIL.length();
        if (length == 0) {
            C21448618q1 c21448618q12 = this.LJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parallel_upload_file_delete_on_consume OutputFileLength:");
            sb.append(length);
            sb.append(" UploadStatus:");
            sb.append(this.LJI.LJIIIIZZ);
            c21448618q12.LJIIJJI(StringBuilderCache.release(sb), new Object[0]);
            CreativeMonitorExperiment.LJIIJ("parallel_upload_file_delete_on_consume", new Function1() { // from class: X.18q5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) throws JSONException {
                    String string;
                    C21448718q2 c21448718q2 = this.a;
                    long j2 = length;
                    JSONObject jSONObject = (JSONObject) obj;
                    c21448718q2.getClass();
                    try {
                        jSONObject.put("OutputFileLength", j2);
                        if (c21448718q2.LJI.LJIIIIZZ == null) {
                            string = "null";
                        } else {
                            string = c21448718q2.LJI.LJIIIIZZ.toString();
                        }
                        jSONObject.put("UploadStatus", string);
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con30", "lam5fidelocon15com5exe5", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
            });
        }
        try {
            if (c21449118q6.LIZIZ + c21449118q6.LIZJ > this.LJI.LJIILIIL.length()) {
                C21448618q1 c21448618q13 = this.LJI;
                if (c21448618q13.LJIIJJI <= 0) {
                    if (!c21448618q13.LJII) {
                        this.LJFF = ConcurrentUploadConstants$ConsumeStatus.CONSUME_WAIT_DATA;
                        return;
                    }
                    c21449118q6.LIZJ = (int) (this.LJI.LJIILIIL.length() - c21449118q6.LIZIZ);
                } else if (c21448618q13.LJII) {
                    c21449118q6.LIZJ = (int) (this.LJI.LJIILIIL.length() - c21449118q6.LIZIZ);
                } else {
                    if (c21449118q6.LIZIZ + r9.LJIIJJI > this.LJI.LJIILIIL.length()) {
                        this.LJFF = ConcurrentUploadConstants$ConsumeStatus.CONSUME_WAIT_DATA;
                        return;
                    } else {
                        int length2 = (int) (this.LJI.LJIILIIL.length() - c21449118q6.LIZIZ);
                        c21449118q6.LIZJ = length2 - (length2 % 16);
                    }
                }
            }
            this.LIZJ = c21449118q6.LIZJ;
            this.LJI.LJFF.seek(c21449118q6.LIZIZ);
            int i = c21449118q6.LIZJ;
            if (i < 0) {
                C545560LLb c545560LLb = C545560LLb.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ConcurrentUploadByFile sliceModel.getOffset():");
                sb2.append(c21449118q6.LIZIZ);
                sb2.append("  mOutputFile.length():");
                sb2.append(this.LJI.LJIILIIL.length());
                c545560LLb.LJIIJ(StringBuilderCache.release(sb2));
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ArrayIndexOutOfBoundsException sliceModel.getOffset():");
                sb3.append(c21449118q6.LIZIZ);
                sb3.append("  mOutputFile.length():");
                sb3.append(this.LJI.LJIILIIL.length());
                C1G59.LJIIIZ(c0ghi, new Exception(StringBuilderCache.release(sb3)));
                LIZ(ConcurrentUploadConstants$ConsumeStatus.CONSUME_FAIL);
                return;
            }
            this.LJI.LJFF.read(this.LJ, 0, i);
            this.LJI.LJIIL.add(c21449118q6);
            if (c21449118q6.LIZIZ == 0 && c21449118q6.LIZJ == 0) {
                LIZ(ConcurrentUploadConstants$ConsumeStatus.CONSUME_END);
            } else {
                LIZ(ConcurrentUploadConstants$ConsumeStatus.CONSUME_DONE);
            }
            this.LJI.LJIJJLI("consume execute %d-%d", Long.valueOf(c21449118q6.LIZIZ), Long.valueOf(c21449118q6.LIZIZ + c21449118q6.LIZJ));
            this.LJI.LJIIJJI("consume execute %d-%d", Long.valueOf(c21449118q6.LIZIZ), Long.valueOf(c21449118q6.LIZIZ + c21449118q6.LIZJ));
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con30", "exe", "java/io/IOException", ProfileManager.VERSION);
            this.LIZLLL = e;
            C545560LLb c545560LLb2 = C545560LLb.LIZJ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("ConcurrentUploadByFile e=");
            sb4.append(e.getMessage());
            c545560LLb2.LJIIJ(StringBuilderCache.release(sb4));
            LIZ(ConcurrentUploadConstants$ConsumeStatus.CONSUME_FAIL);
        }
    }

    public final void LIZ(ConcurrentUploadConstants$ConsumeStatus concurrentUploadConstants$ConsumeStatus) {
        ((ReentrantLock) this.LJI.LIZJ).lock();
        this.LJFF = concurrentUploadConstants$ConsumeStatus;
        this.LJI.LIZLLL.signalAll();
        ((ReentrantLock) this.LJI.LIZJ).unlock();
    }

    public C21448718q2(C21448618q1 c21448618q1, int i, byte[] bArr, int i2) {
        this.LJI = c21448618q1;
        this.LIZ = i;
        this.LJ = bArr;
        this.LIZIZ = i2;
    }
}

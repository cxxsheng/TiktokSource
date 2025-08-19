package X;

import android.os.SystemClock;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xID, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1817700xID implements InterfaceC1819510xL8, InterfaceC1818400xJL {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public final CopyOnWriteArrayList<InterfaceC1818470xJS> LIZIZ;
    public int LIZJ;
    public Integer LIZLLL;
    public boolean LJ;
    public volatile Long LJFF;
    public volatile Long LJI;

    @Override // X.InterfaceC1818400xJL
    public final Long LIZIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1818400xJL
    public final Integer getEndReason() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1818400xJL
    public final String getKey() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1818400xJL
    public final Long getStartTime() {
        return this.LJI;
    }

    @Override // X.InterfaceC1818400xJL
    public final int LIZJ() {
        if (this.LJ) {
            return BuildConfig.VERSION_CODE;
        }
        return this.LIZJ;
    }

    public final void LJFF() {
        this.LJFF = Long.valueOf(SystemClock.elapsedRealtime());
        if (this.LIZJ == 9998) {
            this.LJI = this.LJFF;
        }
    }

    public final void LIZLLL(AbstractC1817700xID abstractC1817700xID) {
        if (abstractC1817700xID != null) {
            abstractC1817700xID.LJ(new InterfaceC1818470xJS() { // from class: X.0xIH
                @Override // X.InterfaceC1818470xJS
                public final void LIZ(String key, boolean z) {
                    Intrinsics.checkNotNullParameter(key, "key");
                }

                @Override // X.InterfaceC1818470xJS
                public final boolean LIZLLL(int i, String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    return false;
                }

                @Override // X.InterfaceC1818470xJS
                public final void onResult(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                }

                @Override // X.InterfaceC1818470xJS
                public final void LIZJ(int i, String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("bindReferenceNodes, onChange currentKey = ");
                    sb.append(this.LIZ.LIZ);
                    sb.append(", currentStatus = ");
                    sb.append(this.LIZ.LIZJ());
                    sb.append(", key = ");
                    sb.append(key);
                    sb.append(", status = ");
                    sb.append(i);
                    xrRtcLogger.LJI("BaseMonitorNode_xrmonitor", StringBuilderCache.release(sb));
                    if (C1817360xHf.LIZ(Integer.valueOf(i)) && this.LIZ.LIZJ() == 9999) {
                        this.LIZ.LIZ(9998, null);
                    }
                }
            }, false);
        }
    }

    public AbstractC1817700xID(String internalKey) {
        Intrinsics.checkNotNullParameter(internalKey, "internalKey");
        this.LIZ = internalKey;
        this.LIZIZ = new CopyOnWriteArrayList<>();
        this.LIZJ = 9999;
    }

    public AbstractC1817700xID LJI(InterfaceC1818470xJS callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZIZ.contains(callback)) {
            this.LIZIZ.remove(callback);
        }
        return this;
    }

    @Override // X.InterfaceC1819510xL8
    public void LIZ(int i, Integer num) {
        if (i == 1 || (num != null && num.intValue() == 0)) {
            this.LIZLLL = num;
        }
    }

    public final void LJ(InterfaceC1818470xJS callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LIZIZ.contains(callback)) {
            if (z) {
                CopyOnWriteArrayList<InterfaceC1818470xJS> copyOnWriteArrayList = this.LIZIZ;
                Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<this>");
                if (copyOnWriteArrayList.size() <= 0) {
                    copyOnWriteArrayList.add(callback);
                } else {
                    copyOnWriteArrayList.add(0, callback);
                }
            } else {
                this.LIZIZ.add(callback);
            }
        }
        if (LIZJ() != 9999) {
            callback.LIZJ(LIZJ(), this.LIZ);
        }
        if (this.LJ) {
            callback.LIZ(this.LIZ, true);
        }
    }
}

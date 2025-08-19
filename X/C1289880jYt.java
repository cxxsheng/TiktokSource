package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimAntiLostService;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289880jYt implements ISimAntiLostService {
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public boolean LJFF;
    public FileChannel LJI;
    public MappedByteBuffer LJII;
    public boolean LJ = true;
    public final HashMap<String, HashMap<String, JSONObject>> LJIIIIZZ = new HashMap<>();
    public int LIZ = 0;

    public final int LJFF() {
        MappedByteBuffer mappedByteBuffer = this.LJII;
        if (mappedByteBuffer == null) {
            return -1;
        }
        return mappedByteBuffer.remaining();
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.service.ISimAntiLostService
    public final void free() {
        if (this.LJII == null) {
            return;
        }
        this.LJFF = false;
        LJIIIZ(false);
        MappedByteBuffer mappedByteBuffer = this.LJII;
        if (mappedByteBuffer != null) {
            mappedByteBuffer.rewind();
        }
    }

    public final String LJ() {
        if (this.LJII != null && this.LJI != null) {
            byte[] bArr = new byte[2];
            try {
                LJI(0);
                this.LJII.get(bArr, 0, 2);
                return new String(bArr);
            } catch (IndexOutOfBoundsException | BufferUnderflowException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.se.sim4", "reave", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                return null;
            }
        }
        this.LJ = false;
        return null;
    }

    public final HashMap<String, HashMap<String, JSONObject>> LIZJ() {
        MappedByteBuffer map;
        boolean z = true;
        if (!this.LJFF && this.LJ && !TextUtils.isEmpty(this.LIZLLL)) {
            try {
                FileChannel channel = new RandomAccessFile(this.LIZLLL, "rw").getChannel();
                this.LJI = channel;
                map = channel.map(FileChannel.MapMode.READ_WRITE, 0L, this.LIZIZ);
                this.LJII = map;
            } catch (IOException | IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.se.sim4", "lo", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                this.LJ = false;
            }
            if (map == null) {
                this.LJ = false;
                return null;
            }
            map.load();
            if (LJIIIIZZ(LJ())) {
                this.LJFF = true;
            } else {
                this.LJFF = false;
                MappedByteBuffer mappedByteBuffer = this.LJII;
                if (mappedByteBuffer != null) {
                    mappedByteBuffer.rewind();
                }
            }
            return this.LJIIIIZZ;
        }
        if (!this.LJ || !TextUtils.isEmpty(this.LIZLLL)) {
            z = false;
        }
        this.LJ = z;
        return null;
    }

    public final JSONObject LIZLLL() {
        JSONObject jSONObject = new JSONObject();
        if (this.LJII != null && LJFF() >= 128) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 128; i++) {
                try {
                    byte b = this.LJII.get();
                    sb.append((char) b);
                    if (b == 125) {
                        break;
                    }
                } catch (IndexOutOfBoundsException | JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.se.sim4", "reajsondcom31", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                }
            }
            return new JSONObject(sb.toString());
        }
        return jSONObject;
    }

    @Override // com.ss.android.ugc.aweme.simreporterdt.service.ISimAntiLostService
    public final boolean LIZIZ(ISimAntiLostService.Status status) {
        int i = C1289890jYu.LIZ[status.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            return this.LJFF;
        }
        return this.LJ;
    }

    public final int LJI(int i) {
        MappedByteBuffer mappedByteBuffer = this.LJII;
        if (mappedByteBuffer != null && i >= 0) {
            int iPosition = mappedByteBuffer.position();
            this.LJII.position(i);
            return iPosition;
        }
        return -1;
    }

    public static String LJII(JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        StringBuilder sb = new StringBuilder(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        for (int iMin = Math.min(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length(), 128); iMin < 128; iMin += 10) {
            sb.append("0000000000");
        }
        return sb.toString();
    }

    public final void LJIIIZ(boolean z) {
        String str;
        if (this.LJII == null) {
            return;
        }
        int iLJI = LJI(2);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        try {
            this.LJII.put(str.getBytes(), 0, Math.min(str.length(), 1));
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.se.sim4", "wrind1sta", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
        }
        if (iLJI > 2) {
            LJI(iLJI);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x011e, code lost:
    
        r15.LJIIIIZZ.put(r5, r4);
        r2 = true;
        r9 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1289880jYt.LJIIIIZZ(java.lang.String):boolean");
    }

    public C1289880jYt(String str, int i) {
        this.LIZLLL = str;
        this.LIZIZ = i;
        if (!TextUtils.isEmpty("01")) {
            this.LIZJ = "01";
        } else {
            this.LIZJ = "01";
        }
    }

    public final boolean LJIIJ(String str, boolean z) throws JSONException {
        int i;
        boolean z2 = false;
        if (!TextUtils.isEmpty(str) && this.LIZ >= 0 && this.LJII != null) {
            int iLJI = LJI(3);
            if (LJFF() < 128) {
                return false;
            }
            JSONObject jSONObject = new JSONObject();
            if (z) {
                i = this.LIZ - 1;
            } else {
                i = this.LIZ + 1;
            }
            this.LIZ = i;
            try {
                jSONObject.put("sid", str);
                jSONObject.put("num", this.LIZ);
                this.LJII.put(LJII(jSONObject).getBytes(), 0, 128);
                z2 = true;
            } catch (IndexOutOfBoundsException | BufferUnderflowException | JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.se.sim4", "wrseshea", "org/json/JSONException", ProfileManager.VERSION);
            }
            if (iLJI > 3) {
                LJI(iLJI);
            }
        }
        return z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0131  */
    @Override // com.ss.android.ugc.aweme.simreporterdt.service.ISimAntiLostService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r13, java.lang.String r14, org.json.JSONObject r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1289880jYt.LIZ(java.lang.String, java.lang.String, org.json.JSONObject):void");
    }
}

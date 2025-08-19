package X;

import com.bytedance.apm6.util.SizeUnit;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import org.json.JSONObject;

/* renamed from: X.0jU5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286900jU5 {
    public JSONObject LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public int LJ;
    public double LJFF;
    public double LJI;
    public long LJII;

    public C1286900jU5() {
        SizeUnit sizeUnit = SizeUnit.MB;
        this.LIZJ = sizeUnit.getBytes() * 500;
        this.LIZLLL = sizeUnit.getBytes() * 500;
        this.LJ = CameraPositionSearchWaitTime.DEFAULT;
        this.LJFF = sizeUnit.getBytes() * 10.0d;
        this.LJI = SizeUnit.KB.getBytes() * 100.0d;
        this.LJII = 0L;
    }
}

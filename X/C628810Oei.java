package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ttvecamera.TEFrameRateRange;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Oei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628810Oei {
    public final C628500OeD LIZ;
    public final InterfaceC628800Oeh LIZIZ;
    public Disposable LIZJ;
    public Disposable LIZLLL;
    public final ArrayList<TEFrameRateRange> LJ;
    public int LJFF;

    public final void LIZ(boolean z) {
        String str;
        Pair[] pairArr = new Pair[1];
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("isDegrade", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        InterfaceC628800Oeh interfaceC628800Oeh = this.LIZIZ;
        if (interfaceC628800Oeh != null) {
            interfaceC628800Oeh.report(mapMutableMapOf);
        }
    }

    public C628810Oei(C628840Oel veCameraCapture, InterfaceC628800Oeh interfaceC628800Oeh) {
        Intrinsics.checkNotNullParameter(veCameraCapture, "veCameraCapture");
        this.LIZ = veCameraCapture;
        this.LIZIZ = interfaceC628800Oeh;
        this.LJ = new ArrayList<>();
    }
}

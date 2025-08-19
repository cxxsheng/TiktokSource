package X;

import com.ss.android.vesdk.VEVideoEncodeSettings;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F3T, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F3T {
    public VEVideoEditor LIZ;
    public int LIZIZ;
    public int LIZJ;
    public C1F3W LIZLLL;
    public final CopyOnWriteArraySet<InterfaceC2301561EwB> LJ = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<InterfaceC2301601EwF> LJFF = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<InterfaceC2301541Ew9> LJI = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<InterfaceC2301551EwA> LJII = new CopyOnWriteArraySet<>();
    public final CopyOnWriteArraySet<C1F3Y> LJIIIIZZ = new CopyOnWriteArraySet<>();
    public final AtomicBoolean LJIIIZ = new AtomicBoolean(false);
    public final AtomicBoolean LJIIJ = new AtomicBoolean(false);

    public static VEVideoEncodeSettings LIZ(int i, int i2, C1F3W c1f3w) {
        VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
        c1f3w.getClass();
        builder.setGopSize(35);
        builder.setVideoRes(i, i2);
        builder.setResizeMode(c1f3w.LIZJ);
        builder.setSupportHwEnc(true);
        builder.setBps(c1f3w.LJ);
        builder.setEncodeProfile(c1f3w.LJFF);
        builder.setFps(c1f3w.LIZLLL);
        builder.setWatermarkParam(c1f3w.LJII);
        VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "with(...)");
        return vEVideoEncodeSettingsBuild;
    }
}

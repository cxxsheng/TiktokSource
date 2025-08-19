package X;

import android.content.Context;
import com.bytedance.ilasdk.jni.AlgorithmScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1867820yb3 {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final AlgorithmScene LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public final boolean LJIIZILJ;
    public InterfaceC1776060wD3 LJIJ;
    public InterfaceC1775500wC9 LJIJI;
    public InterfaceC1776010wCy LJIJJ;
    public InterfaceC1775990wCw LJIJJLI;

    public C1867820yb3(Context context, String appId, String appName, String appVersion, String deviceId, String deviceType, String deviceName, String modelCacheDir, boolean z, int i, int i2, int i3, int i4, int i5, boolean z2, boolean z3, boolean z4) {
        AlgorithmScene algorithmScene = AlgorithmScene.AlbumScanner;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(modelCacheDir, "modelCacheDir");
        Intrinsics.checkNotNullParameter(algorithmScene, "algorithmScene");
        this.LIZ = context;
        this.LIZIZ = appId;
        this.LIZJ = appName;
        this.LIZLLL = appVersion;
        this.LJ = deviceId;
        this.LJFF = deviceType;
        this.LJI = deviceName;
        this.LJII = modelCacheDir;
        this.LJIIIIZZ = algorithmScene;
        this.LJIIIZ = z;
        this.LJIIJ = i;
        this.LJIIJJI = i2;
        this.LJIIL = i3;
        this.LJIILIIL = i4;
        this.LJIILJJIL = i5;
        this.LJIILL = z2;
        this.LJIILLIIL = z3;
        this.LJIIZILJ = z4;
    }
}

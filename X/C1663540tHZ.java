package X;

import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663540tHZ {
    public final List<InterfaceC1662740tGH> LIZ;
    public Function2<? super LightenImageRequestBuilder, Object, Unit> LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public long LJ;
    public long LJFF;
    public float LJI;

    public C1663540tHZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = new ArrayList();
        this.LIZJ = true;
        this.LIZLLL = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
        this.LJ = 300L;
        this.LJFF = 300L;
        this.LJI = 1.0f;
    }
}

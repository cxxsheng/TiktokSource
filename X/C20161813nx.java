package X;

import com.bytedance.jarvis.experiencemap.grading.LoadLevel;
import java.lang.Number;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20161813nx<T extends Number> {
    public final String LIZ;
    public final C20161913ny<T> LIZIZ;
    public final InterfaceC20162213o1<T> LIZJ;
    public final InterfaceC20162413o3 LIZLLL;
    public volatile long LJII;
    public volatile LoadLevel LJFF = LoadLevel.LOW;
    public volatile double LJI = Double.NaN;
    public final List<C13BB> LJ = new CopyOnWriteArrayList();

    public C20161813nx(String str, Class cls, C20162013nz c20162013nz, C20162313o2 c20162313o2, int i) {
        this.LIZ = str;
        this.LIZJ = c20162013nz;
        this.LIZLLL = c20162313o2;
        this.LIZIZ = new C20161913ny<>(i, cls);
        c20162313o2.LIZ = Double.NaN;
    }
}

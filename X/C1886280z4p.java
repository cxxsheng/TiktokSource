package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import androidx.collection.RenamedLruCache;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.common.ResizeOptions;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0z4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886280z4p extends C1886380z4z {
    public final C1886380z4z LJIIIIZZ;
    public boolean LJIIIZ;
    public Point LJIIJ;
    public ResizeOptions LJIIJJI;
    public Integer LJIIL;
    public boolean LJIILIIL;
    public Boolean LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public long LJIJJ;
    public long LJIJJLI;
    public final RenamedLruCache<String, C0OL1> LJIL;
    public InterfaceC1886630z5O LJJ;
    public InterfaceC1886640z5P LJJI;
    public String LJJIFFI;
    public String LJJII;
    public volatile boolean LJJIII;

    public final String LJIIIZ() {
        return this.LJJII;
    }

    public final String LJIIJJI() {
        return this.LJJIFFI;
    }

    public final Integer LJIIL() {
        return this.LJIIL;
    }

    public final long LJIILIIL() {
        return this.LJIILL;
    }

    public final Point LJIILLIIL() {
        return this.LJIIJ;
    }

    public final Boolean LJIIZILJ() {
        return this.LJIILJJIL;
    }

    public final boolean LJIJ() {
        return this.LJIIIZ;
    }

    public final boolean LJIJI() {
        return this.LJIILIIL;
    }

    @Override // X.C1886380z4z, X.InterfaceC1884730z2K
    public final String getCacheKey() {
        return this.LJIIIIZZ.getCacheKey();
    }

    public final InterfaceC1886640z5P LJIIJ() {
        InterfaceC1886630z5O interfaceC1886630z5O = this.LJJ;
        if (interfaceC1886630z5O instanceof InterfaceC1886640z5P) {
            return (InterfaceC1886640z5P) interfaceC1886630z5O;
        }
        return null;
    }

    public final void LJIL() {
        LJIJJ();
        this.LJIILL = SystemClock.elapsedRealtime();
        this.LJIILLIIL = System.nanoTime();
    }

    public final long LJIILJJIL() {
        int i;
        int i2;
        ResizeOptions resizeOptions = this.LJIIJJI;
        if (resizeOptions == null) {
            Point point = this.LJIIJ;
            if (point != null) {
                i = point.x;
                i2 = point.y;
            } else {
                return 0L;
            }
        } else {
            i = resizeOptions.width;
            i2 = resizeOptions.height;
        }
        return i * i2;
    }

    public final void LJIIIIZZ() {
        if (this.LJIILLIIL <= 0) {
            return;
        }
        if (Long.valueOf(System.nanoTime() - this.LJIILLIIL).longValue() > 0) {
            LJ("ec_local_duration", Double.valueOf(r3.longValue() / 1000000.0f));
        }
        this.LJIILLIIL = -1L;
    }

    public final void LJIJJ() {
        LJI("ec_local_duration");
        LJI("ec_local_duration_request");
        LJI("ec_local_duration_url_parser");
        LJI("ec_local_duration_url_edit");
        LJI("ec_local_duration_url_transform");
        LJI("ec_local_duration_url_build");
        LJI("ec_local_duration_url_query_build");
        LJI("ec_local_duration_url_find_cache");
    }

    public final String LJIILL() {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3 = null;
        if (this.LJIIJJI == null) {
            if (this.LJIIJ != null) {
                StringBuilder sb = StringBuilderCache.get();
                Point point = this.LJIIJ;
                if (point != null) {
                    numValueOf2 = Integer.valueOf(point.x);
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append('x');
                Point point2 = this.LJIIJ;
                if (point2 != null) {
                    numValueOf3 = Integer.valueOf(point2.y);
                }
                sb.append(numValueOf3);
                return StringBuilderCache.release(sb);
            }
            return "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        ResizeOptions resizeOptions = this.LJIIJJI;
        if (resizeOptions != null) {
            numValueOf = Integer.valueOf(resizeOptions.width);
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append('x');
        ResizeOptions resizeOptions2 = this.LJIIJJI;
        if (resizeOptions2 != null) {
            numValueOf3 = Integer.valueOf(resizeOptions2.height);
        }
        sb2.append(numValueOf3);
        return StringBuilderCache.release(sb2);
    }

    public final void LJJ(ResizeOptions resizeOptions) {
        if (resizeOptions != null && resizeOptions.width > 0 && resizeOptions.height > 0) {
            this.LJIIJJI = resizeOptions;
        }
    }

    public final void LJIJJLI(Context context) {
        Activity activityFindActivity;
        String str = this.LIZJ;
        if ((str == null || StringsKt__StringsKt.isBlank(str)) && context != null && (activityFindActivity = ECUIExtensionsKt.findActivity(context)) != null) {
            this.LIZJ = activityFindActivity.getClass().getName();
        }
    }

    public final void LJJI(View genericDraweeView) {
        Intrinsics.checkNotNullParameter(genericDraweeView, "genericDraweeView");
        if (genericDraweeView.getWidth() > 0 && genericDraweeView.getHeight() > 0) {
            this.LJIIJ = new Point(genericDraweeView.getWidth(), genericDraweeView.getHeight());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1886280z4p(C1886380z4z internal) {
        Function0<Map<String, Object>> function0;
        Intrinsics.checkNotNullParameter(internal, "internal");
        String str = internal.LIZ;
        String str2 = internal.LIZIZ;
        WeakReference<Function0<Map<String, Object>>> weakReference = internal.LJI;
        if (weakReference != null) {
            function0 = weakReference.get();
        } else {
            function0 = null;
        }
        super(str, str2, function0);
        this.LJIIIIZZ = internal;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(internal.LJ);
        this.LJ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(internal.LJFF);
        this.LJFF = linkedHashMap2;
        this.LIZJ = internal.LIZJ;
        this.LIZLLL = internal.LIZLLL;
        this.LJIILL = Long.MAX_VALUE;
        this.LJIILLIIL = -1L;
        this.LJIIZILJ = -1L;
        this.LJIJ = -1L;
        this.LJIJI = -1L;
        this.LJIJJ = -1L;
        this.LJIJJLI = -1L;
        this.LJIL = new RenamedLruCache<>(3);
    }
}

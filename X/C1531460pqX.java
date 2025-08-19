package X;

import android.webkit.WebResourceResponse;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.pollyfill.ForestNetAPI;
import com.facebook.common.references.CloseableReference;
import com.facebook.imagepipeline.image.CloseableBitmap;
import java.io.InputStream;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531460pqX extends C1531470pqY {
    public final Response LJIIIIZZ;
    public transient CloseableReference<CloseableBitmap> LJIIIZ;

    @Override // X.C1531470pqY
    public final byte[] LIZ() {
        return this.LJIIIIZZ.provideBytes();
    }

    @Override // X.C1531470pqY
    public final InputStream LIZJ() {
        return this.LJIIIIZZ.provideInputStream();
    }

    @Override // X.C1531470pqY
    public final Map<String, Long> LIZLLL() {
        return this.LJIIIIZZ.LIZJ;
    }

    @Override // X.C1531470pqY
    public final WebResourceResponse LJ() {
        return this.LJIIIIZZ.provideWebResourceResponse();
    }

    @Override // X.C1531470pqY
    public final CloseableReference<CloseableBitmap> LIZIZ() {
        if (this.LJIIIZ == null) {
            this.LJIIIZ = this.LJIIIIZZ.LJ();
        }
        return this.LJIIIZ;
    }

    public C1531460pqX(Response realResponse) {
        String sourceType;
        String sourceType2;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(realResponse, "realResponse");
        realResponse.isSucceed();
        this.LJIIIIZZ = realResponse;
        realResponse.isCache();
        this.LJ = realResponse.LIZ;
        if (!realResponse.isSucceed()) {
            String string = realResponse.getErrorInfo().toString();
            Intrinsics.checkNotNullParameter(string, "<set-?>");
            this.LIZIZ = string;
        }
        this.LIZ = realResponse.getFilePath();
        if (realResponse.LJIIJJI) {
            sourceType = "preloaded";
        } else if (!realResponse.LJIIL) {
            sourceType = realResponse.getSourceType(realResponse.from);
        } else {
            sourceType = "request_reuse";
        }
        Intrinsics.checkNotNullParameter(sourceType, "<set-?>");
        this.LIZJ = sourceType;
        if ((Intrinsics.areEqual(sourceType, "preloaded") || Intrinsics.areEqual(sourceType, "request_reuse")) && realResponse.getFrom() == ResourceFrom.MEMORY) {
            sourceType2 = realResponse.getSourceType(realResponse.getOriginFrom());
        } else {
            sourceType2 = realResponse.getSourceType(realResponse.getFrom());
        }
        Intrinsics.checkNotNullParameter(sourceType2, "<set-?>");
        this.LIZLLL = sourceType2;
        this.LJFF = realResponse.getVersion();
        this.LJIIIZ = realResponse.LJ();
        ForestNetAPI.HttpResponse httpResponse = realResponse.LJ;
        if (httpResponse != null) {
            numValueOf = Integer.valueOf(httpResponse.LIZ);
        } else {
            numValueOf = null;
        }
        this.LJI = numValueOf;
        this.LJII = httpResponse != null ? httpResponse.LIZJ : null;
    }
}

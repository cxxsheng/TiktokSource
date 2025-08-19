package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15kh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20651215kh {
    public final AbstractC20650415kZ LIZ;
    public int LIZIZ;
    public QrCodeMessage LIZJ;
    public QrShowInfo LIZLLL;
    public Map<C20650815kd, Integer> LJ;
    public Activity LJFF;
    public Integer LJI;
    public List<String> LJII;
    public Bundle LJIIIIZZ;
    public Bitmap.CompressFormat LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;

    public final void LIZ(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJFF = context;
    }

    public final void LIZIZ(Map imageMap) {
        Intrinsics.checkNotNullParameter(imageMap, "imageMap");
        this.LJ = imageMap;
    }

    public final void LIZJ(QrShowInfo qrInfo) {
        Intrinsics.checkNotNullParameter(qrInfo, "qrInfo");
        this.LIZLLL = qrInfo;
    }

    public final void LIZLLL(QrCodeMessage qrMassage) {
        Intrinsics.checkNotNullParameter(qrMassage, "qrMassage");
        this.LIZJ = qrMassage;
    }

    public C20651215kh(AbstractC20650415kZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = -1;
        this.LJII = CollectionsKt__CollectionsJVMKt.listOf("default");
        this.LJIIIZ = Bitmap.CompressFormat.JPEG;
    }
}

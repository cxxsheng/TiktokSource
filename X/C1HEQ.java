package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HEQ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HEQ implements InterfaceC1087090eHo {
    public UrlModel LIZ;
    public Uri LIZIZ;
    public String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public int LJFF;
    public final String LJI;
    public VisualMode LJII;
    public C0CZB LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Integer LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJI);
        sb.append("_model");
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJI);
        sb.append("_url");
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1087090eHo
    public final int getIconId() {
        if (this.LJ == 0) {
            return this.LIZLLL;
        }
        if (C1087830eJ0.LIZ[this.LJII.ordinal()] == 1) {
            return this.LIZLLL;
        }
        return this.LJ;
    }

    public C1HEQ(int i, int i2) {
        this.LIZ = new UrlModel();
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        this.LIZIZ = EMPTY;
        this.LIZJ = "";
        this.LJFF = -1;
        this.LJI = "";
        this.LJII = VisualMode.initial;
        this.LJIIIIZZ = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.LJIIIZ = Integer.valueOf(R.color.TextPrimary);
        this.LJIIJJI = R.color.__res_0x7f0601ae;
        this.LJIIL = R.color.__res_0x7f0601ad;
        this.LJ = i;
        this.LIZLLL = i2;
        this.LJFF = 0;
    }

    public C1HEQ(int i, Integer num) {
        this.LIZ = new UrlModel();
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        this.LIZIZ = EMPTY;
        this.LIZJ = "";
        this.LJFF = -1;
        this.LJI = "";
        this.LJII = VisualMode.initial;
        this.LJIIIIZZ = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.LJIIIZ = Integer.valueOf(R.color.TextPrimary);
        this.LJIIJJI = R.color.__res_0x7f0601ae;
        this.LJIIL = R.color.__res_0x7f0601ad;
        this.LJI = "default";
        this.LJ = i;
        this.LIZLLL = i;
        this.LJIIIZ = num;
        this.LJIIJ = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("constructor tintColorRes ");
        sb.append(num);
        CrashlyticsWrapper.log("DuxTintIconShareStrategy", StringBuilderCache.release(sb));
        this.LJFF = 4;
    }

    public C1HEQ(String iconKey, int i, int i2) {
        Intrinsics.checkNotNullParameter(iconKey, "iconKey");
        this.LIZ = new UrlModel();
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        this.LIZIZ = EMPTY;
        this.LIZJ = "";
        this.LJFF = -1;
        this.LJI = "";
        this.LJII = VisualMode.initial;
        this.LJIIIIZZ = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.LJIIIZ = Integer.valueOf(R.color.TextPrimary);
        this.LJIIJJI = R.color.__res_0x7f0601ae;
        this.LJIIL = R.color.__res_0x7f0601ad;
        this.LJI = iconKey;
        this.LJ = i;
        this.LIZLLL = i2;
        this.LJFF = 1;
    }

    public C1HEQ(int i, int i2, String iconKey, Uri uri) {
        Intrinsics.checkNotNullParameter(iconKey, "iconKey");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = new UrlModel();
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        this.LIZIZ = EMPTY;
        this.LIZJ = "";
        this.LJFF = -1;
        this.LJI = "";
        this.LJII = VisualMode.initial;
        this.LJIIIIZZ = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.LJIIIZ = Integer.valueOf(R.color.TextPrimary);
        this.LJIIJJI = R.color.__res_0x7f0601ae;
        this.LJIIL = R.color.__res_0x7f0601ad;
        this.LIZIZ = uri;
        this.LJ = i;
        this.LIZLLL = i2;
        if (Intrinsics.areEqual(uri, Uri.EMPTY)) {
            this.LJFF = 0;
        } else {
            this.LJFF = 2;
        }
    }

    public C1HEQ(String iconKey, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(iconKey, "iconKey");
        this.LIZ = new UrlModel();
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        this.LIZIZ = EMPTY;
        this.LIZJ = "";
        this.LJFF = -1;
        this.LJI = "";
        this.LJII = VisualMode.initial;
        this.LJIIIIZZ = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
        this.LJIIIZ = Integer.valueOf(R.color.TextPrimary);
        this.LJIIJJI = R.color.__res_0x7f0601ae;
        this.LJIIL = R.color.__res_0x7f0601ad;
        this.LJI = iconKey;
        this.LIZLLL = i;
        this.LJIIJJI = i2;
        this.LJIIL = i3;
        this.LJFF = 5;
    }
}

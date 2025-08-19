package X;

import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744080T0p {
    public final String LIZ;
    public final String LIZIZ;
    public final FrameLayout LIZJ;
    public final FrameLayout LIZLLL;
    public final FrameLayout LJ;
    public final String LJFF;
    public Function1<? super Boolean, Unit> LJI;
    public EffectTextModel LJII;
    public EditReportModel LJIIIIZZ;
    public EditContextModel LJIIIZ;
    public String LJIIJ;
    public List<RecCoverTitleBean> LJIIJJI;
    public Function1<? super List<RecCoverTitleBean>, Unit> LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;
    public Integer LJIILLIIL;

    public C744080T0p(FrameLayout panelContainer, FrameLayout inputContainer, FrameLayout previewContainer, String enterFrom) {
        Intrinsics.checkNotNullParameter(panelContainer, "panelContainer");
        Intrinsics.checkNotNullParameter(inputContainer, "inputContainer");
        Intrinsics.checkNotNullParameter(previewContainer, "previewContainer");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = "coverpic";
        this.LIZIZ = "covertext";
        this.LIZJ = panelContainer;
        this.LIZLLL = inputContainer;
        this.LJ = previewContainer;
        this.LJFF = enterFrom;
        this.LJIILIIL = true;
        this.LJIILJJIL = true;
        this.LJIILL = "";
    }
}

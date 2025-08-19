package X;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.titleeditor.TitleEditorComponent;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0TL3, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TL3 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public C0TL3(TitleEditorComponent titleEditorComponent) {
        int iLIZ;
        int i;
        int iRoundToInt;
        Configuration configuration;
        this.LIZ = titleEditorComponent.s.getFirst().intValue();
        if (PublishVideoTitleExperiment.INSTANCE.isOpen() && (C0T54.LJ(titleEditorComponent.Q0()) || C0T54.LJFF(titleEditorComponent.Q0()))) {
            iLIZ = C427150GiE.LIZ(192.0d);
        } else {
            iLIZ = C427150GiE.LIZ(176.0d);
        }
        this.LIZIZ = iLIZ;
        this.LIZJ = titleEditorComponent.z0();
        Resources resources = C2274291DtI.LJFF(titleEditorComponent).getResources();
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            i = configuration.screenHeightDp;
        } else {
            i = 0;
        }
        if (i >= 844) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 211, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else if (i >= 812) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 207.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 192, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        this.LIZLLL = iRoundToInt;
    }
}

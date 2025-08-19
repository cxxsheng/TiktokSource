package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.LunaComplianceView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.12YJ, reason: invalid class name */
/* loaded from: classes35.dex */
public interface C12YJ {
    LunaComplianceView LIZ();

    void LIZIZ(ILunaDownloadButton iLunaDownloadButton, GuideUseLunaScene guideUseLunaScene, Function1<? super Boolean, Unit> function1);

    void setLifecycleOwner(LifecycleOwner lifecycleOwner);
}

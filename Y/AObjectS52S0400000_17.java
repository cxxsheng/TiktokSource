package Y;

import X.C0GFS;
import X.C0GHI;
import X.C0S1H;
import X.C1G59;
import X.C714440RtX;
import X.C715310Ruw;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.crop.ChooseCoverVideoPlayerController;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.utils.DraftVideoPlayerController;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AObjectS52S0400000_17 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS52S0400000_17 aObjectS52S0400000_17, Object obj) {
        C1G59.LIZJ(C0GFS.LIZIZ, "receive prepare done event in publish preview page");
        ((HashMap) aObjectS52S0400000_17.l0).clear();
        C0S1H mVEEditor = ((DraftVideoPlayerController) aObjectS52S0400000_17.l1).LIZ().LJIJJ;
        Intrinsics.checkNotNullExpressionValue(mVEEditor, "mVEEditor");
        C715310Ruw.LIZLLL("dvpc#setInfoStickerBufferCallback", mVEEditor, new ALambdaS901S0100000_17((VideoPublishEditModel) aObjectS52S0400000_17.l2, 273));
        if (((VideoPublishEditModel) aObjectS52S0400000_17.l2).mEffectList != null) {
            C0S1H c0s1h = ((DraftVideoPlayerController) aObjectS52S0400000_17.l1).LIZ().LJIJJ;
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS52S0400000_17.l2;
            C714440RtX.LIZ(c0s1h, videoPublishEditModel.mEffectList, videoPublishEditModel.infoStickerModel, ((DraftVideoPlayerController) aObjectS52S0400000_17.l1).LJFF);
        }
        ((DraftVideoPlayerController) aObjectS52S0400000_17.l1).LIZ().LJIJJ.pause();
        ((DraftVideoPlayerController) aObjectS52S0400000_17.l1).LIZ().LJIJJ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aObjectS52S0400000_17.l3).getResources(), R.color.__res_0x7f061bc8));
    }

    public static final void onChanged$0(AObjectS52S0400000_17 aObjectS52S0400000_17, Object obj) {
        C1G59.LJIILIIL(C0GHI.LIZIZ, "receive prepare done event in publish preview page");
        ((HashMap) aObjectS52S0400000_17.l0).clear();
        C0S1H mVEEditor = ((ChooseCoverVideoPlayerController) aObjectS52S0400000_17.l1).LJIIIZ().LJIJJ;
        Intrinsics.checkNotNullExpressionValue(mVEEditor, "mVEEditor");
        C715310Ruw.LIZLLL("ccvpc#setInfoStickerBufferCallback", mVEEditor, new ALambdaS901S0100000_17((VideoPublishEditModel) aObjectS52S0400000_17.l2, 211));
        if (((VideoPublishEditModel) aObjectS52S0400000_17.l2).mEffectList != null) {
            C0S1H c0s1h = ((ChooseCoverVideoPlayerController) aObjectS52S0400000_17.l1).LJIIIZ().LJIJJ;
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS52S0400000_17.l2;
            C714440RtX.LIZ(c0s1h, videoPublishEditModel.mEffectList, videoPublishEditModel.infoStickerModel, ((ChooseCoverVideoPlayerController) aObjectS52S0400000_17.l1).LJII);
        }
        ((ChooseCoverVideoPlayerController) aObjectS52S0400000_17.l1).LJIIIZ().LJIJJ.pause();
        ((ChooseCoverVideoPlayerController) aObjectS52S0400000_17.l1).LJIIIZ().LJIJJ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aObjectS52S0400000_17.l3).getResources(), R.color.__res_0x7f061bc8));
        Function0<Unit> function0 = ((ChooseCoverVideoPlayerController) aObjectS52S0400000_17.l1).LJIIJ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS52S0400000_17(Object obj, HashMap<Integer, StickerItemModel> map, ChooseCoverVideoPlayerController chooseCoverVideoPlayerController, VideoPublishEditModel videoPublishEditModel, Context context) {
        this.$t = context;
        this.l0 = obj;
        this.l1 = map;
        this.l2 = chooseCoverVideoPlayerController;
        this.l3 = videoPublishEditModel;
    }
}

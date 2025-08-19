package Y;

import X.C0S03;
import X.C0S04;
import X.C1FIL;
import X.C2268221DjV;
import X.C709190Rl4;
import X.C716170RwK;
import X.C719870S5m;
import X.InterfaceC717640Ryh;
import X.InterfaceC719890S5o;
import X.InterfaceC741680SwN;
import X.InterfaceC744940T3x;
import android.app.Activity;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.imgtemplate.TemplateListCallback;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent;
import com.ss.android.ugc.aweme.tools.infini.nativetext.EditTextInputUIComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.UnifyEditorConfig;
import com.ss.android.ugc.gamora.editor.image.simple.SimpleImageEditRootScene;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ACListenerS250S0200000_17 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS250S0200000_17(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onClick$1(ACListenerS250S0200000_17 aCListenerS250S0200000_17, DialogInterface dialogInterface, int i) {
        ((EditTextInputUIComponent) aCListenerS250S0200000_17.l0).p1().LI((NativeTextContentData) aCListenerS250S0200000_17.l1);
        ((EditTextInputUIComponent) aCListenerS250S0200000_17.l0).LJJLIIIIJ(false);
    }

    public static final void onClick$5(ACListenerS250S0200000_17 aCListenerS250S0200000_17, DialogInterface dialogInterface, int i) {
        C2268221DjV.LIZ().LJJII().LIZ();
        C709190Rl4.LIZJ((InterfaceC744940T3x) aCListenerS250S0200000_17.l0);
        C709190Rl4.LIZ((FragmentActivity) aCListenerS250S0200000_17.l1);
    }

    public static final void onClick$0(ACListenerS250S0200000_17 aCListenerS250S0200000_17, DialogInterface dialogInterface, int i) {
        ((Activity) aCListenerS250S0200000_17.l0).finish();
        CreationData creationData = ((CoverEditOperateUIComponent) aCListenerS250S0200000_17.l1).getCreationData();
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CreativeMonitorExperiment.LJII("cover_exit_toast_confirm", new ALambdaS901S0100000_17(creationData, 442));
        CreationData creationData2 = ((CoverEditOperateUIComponent) aCListenerS250S0200000_17.l1).getCreationData();
        Intrinsics.checkNotNullParameter(creationData2, "creationData");
        CreativeMonitorExperiment.LJII("cancel_cover_edit", new ALambdaS901S0100000_17(creationData2, 439));
    }

    public static final void onClick$2(ACListenerS250S0200000_17 aCListenerS250S0200000_17, DialogInterface dialogInterface, int i) {
        if (C716170RwK.LIZ()) {
            ((InfiniSubtitleSceneV2) aCListenerS250S0200000_17.l0).getUiActions().LJJJJZI.invoke();
        }
        InfiniSubtitleSceneV2 infiniSubtitleSceneV2 = (InfiniSubtitleSceneV2) aCListenerS250S0200000_17.l0;
        C1FIL c1fil = (C1FIL) aCListenerS250S0200000_17.l1;
        InterfaceC717640Ryh interfaceC717640Ryh = infiniSubtitleSceneV2.a;
        if (interfaceC717640Ryh == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitlePlayStatusApi");
            interfaceC717640Ryh = null;
        }
        infiniSubtitleSceneV2.LLJLIL(c1fil, interfaceC717640Ryh.LLLLZLLIL());
    }

    public static final void onClick$3(ACListenerS250S0200000_17 aCListenerS250S0200000_17, DialogInterface dialogInterface, int i) {
        C0S04 c0s04 = C0S03.e;
        InterfaceC741680SwN workingPack = ((UnifyEditorConfig) aCListenerS250S0200000_17.l0).LJJJJLI().r5();
        c0s04.getClass();
        Intrinsics.checkNotNullParameter(workingPack, "workingPack");
        workingPack.getData().setAudioEffectData(null);
        workingPack.getEditor().LIZLLL().LLZLLLL();
        workingPack.getEditor().LIZLLL().LJJIJIL();
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS250S0200000_17.l1;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$4(ACListenerS250S0200000_17 aCListenerS250S0200000_17, DialogInterface dialogInterface, int i) {
        ((SimpleImageEditRootScene) aCListenerS250S0200000_17.l0).LLJJIJIIJIL();
        InterfaceC719890S5o interfaceC719890S5oLLJJL = ((SimpleImageEditRootScene) aCListenerS250S0200000_17.l0).LLJJL();
        if (interfaceC719890S5oLLJJL != null && interfaceC719890S5oLLJJL.L10(true)) {
            C719870S5m.LIZJ.LJIIJ("clear ImageTemplate data success.");
            Function1 function1 = (Function1) aCListenerS250S0200000_17.l1;
            if (function1 != null) {
                function1.invoke(TemplateListCallback.TemplateResult.SUCCESS);
            }
        } else {
            C719870S5m.LIZJ.LJ("clear ImageTemplate data failed.");
            CreativeStyleToastFactory.LIZJ(((SimpleImageEditRootScene) aCListenerS250S0200000_17.l0).getActivity(), "图片打开失败");
            Function1 function12 = (Function1) aCListenerS250S0200000_17.l1;
            if (function12 != null) {
                function12.invoke(TemplateListCallback.TemplateResult.FAILED);
            }
        }
        dialogInterface.dismiss();
    }
}

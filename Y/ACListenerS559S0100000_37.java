package Y;

import X.C0UCT;
import X.C548050LUq;
import X.C730500SeL;
import X.InterfaceC1897500zMv;
import X.InterfaceC548100LUv;
import android.content.DialogInterface;
import android.widget.TextView;
import com.bytedance.dux.drawable.CircleProgressDrawable;
import com.ss.android.ugc.aweme.feed.chapter.experiment.SyncSmartChapterNonBlockExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.browse.IChapterBrowseTitleBarView;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.ChapterGenerateScene;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditComponent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.TuplesKt;

/* loaded from: classes32.dex */
public class ACListenerS559S0100000_37 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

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
        }
    }

    public ACListenerS559S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$3(ACListenerS559S0100000_37 aCListenerS559S0100000_37, DialogInterface dialogInterface, int i) {
        ((C730500SeL) aCListenerS559S0100000_37.l0).getUiActions().LIZ.invoke();
        if (SyncSmartChapterNonBlockExperiment.LIZJ()) {
            C548050LUq c548050LUq = GenerateSmartChapterWithFlowHelper.LJJIIJ;
            C548050LUq.LIZ();
        }
    }

    public static final void onClick$0(ACListenerS559S0100000_37 aCListenerS559S0100000_37, DialogInterface dialogInterface, int i) {
        String strLJIILLIIL;
        IChapterBrowseTitleBarView iChapterBrowseTitleBarView = (IChapterBrowseTitleBarView) aCListenerS559S0100000_37.l0;
        ChapterMob chapterMob = iChapterBrowseTitleBarView.c;
        if (chapterMob != null) {
            InterfaceC1897500zMv interfaceC1897500zMv = iChapterBrowseTitleBarView.b;
            if (interfaceC1897500zMv != null) {
                strLJIILLIIL = interfaceC1897500zMv.LJIILLIIL();
            } else {
                strLJIILLIIL = null;
            }
            chapterMob.LJII(strLJIILLIIL);
        }
        InterfaceC1897500zMv interfaceC1897500zMv2 = ((IChapterBrowseTitleBarView) aCListenerS559S0100000_37.l0).b;
        if (interfaceC1897500zMv2 != null) {
            interfaceC1897500zMv2.LJIILJJIL();
        }
        InterfaceC548100LUv interfaceC548100LUv = ((IChapterBrowseTitleBarView) aCListenerS559S0100000_37.l0).d;
        if (interfaceC548100LUv != null) {
            interfaceC548100LUv.BZ0();
        }
    }

    public static final void onClick$1(ACListenerS559S0100000_37 aCListenerS559S0100000_37, DialogInterface dialogInterface, int i) {
        String strLJIILLIIL;
        IChapterBrowseTitleBarView iChapterBrowseTitleBarView = (IChapterBrowseTitleBarView) aCListenerS559S0100000_37.l0;
        ChapterMob chapterMob = iChapterBrowseTitleBarView.c;
        if (chapterMob != null) {
            InterfaceC1897500zMv interfaceC1897500zMv = iChapterBrowseTitleBarView.b;
            if (interfaceC1897500zMv != null) {
                strLJIILLIIL = interfaceC1897500zMv.LJIILLIIL();
            } else {
                strLJIILLIIL = null;
            }
            chapterMob.LJII(strLJIILLIIL);
        }
        InterfaceC1897500zMv interfaceC1897500zMv2 = ((IChapterBrowseTitleBarView) aCListenerS559S0100000_37.l0).b;
        if (interfaceC1897500zMv2 != null) {
            interfaceC1897500zMv2.LJIILJJIL();
        }
        InterfaceC548100LUv interfaceC548100LUv = ((IChapterBrowseTitleBarView) aCListenerS559S0100000_37.l0).d;
        if (interfaceC548100LUv != null) {
            interfaceC548100LUv.BZ0();
        }
    }

    public static final void onClick$2(ACListenerS559S0100000_37 aCListenerS559S0100000_37, DialogInterface dialogInterface, int i) {
        ChapterGenerateScene chapterGenerateScene = (ChapterGenerateScene) aCListenerS559S0100000_37.l0;
        chapterGenerateScene.LLJLIL();
        chapterGenerateScene.LLJJIJIL().ZE(true);
        CircleProgressDrawable circleProgressDrawable = chapterGenerateScene.s;
        if (circleProgressDrawable != null) {
            circleProgressDrawable.setProgress(0);
        }
        TextView textView = chapterGenerateScene.k;
        if (textView != null) {
            textView.setText("0%");
        }
    }

    public static final void onClick$4(ACListenerS559S0100000_37 aCListenerS559S0100000_37, DialogInterface dialogInterface, int i) {
        GenericTemplateEditComponent genericTemplateEditComponent = (GenericTemplateEditComponent) aCListenerS559S0100000_37.l0;
        C0UCT c0uct = genericTemplateEditComponent.z;
        if (c0uct != null) {
            genericTemplateEditComponent.d.LJI(TuplesKt.to(c0uct.getId(), Boolean.FALSE));
        }
        if (StringExtKt.isNotNullOrEmpty(((GenericTemplateEditComponent) aCListenerS559S0100000_37.l0).y)) {
            ((GenericTemplateEditComponent) aCListenerS559S0100000_37.l0).ik().r5().getEditor().LIZ.LJIIJ(((GenericTemplateEditComponent) aCListenerS559S0100000_37.l0).y);
        }
        ((GenericTemplateEditComponent) aCListenerS559S0100000_37.l0).s0();
    }
}

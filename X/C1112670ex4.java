package X;

import cn.everphoto.template_panel.fragment.CutSameTemplateFragment$downloadTemplate$listener$1;
import com.bytedance.ies.cutsame.cut_android.NLETemplateSource;
import com.bytedance.ies.cutsame.cut_android.TemplateSource;
import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ex4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112670ex4 extends C1112660ex3 {
    public final C1112660ex3 LJ;
    public boolean LJFF;

    @Override // X.C1112660ex3
    public final TemplateSource LIZ() {
        return this.LJ.LIZ();
    }

    @Override // X.C1112660ex3
    public final void LJ(NLETemplateModel nLETemplateModel) {
        this.LJ.LJ(nLETemplateModel);
    }

    @Override // X.C1112660ex3
    public final void LJFF(NLETemplateSource nLETemplateSource) {
        this.LJ.LJFF(nLETemplateSource);
    }

    @Override // X.C1112660ex3
    public final void LJI(TemplateModel templateModel) {
        this.LJ.LJI(templateModel);
    }

    @Override // X.C1112660ex3
    public final void LJII(TemplateSource templateSource) {
        this.LJ.LJII(templateSource);
    }

    public C1112670ex4(CutSameTemplateFragment$downloadTemplate$listener$1 innerListener) {
        Intrinsics.checkNotNullParameter(innerListener, "innerListener");
        this.LJ = innerListener;
        this.LJFF = true;
    }

    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
    public final void onPreSuccess(NLETemplateModel nLETemplateModel) {
        if (!this.LJFF) {
            return;
        }
        this.LJ.onPreSuccess(nLETemplateModel);
    }

    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.PrepareListener
    public final void onSuccess(TemplateModel templateModel) {
        if (!this.LJFF) {
            return;
        }
        this.LJ.onSuccess(templateModel);
    }

    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.PrepareListener
    public final void onPreSuccess(TemplateModel templateModel) {
        if (!this.LJFF) {
            return;
        }
        this.LJ.onPreSuccess(templateModel);
    }

    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
    public final void onSuccess(NLETemplateModel nLETemplateModel) {
        if (!this.LJFF) {
            return;
        }
        this.LJ.onSuccess(nLETemplateModel);
    }

    @Override // X.C1112660ex3
    public final void LIZJ(ArrayList<MediaItem> arrayList, ArrayList<TextItem> arrayList2) {
        if (!this.LJFF) {
            return;
        }
        this.LJ.LIZJ(arrayList, arrayList2);
    }

    @Override // X.C1112660ex3
    public final void LIZLLL(ArrayList<MediaItem> arrayList, ArrayList<TextItem> arrayList2) {
        if (!this.LJFF) {
            return;
        }
        this.LJ.LIZLLL(arrayList, arrayList2);
    }

    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener, com.bytedance.ies.cutsame.cut_android.PrepareListener
    public final void onError(int i, String str) {
        if (!this.LJFF) {
            return;
        }
        this.LJ.onError(i, str);
    }

    @Override // X.C1112660ex3, com.bytedance.ies.cutsame.cut_android.NLEPrepareListener
    public final void onProgress(float f, String str) {
        if (!this.LJFF) {
            return;
        }
        this.LJ.onProgress(f, str);
    }

    @Override // X.C1112660ex3
    public final void LIZIZ(int i, int i2, String aspectRatio) {
        Intrinsics.checkNotNullParameter(aspectRatio, "aspectRatio");
        if (!this.LJFF) {
            return;
        }
        this.LJ.LIZIZ(i, i2, aspectRatio);
    }
}

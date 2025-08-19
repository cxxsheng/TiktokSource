package X;

import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericTemplateAddC3RecommendMultiAssets;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericTemplateAddC3RecommendSinglePhoto;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericTemplateAddC3RecommendSingleVideo;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericTemplateMultiAssetsNewExperiment;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericTemplateSinglePhotoNewExperiment;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.GenericTemplateSingleVideoNewExperiment;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UB8, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UB8 implements InterfaceC1094830eUI {
    @Override // X.InterfaceC1094830eUI
    public final ArrayList<String> LIZIZ() {
        boolean z;
        if ((GenericTemplateSinglePhotoNewExperiment.LIZ() && ((Boolean) EditGenericTemplateAddC3RecommendSinglePhoto.LIZ.getValue()).booleanValue()) || ((GenericTemplateSingleVideoNewExperiment.LIZ() && ((Boolean) EditGenericTemplateAddC3RecommendSingleVideo.LIZ.getValue()).booleanValue()) || (GenericTemplateMultiAssetsNewExperiment.LIZ() && ((Boolean) EditGenericTemplateAddC3RecommendMultiAssets.LIZ.getValue()).booleanValue()))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ArrayList<String> arrayList = new ArrayList<>();
            Intrinsics.checkNotNullParameter(this, "this");
            arrayList.addAll(C1776090wD6.LIZ);
            arrayList.add("tt_c3_cls");
            return arrayList;
        }
        Intrinsics.checkNotNullParameter(this, "this");
        return C1776090wD6.LIZ;
    }
}

package X;

import Y.AObjectS288S0100000_18;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorUnifyTrimCrop;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0TxW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767870TxW extends AbsUnifyEditorFunctionalItem implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final AObjectS288S0100000_18 h;

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final CharSequence LJ() {
        return "旋转";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final int LJFF() {
        return R.drawable.__res_0x7f0831b8;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final int LJIIIIZZ() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final AbstractC767830TxS LJII() {
        return new AbstractC767830TxS() { // from class: X.0TxX
        };
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZ() {
        ((UnifyEditorApi) this.e.getValue(this, i[0])).yf0().observe(this.a, this.h);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZLLL() {
        ((UnifyEditorCropPreviewApi) this.f.getValue(this, i[1])).LX();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C767870TxW.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C767870TxW.class, "unifyCropPreviewApi", "getUnifyCropPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/previewgesture/crop/UnifyEditorCropPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C767870TxW.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final boolean LJIIIZ() {
        boolean zBooleanValue;
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorUnifyTrimCrop unifyTrimCrop;
        Boolean supportRotate;
        C680150QfK c680150QfK = this.g;
        KProperty<?>[] kPropertyArr = i;
        CreationData creationData = (CreationData) c680150QfK.getValue(this, kPropertyArr[2]);
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (unifyTrimCrop = feature.getUnifyTrimCrop()) != null && (supportRotate = unifyTrimCrop.getSupportRotate()) != null) {
            zBooleanValue = supportRotate.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (zBooleanValue && ((C764350Trq) ((UnifyEditorApi) this.e.getValue(this, kPropertyArr[0])).yf0().getValue()).LIZ == UnifyEditorApi.Function.CROP) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C767870TxW(ObjectContainer diContainer, InterfaceC767910Txa container) {
        super(container);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(container, "container");
        this.d = diContainer;
        this.e = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
        this.f = C680170QfM.LIZ(diContainer, UnifyEditorCropPreviewApi.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = new AObjectS288S0100000_18(this, 179);
    }
}

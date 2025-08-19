package X;

import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.common.utility.UIUtils;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.search.dynamic.business.mix.MixDynamicCardFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893310YuM extends MixDynamicCardFactory {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C893310YuM(DynamicDocument document) {
        super(document);
        Intrinsics.checkNotNullParameter(document, "document");
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.business.GenericDynamicCardFactory
    public final AnnieXLynxModel LJFF(C893960YvP data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int iPx2dip = UIUtils.px2dip(this.LIZ.a, C1211300hW9.LIZ(r2, null));
        AnnieXLynxModel annieXLynxModelLJFF = super.LJFF(data);
        if (annieXLynxModelLJFF == null) {
            return null;
        }
        TemplateData globalProps = annieXLynxModelLJFF.getGlobalProps();
        if (globalProps != null) {
            globalProps.put("screenWidth", Integer.valueOf(iPx2dip));
        } else {
            globalProps = null;
        }
        return AnnieXLynxModel.copy$default(annieXLynxModelLJFF, null, null, null, globalProps, null, null, null, null, null, false, false, null, null, false, null, 32759, null);
    }
}

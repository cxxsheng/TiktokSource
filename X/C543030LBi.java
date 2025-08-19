package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.search.entrance.composer.SearchVideoEditorConfigImpl;
import com.ss.android.ugc.aweme.services.composer.ComposerType;
import com.ss.android.ugc.aweme.services.composer.ISearchVideoEditorConfig;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543030LBi {
    public Map<ComposerType<?, ?>, C500770Jdg> LIZ;

    public final void LIZ() {
        ISearchVideoEditorConfig iSearchVideoEditorConfigLIZ;
        Map<ComposerType<?, ?>, C500770Jdg> map = this.LIZ;
        Intrinsics.checkNotNull(map);
        InterfaceC543340LCn interfaceC543340LCnLIZLLL = C2252381Cz3.LIZIZ.LIZLLL();
        ALambdaS588S0200000_12 aLambdaS588S0200000_12 = new ALambdaS588S0200000_12(map, (Map<ComposerType<?, ?>, C500770Jdg>) ComposerType.CameraType.INSTANCE, (ComposerType<Object, Object>) 31);
        ComposerType.EditorType editorType = ComposerType.EditorType.INSTANCE;
        ALambdaS588S0200000_12 aLambdaS588S0200000_122 = new ALambdaS588S0200000_12(map, (Map<ComposerType<?, ?>, C500770Jdg>) editorType, (ComposerType<Object, Object>) 31);
        ComposerType.PublishType publishType = ComposerType.PublishType.INSTANCE;
        ALambdaS588S0200000_12 aLambdaS588S0200000_123 = new ALambdaS588S0200000_12(map, (Map<ComposerType<?, ?>, C500770Jdg>) publishType, (ComposerType<Object, Object>) 31);
        ALambdaS588S0200000_12 aLambdaS588S0200000_124 = new ALambdaS588S0200000_12(map, (Map<ComposerType<?, ?>, C500770Jdg>) ComposerType.AlbumType.INSTANCE, (ComposerType<Object, Object>) 31);
        ComposerType.BizDataType bizDataType = ComposerType.BizDataType.INSTANCE;
        ALambdaS588S0200000_12 aLambdaS588S0200000_125 = new ALambdaS588S0200000_12(map, (Map<ComposerType<?, ?>, C500770Jdg>) bizDataType, (ComposerType<Object, Object>) 31);
        ALambdaS588S0200000_12 aLambdaS588S0200000_126 = new ALambdaS588S0200000_12(map, (Map<ComposerType<?, ?>, C500770Jdg>) ComposerType.DataConfigType.INSTANCE, (ComposerType<Object, Object>) 31);
        ComposerType.FeatureConfigType featureConfigType = ComposerType.FeatureConfigType.INSTANCE;
        interfaceC543340LCnLIZLLL.LJ(aLambdaS588S0200000_12, aLambdaS588S0200000_122, aLambdaS588S0200000_123, aLambdaS588S0200000_124, aLambdaS588S0200000_125, aLambdaS588S0200000_126, new ALambdaS588S0200000_12(map, (Map<ComposerType<?, ?>, C500770Jdg>) featureConfigType, (ComposerType<Object, Object>) 31), new ALambdaS588S0200000_12(map, (Map<ComposerType<?, ?>, C500770Jdg>) ComposerType.FlowConfigType.INSTANCE, (ComposerType<Object, Object>) 31));
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchVideoEditorConfig.class, false);
        if (serviceFromMap != null) {
            iSearchVideoEditorConfigLIZ = (ISearchVideoEditorConfig) serviceFromMap;
        } else {
            iSearchVideoEditorConfigLIZ = SearchVideoEditorConfigImpl.LIZ();
        }
        iSearchVideoEditorConfigLIZ.supplyVideoCreationConfig(new ALambdaS588S0200000_12(map, (Map<ComposerType<?, ?>, C500770Jdg>) editorType, (ComposerType<Object, Object>) 31), new ALambdaS588S0200000_12(map, (Map<ComposerType<?, ?>, C500770Jdg>) publishType, (ComposerType<Object, Object>) 31), new ALambdaS588S0200000_12(map, (Map<ComposerType<?, ?>, C500770Jdg>) bizDataType, (ComposerType<Object, Object>) 31), new ALambdaS588S0200000_12(map, (Map<ComposerType<?, ?>, C500770Jdg>) featureConfigType, (ComposerType<Object, Object>) 31));
        IMProxy.get().getImVideoEditorConfigService().LIZ();
    }
}

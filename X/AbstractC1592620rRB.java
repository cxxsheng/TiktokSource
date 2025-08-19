package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.stylesetting.model.BaseStyleSettingModel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rRB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1592620rRB {
    public InterfaceC1592640rRD LIZ;
    public final Map<Class<?>, AbstractC1592710rRK<?, ?>> LIZIZ = new LinkedHashMap();

    public abstract float LIZJ(float f);

    public abstract int LIZLLL(float f);

    public abstract String LJ();

    public abstract void LJFF();

    public abstract void LJI();

    public abstract void LJII();

    public abstract void LJIIIIZZ(int i, Class cls);

    public abstract void LJIIIZ(DataCenter dataCenter);

    public final <T extends AbstractC1592930rRg> T LIZ(Class<T> styleType) {
        Intrinsics.checkNotNullParameter(styleType, "styleType");
        AbstractC1592710rRK abstractC1592710rRK = (AbstractC1592710rRK) ((LinkedHashMap) this.LIZIZ).get(styleType);
        if (abstractC1592710rRK == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(styleType.getSimpleName());
            sb.append(" has no related strategy in ");
            sb.append(getClass().getSimpleName());
            sb.append(", make sure you register it");
            ALogger.i("IPSStyleSettingPresenter", StringBuilderCache.release(sb));
        } else {
            BaseStyleSettingModel<T> baseStyleSettingModelLIZ = abstractC1592710rRK.LIZ();
            if (baseStyleSettingModelLIZ != null) {
                return (T) baseStyleSettingModelLIZ.LIZIZ();
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends AbstractC1592930rRg, V> V LIZIZ(Class<T> styleType, Class<V> valueType) {
        Intrinsics.checkNotNullParameter(styleType, "styleType");
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        AbstractC1592710rRK abstractC1592710rRK = (AbstractC1592710rRK) ((LinkedHashMap) this.LIZIZ).get(styleType);
        if (abstractC1592710rRK == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(styleType.getSimpleName());
            sb.append(" has no related strategy in ");
            sb.append(LJ());
            sb.append(", make sure you register it");
            ALogger.i("IPSStyleSettingPresenter", StringBuilderCache.release(sb));
            return null;
        }
        return (V) abstractC1592710rRK.LIZIZ(abstractC1592710rRK.LIZ().LIZIZ());
    }
}

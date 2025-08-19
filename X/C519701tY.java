package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import com.ss.android.ugc.aweme.search.smart.api.ISearchFeatureCenterManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01tY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C519701tY extends ViewModel implements ISearchFeatureCenterManager {
    public static final /* synthetic */ int b = 0;
    public final HashMap<String, IFeatureCenter> a = new HashMap<>();

    @Override // com.ss.android.ugc.aweme.search.smart.api.ISearchFeatureCenterManager
    public final void addFeatureCenter(final String centerType) {
        Intrinsics.checkNotNullParameter(centerType, "centerType");
        if (!this.a.containsKey(centerType)) {
            this.a.put(centerType, new AbstractC513401sX(centerType) { // from class: X.01sa
                public final String LIZJ;

                @Override // com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter
                public final String getCenterId() {
                    return this.LIZJ;
                }

                {
                    Intrinsics.checkNotNullParameter(centerType, "centerId");
                    this.LIZJ = centerType;
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.search.smart.api.ISearchFeatureCenterManager
    public final IFeatureCenter getFeatureCenter(String centerType) {
        Intrinsics.checkNotNullParameter(centerType, "centerType");
        if (centerType.length() == 0) {
            return null;
        }
        return this.a.get(centerType);
    }
}

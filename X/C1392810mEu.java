package X;

import X.C1392790mEs;
import X.InterfaceC1393770mGS;
import X.InterfaceC290650BKq;
import com.bytedance.creativex.recorder.beauty.RecordBeautyPanelComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.tools.beauty.service.impl.RecordBeautyBuriedManager;
import com.ss.android.ugc.gamora.recorder.beauty.RecordBeautyPanelComponentFactoryKt$createBeautyPanelComponent$1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS107S0400000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1392810mEu {
    /* JADX WARN: Type inference failed for: r1v3, types: [com.ss.android.ugc.gamora.recorder.beauty.RecordBeautyPanelComponentFactoryKt$createBeautyPanelComponent$1] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0mF1] */
    public static final RecordBeautyPanelComponentFactoryKt$createBeautyPanelComponent$1 LIZ(final ObjectContainer diContainer, final AbstractC2274651Dts parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Object objLJII = diContainer.LJII(null, ShortVideoContext.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
        final RecordBeautyBuriedManager recordBeautyBuriedManager = new RecordBeautyBuriedManager((ShortVideoContext) objLJII);
        final ?? r5 = new InterfaceC290650BKq() { // from class: X.0mF1
        };
        final AFLambdaS323S0000000_25 aFLambdaS323S0000000_25 = AFLambdaS323S0000000_25.get$arr$(566);
        final ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(diContainer, 1193);
        return new RecordBeautyPanelComponent(parent, diContainer) { // from class: com.ss.android.ugc.gamora.recorder.beauty.RecordBeautyPanelComponentFactoryKt$createBeautyPanelComponent$1
            @Override // com.bytedance.creativex.recorder.beauty.RecordBeautyPanelComponent
            public final C1392790mEs s0(ObjectContainer objectContainer) {
                Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
                return new C1392790mEs(new ALambdaS107S0400000_29(recordBeautyBuriedManager, (RecordBeautyBuriedManager) r5, (InterfaceC290650BKq) aFLambdaS323S0000000_25, (Function0<Integer>) aLambdaS913S0100000_29, (Function1<? super InterfaceC1393770mGS, ? extends InterfaceC1393770mGS>) 19), objectContainer);
            }
        };
    }
}

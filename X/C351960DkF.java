package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351960DkF {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    @JvmStatic
    public static final C356000Dql LIZ() {
        return new C356000Dql(0);
    }

    public static void LIZIZ() {
        if (LIZ.compareAndSet(false, true)) {
            List customPoolCreators = CollectionsKt__CollectionsKt.listOf((Object[]) new BaseSlcPoolCreator[]{new BaseSlcPoolCreator() { // from class: X.0DkE
                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final boolean canPreCreate() {
                    return true;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final String getElementType() {
                    return "View";
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final float threshold() {
                    return 0.2f;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final int poolSize() {
                    return ECSettingKeys.getULTIMATE_BUY_VIEW_POOL_CONFIG().getViewPoolSize();
                }
            }, new BaseSlcPoolCreator() { // from class: X.0DkG
                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final boolean canPreCreate() {
                    return true;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final String getElementType() {
                    return "Image";
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final float threshold() {
                    return 0.2f;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final int poolSize() {
                    return ECSettingKeys.getULTIMATE_BUY_VIEW_POOL_CONFIG().getImagePoolSize();
                }
            }, new BaseSlcPoolCreator() { // from class: X.0DkH
                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final boolean canPreCreate() {
                    return true;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final String getElementType() {
                    return "Text";
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final float threshold() {
                    return 0.2f;
                }

                @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                public final int poolSize() {
                    return ECSettingKeys.getULTIMATE_BUY_VIEW_POOL_CONFIG().getTextPoolSize();
                }
            }});
            Intrinsics.checkNotNullParameter(customPoolCreators, "customPoolCreators");
            SliceRender.INSTANCE.getClass();
            SliceRender.LIZLLL("yata_skubuy", customPoolCreators);
        }
    }
}

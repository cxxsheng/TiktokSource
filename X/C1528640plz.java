package X;

import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.postprocessor.ForestPostProcessor;

/* renamed from: X.0plz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528640plz<T> extends RequestParams {
    public final ForestPostProcessor<T> LJJII;

    public C1528640plz() {
        throw null;
    }

    public C1528640plz(RequestParams requestParams, ForestPostProcessor forestPostProcessor) {
        super(requestParams, requestParams.LJIIL);
        this.LJJII = forestPostProcessor;
    }

    public C1528640plz(ForestPostProcessor<T> forestPostProcessor, Scene scene) {
        super(scene);
        this.LJJII = forestPostProcessor;
    }
}

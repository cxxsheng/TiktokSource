package X;

import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0tgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678930tgO implements InterfaceC1332450kfY<SlidesDetailParams> {
    @JvmStatic
    public static SlidesDetailParamsProxy.Builder LIZIZ() {
        return new SlidesDetailParamsProxy.Builder(0);
    }

    @Override // X.InterfaceC1332450kfY
    public final SlidesDetailParams LIZ(Bundle bundle) {
        SlidesDetailParams slidesDetailParams = new SlidesDetailParams();
        slidesDetailParams.bindData(bundle);
        return slidesDetailParams;
    }
}

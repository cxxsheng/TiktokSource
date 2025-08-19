package X;

import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParamsProxy;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tXI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673290tXI {
    public static final SlidesDetailParamsProxy.Builder LIZIZ(C826410WNg curStateInfo, SlidesDetailParamsProxy.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(curStateInfo, "curStateInfo");
        boolean z = C826380WNd.LIZ;
        if (!C826380WNd.LIZ(curStateInfo.LIZ)) {
            return builder;
        }
        LIZJ(C826430WNi.LIZIZ.LIZIZ(curStateInfo, builder.LIZ()), builder);
        return builder;
    }

    public static final void LIZJ(C826410WNg c826410WNg, SlidesDetailParamsProxy.Builder builder) {
        builder.LJFF(c826410WNg.LIZJ.optBoolean("enableAutoPlay"));
        builder.LJIIJJI(c826410WNg.LIZJ.optInt("index"));
        boolean zOptBoolean = c826410WNg.LIZJ.optBoolean("userScrolled");
        Bundle bundle = builder.LIZ;
        SlidesDetailParamsProxy.Companion.getClass();
        bundle.putBoolean(SlidesDetailParamsProxy.intentKeys[16], zOptBoolean);
        builder.setOptMuteBGM(Boolean.valueOf(c826410WNg.LIZJ.optBoolean("muted")));
    }

    public static final SlidesDetailParamsProxy.Builder LIZ(SlidesDetailParamsProxy.Builder builder, String eventType) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (!C826380WNd.LIZ(eventType)) {
            return builder;
        }
        LIZJ(C826430WNi.LIZIZ.LIZJ(eventType), builder);
        C0UPX c0upx = new C0UPX();
        StringBuilder sb = StringBuilderCache.get();
        SlidesDetailParamsProxy.Companion.getClass();
        String[] strArr = SlidesDetailParamsProxy.intentKeys;
        sb.append(strArr[34]);
        sb.append('_');
        sb.append(builder.hashCode());
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC1673010tWq.LLLLIILL.getClass();
        ((ConcurrentHashMap) C1672990tWo.LIZ).put(strRelease, c0upx);
        builder.LIZ.putString(strArr[34], strRelease);
        return builder;
    }
}

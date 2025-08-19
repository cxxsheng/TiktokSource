package X;

import com.bytedance.android.live.effect.template.BeautifyTemplate;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0nJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434270nJm {
    @JvmStatic
    public static final BeautifyTemplate LIZ(LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        if (liveMode == LiveMode.MEDIA) {
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(BeautifyTemplate.BeautifyContentType.BEAUTY, BeautifyTemplate.BeautifyContentType.FILTER);
            Integer value = new SSettingKey<Integer>() { // from class: X.04UW
            }.getValue();
            if (value.intValue() < 0 || value.intValue() > listMutableListOf.size()) {
                value = Integer.valueOf(listMutableListOf.size());
            }
            Intrinsics.checkNotNull(value);
            listMutableListOf.add(value.intValue(), BeautifyTemplate.BeautifyContentType.BODY_BEAUTY);
            BeautifyTemplate beautifyTemplate = new BeautifyTemplate(listMutableListOf);
            beautifyTemplate.LIZIZ = false;
            return beautifyTemplate;
        }
        BeautifyTemplate beautifyTemplate2 = new BeautifyTemplate(CollectionsKt__CollectionsKt.mutableListOf(BeautifyTemplate.BeautifyContentType.BEAUTY, BeautifyTemplate.BeautifyContentType.MAKEUPS, BeautifyTemplate.BeautifyContentType.FILTER));
        Integer value2 = new SSettingKey<Integer>() { // from class: X.04UW
        }.getValue();
        if (value2.intValue() < 0 || value2.intValue() > beautifyTemplate2.LIZ.size()) {
            value2 = Integer.valueOf(beautifyTemplate2.LIZ.size());
        }
        List<BeautifyTemplate.BeautifyContentType> list = beautifyTemplate2.LIZ;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<com.bytedance.android.live.effect.template.BeautifyTemplate.BeautifyContentType>");
        List listAsMutableList = TypeIntrinsics.asMutableList(list);
        Intrinsics.checkNotNull(value2);
        listAsMutableList.add(value2.intValue(), BeautifyTemplate.BeautifyContentType.BODY_BEAUTY);
        return beautifyTemplate2;
    }
}

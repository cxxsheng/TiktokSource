package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.LogSceneSelectorConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.036n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC8314036n extends AbstractC886003Rn<Object> {
    public final C8315036o b;
    public final String c;
    public final Map<Integer, String> d;
    public final ArrayList<String> e;

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return this.b;
    }

    public AbstractC8314036n(LogSceneSelectorConfig sceneConfig) {
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        this.b = new C8315036o();
        this.c = "json";
        this.d = new LinkedHashMap();
        this.e = new ArrayList<>();
        int i = 0;
        for (Object obj : sceneConfig.getScenes()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (str.length() != 0) {
                Map<String, String> sceneTranslate = sceneConfig.getSceneTranslate();
                String str2 = (sceneTranslate == null || (str2 = sceneTranslate.get(str)) == null) ? "" : str2;
                if (true ^ StringsKt__StringsKt.isBlank(str2)) {
                    this.d.put(Integer.valueOf(i), str2);
                    this.e.add("");
                } else {
                    this.e.add(str);
                }
            }
            i = i2;
        }
    }
}

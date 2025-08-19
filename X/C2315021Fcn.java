package X;

import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Fcn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315021Fcn {
    public static Effect LIZIZ(List list, String str) {
        Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect.setEffect_id("1111111");
        effect.setPanel("model");
        effect.setName("Stub");
        if (list != null) {
            effect.setRequirements(list);
        }
        if (str != null && str.length() > 0) {
            effect.setModel_names(str);
        }
        return effect;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.effectmanager.effect.model.Effect LIZ(com.ss.ugc.effectplatform.EffectConfig r1, java.util.List r2, java.util.Map r3) {
        /*
            java.lang.String r0 = "effectConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            if (r3 == 0) goto L1c
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L1c
            com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter r0 = r1.LJIJJLI
            if (r0 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            com.ss.ugc.effectplatform.bridge.jsonconverter.IAndroidJsonConverter r0 = r0.LIZ
            java.lang.String r0 = r0.convertObjToJson(r3)
            if (r0 != 0) goto L1e
        L1c:
            java.lang.String r0 = ""
        L1e:
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = LIZIZ(r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2315021Fcn.LIZ(com.ss.ugc.effectplatform.EffectConfig, java.util.List, java.util.Map):com.ss.android.ugc.effectmanager.effect.model.Effect");
    }
}

package X;

import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F9c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306291F9c {
    /* JADX WARN: Multi-variable type inference failed */
    public static final String LIZIZ(SlipEffect slipEffect) {
        Intrinsics.checkNotNullParameter(slipEffect, "<this>");
        if (slipEffect instanceof C0QNC) {
            return ((C0QNC) slipEffect).getTabName();
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Effect LIZ(SlipEffect slipEffect) {
        Intrinsics.checkNotNullParameter(slipEffect, "<this>");
        if (slipEffect instanceof C0QNC) {
            return ((C0QNC) slipEffect).getEffect();
        }
        if (slipEffect instanceof C772600UCh) {
            String str = ((C772600UCh) slipEffect).LIZIZ;
            Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            effect.setName(str);
            return effect;
        }
        if (slipEffect instanceof C1395470mJC) {
            return ((C1395470mJC) slipEffect).LIZ;
        }
        if (slipEffect instanceof C1395520mJH) {
            Effect effect2 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            effect2.setName(((C1395520mJH) slipEffect).LIZIZ);
            return effect2;
        }
        return new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
    }
}

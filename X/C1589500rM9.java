package X;

import android.text.SpannableString;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.service.richcontent.LiveRichContentEngine;
import com.bytedance.live.richcontent.engine.SpanRendClient;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rM9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589500rM9 {
    public static final C15812060x LIZ = new C15812060x(0.0f);
    public static final C1589490rM8 LIZIZ = new C1589490rM8(0, true, 1.0f);

    public static boolean LIZ() {
        Boolean value = new SettingKey<Boolean>() { // from class: X.082W
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public static InterfaceC1577670r34 LIZIZ(IText text, InterfaceC1589520rMB callBack) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (LIZ()) {
            return LiveRichContentEngine.LIZ().LIZ().LIZJ(C1589310rLq.LIZ(text, null, 1.0f), LIZIZ, new C1589530rMC(callBack));
        }
        C15812060x c15812060x = LIZ;
        AnonymousClass0671.LIZ.getClass();
        C1596210rWy.LIZIZ.LJ(text, null, c15812060x, new C1589510rMA(callBack));
        return null;
    }

    public static SpannableString LIZLLL(C1586890rHw renderText, C1583080rBn c1583080rBn) {
        InterfaceC1596510rXS interfaceC1596510rXS;
        C1589490rM8 c1589490rM8;
        Intrinsics.checkNotNullParameter(renderText, "renderText");
        if (LIZ()) {
            if (c1583080rBn == null || (c1589490rM8 = c1583080rBn.LIZIZ) == null) {
                c1589490rM8 = LIZIZ;
            }
            SpanRendClient spanRendClientLIZ = LiveRichContentEngine.LIZ().LIZ();
            int i = C1596040rWh.LIZ;
            return spanRendClientLIZ.LJ(C1596040rWh.LIZJ(renderText, c1589490rM8.LJIIIIZZ, LiveAudienceAvatarConfig.DEFAULT), c1589490rM8).LIZ;
        }
        if (c1583080rBn == null || (interfaceC1596510rXS = c1583080rBn.LIZ) == null) {
            interfaceC1596510rXS = LIZ;
        }
        AnonymousClass0671.LIZ.getClass();
        C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
        return C1596210rWy.LIZ(renderText, interfaceC1596510rXS, false).LIZ;
    }

    public static void LIZJ(C1586890rHw renderText, InterfaceC1589520rMB callBack, C1583080rBn c1583080rBn, boolean z, int i) {
        InterfaceC1596510rXS interfaceC1596510rXS;
        C1589490rM8 c1589490rM8;
        if ((i & 4) != 0) {
            c1583080rBn = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(renderText, "renderText");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (LIZ()) {
            if (c1583080rBn == null || (c1589490rM8 = c1583080rBn.LIZIZ) == null) {
                c1589490rM8 = LIZIZ;
            }
            int i2 = C1596040rWh.LIZ;
            LiveRichContentEngine.LIZ().LIZ().LIZJ(C1596040rWh.LIZJ(renderText, c1589490rM8.LJIIIIZZ, LiveAudienceAvatarConfig.DEFAULT), c1589490rM8, new C1589530rMC(callBack));
            return;
        }
        if (c1583080rBn == null || (interfaceC1596510rXS = c1583080rBn.LIZ) == null) {
            interfaceC1596510rXS = LIZ;
        }
        AnonymousClass0671.LIZ.getClass();
        C1596210rWy.LIZIZ.LIZLLL(renderText, interfaceC1596510rXS, new C1589510rMA(callBack), z);
    }
}

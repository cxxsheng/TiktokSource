package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.EffectPosition;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708970Rki {
    public static final C700310RSg LIZLLL(Effect effect, int i, RequestSource requestSource, Bundle bundle) {
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        return new C700310RSg(effect, i, requestSource, bundle, null, 16);
    }

    public static C700310RSg LIZ(RequestSource requestSource, Integer num, Boolean bool, int i) {
        int iIntValue;
        if ((i & 1) != 0) {
            requestSource = RequestSource.MANUAL_SET;
        }
        if ((i & 2) != 0) {
            num = Integer.valueOf(EffectPosition.CrossIcon.getValue());
        }
        if ((i & 4) != 0) {
            bool = Boolean.FALSE;
        }
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        return new C700310RSg(null, iIntValue, requestSource, null, bool, 8);
    }

    public static C700680RTr LIZJ(Effect effect, int i, Bundle bundle, C0RVP c0rvp, C701480RWt c701480RWt) {
        RequestSource requestSource = RequestSource.UI_CLICK;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        return new C700680RTr(effect, i, requestSource, null, bundle, c0rvp, null, Integer.MIN_VALUE, null, false, false, true, c701480RWt);
    }

    public static C700680RTr LIZIZ(Effect effect, int i, RequestSource requestSource, List list, Bundle bundle, C0RVP c0rvp, InterfaceC700690RTs interfaceC700690RTs, int i2, String str, boolean z, boolean z2, boolean z3, C701480RWt c701480RWt, int i3) {
        boolean z4 = z3;
        boolean z5 = z2;
        String str2 = str;
        int i4 = i2;
        Bundle bundle2 = bundle;
        C0RVP c0rvp2 = c0rvp;
        boolean z6 = z;
        List autoDownload = list;
        InterfaceC700690RTs interfaceC700690RTs2 = interfaceC700690RTs;
        RequestSource requestSource2 = requestSource;
        int i5 = i;
        if ((i3 & 1) != 0) {
            i5 = -1;
        }
        if ((i3 & 2) != 0) {
            requestSource2 = RequestSource.UI_CLICK;
        }
        if ((i3 & 4) != 0) {
            autoDownload = CollectionsKt__CollectionsKt.emptyList();
        }
        C701480RWt c701480RWt2 = null;
        if ((i3 & 8) != 0) {
            bundle2 = null;
        }
        if ((i3 & 16) != 0) {
            c0rvp2 = null;
        }
        if ((i3 & 32) != 0) {
            interfaceC700690RTs2 = null;
        }
        if ((i3 & 64) != 0) {
            i4 = Integer.MIN_VALUE;
        }
        if ((i3 & 128) != 0) {
            str2 = null;
        }
        if ((i3 & 256) != 0) {
            z6 = false;
        }
        if ((i3 & 512) != 0) {
            z5 = false;
        }
        if ((i3 & 1024) != 0) {
            z4 = true;
        }
        if ((i3 & 2048) == 0) {
            c701480RWt2 = c701480RWt;
        }
        Intrinsics.checkNotNullParameter(effect, "<this>");
        Intrinsics.checkNotNullParameter(requestSource2, "requestSource");
        Intrinsics.checkNotNullParameter(autoDownload, "autoDownload");
        return new C700680RTr(effect, i5, requestSource2, autoDownload, bundle2, c0rvp2, interfaceC700690RTs2, i4, str2, z6, z5, z4, c701480RWt2);
    }
}

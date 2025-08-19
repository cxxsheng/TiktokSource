package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Pm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1899907Pm {
    @JvmStatic
    public static final C1899807Pl LIZ(int i, Episode episode, DataCenter bindDataCenter, C1726806il inputAttrs, boolean z, Function0<Unit> function0, Function1<? super C1726906im, Unit> function1) {
        Intrinsics.checkNotNullParameter(episode, "episode");
        Intrinsics.checkNotNullParameter(bindDataCenter, "bindDataCenter");
        Intrinsics.checkNotNullParameter(inputAttrs, "inputAttrs");
        C1899807Pl c1899807Pl = new C1899807Pl(i, episode, bindDataCenter);
        if (!TextUtils.isEmpty(inputAttrs.LJFF)) {
            String strValueOf = String.valueOf(inputAttrs.LJFF);
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            c1899807Pl.LJ = strValueOf;
            inputAttrs.LJFF = "";
        }
        c1899807Pl.LIZLLL = z;
        c1899807Pl.LIZJ = function0;
        c1899807Pl.LJII = function1;
        c1899807Pl.LJI = true;
        c1899807Pl.LJIILIIL = "default";
        c1899807Pl.LJIILJJIL = "";
        c1899807Pl.LJIILL = "";
        if (i != 1) {
            if (i == 2) {
                c1899807Pl.LJFF = "来条弹幕，让世界多点爱~";
                c1899807Pl.LJIIJJI = 1;
            }
            return c1899807Pl;
        }
        c1899807Pl.LJFF = "来条弹幕，让世界多点爱~";
        c1899807Pl.LJIIJJI = 1;
        return c1899807Pl;
    }
}

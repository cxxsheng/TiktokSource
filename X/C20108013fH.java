package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PrepareData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13fH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20108013fH {
    public static final boolean LIZJ(C20072813Zb c20072813Zb) {
        if (c20072813Zb != null && !c20072813Zb.LJIIJ && !c20072813Zb.LJIIIZ) {
            return true;
        }
        return false;
    }

    public static final String LIZLLL(InterfaceC20110413ff interfaceC20110413ff) {
        Intrinsics.checkNotNullParameter(interfaceC20110413ff, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HandlerThread@");
        sb.append(Integer.toHexString(interfaceC20110413ff.hashCode()));
        sb.append(" | ");
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("alive=");
        sb3.append(interfaceC20110413ff.isAlive());
        sb3.append(" ; looper=");
        sb3.append(interfaceC20110413ff.LIZIZ());
        sb2.append(StringBuilderCache.release(sb3));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LJ(PrepareData prepareData) {
        boolean z;
        Intrinsics.checkNotNullParameter(prepareData, "<this>");
        StringBuilder sb = new StringBuilder("PrepareData | ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("id=");
        sb2.append(prepareData.LJI);
        sb2.append(" ; tag=");
        sb2.append(prepareData.LJJJLIIL);
        sb2.append(" ;codecType=");
        sb2.append(prepareData.LJIIJ);
        sb2.append(" ; decoderType=");
        sb2.append(prepareData.LJIILL);
        sb2.append(" ; prepareOnly=");
        sb2.append(prepareData.LJIJ);
        sb2.append(" ; uri=");
        sb2.append(prepareData.LJJ);
        sb2.append(" ; dash=");
        if (prepareData.LJJJJLL != null) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        sb.append(StringBuilderCache.release(sb2));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final <T extends InterfaceC20108313fK> void LIZ(ArrayList<T> arrayList, Function1<? super T, Boolean> exe) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(exe, "exe");
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext() && !exe.invoke(it.next()).booleanValue()) {
        }
    }

    public static final boolean LIZIZ(C20072813Zb c20072813Zb, PrepareData prepareData) {
        String str;
        Intrinsics.checkNotNullParameter(prepareData, "prepareData");
        if (!LIZJ(c20072813Zb)) {
            return false;
        }
        String str2 = null;
        if (PlayerSettingCenter.INSTANCE.getPLAYER_SESSION_MANAGER_V3_CONFIG().getSourceEqualAccuracy() && ((c20072813Zb == null || c20072813Zb.LIZ == null) && prepareData.LJI == null)) {
            if (c20072813Zb != null) {
                str = c20072813Zb.LIZIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, prepareData.LJJ)) {
                return true;
            }
        }
        if (c20072813Zb != null) {
            str2 = c20072813Zb.LIZ;
        }
        return TextUtils.equals(str2, prepareData.LJI);
    }
}

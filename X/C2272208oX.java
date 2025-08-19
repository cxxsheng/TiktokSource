package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08oX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2272208oX {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZIZ() {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.5f), Float.valueOf(1.0f), Float.valueOf(1.25f), Float.valueOf(1.5f)});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            arrayList.add(new C2271708oS(Float.valueOf(fFloatValue), LIZJ(fFloatValue, UiExtKt.LJIILJJIL(R.string.__res_0x7f1188b7)), 4));
        }
        return arrayList;
    }

    public static Float LIZ(Context context) {
        FragmentActivity fragmentActivityLJIIJ;
        Fragment fragment;
        C1305840jyd c1305840jyd;
        InterfaceC1308480k2t interfaceC1308480k2t;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        if (context == null || (fragmentActivityLJIIJ = UiExtKt.LJIIJ(context)) == null) {
            return null;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC2272308oY interfaceC2272308oY = (InterfaceC2272308oY) C788130Up6.LJFF(InterfaceC2272308oY.class, fragmentActivityLJIIJ);
        if (interfaceC2272308oY == null || (fragment = interfaceC2272308oY.getFragment()) == null || (c1305840jyd = (C1305840jyd) C0XUE.LIZIZ(fragment, C1305840jyd.class)) == null || (interfaceC1308480k2t = c1305840jyd.a) == null || (iSimPlayerLLIIJLIL = interfaceC1308480k2t.LLIIJLIL()) == null || (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) == null) {
            return null;
        }
        return Float.valueOf(videoInfoProvider.getSpeed());
    }

    public static String LIZJ(float f, String normalSpeedScreenName) {
        Intrinsics.checkNotNullParameter(normalSpeedScreenName, "normalSpeedScreenName");
        if (!ModelExtKt.LIZLLL(f, 1.0f)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(f);
            sb.append((char) 20493);
            return StringBuilderCache.release(sb);
        }
        return normalSpeedScreenName;
    }
}

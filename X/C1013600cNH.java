package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cNH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013600cNH {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        if (!Intrinsics.areEqual("HOME", str) && !Intrinsics.areEqual("RECOMMEND", str) && !Intrinsics.areEqual("FOLLOW", str) && !Intrinsics.areEqual("FAMILIAR", str)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZIZ(Fragment fragment) {
        if (fragment == 0) {
            return false;
        }
        FullFeedExtensionsFactory.w0.getClass();
        Map<String, FullFeedExtensionsFactory> map = FullFeedExtensionsFactory.Companion.LIZIZ;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((FullFeedExtensionsFactory) ((Map.Entry) it.next()).getValue()).LJIJ().f1());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (StringUtilsKt.isNonNullOrEmpty((String) next)) {
                arrayList2.add(next);
            }
        }
        if (!(fragment instanceof InterfaceC994480bsR)) {
            return false;
        }
        InterfaceC994480bsR interfaceC994480bsR = (InterfaceC994480bsR) fragment;
        if (!Intrinsics.areEqual("FeedFollowFragment", interfaceC994480bsR.f1()) && !Intrinsics.areEqual("FeedRecommendFragment", interfaceC994480bsR.f1()) && !Intrinsics.areEqual("FeedFamiliarFragment", interfaceC994480bsR.f1()) && !Intrinsics.areEqual("FamiliarWatchingFragment", interfaceC994480bsR.f1()) && !Intrinsics.areEqual("FullScreenFeedLearningFragment", interfaceC994480bsR.f1()) && !Intrinsics.areEqual("homepage_playlet_stream", interfaceC994480bsR.f1()) && !arrayList2.contains(interfaceC994480bsR.f1()) && ((C2401111IsM.LIZIZ.LJIIZILJ() || !Intrinsics.areEqual("NearByFragment", interfaceC994480bsR.f1())) && !Intrinsics.areEqual("PadLongVideoFullScreenFragment", interfaceC994480bsR.f1()) && !Intrinsics.areEqual("PadFullScreenFeedFragment", interfaceC994480bsR.f1()))) {
            return false;
        }
        return true;
    }
}

package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bWE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980710bWE {
    public static final /* synthetic */ int LIZ = 0;

    public static Set LIZ(Fragment fragment, final NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (fragment.getActivity() == null) {
            return new LinkedHashSet();
        }
        final NearbyDiamondVM nearbyDiamondVMLIZ = C976240bP1.LIZ(fragment);
        final C980760bWJ c980760bWJ = (C980760bWJ) ViewModelProviders.of(fragment).get(C980760bWJ.class);
        final C980750bWI c980750bWI = (C980750bWI) ViewModelProviders.of(fragment).get(C980750bWI.class);
        return SetsKt__SetsKt.mutableSetOf(new InterfaceC979030bTW() { // from class: X.0bWG
            @Override // X.InterfaceC979030bTW
            public final String LIZ() {
                return "is_groupon_diamond_show";
            }

            @Override // X.InterfaceC979030bTW
            public final String LIZIZ() {
                return String.valueOf(nearbyDiamondVMLIZ.l.getValue());
            }
        }, new InterfaceC979030bTW() { // from class: X.0bWD
            @Override // X.InterfaceC979030bTW
            public final String LIZ() {
                return "is_groupon_dialog_show";
            }

            @Override // X.InterfaceC979030bTW
            public final String LIZIZ() {
                if (Intrinsics.areEqual(c980750bWI.b.getValue(), Boolean.TRUE)) {
                    return ProfileManager.VERSION;
                }
                return "0";
            }
        }, new InterfaceC979030bTW() { // from class: X.0bWF
            @Override // X.InterfaceC979030bTW
            public final String LIZ() {
                return "is_groupon_refreshing";
            }

            @Override // X.InterfaceC979030bTW
            public final String LIZIZ() {
                if (Intrinsics.areEqual(c980760bWJ.i.getValue(), Boolean.TRUE)) {
                    return ProfileManager.VERSION;
                }
                return "0";
            }
        }, new InterfaceC979030bTW() { // from class: X.0bWH
            public final String LIZ = "page_type";

            @Override // X.InterfaceC979030bTW
            public final String LIZ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC979030bTW
            public final String LIZIZ() {
                return pageType.getEnterFrom();
            }
        });
    }
}

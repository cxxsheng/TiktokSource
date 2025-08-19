package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.FallCardStruct;
import com.ss.ugc.aweme.FallLabelStruct;
import com.ss.ugc.aweme.FallReasonCandidate;
import com.ss.ugc.aweme.FallReasonContainer;
import com.ss.ugc.aweme.FallReasonElement;
import com.ss.ugc.aweme.FallStaticReason;
import com.ss.ugc.aweme.ReasonImageInfo;
import com.ss.ugc.aweme.ReasonTextInfo;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i3M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231890i3M {
    public static final String LIZJ(Aweme aweme) {
        String aid;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (StringExtKt.isNotNullOrEmpty(aid)) {
            return aid;
        }
        int iIdentityHashCode = System.identityHashCode(aweme);
        if (iIdentityHashCode == 0) {
            return null;
        }
        return String.valueOf(iIdentityHashCode);
    }

    public static final FallReasonElement LIZ(Aweme aweme) {
        FallCardStruct fallCardStruct;
        FallLabelStruct fallLabelStruct;
        List<FallReasonCandidate> list;
        FallReasonCandidate fallReasonCandidate;
        FallStaticReason fallStaticReason;
        List<FallReasonContainer> list2;
        FallReasonContainer fallReasonContainer;
        List<FallReasonElement> list3;
        FallReasonElement fallReasonElement;
        String str;
        List<String> list4;
        String str2;
        if (aweme != null && (fallCardStruct = aweme.fallCardStruct) != null && (fallLabelStruct = fallCardStruct.fallLabel) != null && (list = fallLabelStruct.candidates) != null && (fallReasonCandidate = (FallReasonCandidate) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (fallStaticReason = fallReasonCandidate.staticLabel) != null && (list2 = fallStaticReason.containers) != null && (fallReasonContainer = (FallReasonContainer) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null && (list3 = fallReasonContainer.elements) != null && (fallReasonElement = (FallReasonElement) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
            ReasonImageInfo reasonImageInfo = fallReasonElement.image;
            ReasonTextInfo reasonTextInfo = fallReasonElement.text;
            if (reasonImageInfo != null) {
                str = reasonImageInfo.uri;
            } else {
                str = null;
            }
            if (StringExtKt.isNotNullOrEmpty(str) && reasonImageInfo != null && (list4 = reasonImageInfo.urlList) != null && !list4.isEmpty()) {
                if (reasonTextInfo != null) {
                    str2 = reasonTextInfo.content;
                } else {
                    str2 = null;
                }
                if (StringExtKt.isNotNullOrEmpty(str2)) {
                    return fallReasonElement;
                }
            }
        }
        return null;
    }

    public static final ViewModel LIZIZ(Class clazz, Fragment fragment) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ViewModel viewModel = null;
        if (fragment == null) {
            return null;
        }
        try {
            viewModel = ViewModelProviders.of(fragment).get((Class<ViewModel>) clazz);
            return viewModel;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.h.ext32", "safvmoffr", "java/lang/IllegalStateException", ProfileManager.VERSION);
            return viewModel;
        }
    }
}

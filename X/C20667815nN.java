package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.model.WebShareMode;
import com.ss.android.ugc.aweme.share.improve.strategy.CommandShareChannel;
import com.ss.android.ugc.aweme.share.improve.strategy.ForbiddenChannel;
import com.ss.android.ugc.aweme.share.improve.strategy.GuideShareChannel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15nN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20667815nN {
    public static InterfaceC1094210eTI LIZ(IntentChannel intentChannel, Aweme aweme, SharePackage sharePackage, String str, List list) {
        Object next;
        Integer numValueOf;
        C1082940eB7 c1082940eB7 = new C1082940eB7(aweme, sharePackage, new InterfaceC2238708j8() { // from class: X.085H
            @Override // X.InterfaceC2238708j8
            public final void onInternalEvent(C21629419e5 c21629419e5) {
            }
        }, null);
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((WebShareMode) next).LIZLLL(), intentChannel.key())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            WebShareMode webShareMode = (WebShareMode) next;
            if (webShareMode != null && (numValueOf = Integer.valueOf(webShareMode.LIZJ())) != null && numValueOf.intValue() != 1) {
                if (numValueOf.intValue() == 5) {
                    return new CommandShareChannel(intentChannel);
                }
                if (numValueOf.intValue() == 3) {
                    return new GuideShareChannel(intentChannel, c1082940eB7, str);
                }
                if (numValueOf.intValue() == 2) {
                    return new ForbiddenChannel(intentChannel);
                }
                if (numValueOf.intValue() == 6 || numValueOf.intValue() == 7 || numValueOf.intValue() == 8) {
                    return new CommandShareChannel(intentChannel);
                }
            }
            return intentChannel;
        }
        return C20667915nO.LIZIZ(intentChannel, c1082940eB7, str);
    }
}

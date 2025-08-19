package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.face2face.shake.ShakePushBlacklistSettings;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1CqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246941CqH {
    public static final List<InterfaceC2247021CqP> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC2247021CqP[]{new InterfaceC2247021CqP() { // from class: X.0m1p
        @Override // X.InterfaceC2247021CqP
        public final String LIZJ() {
            return "common";
        }

        @Override // X.InterfaceC2247021CqP
        public final boolean LIZIZ(Activity activity) {
            Intent intent;
            Uri data;
            String queryParameter;
            boolean zLIZ = C14A2.LIZ();
            if (!zLIZ) {
                if (activity == null || (intent = activity.getIntent()) == null || (data = intent.getData()) == null || (queryParameter = data.getQueryParameter("bundle")) == null || !StringsKt__StringsJVMKt.startsWith$default(queryParameter, "react_page_redpack_f2f", false, 2, null)) {
                    return false;
                }
                return true;
            }
            return zLIZ;
        }
    }, new InterfaceC2247021CqP() { // from class: X.0mEb
        @Override // X.InterfaceC2247021CqP
        public final String LIZJ() {
            return "live";
        }

        @Override // X.InterfaceC2247021CqP
        public final boolean LIZIZ(Activity activity) {
            return C14A2.LIZIZ(activity);
        }
    }, new InterfaceC2247021CqP() { // from class: X.163Y
        @Override // X.InterfaceC2247021CqP
        public final String LIZJ() {
            return "feed_live_share";
        }

        @Override // X.InterfaceC2247021CqP
        public final boolean LIZIZ(Activity activity) {
            FeedLiveShareServiceImpl.LJIIL().LJIIJ().LIZIZ();
            return false;
        }
    }, new InterfaceC2247021CqP() { // from class: X.0y6o
        @Override // X.InterfaceC2247021CqP
        public final String LIZJ() {
            return "chat_calling";
        }

        @Override // X.InterfaceC2247021CqP
        public final boolean LIZIZ(Activity activity) {
            if (!ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getXrtcService().LJIIJJI() || ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getXrtcService().LIZ()) {
                return false;
            }
            return true;
        }
    }, new InterfaceC2247021CqP() { // from class: X.1CqI
        @Override // X.InterfaceC2247021CqP
        public final String LIZJ() {
            return "message_shooting";
        }

        @Override // X.InterfaceC2247021CqP
        public final boolean LIZIZ(Activity activity) {
            return NotificationManager.LIZ().LJJIII(activity);
        }
    }, new InterfaceC2247021CqP() { // from class: X.1CqF
        @Override // X.InterfaceC2247021CqP
        public final String LIZJ() {
            return "splash_show";
        }

        @Override // X.InterfaceC2247021CqP
        public final boolean LIZIZ(Activity activity) {
            ShakePushBlacklistSettings.LIZ.getClass();
            C2246911CqE c2246911CqE = (C2246911CqE) ShakePushBlacklistSettings.LIZJ.getValue();
            if (c2246911CqE == null || !c2246911CqE.LIZJ()) {
                Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                C21337318Vk value = C03HC.LIZ().LIZJ.getValue();
                if (value != null && value.LIZ) {
                    C2246981CqL.LIZ("LiteSplashAdShowing, skip show push");
                    return true;
                }
            }
            Lazy<SplashPublicLifecycleVM> lazy2 = SplashPublicLifecycleVM.LJFF;
            C21337218Vj value2 = C03HC.LIZ().LIZ.getValue();
            if ((value2 != null && value2.LIZ()) || NotificationManager.LIZ().LJJJLIIL()) {
                return true;
            }
            return false;
        }
    }, new InterfaceC2247021CqP() { // from class: X.0m1q
        @Override // X.InterfaceC2247021CqP
        public final String LIZJ() {
            return "from_f2f";
        }

        @Override // X.InterfaceC2247021CqP
        public final boolean LIZIZ(Activity activity) {
            Intent intent;
            if (activity == null || (intent = activity.getIntent()) == null || intent.getIntExtra("familiar_shake_toggle", 0) != 2) {
                return false;
            }
            return true;
        }
    }, new InterfaceC2247021CqP() { // from class: X.1CqG
        @Override // X.InterfaceC2247021CqP
        public final String LIZJ() {
            return "creation_publish";
        }

        @Override // X.InterfaceC2247021CqP
        public final boolean LIZIZ(Activity activity) {
            return NotificationManager.LIZ().LJJJLL(activity);
        }
    }, new InterfaceC2247021CqP() { // from class: X.1CqJ
        @Override // X.InterfaceC2247021CqP
        public final String LIZJ() {
            return "luckydog";
        }

        @Override // X.InterfaceC2247021CqP
        public final boolean LIZIZ(Activity activity) {
            return GoldBoosterDowngradeImpl.LIZ().hasMotionListener();
        }
    }, new InterfaceC2247021CqP() { // from class: X.1CqO
        @Override // X.InterfaceC2247021CqP
        public final boolean LIZIZ(Activity activity) {
            return false;
        }

        @Override // X.InterfaceC2247021CqP
        public final String LIZJ() {
            return "familiar_campaign";
        }
    }, new InterfaceC2247021CqP() { // from class: X.1CqK
        @Override // X.InterfaceC2247021CqP
        public final String LIZJ() {
            return "familiar_campaign";
        }

        @Override // X.InterfaceC2247021CqP
        public final boolean LIZIZ(Activity activity) {
            return MomentService.INSTANCE.LJJJJLI(activity);
        }
    }});
}

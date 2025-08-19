package X;

import android.view.View;
import com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0adM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946690adM implements InterfaceC21639419fh {
    public boolean a;
    public final ArrayList<Function0<Unit>> b = new ArrayList<>();
    public final /* synthetic */ GamePromoteFeedAnchorImpl c;

    public C946690adM(GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl) {
        this.c = gamePromoteFeedAnchorImpl;
    }

    public final void LIZ(Function0<Unit> animationListener) {
        Intrinsics.checkNotNullParameter(animationListener, "animationListener");
        try {
            this.c.LJJIIZ("registerFeedAnchorAnimation animationEnd=" + this.a);
            if (this.a) {
                animationListener.invoke();
            } else {
                this.b.add(animationListener);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.GamePromoteFeedAnchorImpl$feedAnchorFrameworkAnimationListener$1", "registerFeedAnchorAnimation", "java/lang/Exception", ProfileManager.VERSION);
            this.c.LJJIIZI("registerFeedAnchorAnimation exception=" + e);
        }
    }

    @Override // X.InterfaceC21639419fh
    public final void LIZLLL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.a = false;
        GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IFeedAnchorFrameworkAnimationListener onStart gameName =");
        AnchorTextInfo anchorTextInfo = anchorInfo.desc;
        if (anchorTextInfo != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" ，gameId=");
        sb.append(anchorInfo.id);
        gamePromoteFeedAnchorImpl.LJJIIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC21639419fh
    public final void LIZJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        try {
            GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl = this.c;
            StringBuilder sb = new StringBuilder("IFeedAnchorFrameworkAnimationListener onEnd gameName =");
            AnchorTextInfo anchorTextInfo = anchorInfo.desc;
            if (anchorTextInfo != null) {
                str = anchorTextInfo.content;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append("， gameId=");
            sb.append(anchorInfo.id);
            gamePromoteFeedAnchorImpl.LJJIIZ(sb.toString());
            this.a = true;
            ArrayList<Function0<Unit>> arrayList = this.b;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                arrayList.get(i).invoke();
            }
            arrayList.clear();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gam3.se.an.GamePromoteFeedAnchorImpl$feedAnchorFrameworkAnimationListener$1", "oend", "java/lang/Exception", ProfileManager.VERSION);
            this.c.LJJIIZI("onEnd exception=" + e);
        }
    }
}

package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pBS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505990pBS extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "poi_feed_change_video_status";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1505990pBS(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Object obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        int iOptInt = params.optInt("data");
        IPlayerManager iPlayerManagerLIZJ = C1690690tzM.LIZJ();
        if (iOptInt != 0) {
            if (iOptInt != 1) {
                if (iOptInt != 2) {
                    obj = new AbstractC1506000pBT() { // from class: X.0pBU
                    };
                } else {
                    obj = new AbstractC1506000pBT() { // from class: X.0pBW
                    };
                }
            } else {
                obj = new AbstractC1506000pBT() { // from class: X.0pBV
                };
            }
        } else {
            obj = new AbstractC1506000pBT() { // from class: X.0pBX
            };
        }
        if (Intrinsics.areEqual(obj, new AbstractC1506000pBT() { // from class: X.0pBX
        })) {
            FeedPlayerWrapperV3 feedPlayerWrapperV3 = (FeedPlayerWrapperV3) iPlayerManagerLIZJ;
            if (feedPlayerWrapperV3.isPlaying()) {
                feedPlayerWrapperV3.LJIIIZ();
                return;
            } else {
                if (AppMonitor.INSTANCE.isAppBackground()) {
                    return;
                }
                feedPlayerWrapperV3.resumePlay();
                return;
            }
        }
        if (Intrinsics.areEqual(obj, new AbstractC1506000pBT() { // from class: X.0pBW
        })) {
            FeedPlayerWrapperV3 feedPlayerWrapperV32 = (FeedPlayerWrapperV3) iPlayerManagerLIZJ;
            if (feedPlayerWrapperV32.isPlaying() || AppMonitor.INSTANCE.isAppBackground()) {
                return;
            }
            feedPlayerWrapperV32.resumePlay();
            return;
        }
        if (Intrinsics.areEqual(obj, new AbstractC1506000pBT() { // from class: X.0pBV
        })) {
            FeedPlayerWrapperV3 feedPlayerWrapperV33 = (FeedPlayerWrapperV3) iPlayerManagerLIZJ;
            if (!feedPlayerWrapperV33.isPlaying()) {
                return;
            }
            feedPlayerWrapperV33.LJIIIZ();
            return;
        }
        if (Intrinsics.areEqual(obj, new AbstractC1506000pBT() { // from class: X.0pBU
        })) {
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }
}

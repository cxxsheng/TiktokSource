package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.model.video.ECBaseVideo;
import com.bytedance.android.shopping.api.host.feed.IECFeedHostService;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page.KolFeedFragment;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.model.KolVideoParamsV2;
import com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.149j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202608149j implements IECFeedHostService {
    @Override // com.bytedance.android.shopping.api.host.feed.IECFeedHostService
    public final void registerCommerceFeedDetail(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1027220cjF.LIZIZ().setECommerceListModel(schema);
    }

    @Override // com.bytedance.android.shopping.api.host.feed.IECFeedHostService
    public final void cancelAndClearCache(String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        ConcurrentHashMap<String, ECKolVideoListResponse> concurrentHashMap = C202606149h.LIZ;
        Disposable disposable = C202606149h.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        C202606149h.LIZ.remove(productId);
    }

    @Override // com.bytedance.android.shopping.api.host.feed.IECFeedHostService
    public final void bindOtherFeedHostActivity(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C2209381BSj c2209381BSj = C2209211BRs.LIZ(activity).g;
        c2209381BSj.LIZ("page_root");
        c2209381BSj.LJ("page_root", new InterfaceC2209461BSr() { // from class: X.149k
            @Override // X.InterfaceC2209461BSr
            public final boolean Da(Bundle args, String to) {
                Intrinsics.checkNotNullParameter(to, "to");
                Intrinsics.checkNotNullParameter(args, "args");
                return true;
            }

            @Override // X.InterfaceC2209461BSr
            public final boolean V6(int i, Bundle args) {
                Intrinsics.checkNotNullParameter(args, "args");
                return true;
            }

            @Override // X.InterfaceC2209461BSr
            public final String zg() {
                return null;
            }
        });
        C2209211BRs.LIZ(activity).g.LIZIZ(0, "page_root", "page_feed", true, true);
        C2209371BSi.LJ(C2209211BRs.LIZ(activity).f, "page_root", 0);
    }

    @Override // com.bytedance.android.shopping.api.host.feed.IECFeedHostService
    public final void preloadKolHeadFirstResponse(String productId, String str, Function1<? super ECBaseVideo, Unit> callback) throws JSONException {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C202606149h.LIZ(productId, str, str, callback);
    }

    @Override // com.bytedance.android.shopping.api.host.feed.IECFeedHostService
    public final Fragment obtainKolHeadFeedFragment(String productId, String tracker, Float f, String str) {
        float fFloatValue;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = -1.0f;
        }
        KolVideoParamsV2 kolVideoParamsV2 = new KolVideoParamsV2("goods_detail_head", productId, tracker, fFloatValue, str, str);
        KolFeedFragment kolFeedFragment = new KolFeedFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("kol_params", kolVideoParamsV2);
        kolFeedFragment.setArguments(bundle);
        return kolFeedFragment;
    }

    @Override // com.bytedance.android.shopping.api.host.feed.IECFeedHostService
    public final void launchLivePlayActivityUseScaleAnim(Context context, String roomId, String str, String enterFrom, Bundle bundle, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(view, "view");
        User user = new User();
        user.roomId = C1027390cjW.LJFF(0L, roomId);
        user.roomData = str;
        C928740aAP.LJIIIIZZ(context, user, enterFrom, bundle, view);
    }
}

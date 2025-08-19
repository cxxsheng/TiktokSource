package X;

import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1HIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359731HIq implements InterfaceC2359741HIr {
    public static final C2359731HIq LIZIZ = new C2359731HIq();
    public final /* synthetic */ InterfaceC2359741HIr LIZ = C2359851HJc.LIZIZ.LIZIZ();

    @Override // X.InterfaceC2359741HIr
    public final boolean LIZ(Bundle bundle, String str) {
        return this.LIZ.LIZ(bundle, str);
    }

    @Override // X.InterfaceC2359741HIr
    public final void LIZIZ(Bundle bundle, JSONObject jSONObject, List<? extends Aweme> list) {
        this.LIZ.LIZIZ(bundle, jSONObject, list);
    }

    @Override // X.InterfaceC2359741HIr
    public final String LIZJ(TextExtraStruct textExtraStruct) {
        return this.LIZ.LIZJ(textExtraStruct);
    }

    @Override // X.InterfaceC2359741HIr
    public final boolean LIZLLL(Aweme aweme) {
        return this.LIZ.LIZLLL(aweme);
    }

    @Override // X.InterfaceC2359741HIr
    public final void LJ(C1075790dza clientServerExtra, Aweme aweme) {
        Intrinsics.checkNotNullParameter(clientServerExtra, "clientServerExtra");
        this.LIZ.LJ(clientServerExtra, aweme);
    }

    @Override // X.InterfaceC2359741HIr
    public final BottomBarConfig LJFF(JSONObject jSONObject) {
        return this.LIZ.LJFF(jSONObject);
    }

    @Override // X.InterfaceC2359741HIr
    public final InterfaceC890680Yq7 LJI() {
        return this.LIZ.LJI();
    }

    @Override // X.InterfaceC2359741HIr
    public final JSONObject LJII(C1172530gVc env) {
        Intrinsics.checkNotNullParameter(env, "env");
        return this.LIZ.LJII(env);
    }

    @Override // X.InterfaceC2359741HIr
    public final String LJIIIIZZ(Aweme aweme, TextExtraStruct textExtraStruct, String str) {
        return this.LIZ.LJIIIIZZ(aweme, textExtraStruct, str);
    }

    @Override // X.InterfaceC2359741HIr
    public final void LJIIIZ(Bundle bundle, Aweme aweme, ItemMobParam itemMobParam, BottomBarConfig bottomBarConfig) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ.LJIIIZ(bundle, aweme, itemMobParam, bottomBarConfig);
    }

    @Override // X.InterfaceC2359741HIr
    public final Object LJIIJ(FeedParam feedParam, Bundle bundle) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return this.LIZ.LJIIJ(feedParam, bundle);
    }

    @Override // X.InterfaceC2359741HIr
    public final Iterable<IFlowControlUIAlbum> LJIIJJI(Activity activity, Creation creation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIIJJI(activity, creation);
    }

    @Override // X.InterfaceC2359741HIr
    public final void LJIIL(Aweme aweme, FeedParam feedParam, Function2<? super String, ? super String, ? extends Object> appendParam) {
        Intrinsics.checkNotNullParameter(appendParam, "appendParam");
        this.LIZ.LJIIL(aweme, feedParam, appendParam);
    }

    @Override // X.InterfaceC2359741HIr
    public final boolean LJIILIIL(Bundle bundle) {
        return this.LIZ.LJIILIIL(bundle);
    }
}

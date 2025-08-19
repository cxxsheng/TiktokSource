package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.detail.ultra.config.NavigationParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LdL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551520LdL extends C0LOB implements InterfaceC551280Lcx {
    public String b = "";

    @Override // X.InterfaceC551280Lcx
    public final void finish() {
    }

    @Override // X.InterfaceC551280Lcx
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onWindowFocusChanged(boolean z) {
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551280Lcx
    public final void dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
    }

    @Override // X.InterfaceC551280Lcx
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.b = string;
    }

    @Override // X.InterfaceC551280Lcx
    public final void onSaveInstanceState(Bundle outState) {
        float width;
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putString("rebuild_uuid", this.b);
        Aweme awemeLJIJJ = LJIILL().Iw().LJIJJ();
        if (awemeLJIJJ != null) {
            outState.putSerializable("cover_model_url", C555660Lk1.LIZ(awemeLJIJJ));
            Video videoLIZIZ = C551540LdN.LIZIZ(awemeLJIJJ);
            float height = 0.0f;
            if (videoLIZIZ != null) {
                width = videoLIZIZ.getWidth();
            } else {
                width = 0.0f;
            }
            outState.putFloat("cover_model_url_width", width);
            Video videoLIZIZ2 = C551540LdN.LIZIZ(awemeLJIJJ);
            if (videoLIZIZ2 != null) {
                height = videoLIZIZ2.getHeight();
            }
            outState.putFloat("cover_model_url_height", height);
            outState.putString("cover_aid", awemeLJIJJ.getAid());
        }
        InterfaceC549570LaC interfaceC549570LaCLJIILL = LJIILL();
        Intrinsics.checkNotNull(interfaceC549570LaCLJIILL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl");
        NavigationParams navigationParams = ((UltraDetailFeedContextImpl) interfaceC549570LaCLJIILL).c;
        List<Aweme> initData = LJIILL().Fu0().LJIJJLI();
        int iLJIJJLI = LJIILL().Iw().LJIJJLI();
        DetailFeedScene scene = navigationParams.LIZ;
        String from = navigationParams.LIZIZ;
        C551510LdK c551510LdK = navigationParams.LIZJ;
        Map<String, Object> extra = navigationParams.LJFF;
        Bundle intentExtra = navigationParams.LJI;
        Function1<InterfaceC551340Ld3, Unit> observeEvent = navigationParams.LJII;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(initData, "initData");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(intentExtra, "intentExtra");
        Intrinsics.checkNotNullParameter(observeEvent, "observeEvent");
        NavigationParams navigationParams2 = new NavigationParams(scene, from, c551510LdK, initData, iLJIJJLI, extra, intentExtra, observeEvent);
        String key = this.b;
        InterfaceC549570LaC interfaceC549570LaCLJIILL2 = LJIILL();
        Intrinsics.checkNotNull(interfaceC549570LaCLJIILL2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.ultra.component.arch.context.UltraDetailFeedContextImpl");
        Function2<C551160Lcl, NavigationParams, Unit> constructionConfig = ((UltraDetailFeedContextImpl) interfaceC549570LaCLJIILL2).d;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(constructionConfig, "constructionConfig");
        C551250Lcu.LIZ.put(key, new Pair<>(navigationParams2, constructionConfig));
    }
}

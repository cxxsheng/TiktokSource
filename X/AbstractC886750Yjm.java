package X;

import android.view.View;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Yjm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC886750Yjm implements InterfaceC871420Y0j {
    public final C0ZHL LIZ;
    public final InterfaceC886820Yjt LIZIZ;
    public Object LIZJ;
    public FeedStructModel LIZLLL;
    public final NextLiveData<C886180Yir> LJ;
    public boolean LJFF;
    public final C886710Yji LJI;

    public abstract void LIZJ(PopularRecommendData popularRecommendData);

    public abstract InterfaceC886910Yk2 LJ();

    public abstract InterfaceC886490YjM LJFF();

    public abstract InterfaceC886480YjL LJI();

    public abstract InterfaceC886880Yjz LJIIIZ();

    public abstract InterfaceC886860Yjx LJIIJ();

    public abstract void LJIIJJI(PopularRecommendData popularRecommendData);

    public void LJIIL() {
    }

    public void LJIILIIL() {
    }

    public abstract View LJIILJJIL();

    public void LJIILL() {
    }

    public void LJIILLIIL() {
    }

    @Override // X.InterfaceC871420Y0j
    public abstract /* synthetic */ void onEvent(PopularRecommendEvent popularRecommendEvent, JSONObject jSONObject);

    @Override // X.InterfaceC871420Y0j
    public final boolean LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC887440Ykt
    public final void LIZLLL() {
        LJIIZILJ(null);
        this.LIZLLL = null;
        LJIILLIIL();
    }

    public final void LJIIZILJ(Object obj) {
        PopularRecommendConfig popularRecommendConfig;
        this.LIZJ = obj;
        if (obj != null) {
            Data dataLIZIZ = C0YY4.LIZIZ(obj);
            boolean z = false;
            if (dataLIZIZ != null && (popularRecommendConfig = dataLIZIZ.getPopularRecommendConfig()) != null && popularRecommendConfig.getPopularRecommendStrategy() >= 0 && popularRecommendConfig.getPopularRecommendStrategy() != 3) {
                z = true;
            }
            this.LJFF = z;
        }
    }

    public AbstractC886750Yjm(C0ZHL moduleContext, SearchCommonCard mixBaseCardAbility) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        Intrinsics.checkNotNullParameter(mixBaseCardAbility, "mixBaseCardAbility");
        this.LIZ = moduleContext;
        this.LIZIZ = mixBaseCardAbility;
        this.LJ = new NextLiveData<>();
        this.LJI = new C886710Yji(this);
        mixBaseCardAbility.LJJLIIIJJIZ(new View.OnAttachStateChangeListener() { // from class: X.0Yjw
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LJIIL();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LJIILL();
            }
        });
    }

    @Override // X.InterfaceC887440Ykt
    public final View LIZIZ(Object data, int i, FeedStructModel feedStructModel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(feedStructModel, "feedStructModel");
        LJIIZILJ(data);
        this.LIZLLL = feedStructModel;
        return LJIILJJIL();
    }

    @Override // X.InterfaceC887440Ykt
    public final void LJIIIIZZ(View view, Object data, int i, FeedStructModel feedStructModel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(feedStructModel, "feedStructModel");
        LJIIZILJ(data);
        this.LIZLLL = feedStructModel;
        LJIILIIL();
    }
}

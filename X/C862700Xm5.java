package X;

import Y.AObserverS251S0100000_21;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.utils.RxUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.discover.absettings.SearchTagOptSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarStyleAB;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xm5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862700Xm5 extends SearchBasePresenter {
    public static final /* synthetic */ int k = 0;
    public Disposable i;
    public final AObserverS251S0100000_21 j = new AObserverS251S0100000_21(this, 5);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        String nickname;
        QLiveData<C860990XjK> qLiveData;
        Aweme aweme;
        User author;
        super.onUnBind();
        if (SearchTagOptSettings.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchVideoHotSearchTagPresenter.onUnBind: nick=");
            SearchCardParams searchCardParams = this.h;
            if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (author = aweme.getAuthor()) != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(' ');
            StringBuilderCache.release(sb);
            Disposable disposable = this.i;
            if (disposable != null && !RxUtilsKt.LIZ(disposable)) {
                Disposable disposable2 = this.i;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.i = null;
            }
            C865370XqO c865370XqOU = U();
            if (c865370XqOU != null && (qLiveData = c865370XqOU.h) != null) {
                qLiveData.removeObserver(this.j);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        C865370XqO c865370XqOU;
        QLiveData<C860990XjK> qLiveData;
        HotListStruct hotListStruct;
        Intrinsics.checkNotNullParameter(model, "model");
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.nhd)).setImageDrawable(ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f0855b0));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.nhe);
        Aweme aweme = model.f8617m;
        if (aweme != null && (hotListStruct = aweme.getHotListStruct()) != null) {
            String strLIZ = C874110YAs.LIZ(hotListStruct);
            if (strLIZ == null) {
                strLIZ = "";
            }
            textView.setText(strLIZ);
        }
        if (SearchBottomBarStyleAB.LIZLLL() || SearchBottomBarStyleAB.LJ()) {
            model.T = "hot_search";
        }
        if (SearchTagOptSettings.LIZ() && (c865370XqOU = U()) != null && (qLiveData = c865370XqOU.h) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.j);
        }
    }
}

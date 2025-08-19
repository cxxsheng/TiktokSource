package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.interfaces.ParserSliceFactory;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MhJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC579460MhJ<T extends BaseContent> implements ParserSliceFactory<T> {
    public final C579470MhK LIZ = new MonitorPipeLine<SharePackage, C579520MhP<T>>(this) { // from class: X.0MhK
        public final /* synthetic */ AbstractC579460MhJ<T> LIZ;

        {
            this.LIZ = this;
        }

        @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
        public final Observable LIZLLL(SharePackage sharePackage, C1847130y3g shareContext) {
            SharePackage input = sharePackage;
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(shareContext, "shareContext");
            BaseContent baseContentLJ = this.LIZ.LJ(input, shareContext);
            if (baseContentLJ == null) {
                Observable observableEmpty = Observable.empty();
                Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                return observableEmpty;
            }
            String string = input.getExtras().getString("msg");
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(string)) {
                TextContent textContentObtain = TextContent.obtain(string);
                Intrinsics.checkNotNull(textContentObtain);
                arrayList.add(textContentObtain);
            }
            Observable observableJust = Observable.just(new C579520MhP(baseContentLJ, (Map) null, arrayList, 6));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
    };

    public abstract T LJ(SharePackage sharePackage, C1847130y3g c1847130y3g);

    @Override // X.InterfaceC1853810yES
    public final InterfaceC2397151Ily<SharePackage, C579520MhP<T>> LIZLLL() {
        return this.LIZ;
    }
}

package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackData;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.FeedbackView;
import com.bytedance.android.shopping.mall.homepage.card.common.feedback.NegFeedBackWidget;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.Schema;
import com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components.SchemaExtra;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591310N1a extends NegFeedBackWidget {
    public final FeedbackView LJFF;
    public final Schema LJI;
    public final Function2<String, String, Unit> LJII;
    public final Function1<FeedbackView, Unit> LJIIIIZZ;
    public final String LJIIIZ;

    @Override // com.bytedance.android.shopping.mall.homepage.card.common.feedback.NegFeedBackWidget
    public final void LIZLLL(FeedbackView feedbackView) {
        Intrinsics.checkNotNullParameter(feedbackView, "feedbackView");
        this.LJIIIIZZ.invoke(feedbackView);
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.common.feedback.NegFeedBackWidget
    public final void LIZIZ(FeedbackData feedbackData) {
        String link;
        String btm;
        Map<String, Object> linkedHashMap;
        String scene;
        SchemaExtra extra;
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        super.LIZIZ(feedbackData);
        Schema schema = this.LJI;
        if (schema == null || (link = schema.getLink()) == null) {
            link = this.LJIIIZ;
        }
        try {
            Schema schema2 = this.LJI;
            if (schema2 == null || (btm = schema2.getBtm()) == null) {
                btm = "c9582.d700908";
            }
            Schema schema3 = this.LJI;
            if (schema3 == null || (linkedHashMap = schema3.getBcm()) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            Schema schema4 = this.LJI;
            if (schema4 == null || (extra = schema4.getExtra()) == null || (scene = extra.getScene()) == null) {
                scene = "";
            }
            C0N2Y c0n2y = C0N2Y.LIZ;
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("btm", btm), TuplesKt.to("bcm", linkedHashMap), TuplesKt.to(Scene.SCENE_SERVICE, scene));
            PageFinder pageFinderVia = PageFinder.via((View) this.LJFF);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Context context = this.LJFF.getContext();
            c0n2y.getClass();
            this.LJII.invoke(C0N2Y.LIZ(link, mapMapOf, pageFinderVia, context, false), scene);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.car.com.fee2.pro138", "osim3cl", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C591310N1a(BaseViewHolder viewHolder, FeedbackView negView, String pageName, Schema schema, Function2 openSchema, Function1 onHideFeedBack) {
        super(viewHolder);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(negView, "negView");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(openSchema, "openSchema");
        Intrinsics.checkNotNullParameter(onHideFeedBack, "onHideFeedBack");
        this.LJFF = negView;
        this.LJI = schema;
        this.LJII = openSchema;
        this.LJIIIIZZ = onHideFeedBack;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webcast_webview?type=fullscreen&web_bg_color=%23FFFFFF&url=https%3A%2F%2Fffh.jinritemai.com%2Frender%2Fecommerce_mall_similar_find%2Findex.html%3F__pia_manifest__%3D%257B%2522worker%2522%253Atrue%252C%2522page_name%2522%253A%2522index%2522%252C%2522public_path%2522%253A%2522https%253A%252F%252Flf-webcast-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252F10181%252Fgecko%252Fresource%252Fecommerce_mall_similar_find%252F%2522%257D%26enter_from%3D");
        sb.append(pageName);
        sb.append("&hide_nav_bar=1&title=%E7%9B%B8%E4%BC%BC%E6%8E%A8%E8%8D%90&status_bar_color=black&status_font_dark=1&trans_status_bar=1&use_wk_falcon=1&use_pia=1");
        this.LJIIIZ = StringBuilderCache.release(sb);
    }
}

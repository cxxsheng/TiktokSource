package X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.XPlanCardViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.view.RecyclerViewGradualItemLayoutX;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0MGN, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MGN extends XPlanCardViewHolder implements InterfaceC831030Wc6 {
    public static final Map<Long, Boolean> d5 = new LinkedHashMap();
    public String U4;
    public LinearLayout V4;
    public FrameLayout W4;
    public SmartImageView X4;
    public TextView Y4;
    public int Z4;
    public RecyclerViewGradualItemLayoutX a5;
    public final AbstractC1714740uc9 b5;
    public final AdapterController<Message> c5;

    @Override // X.InterfaceC831030Wc6
    public final void onAnimStart() {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.U4 = GeckoXAdapter.INVALID_BUCKET_ID;
        this.Z4 = -1;
    }

    @Override // X.InterfaceC831030Wc6
    public final void onAnimEnd() {
        TextView textView = this.Y4;
        if (textView != null) {
            TimonTransmit.android_view_View_post(textView, new C0MGR(this, true));
        }
        int i = this.Z4;
        if (i != -1) {
            EventBusWrapper.post(new C0MGQ(i, this.n4));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.XPlanCardViewHolder, X.C570420MIr, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        SmartImageView smartImageView;
        super.s3();
        this.V4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e3w);
        this.W4 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e5s);
        View view = this.y;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nl__res_0x7f0a5b6a);
        }
        View view2 = this.y;
        TextView textView = null;
        if (view2 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nl7);
        } else {
            smartImageView = null;
        }
        this.X4 = smartImageView;
        View view3 = this.y;
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._3jn_res_0x7f0abfdf);
        }
        this.Y4 = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rl5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof RecyclerViewGradualItemLayoutX) {
            this.a5 = (RecyclerViewGradualItemLayoutX) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        this.V1.LJIIL(this.x);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MGN(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.U4 = GeckoXAdapter.INVALID_BUCKET_ID;
        this.Z4 = -1;
        this.b5 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        this.c5 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
        InjectionViewModelKt.LIZJ(this, "recycler_view");
    }

    public final void p4(StoryVideoContent storyVideoContent, String str) {
        int size;
        UrlModel urlModelLJ = C0MGX.LJ(storyVideoContent.getDisplayPoster(str), storyVideoContent.getLocalPoster());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storyVideo url size ");
        List<String> urlList = urlModelLJ.getUrlList();
        if (urlList != null) {
            size = urlList.size();
        } else {
            size = 0;
        }
        sb.append(size);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        List<String> urlList2 = urlModelLJ.getUrlList();
        if (urlList2 != null) {
            for (String str2 : urlList2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("storyVideo url is ");
                sb2.append(str2);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            }
        }
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.X4);
        frescoLoadParams.setUrlModel(urlModelLJ);
        frescoLoadParams.setCallerId("OeVideoXPlan");
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.XPlanCardViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final /* bridge */ /* synthetic */ void r2(SplitDataEx splitDataEx, int i, List list) {
        r2((C577040MdP) splitDataEx, i, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c7  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.XPlanCardViewHolder
    /* renamed from: o4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(X.C577040MdP<? extends com.ss.android.ugc.aweme.im.sdk.chat.model.XPlanCardContent> r10, int r11, java.util.List<java.lang.Object> r12) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MGN.r2(X.0MdP, int, java.util.List):void");
    }
}

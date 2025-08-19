package X;

import android.os.Bundle;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.DetailFinishType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M1P, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M1P extends AbsDetailFeedComponent<FeedParam> {
    public String b;
    public boolean c;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0M1P(DetailFeedContext detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.b = "";
    }

    public final void LIZ(String str) {
        if (this.c) {
            IMModuleTag iMModuleTag = IMModuleTag.SHARE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ShareSLO]tryLogVideoPlayFailed: reported: ");
            sb.append(this.c);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        this.c = C1847680y4Z.LIZIZ.LJIIIIZZ(null, str, getDetailFeedContext().LJJIL());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onDetailFinish(DetailFinishType finishType) {
        Intrinsics.checkNotNullParameter(finishType, "finishType");
        IMModuleTag iMModuleTag = IMModuleTag.SHARE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ShareSLO]onDetailFinish:");
        sb.append(finishType.name());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LIZ("not_play_yet_back_to_chat");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterSetAdapterData(C2002307m6 params) {
        Object next;
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!this.d) {
            boolean z = false;
            if (this.b.length() <= 0) {
                this.d = true;
                String aid2 = getDetailFeedContext().LJJIL().getAid();
                if (aid2 == null || aid2.length() == 0) {
                    z = true;
                }
                if (z) {
                    LIZ("enter_aid_missing");
                    IMLog2.LJIIJ(IMModuleTag.SHARE, "[ShareSLO]afterSetAdapterData: aid is missing", null);
                    return;
                }
                Iterator<T> it = params.LIZ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((Aweme) next).getAid(), getDetailFeedContext().LJJIL().getAid())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Aweme aweme = (Aweme) next;
                if (aweme != null) {
                    Aweme forwardItem = aweme.getForwardItem();
                    if (forwardItem == null || (aid = forwardItem.getAid()) == null) {
                        aid = "";
                    }
                    this.b = aid;
                    IMModuleTag iMModuleTag = IMModuleTag.SHARE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[ShareSLO]afterSetAdapterData: real aid is ");
                    sb.append(this.b);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return;
                }
                LIZ("enter_aweme_missing");
                IMLog2.LJIIJ(IMModuleTag.SHARE, "[ShareSLO]afterSetAdapterData: aweme is missing", null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        FeedViewPagerContext feedViewPagerContext;
        Intrinsics.checkNotNullParameter(view, "view");
        IMModuleTag iMModuleTag = IMModuleTag.SHARE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ShareSLO]initEnterAweme: current aweme is [");
        sb.append(getDetailFeedContext().LJJIL().getAid());
        sb.append("], real aweme is [");
        sb.append(this.b);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        VerticalViewPager verticalViewPagerLJFF = null;
        IMLog2.LJIIJ(iMModuleTag, strRelease, null);
        InterfaceC1659530tB6 feedContextNullable = getDetailFeedContext().getFeedContextNullable();
        if (feedContextNullable != null && (feedViewPagerContext = feedContextNullable.feedViewPagerContext()) != null) {
            verticalViewPagerLJFF = feedViewPagerContext.LJFF();
        }
        if ((verticalViewPagerLJFF instanceof VerticalViewPager) && verticalViewPagerLJFF != null) {
            verticalViewPagerLJFF.LJIIIZ(new InterfaceC2287261EXx() { // from class: X.0M1Q
                @Override // X.InterfaceC2287261EXx
                public final /* synthetic */ void RR() {
                }

                @Override // X.InterfaceC2287261EXx
                public final /* synthetic */ void onCurrentPageDataChanged() {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // X.InterfaceC2287261EXx, androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final /* synthetic */ void onPageSelected(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                    String aid;
                    IFeedDataContext iFeedDataContextFeedDataContext;
                    Aweme currentItem;
                    if (i != 0) {
                        return;
                    }
                    InterfaceC1659530tB6 feedContextNullable2 = this.a.getDetailFeedContext().getFeedContextNullable();
                    if (feedContextNullable2 != null && (iFeedDataContextFeedDataContext = feedContextNullable2.feedDataContext()) != null && (currentItem = iFeedDataContextFeedDataContext.getCurrentItem()) != null) {
                        aid = currentItem.getAid();
                    } else {
                        aid = null;
                    }
                    IMModuleTag iMModuleTag2 = IMModuleTag.SHARE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[ShareSLO]onPageScrollStateChanged: enter=");
                    sb2.append(this.a.b);
                    sb2.append(", cur=");
                    sb2.append(aid);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    if (Intrinsics.areEqual(this.a.b, aid)) {
                        return;
                    }
                    this.a.LIZ("not_play_yet_scroll");
                }
            });
        }
    }
}

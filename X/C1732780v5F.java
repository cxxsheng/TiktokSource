package X;

import Y.ACListenerS71S0100000_34;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.common.utils.UExKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.exview.ExViewStub;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v5F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732780v5F extends ExViewStub {
    public int a;
    public LinearLayout b;
    public SimpleDraweeView c;
    public DmtTextView d;
    public DmtTextView e;
    public LinearLayout f;
    public DmtTextView g;
    public DmtTextView h;
    public LinearLayout i;
    public Message j;
    public ShareAwemeContent k;
    public ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo l;

    /* renamed from: m, reason: collision with root package name */
    public ShareAwemeContent f3709m;
    public SessionInfo n;
    public AbstractC1714740uc9 o;
    public AdapterController<Message> p;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1c1f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1732780v5F(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        UExKt.LIZIZ(168);
        new ArrayList();
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        parentView.setBackgroundResource(R.drawable.im_selector_bg_msg_share_video_bottom_tag_opt);
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.oig);
        this.c = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.lfg);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.jt);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.fw__res_0x7f0a2a5b);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.wt7);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.umx);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.umn);
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.oih);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.lfh);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.ju);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.fxa);
        Context context = parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.n = (SessionInfo) InjectionViewModelKt.LIZIZ(context, "sessionInfo");
        Context context2 = parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.o = (AbstractC1714740uc9) InjectionViewModelKt.LIZIZ(context2, "message_model");
        Context context3 = parentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.p = (AdapterController) InjectionViewModelKt.LIZIZ(context3, "DelegateAdapter");
        View parentView2 = getParentView();
        if (parentView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(parentView2, new ACListenerS71S0100000_34(this, 45));
        }
    }

    public static double LIZLLL(double d, int i) {
        if (i >= 0) {
            return new BigDecimal(Double.toString(d)).divide(new BigDecimal(Double.toString(100.0d)), i, 4).doubleValue();
        }
        "The scale must be a positive integer or zero".toString();
        throw new IllegalArgumentException("The scale must be a positive integer or zero");
    }

    public final void LIZJ(Message message, ShareAwemeContent shareAwemeContent) {
        String strValueOf;
        int measuredWidth;
        int iMeasureText;
        ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo commerceInfo;
        ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo commerceInfo2;
        if (message != null && shareAwemeContent != null) {
            this.j = message;
            this.k = shareAwemeContent;
            ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo anchorCommerceInfoLIZJ = C1732760v5D.LIZJ(message, shareAwemeContent);
            if (anchorCommerceInfoLIZJ == null) {
                setVisibility(8);
                return;
            }
            this.l = anchorCommerceInfoLIZJ;
            this.f3709m = shareAwemeContent;
            UExKt.LIZIZ(168);
            this.a = UExKt.LIZIZ(97);
            LinearLayout linearLayout = this.b;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.i;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            SimpleDraweeView simpleDraweeView = this.c;
            String str = anchorCommerceInfoLIZJ.image;
            String str2 = null;
            if (str == null) {
                ShareAwemeContent.ContentAnchorInfo anchorInfo = shareAwemeContent.getAnchorInfo();
                if (anchorInfo != null && (commerceInfo2 = anchorInfo.getCommerceInfo()) != null) {
                    str = commerceInfo2.image;
                } else {
                    str = null;
                }
            }
            if (simpleDraweeView != null) {
                simpleDraweeView.setVisibility(0);
            }
            C555440Ljf c555440Ljf = new C555440Ljf(simpleDraweeView);
            c555440Ljf.LIZ.LIZLLL = str;
            c555440Ljf.LIZ("cause_ShareAwemeBottomCommerceViewStub");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            DmtTextView dmtTextView = this.d;
            String str3 = anchorCommerceInfoLIZJ.title;
            if (str3 == null) {
                ShareAwemeContent.ContentAnchorInfo anchorInfo2 = shareAwemeContent.getAnchorInfo();
                if (anchorInfo2 != null && (commerceInfo = anchorInfo2.getCommerceInfo()) != null) {
                    str2 = commerceInfo.title;
                }
            } else {
                str2 = str3;
            }
            if (dmtTextView != null) {
                dmtTextView.setText(str2);
                dmtTextView.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.e;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(8);
            }
            LinearLayout linearLayout3 = this.f;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
            long j = anchorCommerceInfoLIZJ.priceReal;
            if (j == 0) {
                j = anchorCommerceInfoLIZJ.price;
            }
            DmtTextView dmtTextView3 = this.g;
            long j2 = 100;
            if (j % j2 == 0) {
                strValueOf = String.valueOf(j / j2);
            } else if (j % 10 == 0) {
                strValueOf = String.format(Locale.getDefault(), "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(LIZLLL(j, 1))}, 1));
                Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
            } else {
                strValueOf = String.format(Locale.getDefault(), "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(LIZLLL(j, 2))}, 1));
                Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
            }
            if (dmtTextView3 != null) {
                dmtTextView3.setText(strValueOf);
                dmtTextView3.setVisibility(0);
            }
            int i = this.a;
            DmtTextView dmtTextView4 = this.g;
            if (dmtTextView4 != null) {
                measuredWidth = dmtTextView4.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            int iLIZIZ = (i - measuredWidth) - UExKt.LIZIZ(2);
            this.a = iLIZIZ;
            DmtTextView dmtTextView5 = this.h;
            String str4 = anchorCommerceInfoLIZJ.priceDes;
            if (dmtTextView5 != null) {
                if (str4 == null) {
                    dmtTextView5.setVisibility(8);
                    return;
                }
                TextPaint paint = dmtTextView5.getPaint();
                if (paint != null) {
                    iMeasureText = (int) paint.measureText(new SpannableStringBuilder(str4), 0, str4.length());
                } else {
                    iMeasureText = 0;
                }
                if (iMeasureText <= iLIZIZ) {
                    dmtTextView5.setText(str4);
                    dmtTextView5.setVisibility(0);
                    return;
                } else {
                    dmtTextView5.setVisibility(8);
                    return;
                }
            }
            return;
        }
        setVisibility(8);
    }
}

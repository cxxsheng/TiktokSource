package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollaboratePhotosUserInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder;
import com.ss.android.ugc.aweme.im.sdk.view.autoscrollviewpager.IMHorizontalViewPagerScroller;
import com.ss.android.ugc.aweme.im.sdk.view.galleryview.GalleryLayoutWrapper;
import com.ss.android.ugc.aweme.im.sdk.widget.IMShootTogetherLongPressDialog;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0vcm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753570vcm extends AbsIMStoryTypeViewHolder implements ViewPager.OnPageChangeListener {
    public LinearLayout A;
    public DuxTextView B;
    public List<? extends UrlModel> C;
    public final C1753580vcn D;
    public ViewOnLayoutChangeListenerC1753610vcq E;
    public DuxTextView r;
    public ViewPager s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f3731t;
    public Drawable u;
    public Drawable v;
    public C1674960tZz w;
    public GalleryLayoutWrapper x;
    public C1063703z6 y;
    public ViewGroup z;

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final int LJI() {
        return R.layout.__res_0x7f0d17e7;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIILL() throws Resources.NotFoundException {
        List<? extends UrlModel> list = this.C;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (((ArrayList) list).size() > 1) {
                C1753580vcn.LIZJ(this.D, false, 3);
                ViewPager viewPager = this.s;
                if (viewPager != null) {
                    viewPager.setCurrentItem(0, false);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void onDestroy() {
        View view;
        super.onDestroy();
        C1753580vcn.LIZJ(this.D, false, 3);
        ViewOnLayoutChangeListenerC1753610vcq viewOnLayoutChangeListenerC1753610vcq = this.E;
        if (viewOnLayoutChangeListenerC1753610vcq != null && (view = this.q) != null) {
            view.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC1753610vcq);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIIZ() {
        FragmentActivity fragmentActivity;
        BaseContent baseContent = this.e;
        if ((baseContent instanceof ShootTogetherContent) && baseContent != null) {
            Context context = this.d;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                C298180Bfh c298180Bfh = IMShootTogetherLongPressDialog.Companion;
                int i = this.D.h;
                c298180Bfh.getClass();
                IMShootTogetherLongPressDialog iMShootTogetherLongPressDialog = new IMShootTogetherLongPressDialog();
                Bundle bundle = new Bundle();
                bundle.putSerializable("key_message_content", baseContent);
                bundle.putSerializable("cur_page", Integer.valueOf(i));
                iMShootTogetherLongPressDialog.setArguments(bundle);
                iMShootTogetherLongPressDialog.show(fragmentActivity.getSupportFragmentManager(), "IMShootTogetherFeedViewHolder");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0vcq, android.view.View$OnLayoutChangeListener] */
    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        this.r = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.b01);
        this.s = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.tdb);
        this.f3731t = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.tda);
        this.A = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id._0o5_res_0x7f0aadc5);
        this.B = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id._0o6_res_0x7f0aadc6);
        Drawable drawable = ContextCompat.getDrawable(this.d, R.drawable.im_bg_shoot_together_feed_pager_indicator);
        Drawable drawable2 = null;
        if (drawable != null) {
            drawable.setAlpha(MathKt__MathJVMKt.roundToInt(102.0d));
        } else {
            drawable = null;
        }
        this.u = drawable;
        Drawable drawable3 = ContextCompat.getDrawable(this.d, R.drawable.im_bg_shoot_together_feed_pager_indicator);
        if (drawable3 != null) {
            drawable3.setAlpha(MathKt__MathJVMKt.roundToInt(63.75d));
            drawable2 = drawable3;
        }
        this.v = drawable2;
        this.w = new C1674960tZz(this.d);
        this.x = (GalleryLayoutWrapper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.jp__res_0x7f0a425e);
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            ?? r1 = new View.OnLayoutChangeListener() { // from class: X.0vcq
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View v, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (i == i5 && i2 == i6 && i4 == i8 && i3 == i7) {
                        return;
                    }
                    final C1753570vcm c1753570vcm = this.a;
                    TimonTransmit.android_view_View_post(c1753570vcm.q, new Runnable() { // from class: X.0vcr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int dp;
                            View view = c1753570vcm.q;
                            if (C14HE.LJIJ == 0) {
                                dp = ECDensityUtil.INSTANCE.getDp(58);
                            } else {
                                dp = 0;
                            }
                            C1214150hak.LJFF(view, dp);
                            c1753570vcm.q.requestLayout();
                        }
                    });
                }
            };
            this.E = r1;
            this.q.addOnLayoutChangeListener(r1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean] */
    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIILJJIL() {
        Message message;
        String string;
        List<? extends UrlModel> list = this.C;
        int iHasCurrentUserParticipated = 1;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (((ArrayList) list).size() > 1) {
                this.D.LIZIZ();
            }
        }
        BaseContent baseContent = this.e;
        if (baseContent != null && (message = this.c) != null && (baseContent instanceof ShootTogetherContent)) {
            Intrinsics.checkNotNull(message);
            ShootTogetherContent content = (ShootTogetherContent) baseContent;
            Intrinsics.checkNotNullParameter(content, "content");
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            C559020LpR.LIZ(interfaceC559030LpSLIZLLL, C20456814uR.LIZIZ(message));
            C559020LpR.LIZIZ(interfaceC559030LpSLIZLLL, message.getConversationId());
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("conversation_id", message.getConversationId());
            String strLIZ = C0FQE.LIZ();
            if (content instanceof NewShootTogetherContent) {
                iHasCurrentUserParticipated = ((NewShootTogetherContent) content).hasCurrentUserParticipated();
            } else {
                List<CollaboratePhotosUserInfo> userInfo = content.getUserInfo();
                if (userInfo != null) {
                    Iterator<T> it = userInfo.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        Long uid = ((CollaboratePhotosUserInfo) next).getUid();
                        if (uid != null) {
                            string = uid.toString();
                        } else {
                            string = null;
                        }
                        if (Intrinsics.areEqual(string, strLIZ)) {
                            if (next == null) {
                                break;
                            }
                        }
                    }
                    iHasCurrentUserParticipated = 0;
                } else {
                    iHasCurrentUserParticipated = 0;
                }
            }
            c1849320y7D.LJIL(iHasCurrentUserParticipated, "if_participate");
            c1849320y7D.LJI(content.getPlayProgressNumerator(), "complete_cnt");
            C1866710yZG.LJFF("chat_group_photo_detail_show", c1849320y7D.builder());
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        int size;
        ViewGroup viewGroup = this.f3731t;
        if (viewGroup != null) {
            List<? extends UrlModel> list = this.C;
            if (list != null) {
                size = ((ArrayList) list).size();
            } else {
                size = 0;
            }
            int i2 = i % size;
            for (int i3 = 0; i3 < size && i3 < viewGroup.getChildCount(); i3++) {
                if (i3 <= i2) {
                    if (this.u == null) {
                        return;
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i3).setBackground(this.u);
                    }
                } else if (this.v == null) {
                    return;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i3).setBackground(this.v);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1753570vcm(View view, VideoViewHolderProducerParams params) {
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        new PthreadTimer("IMShootTogetherFeedViewHolder");
        new IMHorizontalViewPagerScroller(this.d);
        this.D = new C1753580vcn(this.d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03c7  */
    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.im.core.model.Message r15, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r16) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, android.content.res.Resources.NotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1028
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1753570vcm.LIZ(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):void");
    }
}

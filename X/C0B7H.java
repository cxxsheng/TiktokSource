package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.feed.IFeedActionCallback;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveSportScoreBoardView;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0B7H, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B7H extends C0B2H {
    public C0B7J A;
    public int B;

    /* renamed from: t, reason: collision with root package name */
    public final ViewGroup f1382t;
    public final IFeedActionCallback u;
    public final C0B7L v;
    public final LiveSportScoreBoardView w;
    public final TextView x;
    public final HSImageView y;
    public final HSImageView z;

    @Override // X.C0B2H
    public final String k2() {
        return "drawer_game";
    }

    @Override // X.C0B2H, X.C0BF6
    public final void onViewAttachedToWindow() {
        super.onViewAttachedToWindow();
        IFeedActionCallback iFeedActionCallback = this.u;
        if (iFeedActionCallback != null) {
            iFeedActionCallback.eo(IFeedActionCallback.FeedAction.FIRST_CARD_SHOWN, Unit.INSTANCE);
        }
    }

    public static Map r2() {
        String enterFromMerge;
        C0B36 liveOntologyRecord;
        HashMap map = new HashMap();
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (liveOntologyRecord = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        map.put("drawer_page", enterFromMerge);
        return map;
    }

    @Override // X.C0BF6
    public final void unbind() {
        ViewGroup viewGroup;
        super.unbind();
        C0B7J c0b7j = this.A;
        if (c0b7j != null && (viewGroup = this.f1382t) != null) {
            viewGroup.removeOnLayoutChangeListener(c0b7j);
        }
        this.A = null;
    }

    public final void q2() {
        C0B7L c0b7l = this.v;
        if (c0b7l != null) {
            s2(((((C0B7K) c0b7l).LIZ.LIZ.d.feedContainer.getMeasuredWidth() - C1621630sBy.LIZJ(14.0f)) - C1621630sBy.LIZJ(12.0f)) / 2);
        } else {
            if (this.itemView.getTag(R.id._1ej_res_0x7f0ab277) != null) {
                return;
            }
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0B7I
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.itemView.setTag(R.id._1ej_res_0x7f0ab277, Unit.INSTANCE);
                    C0B7H c0b7h = this.a;
                    c0b7h.s2(c0b7h.itemView.getMeasuredWidth() - C1621630sBy.LIZJ(6.0f));
                }
            });
        }
    }

    public final void s2(int i) {
        if (i == this.B) {
            return;
        }
        this.B = i;
        HSImageView hSImageView = this.y;
        ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (layoutParams != null) {
            layoutParams.height = i;
            layoutParams.width = i;
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
        LiveSportScoreBoardView liveSportScoreBoardView = this.w;
        ViewGroup.LayoutParams layoutParams3 = liveSportScoreBoardView.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.height = i;
            layoutParams3.width = i;
        } else {
            layoutParams3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveSportScoreBoardView, layoutParams3);
        TextView textView = this.x;
        ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.width = i;
            layoutParams2 = layoutParams4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02ad A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02d2 A[PHI: r10
      0x02d2: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:205:0x02ce, B:65:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0161  */
    /* JADX WARN: Type inference failed for: r1v19, types: [X.0B7J, android.view.View$OnLayoutChangeListener] */
    @Override // X.C0B2H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j2(final com.bytedance.android.live.base.model.feed.FeedItem r13, final com.bytedance.android.livesdkapi.depend.model.live.Room r14, int r15) {
        /*
            Method dump skipped, instructions count: 872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0B7H.j2(com.bytedance.android.live.base.model.feed.FeedItem, com.bytedance.android.livesdkapi.depend.model.live.Room, int):void");
    }

    @Override // X.C0B2H
    public final boolean o2(FeedItem feedItem, boolean z, String str, Bundle enterExtra) {
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        boolean zO2 = super.o2(feedItem, false, "small_picture", enterExtra);
        if (zO2) {
            RxBus.LIZJ().LIZ(new C1EMA(0));
        }
        return zO2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B7H(View itemView, C0B2W c0b2w, InterfaceC2284511ENi interfaceC2284511ENi, FeedDataKey feedDataKey, InterfaceC2284741EOf interfaceC2284741EOf, InterfaceC275120Ajb interfaceC275120Ajb, PublishSubject publishSubject, PublishSubject publishSubject2, ViewGroup viewGroup, Map map, C0BEM c0bem, IFeedActionCallback iFeedActionCallback, C0B7L c0b7l) {
        super(itemView, c0b2w, interfaceC2284511ENi, feedDataKey, interfaceC2284741EOf, interfaceC275120Ajb, publishSubject, publishSubject2, c0bem);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f1382t = viewGroup;
        this.u = iFeedActionCallback;
        this.v = c0b7l;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_i_res_0x7f0a65d4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.w = (LiveSportScoreBoardView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lwb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.x = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o3n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.y = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o7a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.z = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.f1372m = map;
        this.k = true;
    }
}

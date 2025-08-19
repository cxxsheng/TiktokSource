package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.dislike.RecommendStatusResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsAction;
import com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsHelper;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eR1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092800eR1 extends FrameLayout implements InterfaceC1092660eQn {
    public Disposable a;
    public long b;
    public long c;
    public final TextView d;
    public final CircleImageView e;
    public OptionAction f;

    @Override // X.InterfaceC1092660eQn
    public void setCellOnPressBackgroundRes(int i) {
    }

    public final Disposable getDispose() {
        return this.a;
    }

    public final long getItemId() {
        return this.c;
    }

    public final long getType() {
        return this.b;
    }

    private final boolean getRecommendStatus() {
        boolean zLIZLLL = RecommendToFriendsHelper.LIZLLL(this.c, this.b);
        setRecommendStatus(zLIZLLL);
        return zLIZLLL;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00af  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r10 = this;
            super.onAttachedToWindow()
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction r0 = r10.f
            r6 = 0
            if (r0 == 0) goto Lb2
            java.lang.String r1 = r0.c
        La:
            java.lang.String r0 = "homepage_follow"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r7 = "1"
            if (r0 == 0) goto Laf
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction r0 = r10.f
            if (r0 == 0) goto Lac
            java.lang.String r1 = r0.e
        L1a:
            java.lang.String r0 = "follow_new_feed"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Laf
            java.lang.String r0 = "is_follow_outer"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r7)
            java.util.Map r9 = kotlin.collections.MapsKt.mapOf(r0)
        L2c:
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction r0 = r10.f
            if (r0 == 0) goto La9
            java.lang.String r3 = r0.c
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.b
            if (r0 == 0) goto Laa
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.getLiveRoom()
            if (r0 == 0) goto Laa
            java.lang.String r4 = r0.getOwnerUserIdString()
        L40:
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction r0 = r10.f
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.b
            if (r0 == 0) goto La7
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.getLiveRoom()
            if (r0 == 0) goto La7
            long r0 = r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r5 = r0.toString()
        L5a:
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction r0 = r10.f
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.b
            if (r0 == 0) goto L66
            java.lang.String r6 = r0.getRequestId()
        L66:
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction r0 = r10.f
            r2 = 1
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.b
            if (r0 == 0) goto L8e
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            if (r0 == 0) goto L8e
            int r0 = r0.getFollowStatus()
            if (r0 != r2) goto L8e
        L7b:
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction r0 = r10.f
            com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsAction r0 = (com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsAction) r0
            if (r0 == 0) goto L8b
            boolean r0 = r0.i
            if (r0 != r2) goto L8b
            java.lang.String r8 = "shared"
        L87:
            com.ss.android.ugc.aweme.feed.recommend.panel.RecommendToFriendsHelper.LJFF(r3, r4, r5, r6, r7, r8, r9)
            return
        L8b:
            java.lang.String r8 = "not_shared"
            goto L87
        L8e:
            com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction r0 = r10.f
            if (r0 == 0) goto La4
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.b
            if (r0 == 0) goto La4
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            if (r0 == 0) goto La4
            int r1 = r0.getFollowStatus()
            r0 = 2
            if (r1 != r0) goto La4
            goto L7b
        La4:
            java.lang.String r7 = "0"
            goto L7b
        La7:
            r5 = r6
            goto L5a
        La9:
            r3 = r6
        Laa:
            r4 = r6
            goto L40
        Lac:
            r1 = r6
            goto L1a
        Laf:
            r9 = r6
            goto L2c
        Lb2:
            r1 = r6
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1092800eR1.onAttachedToWindow():void");
    }

    @Override // X.InterfaceC1092660eQn
    public void setBackgroundRes(int i) {
        setBackgroundResource(i);
    }

    public final void setDispose(Disposable disposable) {
        this.a = disposable;
    }

    public final void setItemId(long j) {
        this.c = j;
    }

    public final void setType(long j) {
        this.b = j;
    }

    public final void setRecommendStatus(boolean z) {
        RecommendToFriendsAction recommendToFriendsAction = (RecommendToFriendsAction) this.f;
        if (recommendToFriendsAction != null) {
            recommendToFriendsAction.i = z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1092800eR1(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = null;
        View.inflate(context, R.layout.__res_0x7f0d08ac, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 2123));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        if (textView2 != null) {
            textView2.setText(R.string.__res_0x7f1173d7);
            textView = textView2;
        }
        this.d = textView;
        CircleImageView circleImageView = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        this.e = circleImageView;
        FrescoHelper.bindDrawableResource(circleImageView, R.drawable.__res_0x7f081406);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.pa.RecommendToFriendsLayout", "com_ss_android_ugc_aweme_feed_recommend_panel_RecommendToFriendsLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1092660eQn
    public final void LIZ(AbstractC1083370eBo item) {
        C1092560eQd c1092560eQd;
        long id;
        Aweme aweme;
        IRoom liveRoom;
        Intrinsics.checkNotNullParameter(item, "item");
        if ((item instanceof C1092560eQd) && (c1092560eQd = (C1092560eQd) item) != null) {
            OptionAction optionAction = c1092560eQd.a;
            this.f = optionAction;
            this.b = 1L;
            if (optionAction != null && (aweme = optionAction.b) != null && (liveRoom = aweme.getLiveRoom()) != null) {
                id = liveRoom.getId();
            } else {
                id = 0;
            }
            this.c = id;
            LIZIZ(getRecommendStatus());
            this.a = RecommendToFriendsHelper.LIZIZ(this.c, this.b, new InterfaceC1092890eRA() { // from class: X.0eR5
                @Override // X.InterfaceC1092890eRA
                public final void onFailed() {
                }

                @Override // X.InterfaceC1092890eRA
                public final void LIZ(BaseResponse response) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(response, "response");
                    Long status = ((RecommendStatusResponse) response).getStatus();
                    if (status != null) {
                        if (status.longValue() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        this.LIZ.setRecommendStatus(z);
                        this.LIZ.LIZIZ(z);
                    }
                }
            });
        }
    }

    public final void LIZIZ(boolean z) {
        C1795006tl c1795006tl;
        int i;
        String strLIZJ;
        TextView textView;
        String strLIZ;
        GenericDraweeHierarchy hierarchy;
        String strLIZLLL;
        TextView textView2;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            c1795006tl = (C1795006tl) liveService.getLiveSettingValue("live_long_press_item_config", new C1795006tl());
        } else {
            c1795006tl = null;
        }
        if (!z) {
            TextView textView3 = this.d;
            if (textView3 != null) {
                textView3.setText(R.string.__res_0x7f1173d7);
            }
            if (c1795006tl != null && (strLIZLLL = c1795006tl.LIZLLL()) != null && (textView2 = this.d) != null) {
                textView2.setText(strLIZLLL);
            }
            i = R.drawable.__res_0x7f081406;
        } else {
            TextView textView4 = this.d;
            if (textView4 != null) {
                textView4.setText(R.string.__res_0x7f1173d6);
            }
            if (c1795006tl != null && (strLIZJ = c1795006tl.LIZJ()) != null && (textView = this.d) != null) {
                textView.setText(strLIZJ);
            }
            i = R.drawable.__res_0x7f081405;
        }
        FrescoHelper.bindDrawableResource(this.e, i);
        if (z) {
            if (c1795006tl != null) {
                strLIZ = c1795006tl.LIZIZ();
            } else {
                return;
            }
        } else if (c1795006tl != null) {
            strLIZ = c1795006tl.LIZ();
        } else {
            return;
        }
        if (strLIZ != null) {
            try {
                CircleImageView circleImageView = this.e;
                if (circleImageView != null && (hierarchy = circleImageView.getHierarchy()) != null) {
                    hierarchy.setPlaceholderImage((Drawable) null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.pa.RecommendToFriendsLayout", "setRecommendIcon", "java/lang/Exception", ProfileManager.VERSION);
            }
            FrescoHelper.bindImage((RemoteImageView) this.e, strLIZ);
        }
    }
}

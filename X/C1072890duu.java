package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS61S0100000_24;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter;
import com.ss.android.ugc.aweme.interaction.mention.feed.util.MentionFeedCommentManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0duu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072890duu extends MentionFeedBottomCommentBasePresenter {
    public View g;

    @Override // com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter
    public final Map<String, String> T() {
        Map<String, String> mapT = super.T();
        mapT.put("enter_method", "click_mention_action_bar");
        return mapT;
    }

    @Override // com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter
    public final void Z() {
        super.Z();
        ImageView imageView = this.d;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, null);
        }
    }

    public final void c0() {
        MentionEditText mentionEditText = this.a;
        if (mentionEditText != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mentionEditText, new ACListenerS61S0100000_24(this, 111));
        }
        ImageView imageView = this.d;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS61S0100000_24(this, 112));
        }
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS61S0100000_24(this, 113));
        }
        ImageView imageView3 = this.b;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS61S0100000_24(this, 114));
        }
    }

    public final void f0() {
        Aweme awemeLIZ;
        C1072920dux value = this.f.a.getValue();
        User userLJFF = null;
        if (value != null) {
            awemeLIZ = value.LIZ();
            userLJFF = value.LJFF();
        } else {
            awemeLIZ = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.f.j.LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_notification_message");
        eventMapBuilderNewBuilder.appendParam("bar_type", UGCMonitor.EVENT_COMMENT);
        C1036420cy5.LIZ(awemeLIZ, userLJFF, eventMapBuilderNewBuilder);
    }

    @Override // com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter
    public final void V() {
        this.e = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.l37);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d_y_res_0x7f0a1fec);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d_x_res_0x7f0a1feb);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d_z_res_0x7f0a1fed);
        this.a = (MentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d_3_res_0x7f0a1ff1);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d_0_res_0x7f0a1fee);
        MentionEditText mentionEditText = this.a;
        if (mentionEditText != null) {
            mentionEditText.setFocusable(false);
            mentionEditText.setFocusableInTouchMode(false);
            mentionEditText.setInputType(0);
            mentionEditText.setKeyListener(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    @Override // com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b0() {
        /*
            r4 = this;
            X.0duw r0 = r4.f
            androidx.lifecycle.MutableLiveData<X.0dux> r0 = r0.a
            java.lang.Object r2 = r0.getValue()
            X.0dux r2 = (X.C1072920dux) r2
            if (r2 == 0) goto L35
            java.lang.Integer r0 = r2.LJ()
            if (r0 == 0) goto L2a
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L2a
            boolean r0 = r2.LJIIIIZZ()
            if (r0 != 0) goto L2a
            com.ss.android.ugc.aweme.social.at.MentionEditText r1 = r4.a
            if (r1 == 0) goto L29
            r0 = 2131868664(0x7f11bbf8, float:1.9371405E38)
            r1.setText(r0)
        L29:
            return
        L2a:
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.LJFF()
            if (r0 == 0) goto L35
            java.lang.String r0 = r0.getRemarkName()
            goto L36
        L35:
            r0 = 0
        L36:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r3 = ""
            if (r0 != 0) goto L6e
            if (r2 == 0) goto L4c
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.LJFF()
            if (r0 == 0) goto L4c
            java.lang.String r0 = r0.getRemarkName()
            if (r0 != 0) goto L7d
        L4c:
            com.ss.android.ugc.aweme.social.at.MentionEditText r2 = r4.a
            if (r2 == 0) goto L29
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 2131868699(0x7f11bc1b, float:1.9371476E38)
            java.lang.String r0 = X.C817760Vvn.LJFF(r0)
            r1.append(r0)
            java.lang.String r0 = " @"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.setText(r0)
            return
        L6e:
            if (r2 == 0) goto L4c
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.LJFF()
            if (r0 == 0) goto L4c
            java.lang.String r0 = r0.getNickname()
            if (r0 != 0) goto L7d
            goto L4c
        L7d:
            r3 = r0
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1072890duu.b0():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1072890duu(IDetailFeedContext<FeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
    }

    @Override // com.ss.android.ugc.aweme.interaction.mention.feed.ui.widget.quick.MentionFeedBottomCommentBasePresenter
    public final void Y(C1072920dux item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.LIZ() != null && !Intrinsics.areEqual(item.LIZ().getAid(), "mention_feed_empty_aid")) {
            ConstraintLayout constraintLayout = this.e;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            Aweme awemeLIZ = item.LIZ();
            User userLJFF = item.LJFF();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.f.j.LIZ);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_notification_message");
            eventMapBuilderNewBuilder.appendParam("bar_type", UGCMonitor.EVENT_COMMENT);
            C1036420cy5.LIZIZ(awemeLIZ, userLJFF, eventMapBuilderNewBuilder);
            Integer numLJ = item.LJ();
            if (numLJ != null) {
                if (numLJ.intValue() != 3 && numLJ.intValue() != 1) {
                    if (numLJ.intValue() == 2) {
                        if (item.LJIIIIZZ()) {
                            View view = this.g;
                            if (view != null) {
                                view.setVisibility(0);
                            }
                            c0();
                        } else {
                            View view2 = this.g;
                            if (view2 != null) {
                                view2.setVisibility(8);
                            }
                            a0();
                            MentionEditText mentionEditText = this.a;
                            if (mentionEditText != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mentionEditText, new ACListenerS40S0100000_2(this, 2989));
                            }
                            ImageView imageView = this.b;
                            if (imageView != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2990));
                            }
                            ImageView imageView2 = this.c;
                            if (imageView2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 2991));
                            }
                            ImageView imageView3 = this.d;
                            if (imageView3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(this, 2992));
                            }
                        }
                    }
                } else {
                    View view3 = this.g;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    c0();
                }
            }
            b0();
            return;
        }
        ConstraintLayout constraintLayout2 = this.e;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(8);
        }
        Z();
    }

    public static void d0(C1072890duu c1072890duu, boolean z, boolean z2, boolean z3, int i) {
        Aweme awemeLIZ;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        c1072890duu.X();
        c1072890duu.f0();
        C1072920dux value = c1072890duu.f.a.getValue();
        if (value != null && (awemeLIZ = value.LIZ()) != null) {
            C1072910duw c1072910duw = c1072890duu.f;
            c1072910duw.f.LIZIZ(awemeLIZ, "", new C1066510dkc(z, z2, z3), c1072910duw.n, c1072890duu.T());
        }
    }

    public static void e0(C1072890duu c1072890duu, boolean z, boolean z2, boolean z3, int i) {
        String cid;
        Comment commentLIZ;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z3 = false;
        }
        C1072920dux value = c1072890duu.f.a.getValue();
        if (value != null && value.LIZ() != null) {
            MentionFeedCommentManager mentionFeedCommentManager = c1072890duu.f.f;
            Aweme awemeLIZ = value.LIZ();
            Comment commentLIZJ = value.LIZJ();
            if (commentLIZJ == null || (commentLIZ = C1072850duq.LIZ(commentLIZJ)) == null || (cid = commentLIZ.getCid()) == null) {
                cid = "";
            }
            mentionFeedCommentManager.LIZIZ(awemeLIZ, cid, new C1066510dkc(z, z2, z3), c1072890duu.f.n, c1072890duu.T());
        }
    }
}

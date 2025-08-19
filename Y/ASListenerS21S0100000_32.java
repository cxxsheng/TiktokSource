package Y;

import X.C079C;
import X.C1364340lUz;
import X.C1584010rDI;
import X.C1590900rOP;
import X.C1590940rOT;
import X.C1591220rOv;
import X.C1592520rR1;
import X.C1621630sBy;
import X.RunnableC1580930r8K;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.selectedmessage.SelectedMsgABHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.chatchannel.v2.view.ChannelTrayListViewV2;
import com.bytedance.android.livesdk.interactivity.comment.mention.MentionSectionController;
import com.bytedance.android.livesdk.interactivity.comment.newinput.provider.FrequentCommentSectionProvider;
import com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.view.PSSelectedMsgView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepicker.ImagePickViewModel;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepicker.LikeEggImagePickerDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepreview.LikeEggTemplatePreviewDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdk.interactivity.service.messagelist.MessageListScrollManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ASListenerS21S0100000_32 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 3:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 6:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 3:
            case 7:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 4:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 5:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 6:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 8:
                onScrolled$6(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS21S0100000_32(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$1(ASListenerS21S0100000_32 aSListenerS21S0100000_32, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((C1590900rOP) aSListenerS21S0100000_32.l0).LIZIZ();
    }

    public static final void onScrollStateChanged$3(ASListenerS21S0100000_32 aSListenerS21S0100000_32, RecyclerView recyclerView, int i) {
        if (i == 0) {
            return;
        }
        C1584010rDI c1584010rDI = (C1584010rDI) aSListenerS21S0100000_32.l0;
        c1584010rDI.D1(c1584010rDI.f);
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$2(ASListenerS21S0100000_32 aSListenerS21S0100000_32, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            ((TextMessageWidget) aSListenerS21S0100000_32.l0).A = false;
        } else {
            if (i != 0) {
                return;
            }
            TextMessageWidget textMessageWidget = (TextMessageWidget) aSListenerS21S0100000_32.l0;
            if (!textMessageWidget.A) {
                return;
            }
            textMessageWidget.wh(TextMessageWidget.ListScrollState.NORMAL);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0r8K, java.lang.Runnable] */
    public static final void onScrollStateChanged$5(ASListenerS21S0100000_32 aSListenerS21S0100000_32, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && ((ChannelTrayListViewV2) aSListenerS21S0100000_32.l0).a.canScrollHorizontally(-1)) {
            final ChannelTrayListViewV2 channelTrayListViewV2 = (ChannelTrayListViewV2) aSListenerS21S0100000_32.l0;
            RunnableC1580930r8K runnableC1580930r8K = channelTrayListViewV2.d;
            if (runnableC1580930r8K != null) {
                MainThreadPostUtils.LIZLLL(runnableC1580930r8K);
            }
            ?? r2 = new Runnable() { // from class: X.0r8K
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    channelTrayListViewV2.a.smoothScrollToPosition(0);
                }
            };
            channelTrayListViewV2.d = r2;
            MainThreadPostUtils.LIZJ(r2, 5000L);
            return;
        }
        RunnableC1580930r8K runnableC1580930r8K2 = ((ChannelTrayListViewV2) aSListenerS21S0100000_32.l0).d;
        if (runnableC1580930r8K2 == null) {
            return;
        }
        MainThreadPostUtils.LIZLLL(runnableC1580930r8K2);
    }

    public static final void onScrollStateChanged$4(ASListenerS21S0100000_32 aSListenerS21S0100000_32, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i == 1) {
                PSSelectedMsgView pSSelectedMsgView = (PSSelectedMsgView) aSListenerS21S0100000_32.l0;
                pSSelectedMsgView.g = false;
                pSSelectedMsgView.f = true;
                QmiHandler.removeCallbacks2(pSSelectedMsgView.p, pSSelectedMsgView.r, null);
                return;
            }
            return;
        }
        if (((PSSelectedMsgView) aSListenerS21S0100000_32.l0).e) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_selected_message_slide", MapsKt__MapsKt.emptyMap(), IRoom.class);
        }
        PSSelectedMsgView pSSelectedMsgView2 = (PSSelectedMsgView) aSListenerS21S0100000_32.l0;
        pSSelectedMsgView2.e = false;
        QmiHandler.removeCallbacks2(pSSelectedMsgView2.p, pSSelectedMsgView2.r, null);
        if (!((PSSelectedMsgView) aSListenerS21S0100000_32.l0).k.canScrollVertically(1)) {
            ((PSSelectedMsgView) aSListenerS21S0100000_32.l0).f = false;
        } else {
            PSSelectedMsgView pSSelectedMsgView3 = (PSSelectedMsgView) aSListenerS21S0100000_32.l0;
            pSSelectedMsgView3.p.postDelayed(pSSelectedMsgView3.r, SelectedMsgABHelper.LIZIZ().LJIIIIZZ * 1000);
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS21S0100000_32 aSListenerS21S0100000_32, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            int iFindFirstCompletelyVisibleItemPosition = ((LikeEggTemplatePreviewDialog) aSListenerS21S0100000_32.l0).getMLayoutManager().findFirstCompletelyVisibleItemPosition();
            int iFindLastCompletelyVisibleItemPosition = ((LikeEggTemplatePreviewDialog) aSListenerS21S0100000_32.l0).getMLayoutManager().findLastCompletelyVisibleItemPosition();
            int iFindLastVisibleItemPosition = ((LikeEggTemplatePreviewDialog) aSListenerS21S0100000_32.l0).getMLayoutManager().findLastVisibleItemPosition();
            if (iFindFirstCompletelyVisibleItemPosition != iFindLastCompletelyVisibleItemPosition) {
                int width = ((LikeEggTemplatePreviewDialog) aSListenerS21S0100000_32.l0).getMLayoutManager().getWidth() / 2;
                float width2 = ((LikeEggTemplatePreviewDialog) aSListenerS21S0100000_32.l0).getMLayoutManager().getWidth();
                int i2 = iFindLastVisibleItemPosition + 1;
                for (int iFindFirstVisibleItemPosition = ((LikeEggTemplatePreviewDialog) aSListenerS21S0100000_32.l0).getMLayoutManager().findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition < i2; iFindFirstVisibleItemPosition++) {
                    if (((LikeEggTemplatePreviewDialog) aSListenerS21S0100000_32.l0).getMLayoutManager().findViewByPosition(iFindFirstVisibleItemPosition) != null) {
                        float decoratedLeft = ((((LikeEggTemplatePreviewDialog) aSListenerS21S0100000_32.l0).getMLayoutManager().getDecoratedLeft(r7) + ((LikeEggTemplatePreviewDialog) aSListenerS21S0100000_32.l0).getMLayoutManager().getDecoratedRight(r7)) / 2.0f) - width;
                        if (Math.abs(decoratedLeft) < width2) {
                            width2 = Math.abs(decoratedLeft);
                            iFindFirstCompletelyVisibleItemPosition = iFindFirstVisibleItemPosition;
                        }
                    }
                }
            }
            LikeEggTemplatePreviewDialog likeEggTemplatePreviewDialog = (LikeEggTemplatePreviewDialog) aSListenerS21S0100000_32.l0;
            likeEggTemplatePreviewDialog.onCurrentItemChanged(likeEggTemplatePreviewDialog.mCurrentImageIndex, iFindFirstCompletelyVisibleItemPosition);
        }
    }

    public static final void onScrolled$1(ASListenerS21S0100000_32 aSListenerS21S0100000_32, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((FrequentCommentSectionProvider.FrequentChatController) aSListenerS21S0100000_32.l0).LJIIIIZZ();
    }

    public static final void onScrolled$3(ASListenerS21S0100000_32 aSListenerS21S0100000_32, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((C1590900rOP) aSListenerS21S0100000_32.l0).LIZIZ();
    }

    public static final void onScrolled$0(ASListenerS21S0100000_32 aSListenerS21S0100000_32, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (Math.abs(i) > 10) {
            ((MentionSectionController) aSListenerS21S0100000_32.l0).n = true;
        }
    }

    public static final void onScrolled$6(ASListenerS21S0100000_32 aSListenerS21S0100000_32, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i2 < -10) {
            ((PSSelectedMsgView) aSListenerS21S0100000_32.l0).e = true;
        }
    }

    public static final void onScrolled$5(ASListenerS21S0100000_32 aSListenerS21S0100000_32, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!recyclerView.canScrollVertically(1)) {
            ((MessageListScrollManager) aSListenerS21S0100000_32.l0).LJ(MessageListScrollManager.ScrollState.AutoScroll);
        }
        MessageListScrollManager messageListScrollManager = (MessageListScrollManager) aSListenerS21S0100000_32.l0;
        if (messageListScrollManager.LIZLLL == MessageListScrollManager.ScrollState.Focus) {
            messageListScrollManager.LIZ();
        }
    }

    public static final void onScrolled$2(ASListenerS21S0100000_32 aSListenerS21S0100000_32, RecyclerView recyclerView, int i, int i2) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 <= 0) {
            return;
        }
        RecyclerView recyclerView2 = ((LikeEggImagePickerDialog) aSListenerS21S0100000_32.l0).mImageRecyclerView;
        if (recyclerView2 != null) {
            layoutManager = recyclerView2.getLayoutManager();
        } else {
            layoutManager = null;
        }
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        if (linearLayoutManager.getItemCount() <= linearLayoutManager.findLastVisibleItemPosition() + 50) {
            LikeEggImagePickerDialog likeEggImagePickerDialog = (LikeEggImagePickerDialog) aSListenerS21S0100000_32.l0;
            if (!likeEggImagePickerDialog.isImageLoading) {
                likeEggImagePickerDialog.isImageLoading = true;
                ImagePickViewModel imagePickViewModel = likeEggImagePickerDialog.mViewModel;
                if (imagePickViewModel != null) {
                    ALogger.d("ImagePickViewModel", "start load more");
                    imagePickViewModel.Zk1(true);
                }
            }
        }
    }

    public static final void onScrolled$4(ASListenerS21S0100000_32 aSListenerS21S0100000_32, RecyclerView recyclerView, int i, int i2) {
        int iFindLastVisibleItemPosition;
        TextMessageWidget textMessageWidget;
        int i3;
        LiveMessageRecyclerView liveMessageRecyclerView;
        super.onScrolled(recyclerView, i, i2);
        TextMessageWidget textMessageWidget2 = (TextMessageWidget) aSListenerS21S0100000_32.l0;
        if (!textMessageWidget2.f6661O && textMessageWidget2.q.findFirstCompletelyVisibleItemPosition() > 0) {
            ((TextMessageWidget) aSListenerS21S0100000_32.l0).f6661O = true;
        }
        TextMessageWidget textMessageWidget3 = (TextMessageWidget) aSListenerS21S0100000_32.l0;
        if (textMessageWidget3.q != null && !textMessageWidget3.V0 && textMessageWidget3.f6661O && (liveMessageRecyclerView = textMessageWidget3.o) != null && !liveMessageRecyclerView.isComputingLayout()) {
            textMessageWidget3.V0 = true;
            try {
                textMessageWidget3.q.setStackFromEnd(true);
                textMessageWidget3.R = true;
                Object value = PublicScreenABHelper.LJIILJJIL.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                textMessageWidget3.S = ((Boolean) value).booleanValue();
                textMessageWidget3.v.LLJJIJIL();
                Object value2 = PublicScreenABHelper.LJIILIIL.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                if (((Boolean) value2).booleanValue()) {
                    if (textMessageWidget3.Q == null) {
                        C1364340lUz c1364340lUz = new C1364340lUz();
                        textMessageWidget3.Q = c1364340lUz;
                        c1364340lUz.setSupportsChangeAnimations(false);
                        textMessageWidget3.Q.setChangeDuration(0L);
                        textMessageWidget3.Q.setRemoveDuration(0L);
                        textMessageWidget3.Q.LIZIZ = C1592520rR1.LJ(C079C.LIZ(textMessageWidget3.dataCenter, false), textMessageWidget3.isScreenPortrait());
                        float fLJIJJLI = (textMessageWidget3.Jg().LJIILIIL * 1.0f) / C1621630sBy.LJIJJLI();
                        C1364340lUz c1364340lUz2 = textMessageWidget3.Q;
                        if (fLJIJJLI < 0.0f) {
                            c1364340lUz2.getClass();
                            ALogger.e("BaseScrollItemAnimator", "scroll speed has negative value!!!");
                        } else {
                            c1364340lUz2.LIZ = fLJIJJLI;
                        }
                        C1364340lUz c1364340lUz3 = textMessageWidget3.Q;
                        long j = textMessageWidget3.Jg().LJIILJJIL;
                        if (j < 0) {
                            c1364340lUz3.getClass();
                            ALogger.e("BaseScrollItemAnimator", "max duration has negative value!!!");
                        } else {
                            c1364340lUz3.LIZJ = j;
                        }
                    }
                    textMessageWidget3.o.setItemAnimator(textMessageWidget3.Q);
                    textMessageWidget3.o.setOnCustomVisibleChangedListener(new C1591220rOv(textMessageWidget3));
                    Object value3 = PublicScreenABHelper.LJIIZILJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    if (((Boolean) value3).booleanValue()) {
                        textMessageWidget3.o.setOnHeightChangeListener(new C1590940rOT(textMessageWidget3));
                    }
                }
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.w.tex52", "truitani3", "java/lang/IllegalStateException", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "RecyclerView stackFromEnd Exception");
            }
        }
        if (i2 < -10) {
            ((TextMessageWidget) aSListenerS21S0100000_32.l0).B = true;
        }
        if (recyclerView.canScrollVertically(1)) {
            TextMessageWidget textMessageWidget4 = (TextMessageWidget) aSListenerS21S0100000_32.l0;
            if (!textMessageWidget4.A && (iFindLastVisibleItemPosition = textMessageWidget4.q.findLastVisibleItemPosition()) > (i3 = (textMessageWidget = (TextMessageWidget) aSListenerS21S0100000_32.l0).x)) {
                textMessageWidget.vh(textMessageWidget.w - (iFindLastVisibleItemPosition - i3));
                ((TextMessageWidget) aSListenerS21S0100000_32.l0).x = iFindLastVisibleItemPosition;
                return;
            }
            return;
        }
        ((TextMessageWidget) aSListenerS21S0100000_32.l0).wh(TextMessageWidget.ListScrollState.NORMAL);
    }
}

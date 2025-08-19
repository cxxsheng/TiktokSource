package Y;

import X.C0BVJ;
import X.C0BXM;
import X.C0BY3;
import X.C275840Akl;
import X.C285810B2a;
import X.C291590BOg;
import X.C294740Ba9;
import X.C295060Baf;
import X.C295590BbW;
import android.view.View;
import android.widget.EditText;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.gallery2.opt.GalleryViewerV2;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarEmojiDialog;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.TalkRoomSearchFragment;
import com.bytedance.android.live.liveinteract.linkpanel.vm.VideoRoomAudiencePreApplyViewModel;
import com.bytedance.android.live.liveinteract.linkpanel.widget.GuestApplyContentWidget;
import com.bytedance.android.live.liveinteract.linkpanel.widget.LinkApplyListWidget;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog;
import com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel;
import com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceApplyListFragment;
import com.bytedance.android.live.livepkaudience.dialog.PkAudiencePreApplyDialog;
import com.bytedance.android.live.livepkaudience.dialog.PkGuestApplyDialog;
import com.bytedance.android.live.livepkaudience.dialog.PkTalkRoomSearchFragment;
import com.bytedance.android.live.livepkaudience.emoji.BaseAudienceInteractDynamicEmojiDialog;
import com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.linkvideo.ILinkVideoTeaLog;
import com.bytedance.android.livesdk.linkvideo.ui.LinkVideoIntroduceDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.gallery.GalleryRecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class ASListenerS2S0100000_6 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 2:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 13:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case 14:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$13(this, recyclerView, i);
                break;
            case 16:
                onScrollStateChanged$14(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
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
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS2S0100000_6(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$8(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((PkAudiencePreApplyDialog) aSListenerS2S0100000_6.l0).onScroll(recyclerView, i);
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$9(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((PkGuestApplyDialog) aSListenerS2S0100000_6.l0).onScroll(recyclerView, i);
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$0(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            return;
        }
        DigitAvatarEmojiDialog digitAvatarEmojiDialog = (DigitAvatarEmojiDialog) aSListenerS2S0100000_6.l0;
        digitAvatarEmojiDialog.updatePage(digitAvatarEmojiDialog.currentPosition);
    }

    public static final void onScrollStateChanged$11(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            return;
        }
        BaseAudienceInteractDynamicEmojiDialog baseAudienceInteractDynamicEmojiDialog = (BaseAudienceInteractDynamicEmojiDialog) aSListenerS2S0100000_6.l0;
        baseAudienceInteractDynamicEmojiDialog.updatePage(baseAudienceInteractDynamicEmojiDialog.mCurPosition);
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$12(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            return;
        }
        BaseInteractEmojiPanel baseInteractEmojiPanel = (BaseInteractEmojiPanel) aSListenerS2S0100000_6.l0;
        baseInteractEmojiPanel.updatePage(baseInteractEmojiPanel.currentPosition);
    }

    public static final void onScrollStateChanged$14(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            ((GalleryRecyclerView) aSListenerS2S0100000_6.l0).d = true;
        } else {
            if (i != 0) {
                return;
            }
            ((GalleryRecyclerView) aSListenerS2S0100000_6.l0).d = false;
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            return;
        }
        BaseDynamicEmojiDialog baseDynamicEmojiDialog = (BaseDynamicEmojiDialog) aSListenerS2S0100000_6.l0;
        baseDynamicEmojiDialog.updatePage(baseDynamicEmojiDialog.mCurPosition);
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$6(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            return;
        }
        InteractEmojiPanel interactEmojiPanel = (InteractEmojiPanel) aSListenerS2S0100000_6.l0;
        interactEmojiPanel.updatePage(interactEmojiPanel.currentPosition);
    }

    public static final void onScrollStateChanged$2(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        C294740Ba9 c294740Ba9;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        GuestApplyContentWidget guestApplyContentWidget = (GuestApplyContentWidget) aSListenerS2S0100000_6.l0;
        guestApplyContentWidget.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1 && (c294740Ba9 = guestApplyContentWidget.a) != null) {
                IRoom iRoom = guestApplyContentWidget.b;
                String str = c294740Ba9.b;
                if (str == null) {
                    str = "";
                }
                C294740Ba9.Zk1(c294740Ba9, false, iRoom, str, guestApplyContentWidget.q, false, 48);
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$3(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        LinkApplyListWidget linkApplyListWidget = (LinkApplyListWidget) aSListenerS2S0100000_6.l0;
        linkApplyListWidget.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1) {
                ((C0BY3) linkApplyListWidget.b).LJI("uiListScroll2End", linkApplyListWidget.B, false, false, linkApplyListWidget.A, 20L);
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$4(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C295060Baf c295060Baf = (C295060Baf) aSListenerS2S0100000_6.l0;
        c295060Baf.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1 && (videoRoomAudiencePreApplyViewModel = c295060Baf.a) != null) {
                videoRoomAudiencePreApplyViewModel.cl1(c295060Baf.b, false);
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$7(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        BasePkAudienceApplyListFragment basePkAudienceApplyListFragment = (BasePkAudienceApplyListFragment) aSListenerS2S0100000_6.l0;
        basePkAudienceApplyListFragment.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1) {
                ((C0BXM) basePkAudienceApplyListFragment.e).LJFF(basePkAudienceApplyListFragment.z, "uiListScroll2End", basePkAudienceApplyListFragment.y, 20L, false);
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$1(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        TalkRoomSearchFragment talkRoomSearchFragment = (TalkRoomSearchFragment) aSListenerS2S0100000_6.l0;
        talkRoomSearchFragment.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (talkRoomSearchFragment.s && linearLayoutManager.findLastVisibleItemPosition() >= linearLayoutManager.getItemCount() - 1) {
                C295590BbW c295590BbW = talkRoomSearchFragment.h;
                EditText editText = null;
                if (c295590BbW == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    c295590BbW = null;
                }
                long jLIZJ = LinkSecurityManager.LIZJ();
                EditText editText2 = talkRoomSearchFragment.k;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEt");
                } else {
                    editText = editText2;
                }
                c295590BbW.LJ(talkRoomSearchFragment.r, jLIZJ, editText.getText().toString());
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$10(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        PkTalkRoomSearchFragment pkTalkRoomSearchFragment = (PkTalkRoomSearchFragment) aSListenerS2S0100000_6.l0;
        pkTalkRoomSearchFragment.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (pkTalkRoomSearchFragment.p && linearLayoutManager.findLastVisibleItemPosition() >= linearLayoutManager.getItemCount() - 1) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                LinkSecurityManager.LIZJ();
                EditText editText = pkTalkRoomSearchFragment.h;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEt");
                    editText = null;
                }
                editText.getText().toString();
                throw null;
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$13(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i) {
        ILinkVideoTeaLog linkVideoTea;
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        RecyclerView recyclerView2 = ((LinkVideoIntroduceDialog) aSListenerS2S0100000_6.l0).mListRv;
        if (recyclerView2 != null && !recyclerView2.canScrollVertically(1) && i == 0 && !((LinkVideoIntroduceDialog) aSListenerS2S0100000_6.l0).isSlidBottom) {
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService != null && (linkVideoTea = iRoomModuleService.getLinkVideoTea()) != null) {
                if (LinkVideoIntroduceDialog.isShowOptLayout) {
                    str = "auto_play";
                } else {
                    str = "active_click";
                }
                linkVideoTea.showIntroduceShowBottom(str, ((LinkVideoIntroduceDialog) aSListenerS2S0100000_6.l0).mAnchorId);
            }
            ((LinkVideoIntroduceDialog) aSListenerS2S0100000_6.l0).isSlidBottom = true;
        }
    }

    public static final void onScrolled$1(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C0BVJ) aSListenerS2S0100000_6.l0).LIZ();
    }

    public static final void onScrolled$0(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C291590BOg titleIndicator = ((GalleryViewerV2) aSListenerS2S0100000_6.l0).getTitleIndicator();
        titleIndicator.getClass();
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = recyclerView.getChildAt(i3);
            if (childAt.getX() >= 0.0f) {
                Integer numValueOf = Integer.valueOf(recyclerView.getChildAdapterPosition(childAt));
                if (numValueOf != null) {
                    numValueOf.intValue();
                    if (childAt != null) {
                        if (childAt.getX() == 0.0f) {
                            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("yst_test");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(i);
                            sb.append(", ");
                            sb.append(i2);
                            eCLoggerTag.d(StringBuilderCache.release(sb));
                        }
                        titleIndicator.LIZIZ(childAt.getX(), numValueOf.intValue(), i);
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    public static final void onScrolled$2(ASListenerS2S0100000_6 aSListenerS2S0100000_6, RecyclerView recyclerView, int i, int i2) {
        C275840Akl c275840Akl;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (((C285810B2a) aSListenerS2S0100000_6.l0).b.findLastVisibleItemPosition() >= ((C285810B2a) aSListenerS2S0100000_6.l0).b.getItemCount() - 3 && (c275840Akl = ((C285810B2a) aSListenerS2S0100000_6.l0).c) != null && c275840Akl.o && !c275840Akl.p) {
            c275840Akl.a.setValue(Boolean.TRUE);
            ((C285810B2a) aSListenerS2S0100000_6.l0).c.p = true;
        }
    }
}

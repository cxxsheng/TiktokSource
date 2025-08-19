package com.bytedance.android.live.liveinteract.voicechat.dialog;

import X.AbstractC212649183o;
import X.C0C84;
import X.C0CHH;
import X.C1621630sBy;
import X.C1927107Zy;
import X.C306630BtK;
import X.C309360Bxj;
import X.C651620PaP;
import X.C651630PaQ;
import X.C668970Q5s;
import android.app.Dialog;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog;
import com.bytedance.android.live.liveinteract.plantform.model.ITeamFightJoinTeamInfo;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdk.widget.LiveStandardSheetDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.DraweeView;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class AudioTalkBeInvitedDialogV2 extends GuestTalkBeInvitedDialog {
    public static final C0C84 Companion = new Object() { // from class: X.0C84
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final AbstractC212649183o slideStateCallback = new AbstractC212649183o() { // from class: X.0C7z
        @Override // X.AbstractC212649183o
        public final void LIZ(View var1, float f) {
            Intrinsics.checkNotNullParameter(var1, "var1");
        }

        @Override // X.AbstractC212649183o
        public final void LIZIZ(View var1, int i) {
            Intrinsics.checkNotNullParameter(var1, "var1");
            if (i == 5) {
                this.LIZ.dismiss();
                this.LIZ.refuseInvite();
            }
        }
    };

    @Override // com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog
    public void handleAnim() {
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog
    public void setNameContent(String str) {
    }

    public final AbstractC212649183o getSlideStateCallback() {
        return this.slideStateCallback;
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog
    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @JvmStatic
    public static final GuestTalkBeInvitedDialog newInstance(IRoom room, ILinkMicMessageBridge linkMicMessage) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(linkMicMessage, "linkMicMessage");
        AudioTalkBeInvitedDialogV2 audioTalkBeInvitedDialogV2 = new AudioTalkBeInvitedDialogV2();
        audioTalkBeInvitedDialogV2.setRoom(room);
        audioTalkBeInvitedDialogV2.setLinkMicMessage(linkMicMessage);
        return audioTalkBeInvitedDialogV2;
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog
    public void handleDialogTitle(ILinkMicMessageBridge msg, boolean z) {
        String strLJJIII;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1b8);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1bb);
        }
        ((TextView) _$_findCachedViewById(R.id.ob2)).setText(strLJJIII);
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        IGameDataService iGameDataServiceLIZ;
        C0CHH gameOpenInfo;
        String str;
        String strLJJIIJ;
        C0CHH gameOpenInfo2;
        TextView textView;
        ITeamFightJoinTeamInfo joinTeamFightInfo;
        String ownerUserIdString;
        boolean z;
        String str2;
        int i;
        int i2;
        int i3;
        int i4;
        LiveBottomSheetDialog liveBottomSheetDialog;
        LiveStandardSheetDialog liveStandardSheetDialog;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        String ownerUserIdString2 = null;
        Integer numValueOf = null;
        if ((dialog instanceof LiveStandardSheetDialog) && (liveStandardSheetDialog = (LiveStandardSheetDialog) dialog) != null) {
            liveStandardSheetDialog.setStateCallback(this.slideStateCallback);
        }
        Dialog dialog2 = getDialog();
        if ((dialog2 instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialog2) != null) {
            liveBottomSheetDialog.setStateCallback(this.slideStateCallback);
        }
        DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kjq);
        if (draweeView != null) {
            draweeView.setVisibility(0);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(C1927107Zy.LIZ((String) C668970Q5s.W0.getValue(null, C668970Q5s.LIZ[333])));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0O3H
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str3, Object obj, Animatable animatable) {
                    if (animatable instanceof AnimatedDrawable2) {
                        AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                        final AnimationBackend animationBackend = animatedDrawable2.getAnimationBackend();
                        animatedDrawable2.setAnimationBackend(new AnimationBackendDelegate<AnimationBackend>(animationBackend) { // from class: X.0krh
                            @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
                            public final int getLoopCount() {
                                return UserPublishActiveness.INVALID_VALUE;
                            }
                        });
                    }
                }
            });
            draweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        ILinkMicMessageBridge linkMicMessage = getLinkMicMessage();
        if (linkMicMessage == null) {
            return;
        }
        TeamFightContext.j.getClass();
        if (C306630BtK.LJIIIIZZ() && linkMicMessage.getJoinTeamFightInfo() != null && (joinTeamFightInfo = linkMicMessage.getJoinTeamFightInfo()) != null && joinTeamFightInfo.getTeamId() > 0) {
            IRoom room = getRoom();
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            boolean z2 = !Intrinsics.areEqual(ownerUserIdString, linkMicMessage.getFromUserIdStr());
            ITeamFightJoinTeamInfo joinTeamFightInfo2 = linkMicMessage.getJoinTeamFightInfo();
            if (joinTeamFightInfo2 != null && ((int) joinTeamFightInfo2.getTeamId()) == 1) {
                z = true;
            } else {
                z = false;
            }
            ITeamFightJoinTeamInfo joinTeamFightInfo3 = linkMicMessage.getJoinTeamFightInfo();
            if (joinTeamFightInfo3 != null) {
                numValueOf = Integer.valueOf((int) joinTeamFightInfo3.getTeamId());
            }
            setInviteTeamId(numValueOf);
            if (z) {
                str2 = "#FE2C55";
            } else {
                str2 = "#27A4FF";
            }
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
            if (z2) {
                i = R.string.__res_0x7f11b0d4;
            } else {
                i = R.string.__res_0x7f11b0d7;
            }
            String strLJJIII = C1621630sBy.LJJIII(i);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) strLJJIII);
            if (z) {
                i2 = R.string.__res_0x7f11b0f8;
            } else {
                i2 = R.string.__res_0x7f11b0dc;
            }
            spannableStringBuilder.append((CharSequence) C1621630sBy.LJJIII(i2));
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            if (z2) {
                i3 = 6;
                i4 = 10;
            } else {
                i3 = 5;
                i4 = 9;
            }
            spannableStringBuilder.setSpan(foregroundColorSpan, i3, i4, 33);
            ((TextView) _$_findCachedViewById(R.id.ob2)).setText(spannableStringBuilder);
        } else {
            C651630PaQ.f.getClass();
            if (C651620PaP.LJ() && (iGameDataServiceLIZ = C309360Bxj.LIZ()) != null && (gameOpenInfo = iGameDataServiceLIZ.getGameOpenInfo()) != null && gameOpenInfo.LIZLLL) {
                IRoom room2 = getRoom();
                if (room2 != null) {
                    ownerUserIdString2 = room2.getOwnerUserIdString();
                }
                boolean z3 = !Intrinsics.areEqual(ownerUserIdString2, linkMicMessage.getFromUserIdStr());
                IGameDataService iGameDataServiceLIZ2 = C309360Bxj.LIZ();
                if (iGameDataServiceLIZ2 == null || (gameOpenInfo2 = iGameDataServiceLIZ2.getGameOpenInfo()) == null || (str = gameOpenInfo2.LIZJ) == null) {
                    str = "游戏";
                }
                if (z3) {
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a1b9, str);
                } else {
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a1bc, str);
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
                if (textView2 != null) {
                    textView2.setText(strLJJIIJ);
                }
            }
        }
        if (linkMicMessage.getInviteImage() != null) {
            _$_findCachedViewById(R.id.kj0).setVisibility(8);
            _$_findCachedViewById(R.id.i20).setVisibility(0);
            ImageUtil.LJFF((ImageView) _$_findCachedViewById(R.id.l7n), linkMicMessage.getInviteImage(), -1, -1, false, 0, ImageView.ScaleType.FIT_CENTER, null);
        }
        String invitePrompt = linkMicMessage.getInvitePrompt();
        if (invitePrompt != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(invitePrompt)) {
            ((TextView) _$_findCachedViewById(R.id.ob2)).setText(linkMicMessage.getInvitePrompt());
        }
        if (C668970Q5s.LJJJJJ().LIZ() && linkMicMessage.getInviteSubtitle() != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uwp)) != null) {
            textView.setVisibility(0);
            textView.setText(linkMicMessage.getInviteSubtitle());
        }
    }

    @Override // com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String invitePrompt;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (C668970Q5s.LJJJJJ().LIZ()) {
            ILinkMicMessageBridge linkMicMessage = getLinkMicMessage();
            if (linkMicMessage != null && (invitePrompt = linkMicMessage.getInvitePrompt()) != null && StringsKt__StringsKt.contains$default((CharSequence) invitePrompt, (CharSequence) "邀请你成为主咖", false, 2, (Object) null)) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39d3, viewGroup, false);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39d4, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39d3, viewGroup, false);
    }
}

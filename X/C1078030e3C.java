package X;

import Y.ACListenerS106S0300000_24;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS57S0100000_20;
import Y.ACListenerS61S0100000_24;
import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeAbTestManager;
import com.ss.android.ugc.aweme.notice.merge.CommentMergeInfoFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.socialnotice.impl.SocialNoticeServiceImpl;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.UserVerify;
import com.ss.android.ugc.aweme.views.MentionTextView;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e3C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078030e3C extends BaseAdapter<Comment> implements InterfaceC1078180e3R {
    public final FragmentActivity B;
    public final Fragment x;
    public AlertDialog y;
    public final int z = 1;
    public final InterfaceC1078110e3K A = SocialNoticeServiceImpl.LJJIJLIJ().LJJIJIIJI();

    public C1078030e3C(CommentMergeInfoFragment commentMergeInfoFragment) {
        FragmentActivity activity;
        this.x = commentMergeInfoFragment;
        if (commentMergeInfoFragment != null) {
            activity = commentMergeInfoFragment.getActivity();
        } else {
            activity = null;
        }
        this.B = activity;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof ViewOnLongClickListenerC1078020e3B) {
            ViewOnLongClickListenerC1078020e3B viewOnLongClickListenerC1078020e3B = (ViewOnLongClickListenerC1078020e3B) holder;
            viewOnLongClickListenerC1078020e3B.getClass();
            C556160Lkp.LIZ.LJI(viewOnLongClickListenerC1078020e3B.C);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1078060e3F) {
            C1078120e3L.LIZ(((C1078060e3F) holder).k, "show");
        } else {
            if (!(holder instanceof ViewOnLongClickListenerC1078020e3B)) {
                return;
            }
            ViewOnLongClickListenerC1078020e3B viewOnLongClickListenerC1078020e3B = (ViewOnLongClickListenerC1078020e3B) holder;
            C1078120e3L.LIZ(viewOnLongClickListenerC1078020e3B.k, "show");
            C556160Lkp.LIZ.LIZJ(viewOnLongClickListenerC1078020e3B.C);
        }
    }

    @Override // X.InterfaceC1078180e3R
    public final void Y2(int i) {
        Resources resources;
        String string;
        Resources resources2;
        String string2;
        AlertDialog alertDialog = this.y;
        if ((alertDialog != null && alertDialog.isShowing()) || this.mItems == null) {
            return;
        }
        AlertDialogHelper alertDialogHelper = new AlertDialogHelper(this.B);
        ArrayList arrayList = new ArrayList();
        if (i < 0 || i >= this.mItems.size()) {
            return;
        }
        Comment comment = (Comment) this.mItems.get(i);
        if (comment != null && Intrinsics.areEqual(comment.getItemNoticeDisable(), Boolean.TRUE)) {
            FragmentActivity fragmentActivity = this.B;
            if (fragmentActivity != null && (resources2 = fragmentActivity.getResources()) != null && (string2 = resources2.getString(R.string.__res_0x7f110fad)) != null) {
                arrayList.add(string2);
            }
        } else {
            FragmentActivity fragmentActivity2 = this.B;
            if (fragmentActivity2 != null && (resources = fragmentActivity2.getResources()) != null && (string = resources.getString(R.string.__res_0x7f1160e4)) != null) {
                arrayList.add(string);
            }
        }
        alertDialogHelper.setItems((CharSequence[]) arrayList.toArray(new CharSequence[0]), new ACListenerS106S0300000_24(comment, arrayList, this, 0));
        AlertDialog alertDialogCreate = alertDialogHelper.LIZ.create();
        this.y = alertDialogCreate;
        if (alertDialogCreate == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
    }

    public final void LLLLZLL(Comment comment, boolean z) {
        String awemeId;
        if (comment != null) {
            awemeId = comment.getAwemeId();
        } else {
            awemeId = null;
        }
        for (T t2 : this.mItems) {
            if (awemeId != null && Intrinsics.areEqual(awemeId, t2.getAwemeId())) {
                t2.setItemNoticeDisable(Boolean.valueOf(z));
            }
        }
        notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Bundle arguments;
        Bundle arguments2;
        if (viewGroup == null) {
            return null;
        }
        Fragment fragment = this.x;
        if (fragment != null && (arguments2 = fragment.getArguments()) != null && arguments2.getInt("comment_notice_type") == 30) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0504, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            ViewOnLongClickListenerC1078020e3B viewOnLongClickListenerC1078020e3B = new ViewOnLongClickListenerC1078020e3B(this.x, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            viewOnLongClickListenerC1078020e3B.y = this;
            return viewOnLongClickListenerC1078020e3B;
        }
        Fragment fragment2 = this.x;
        if (fragment2 != null && (arguments = fragment2.getArguments()) != null && arguments.getInt("comment_notice_type") == 33) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0502, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C1078050e3E(this.x, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0503, viewGroup, false);
        Fragment fragment3 = this.x;
        if (fragment3 == null) {
            return null;
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new C1078060e3F(fragment3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        User user;
        UrlModel avatarThumb;
        String customVerify;
        String enterpriseVerifyReason;
        Integer numValueOf;
        String weiboVerify;
        UserCertInfo accountCertInfoStruct;
        String strLIZIZ;
        String strLJIILJJIL;
        String strRelease;
        int i2;
        long createTime;
        String labelText;
        Aweme noticeCoverAweme;
        CharSequence text;
        CharSequence text2;
        User user2;
        UrlModel avatarThumb2;
        String customVerify2;
        String enterpriseVerifyReason2;
        Integer numValueOf2;
        String weiboVerify2;
        UserCertInfo accountCertInfoStruct2;
        String strLIZIZ2;
        String strLJIILJJIL2;
        int i3;
        long createTime2;
        String labelText2;
        Aweme noticeCoverAweme2;
        CharSequence text3;
        CharSequence text4;
        User user3;
        UrlModel avatarThumb3;
        String customVerify3;
        String enterpriseVerifyReason3;
        Integer numValueOf3;
        String weiboVerify3;
        boolean z2;
        int i4;
        String strLIZIZ3;
        boolean z3;
        String strLJIILJJIL3;
        int i5;
        long createTime3;
        String labelText3;
        Aweme noticeCoverAweme3;
        CharSequence text5;
        CharSequence text6;
        int i6;
        int i7;
        Drawable drawableJ2;
        Bundle arguments;
        Fragment fragment = this.x;
        boolean zAreEqual = false;
        if (fragment != null && (arguments = fragment.getArguments()) != null && arguments.getInt("comment_notice_type") == 30) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z && (viewHolder instanceof ViewOnLongClickListenerC1078020e3B)) {
            ViewOnLongClickListenerC1078020e3B viewOnLongClickListenerC1078020e3B = (ViewOnLongClickListenerC1078020e3B) viewHolder;
            Comment comment = (Comment) this.mItems.get(i);
            viewOnLongClickListenerC1078020e3B.k = comment;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewOnLongClickListenerC1078020e3B.itemView, new ACListenerS18S0200000_4(viewOnLongClickListenerC1078020e3B, comment, 282));
            RemoteImageView remoteImageView = viewOnLongClickListenerC1078020e3B.j;
            if (remoteImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView, new ACListenerS18S0200000_4(viewOnLongClickListenerC1078020e3B, comment, 283));
            }
            C1078040e3D c1078040e3D = viewOnLongClickListenerC1078020e3B.D;
            DmtTextView dmtTextView = viewOnLongClickListenerC1078020e3B.d;
            c1078040e3D.getClass();
            C1078040e3D.LIZJ(dmtTextView);
            if (comment != null) {
                user3 = comment.getUser();
            } else {
                user3 = null;
            }
            if (user3 != null) {
                avatarThumb3 = user3.getAvatarThumb();
                customVerify3 = user3.getCustomVerify();
                enterpriseVerifyReason3 = user3.getEnterpriseVerifyReason();
                numValueOf3 = Integer.valueOf(user3.getVerificationType());
                weiboVerify3 = user3.getWeiboVerify();
            } else {
                avatarThumb3 = null;
                customVerify3 = null;
                enterpriseVerifyReason3 = null;
                numValueOf3 = null;
                weiboVerify3 = null;
            }
            UserVerify userVerify = new UserVerify(avatarThumb3, customVerify3, enterpriseVerifyReason3, numValueOf3, weiboVerify3, null);
            AvatarImageWithVerify avatarImageWithVerify = viewOnLongClickListenerC1078020e3B.b;
            if (avatarImageWithVerify != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageWithVerify, new ACListenerS6S0300000_4(comment, viewOnLongClickListenerC1078020e3B, user3, 69));
            }
            ImageView imageView = viewOnLongClickListenerC1078020e3B.p;
            if (imageView != null) {
                Comment comment2 = viewOnLongClickListenerC1078020e3B.k;
                if (comment2 != null && comment2.getUserBuried()) {
                    Context context = viewOnLongClickListenerC1078020e3B.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    drawableJ2 = viewOnLongClickListenerC1078020e3B.j2(R.drawable.__res_0x7f082d0a, context);
                } else {
                    Context context2 = viewOnLongClickListenerC1078020e3B.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    drawableJ2 = viewOnLongClickListenerC1078020e3B.j2(R.drawable.__res_0x7f082d10, context2);
                }
                imageView.setImageDrawable(drawableJ2);
            }
            DmtTextView dmtTextView2 = viewOnLongClickListenerC1078020e3B.q;
            if (dmtTextView2 != null) {
                dmtTextView2.setText(R.string.__res_0x7f110b09);
            }
            DmtTextView dmtTextView3 = viewOnLongClickListenerC1078020e3B.q;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewOnLongClickListenerC1078020e3B.itemView.getContext(), R.color.__res_0x7f060198));
            }
            LinearLayout linearLayout = viewOnLongClickListenerC1078020e3B.r;
            if (linearLayout != null) {
                C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(linearLayout);
                c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(12.0d));
                c1317904z0LIZ.LIZ(R.color.__res_0x7f06001d);
                c1317904z0LIZ.LIZJ();
            }
            Comment comment3 = viewOnLongClickListenerC1078020e3B.k;
            if (comment3 != null && comment3.getUserBuried()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                MentionTextView mentionTextView = viewOnLongClickListenerC1078020e3B.n;
                if (mentionTextView != null) {
                    mentionTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mentionTextView.getResources(), R.color.__res_0x7f060187));
                    mentionTextView.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f080822, 0, 0, 0);
                    mentionTextView.setVisibility(0);
                }
                MentionTextView mentionTextView2 = viewOnLongClickListenerC1078020e3B.e;
                if (mentionTextView2 != null) {
                    mentionTextView2.setVisibility(8);
                }
            } else {
                MentionTextView mentionTextView3 = viewOnLongClickListenerC1078020e3B.e;
                if (mentionTextView3 != null) {
                    mentionTextView3.setVisibility(0);
                }
                MentionTextView mentionTextView4 = viewOnLongClickListenerC1078020e3B.n;
                if (mentionTextView4 != null) {
                    mentionTextView4.setVisibility(8);
                }
            }
            ImageView imageView2 = viewOnLongClickListenerC1078020e3B.s;
            if (imageView2 != null) {
                Context context3 = viewOnLongClickListenerC1078020e3B.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                imageView2.setImageDrawable(viewOnLongClickListenerC1078020e3B.j2(R.drawable.__res_0x7f082e13, context3));
            }
            DmtTextView dmtTextView4 = viewOnLongClickListenerC1078020e3B.f2922t;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(R.string.__res_0x7f110b0b);
            }
            DmtTextView dmtTextView5 = viewOnLongClickListenerC1078020e3B.f2922t;
            if (dmtTextView5 != null) {
                dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewOnLongClickListenerC1078020e3B.itemView.getContext(), R.color.__res_0x7f060198));
            }
            LinearLayout linearLayout2 = viewOnLongClickListenerC1078020e3B.u;
            if (linearLayout2 != null) {
                C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(linearLayout2);
                c1317904z0LIZ2.LIZJ.setCornerRadius(UnitUtils.dp2px(12.0d));
                c1317904z0LIZ2.LIZ(R.color.__res_0x7f06001d);
                c1317904z0LIZ2.LIZJ();
            }
            if (user3 != null && user3.isBlock) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            viewOnLongClickListenerC1078020e3B.B = i4;
            ImageView imageView3 = viewOnLongClickListenerC1078020e3B.v;
            if (imageView3 != null) {
                Context context4 = viewOnLongClickListenerC1078020e3B.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                if (viewOnLongClickListenerC1078020e3B.B == 1) {
                    i7 = R.drawable.__res_0x7f082f92;
                } else {
                    i7 = R.drawable.__res_0x7f082f94;
                }
                imageView3.setImageDrawable(viewOnLongClickListenerC1078020e3B.j2(i7, context4));
            }
            DmtTextView dmtTextView6 = viewOnLongClickListenerC1078020e3B.w;
            if (dmtTextView6 != null) {
                if (viewOnLongClickListenerC1078020e3B.B == 1) {
                    i6 = R.string.__res_0x7f110b04;
                } else {
                    i6 = R.string.__res_0x7f110b03;
                }
                dmtTextView6.setText(i6);
            }
            DmtTextView dmtTextView7 = viewOnLongClickListenerC1078020e3B.w;
            if (dmtTextView7 != null) {
                dmtTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewOnLongClickListenerC1078020e3B.itemView.getContext(), R.color.__res_0x7f060198));
            }
            LinearLayout linearLayout3 = viewOnLongClickListenerC1078020e3B.x;
            if (linearLayout3 != null) {
                C1317904z0 c1317904z0LIZ3 = C1317804yz.LIZ(linearLayout3);
                c1317904z0LIZ3.LIZJ.setCornerRadius(UnitUtils.dp2px(12.0d));
                c1317904z0LIZ3.LIZ(R.color.__res_0x7f06001d);
                c1317904z0LIZ3.LIZJ();
            }
            LinearLayout linearLayout4 = viewOnLongClickListenerC1078020e3B.r;
            if (linearLayout4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, new ACListenerS61S0100000_24(viewOnLongClickListenerC1078020e3B, 119));
            }
            LinearLayout linearLayout5 = viewOnLongClickListenerC1078020e3B.u;
            if (linearLayout5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout5, new ACListenerS61S0100000_24(viewOnLongClickListenerC1078020e3B, 118));
            }
            LinearLayout linearLayout6 = viewOnLongClickListenerC1078020e3B.x;
            if (linearLayout6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout6, new ACListenerS57S0100000_20(viewOnLongClickListenerC1078020e3B, 134));
            }
            MentionTextView mentionTextView5 = viewOnLongClickListenerC1078020e3B.n;
            if (mentionTextView5 != null) {
                mentionTextView5.setText(R.string.__res_0x7f110b15);
            }
            AvatarImageWithVerify avatarImageWithVerify2 = viewOnLongClickListenerC1078020e3B.b;
            if (avatarImageWithVerify2 != null) {
                avatarImageWithVerify2.setUserData(userVerify);
            }
            AvatarImageWithVerify avatarImageWithVerify3 = viewOnLongClickListenerC1078020e3B.b;
            if (avatarImageWithVerify3 != null) {
                avatarImageWithVerify3.setUserContentDescription(user3);
            }
            if (user3 == null || (strLIZIZ3 = UserNameUtils.LIZIZ(user3, "")) == null) {
                strLIZIZ3 = "";
            }
            DmtTextView dmtTextView8 = viewOnLongClickListenerC1078020e3B.d;
            if (dmtTextView8 != null) {
                dmtTextView8.setText(strLIZIZ3);
            }
            DmtTextView dmtTextView9 = viewOnLongClickListenerC1078020e3B.d;
            if (dmtTextView9 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView9, new ACListenerS6S0300000_4(comment, viewOnLongClickListenerC1078020e3B, user3, 70));
            }
            if (comment != null && comment.getStatus() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            viewOnLongClickListenerC1078020e3B.z = z3;
            if (comment != null) {
                zAreEqual = Intrinsics.areEqual(comment.getItemNoticeDisable(), Boolean.TRUE);
            }
            viewOnLongClickListenerC1078020e3B.A = zAreEqual;
            if (viewOnLongClickListenerC1078020e3B.z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(' ');
                sb.append(viewOnLongClickListenerC1078020e3B.itemView.getResources().getString(R.string.__res_0x7f1163ae));
                sb.append(' ');
                strLJIILJJIL3 = StringBuilderCache.release(sb);
            } else if (comment != null) {
                String text7 = comment.getText();
                if (text7 == null) {
                    text7 = "";
                }
                strLJIILJJIL3 = C1042140d7J.LJIILJJIL(comment, text7);
            } else {
                strLJIILJJIL3 = null;
            }
            C1078040e3D c1078040e3D2 = viewOnLongClickListenerC1078020e3B.D;
            if (strLJIILJJIL3 != null) {
                str = strLJIILJJIL3;
            }
            MentionTextView mentionTextView6 = viewOnLongClickListenerC1078020e3B.e;
            boolean z4 = viewOnLongClickListenerC1078020e3B.z;
            Boolean bool = Boolean.FALSE;
            String strLJ = c1078040e3D2.LJ(new C1078070e3G(viewOnLongClickListenerC1078020e3B, str, "", mentionTextView6, comment, z4, bool, R.color.__res_0x7f060198));
            C1078040e3D c1078040e3D3 = viewOnLongClickListenerC1078020e3B.D;
            String string = viewOnLongClickListenerC1078020e3B.itemView.getContext().getString(R.string.__res_0x7f110b1c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Context context5 = viewOnLongClickListenerC1078020e3B.itemView.getContext();
            if (comment != null) {
                createTime3 = comment.getCreateTime();
                i5 = 1000;
            } else {
                i5 = 1000;
                createTime3 = 0;
            }
            String strLIZ = C207520162h.LIZ(i5 * createTime3, context5);
            Intrinsics.checkNotNullExpressionValue(strLIZ, "formatCommentCreateTimeDesc(...)");
            String strLJ2 = c1078040e3D3.LJ(new C1078070e3G(viewOnLongClickListenerC1078020e3B, string, strLIZ, viewOnLongClickListenerC1078020e3B.f2921m, comment, false, Boolean.valueOf(viewOnLongClickListenerC1078020e3B.A), R.color.__res_0x7f060187));
            if (!viewOnLongClickListenerC1078020e3B.z) {
                MentionTextView mentionTextView7 = viewOnLongClickListenerC1078020e3B.e;
                if (mentionTextView7 != null) {
                    mentionTextView7.setSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewOnLongClickListenerC1078020e3B.itemView.getContext(), R.color.TextSecondary));
                }
                MentionTextView mentionTextView8 = viewOnLongClickListenerC1078020e3B.e;
                if (mentionTextView8 != null) {
                    mentionTextView8.setSpanStyle(1);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mTvComment mTvComment ");
                MentionTextView mentionTextView9 = viewOnLongClickListenerC1078020e3B.e;
                if (mentionTextView9 != null) {
                    text5 = mentionTextView9.getText();
                } else {
                    text5 = null;
                }
                sb2.append((Object) text5);
                StringBuilderCache.release(sb2);
                MentionTextView mentionTextView10 = viewOnLongClickListenerC1078020e3B.e;
                if (mentionTextView10 != null) {
                    mentionTextView10.LJJIFFI(viewOnLongClickListenerC1078020e3B.i2(strLJ, comment, bool), new C861070XjS(NoticeAbTestManager.LIZ.isChallengeToHashTag()));
                }
                MentionTextView mentionTextView11 = viewOnLongClickListenerC1078020e3B.f2921m;
                if (mentionTextView11 != null) {
                    mentionTextView11.LJJIFFI(viewOnLongClickListenerC1078020e3B.i2(strLJ2, comment, Boolean.TRUE), new C861070XjS(NoticeAbTestManager.LIZ.isChallengeToHashTag()));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("mTvComment mTvComment after ");
                MentionTextView mentionTextView12 = viewOnLongClickListenerC1078020e3B.e;
                if (mentionTextView12 != null) {
                    text6 = mentionTextView12.getText();
                } else {
                    text6 = null;
                }
                sb3.append((Object) text6);
                StringBuilderCache.release(sb3);
                if (((ArrayList) viewOnLongClickListenerC1078020e3B.i2(strLJ, comment, bool)).isEmpty()) {
                    MentionTextView mentionTextView13 = viewOnLongClickListenerC1078020e3B.e;
                    if (mentionTextView13 != null) {
                        mentionTextView13.setImportantForAccessibility(2);
                    }
                } else {
                    MentionTextView mentionTextView14 = viewOnLongClickListenerC1078020e3B.e;
                    if (mentionTextView14 != null) {
                        mentionTextView14.setImportantForAccessibility(1);
                    }
                }
            }
            MentionTextView mentionTextView15 = viewOnLongClickListenerC1078020e3B.e;
            if (mentionTextView15 != null) {
                mentionTextView15.setMovementMethod(LinkMovementMethod.getInstance());
            }
            EmojiViewHelper.checkEmoji(viewOnLongClickListenerC1078020e3B.e);
            C1078040e3D c1078040e3D4 = viewOnLongClickListenerC1078020e3B.D;
            if (comment != null) {
                labelText3 = comment.getLabelText();
            } else {
                labelText3 = null;
            }
            DmtTextView dmtTextView10 = viewOnLongClickListenerC1078020e3B.h;
            c1078040e3D4.getClass();
            C1078040e3D.LIZIZ(dmtTextView10, labelText3);
            C1078040e3D c1078040e3D5 = viewOnLongClickListenerC1078020e3B.D;
            Comment comment4 = viewOnLongClickListenerC1078020e3B.k;
            if (comment4 != null) {
                noticeCoverAweme3 = comment4.getNoticeCoverAweme();
            } else {
                noticeCoverAweme3 = null;
            }
            RemoteImageView remoteImageView2 = viewOnLongClickListenerC1078020e3B.j;
            c1078040e3D5.getClass();
            C1078040e3D.LIZ(noticeCoverAweme3, remoteImageView2);
            viewOnLongClickListenerC1078020e3B.F.LIZ(viewOnLongClickListenerC1078020e3B.i);
            viewOnLongClickListenerC1078020e3B.F.LIZ(viewOnLongClickListenerC1078020e3B.j);
            return;
        }
        if (viewHolder instanceof C1078060e3F) {
            C1078060e3F c1078060e3F = (C1078060e3F) viewHolder;
            Comment comment5 = (Comment) this.mItems.get(i);
            c1078060e3F.k = comment5;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1078060e3F.itemView, new ACListenerS18S0200000_4(c1078060e3F, comment5, 280));
            RemoteImageView remoteImageView3 = c1078060e3F.i;
            if (remoteImageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView3, new ACListenerS18S0200000_4(c1078060e3F, comment5, 281));
            }
            C1078040e3D c1078040e3D6 = c1078060e3F.o;
            DmtTextView dmtTextView11 = c1078060e3F.d;
            c1078040e3D6.getClass();
            C1078040e3D.LIZJ(dmtTextView11);
            if (comment5 != null) {
                user2 = comment5.getUser();
            } else {
                user2 = null;
            }
            if (user2 != null) {
                avatarThumb2 = user2.getAvatarThumb();
                customVerify2 = user2.getCustomVerify();
                enterpriseVerifyReason2 = user2.getEnterpriseVerifyReason();
                numValueOf2 = Integer.valueOf(user2.getVerificationType());
                weiboVerify2 = user2.getWeiboVerify();
                accountCertInfoStruct2 = user2.getAccountCertInfoStruct();
            } else {
                avatarThumb2 = null;
                customVerify2 = null;
                enterpriseVerifyReason2 = null;
                numValueOf2 = null;
                weiboVerify2 = null;
                accountCertInfoStruct2 = null;
            }
            UserVerify userVerify2 = new UserVerify(avatarThumb2, customVerify2, enterpriseVerifyReason2, numValueOf2, weiboVerify2, accountCertInfoStruct2);
            AvatarImageWithVerify avatarImageWithVerify4 = c1078060e3F.b;
            if (avatarImageWithVerify4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageWithVerify4, new ACListenerS6S0300000_4(comment5, c1078060e3F, user2, 67));
            }
            AvatarImageWithVerify avatarImageWithVerify5 = c1078060e3F.b;
            if (avatarImageWithVerify5 != null) {
                avatarImageWithVerify5.setUserData(userVerify2);
            }
            AvatarImageWithVerify avatarImageWithVerify6 = c1078060e3F.b;
            if (avatarImageWithVerify6 != null) {
                avatarImageWithVerify6.setUserContentDescription(user2);
            }
            if (user2 == null || (strLIZIZ2 = UserNameUtils.LIZIZ(user2, "")) == null) {
                strLIZIZ2 = "";
            }
            DmtTextView dmtTextView12 = c1078060e3F.d;
            if (dmtTextView12 != null) {
                dmtTextView12.setText(strLIZIZ2);
            }
            DmtTextView dmtTextView13 = c1078060e3F.d;
            if (dmtTextView13 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView13, new ACListenerS6S0300000_4(comment5, c1078060e3F, user2, 68));
            }
            if (comment5 != null) {
                if (comment5.getStatus() == 0) {
                    zAreEqual = true;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(' ');
                    sb4.append(c1078060e3F.itemView.getResources().getString(R.string.__res_0x7f1163ae));
                    sb4.append(' ');
                    strLJIILJJIL2 = StringBuilderCache.release(sb4);
                } else {
                    String text8 = comment5.getText();
                    if (text8 == null) {
                        text8 = "";
                    }
                    strLJIILJJIL2 = C1042140d7J.LJIILJJIL(comment5, text8);
                }
            } else {
                strLJIILJJIL2 = null;
            }
            C1078040e3D c1078040e3D7 = c1078060e3F.o;
            if (strLJIILJJIL2 != null) {
                str = strLJIILJJIL2;
            }
            Context context6 = c1078060e3F.itemView.getContext();
            if (comment5 != null) {
                createTime2 = comment5.getCreateTime();
                i3 = 1000;
            } else {
                i3 = 1000;
                createTime2 = 0;
            }
            String strLIZ2 = C207520162h.LIZ(i3 * createTime2, context6);
            Intrinsics.checkNotNullExpressionValue(strLIZ2, "formatCommentCreateTimeDesc(...)");
            String strLJ3 = c1078040e3D7.LJ(new C1078070e3G(c1078060e3F, str, strLIZ2, c1078060e3F.e, comment5, zAreEqual, Boolean.FALSE, R.color.__res_0x7f060198));
            if (!zAreEqual) {
                MentionTextView mentionTextView16 = c1078060e3F.e;
                if (mentionTextView16 != null) {
                    mentionTextView16.setSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1078060e3F.itemView.getContext(), R.color.TextSecondary));
                }
                MentionTextView mentionTextView17 = c1078060e3F.e;
                if (mentionTextView17 != null) {
                    mentionTextView17.setSpanStyle(1);
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("mTvComment mTvComment ");
                MentionTextView mentionTextView18 = c1078060e3F.e;
                if (mentionTextView18 != null) {
                    text3 = mentionTextView18.getText();
                } else {
                    text3 = null;
                }
                sb5.append((Object) text3);
                StringBuilderCache.release(sb5);
                MentionTextView mentionTextView19 = c1078060e3F.e;
                if (mentionTextView19 != null) {
                    mentionTextView19.LJJIFFI(c1078060e3F.h2(comment5, strLJ3), new C861070XjS(NoticeAbTestManager.LIZ.isChallengeToHashTag()));
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("mTvComment mTvComment after ");
                MentionTextView mentionTextView20 = c1078060e3F.e;
                if (mentionTextView20 != null) {
                    text4 = mentionTextView20.getText();
                } else {
                    text4 = null;
                }
                sb6.append((Object) text4);
                StringBuilderCache.release(sb6);
                if (((ArrayList) c1078060e3F.h2(comment5, strLJ3)).isEmpty()) {
                    MentionTextView mentionTextView21 = c1078060e3F.e;
                    if (mentionTextView21 != null) {
                        mentionTextView21.setImportantForAccessibility(2);
                    }
                } else {
                    MentionTextView mentionTextView22 = c1078060e3F.e;
                    if (mentionTextView22 != null) {
                        mentionTextView22.setImportantForAccessibility(1);
                    }
                }
            }
            MentionTextView mentionTextView23 = c1078060e3F.e;
            if (mentionTextView23 != null) {
                mentionTextView23.setMovementMethod(LinkMovementMethod.getInstance());
            }
            EmojiViewHelper.checkEmoji(c1078060e3F.e);
            C1078040e3D c1078040e3D8 = c1078060e3F.o;
            if (comment5 != null) {
                labelText2 = comment5.getLabelText();
            } else {
                labelText2 = null;
            }
            DmtTextView dmtTextView14 = c1078060e3F.h;
            c1078040e3D8.getClass();
            C1078040e3D.LIZIZ(dmtTextView14, labelText2);
            C1078040e3D c1078040e3D9 = c1078060e3F.o;
            Comment comment6 = c1078060e3F.k;
            if (comment6 != null) {
                noticeCoverAweme2 = comment6.getNoticeCoverAweme();
            } else {
                noticeCoverAweme2 = null;
            }
            RemoteImageView remoteImageView4 = c1078060e3F.i;
            c1078040e3D9.getClass();
            C1078040e3D.LIZ(noticeCoverAweme2, remoteImageView4);
            ((InterfaceC1078110e3K) c1078060e3F.f2924m.getValue()).LIZ(c1078060e3F.j);
            ((InterfaceC1078110e3K) c1078060e3F.f2924m.getValue()).LIZ(c1078060e3F.i);
            return;
        }
        if (!(viewHolder instanceof C1078050e3E)) {
            return;
        }
        C1078050e3E c1078050e3E = (C1078050e3E) viewHolder;
        Comment comment7 = (Comment) this.mItems.get(i);
        c1078050e3E.k = comment7;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1078050e3E.itemView, new ACListenerS18S0200000_4(c1078050e3E, comment7, 278));
        RemoteImageView remoteImageView5 = c1078050e3E.j;
        if (remoteImageView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageView5, new ACListenerS18S0200000_4(c1078050e3E, comment7, 279));
        }
        C1078040e3D c1078040e3D10 = c1078050e3E.n;
        DmtTextView dmtTextView15 = c1078050e3E.d;
        c1078040e3D10.getClass();
        C1078040e3D.LIZJ(dmtTextView15);
        if (comment7 != null) {
            user = comment7.getUser();
        } else {
            user = null;
        }
        if (user != null) {
            avatarThumb = user.getAvatarThumb();
            customVerify = user.getCustomVerify();
            enterpriseVerifyReason = user.getEnterpriseVerifyReason();
            numValueOf = Integer.valueOf(user.getVerificationType());
            weiboVerify = user.getWeiboVerify();
            accountCertInfoStruct = user.getAccountCertInfoStruct();
        } else {
            avatarThumb = null;
            customVerify = null;
            enterpriseVerifyReason = null;
            numValueOf = null;
            weiboVerify = null;
            accountCertInfoStruct = null;
        }
        UserVerify userVerify3 = new UserVerify(avatarThumb, customVerify, enterpriseVerifyReason, numValueOf, weiboVerify, accountCertInfoStruct);
        AvatarImageWithVerify avatarImageWithVerify7 = c1078050e3E.b;
        if (avatarImageWithVerify7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageWithVerify7, new ACListenerS6S0300000_4(comment7, c1078050e3E, user, 65));
        }
        AvatarImageWithVerify avatarImageWithVerify8 = c1078050e3E.b;
        if (avatarImageWithVerify8 != null) {
            avatarImageWithVerify8.setUserData(userVerify3);
        }
        AvatarImageWithVerify avatarImageWithVerify9 = c1078050e3E.b;
        if (avatarImageWithVerify9 != null) {
            avatarImageWithVerify9.setUserContentDescription(user);
        }
        if (user == null || (strLIZIZ = UserNameUtils.LIZIZ(user, "")) == null) {
            strLIZIZ = "";
        }
        DmtTextView dmtTextView16 = c1078050e3E.d;
        if (dmtTextView16 != null) {
            dmtTextView16.setText(strLIZIZ);
        }
        DmtTextView dmtTextView17 = c1078050e3E.d;
        if (dmtTextView17 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView17, new ACListenerS6S0300000_4(comment7, c1078050e3E, user, 66));
        }
        if (comment7 != null && comment7.getStatus() == 0) {
            zAreEqual = true;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(' ');
            sb7.append(c1078050e3E.itemView.getResources().getString(R.string.__res_0x7f1163ae));
            sb7.append(' ');
            strRelease = StringBuilderCache.release(sb7);
        } else {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(c1078050e3E.itemView.getContext().getString(R.string.__res_0x7f1163ac));
            sb8.append(' ');
            if (comment7 != null) {
                String text9 = comment7.getText();
                if (text9 == null) {
                    text9 = "";
                }
                strLJIILJJIL = C1042140d7J.LJIILJJIL(comment7, text9);
            } else {
                strLJIILJJIL = null;
            }
            sb8.append(strLJIILJJIL);
            strRelease = StringBuilderCache.release(sb8);
        }
        C1078040e3D c1078040e3D11 = c1078050e3E.n;
        if (strRelease != null) {
            str = strRelease;
        }
        Context context7 = c1078050e3E.itemView.getContext();
        if (comment7 != null) {
            createTime = comment7.getCreateTime();
            i2 = 1000;
        } else {
            i2 = 1000;
            createTime = 0;
        }
        String strLIZ3 = C207520162h.LIZ(i2 * createTime, context7);
        Intrinsics.checkNotNullExpressionValue(strLIZ3, "formatCommentCreateTimeDesc(...)");
        String strLJ4 = c1078040e3D11.LJ(new C1078070e3G(c1078050e3E, str, strLIZ3, c1078050e3E.e, comment7, zAreEqual, Boolean.FALSE, R.color.__res_0x7f060198));
        if (!zAreEqual) {
            MentionTextView mentionTextView24 = c1078050e3E.e;
            if (mentionTextView24 != null) {
                mentionTextView24.setSpanColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1078050e3E.itemView.getContext(), R.color.TextSecondary));
            }
            MentionTextView mentionTextView25 = c1078050e3E.e;
            if (mentionTextView25 != null) {
                mentionTextView25.setSpanStyle(1);
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("mTvComment mTvComment ");
            MentionTextView mentionTextView26 = c1078050e3E.e;
            if (mentionTextView26 != null) {
                text = mentionTextView26.getText();
            } else {
                text = null;
            }
            sb9.append((Object) text);
            StringBuilderCache.release(sb9);
            MentionTextView mentionTextView27 = c1078050e3E.e;
            if (mentionTextView27 != null) {
                mentionTextView27.LJJIFFI(c1078050e3E.h2(comment7, strLJ4), new C861070XjS(NoticeAbTestManager.LIZ.isChallengeToHashTag()));
            }
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("mTvComment mTvComment after ");
            MentionTextView mentionTextView28 = c1078050e3E.e;
            if (mentionTextView28 != null) {
                text2 = mentionTextView28.getText();
            } else {
                text2 = null;
            }
            sb10.append((Object) text2);
            StringBuilderCache.release(sb10);
            if (((ArrayList) c1078050e3E.h2(comment7, strLJ4)).isEmpty()) {
                MentionTextView mentionTextView29 = c1078050e3E.e;
                if (mentionTextView29 != null) {
                    mentionTextView29.setImportantForAccessibility(2);
                }
            } else {
                MentionTextView mentionTextView30 = c1078050e3E.e;
                if (mentionTextView30 != null) {
                    mentionTextView30.setImportantForAccessibility(1);
                }
            }
        }
        MentionTextView mentionTextView31 = c1078050e3E.e;
        if (mentionTextView31 != null) {
            mentionTextView31.setMovementMethod(LinkMovementMethod.getInstance());
        }
        EmojiViewHelper.checkEmoji(c1078050e3E.e);
        C1078040e3D c1078040e3D12 = c1078050e3E.n;
        if (comment7 != null) {
            labelText = comment7.getLabelText();
        } else {
            labelText = null;
        }
        DmtTextView dmtTextView18 = c1078050e3E.h;
        c1078040e3D12.getClass();
        C1078040e3D.LIZIZ(dmtTextView18, labelText);
        C1078040e3D c1078040e3D13 = c1078050e3E.n;
        Comment comment8 = c1078050e3E.k;
        if (comment8 != null) {
            noticeCoverAweme = comment8.getNoticeCoverAweme();
        } else {
            noticeCoverAweme = null;
        }
        RemoteImageView remoteImageView6 = c1078050e3E.j;
        c1078040e3D13.getClass();
        C1078040e3D.LIZ(noticeCoverAweme, remoteImageView6);
    }

    public final void LLLLZIL(Comment comment, final boolean z, final int i, final InterfaceC1078140e3N interfaceC1078140e3N) {
        String awemeId;
        FragmentActivity fragmentActivity;
        FragmentActivity fragmentActivity2;
        if (comment == null && (fragmentActivity2 = this.B) != null) {
            DuxToast.showText(fragmentActivity2, R.string.__res_0x7f110af3);
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(this.B) && (fragmentActivity = this.B) != null) {
            DuxToast.showText(fragmentActivity, R.string.network_unavailable);
            return;
        }
        if (comment != null) {
            awemeId = comment.getAwemeId();
        } else {
            awemeId = null;
        }
        Single.fromObservable(this.A.LJFF(i, new C2122008Cx(awemeId, Boolean.valueOf(z)))).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C20461814vF>(z, i) { // from class: X.0e3M
            public final /* synthetic */ boolean b;

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LIZ(e);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C20461814vF c20461814vF) {
                boolean zBooleanValue;
                C20461814vF response = c20461814vF;
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.LJFF() != null) {
                    InterfaceC1078140e3N interfaceC1078140e3N2 = this.a;
                    Boolean boolLJFF = response.LJFF();
                    if (boolLJFF != null) {
                        zBooleanValue = boolLJFF.booleanValue();
                    } else {
                        zBooleanValue = this.b;
                    }
                    interfaceC1078140e3N2.success(zBooleanValue);
                }
            }
        });
    }
}

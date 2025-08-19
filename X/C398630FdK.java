package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.AIIMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.SingleChatAIMember;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.exview.ImAvatarImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FdK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C398630FdK extends AbstractC396590Fa2<IMContact> {
    public final AbstractC375870Ehi r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final DmtTextView f1561t;
    public final AppCompatImageView u;
    public final RemoteImageView v;
    public final SessionInfo w;

    /* JADX WARN: Illegal instructions before constructor call */
    public C398630FdK(ViewGroup parent, AbstractC375870Ehi abstractC375870Ehi) throws Throwable {
        Drawable drawableMutate;
        LayerDrawable layerDrawable;
        Object objMutate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d190f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
        this.r = abstractC375870Ehi;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.w = (SessionInfo) InjectionViewModelKt.LIZIZ(context, "sessionInfo");
        View view = this.c;
        if (view != null) {
            view.setBackground(null);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j9m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.s = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j9d);
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (TiktokSkinHelper.isNightMode()) {
            dmtTextView2.setTextColor(-1711276033);
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        this.f1561t = dmtTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nlg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.u = appCompatImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nt3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.v = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        String str = C1720520ulT.LIZ;
        if (dmtTextView != null && C1720520ulT.LIZJ) {
            Drawable background = dmtTextView.getBackground();
            if (background != null) {
                drawableMutate = background.mutate();
            } else {
                drawableMutate = null;
            }
            if ((drawableMutate instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) drawableMutate) != null && layerDrawable.getNumberOfLayers() > 0) {
                Drawable drawable = layerDrawable.getDrawable(0);
                if (drawable != null) {
                    objMutate = drawable.mutate();
                } else {
                    objMutate = null;
                }
                GradientDrawable gradientDrawable = objMutate instanceof GradientDrawable ? (GradientDrawable) objMutate : null;
                Context context2 = dmtTextView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                if (gradientDrawable != null) {
                    gradientDrawable.setStroke((int) UIUtils.dip2Px(context2, 3.0f), C1720520ulT.LIZLLL);
                }
            }
        }
        C1720520ulT.LIZLLL(0, dmtTextView);
        C1720520ulT.LIZJ(appCompatImageView);
        C1720520ulT.LIZJ(this.g);
        C1720520ulT.LIZJ(this.k);
    }

    @Override // X.AbstractC396590Fa2
    /* renamed from: o2, reason: merged with bridge method [inline-methods] */
    public void h2(IMContact item, IMContact iMContact, int i) throws NumberFormatException {
        ImAvatarImageView imAvatarImageView;
        String conversationId;
        Boolean boolValueOf;
        String conversationId2;
        String strLIZLLL;
        boolean z;
        int i2;
        long jLongValue;
        int i3;
        ImAvatarImageView imAvatarImageView2;
        List<IMContact> listPl1;
        ImAvatarImageView imAvatarImageView3;
        Conversation conversationXl1;
        boolean z2;
        ImAvatarImageView imAvatarImageView4;
        Conversation conversationXl12;
        String uid;
        Member member;
        AbstractC375870Ehi abstractC375870Ehi;
        Conversation conversationXl13;
        Intrinsics.checkNotNullParameter(item, "item");
        int i4 = 8;
        this.j.setVisibility(8);
        this.i.setVisibility(8);
        AvatarImageView avatarImageView = this.e;
        Conversation conversationXl14 = null;
        if (avatarImageView instanceof ImAvatarImageView) {
            imAvatarImageView = (ImAvatarImageView) avatarImageView;
        } else {
            imAvatarImageView = null;
        }
        if (imAvatarImageView != null) {
            imAvatarImageView.LJIIL(7.0f, 3.0f, false);
        }
        ImFrescoHelper.LIZ(this.e, item.getDisplayAvatar(), "NewAtMemberViewHolderHorizontal");
        SessionInfo sessionInfo = this.w;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        SessionInfo sessionInfo2 = this.w;
        if (sessionInfo2 != null) {
            boolValueOf = Boolean.valueOf(sessionInfo2.getFromHalfScreen());
        } else {
            boolValueOf = null;
        }
        if (C1722330uoO.LIZ(boolValueOf, conversationId)) {
            this.h.setTextColor(-1);
        } else {
            TextView textView = this.h;
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.TextPrimary));
        }
        TextView textView2 = this.h;
        AbstractC375870Ehi abstractC375870Ehi2 = this.r;
        if (abstractC375870Ehi2 != null && (conversationXl13 = abstractC375870Ehi2.xl1()) != null) {
            conversationId2 = conversationXl13.getConversationId();
        } else {
            conversationId2 = null;
        }
        String str = "";
        if (!(item instanceof SingleChatAIMember) ? (strLIZLLL = C1729700v0H.LIZLLL(item, "member.name.at", item.getDisplayName(), conversationId2)) == null : (strLIZLLL = item.getDisplayName()) == null) {
            strLIZLLL = "";
        }
        textView2.setText(strLIZLLL);
        C1435805cv.LIZIZ(this.e, this.h.getText().toString());
        if (item instanceof IMMember) {
            if (iMContact != null && !(iMContact instanceof IMMember)) {
                return;
            }
            IMMember iMMember = (IMMember) item;
            AbstractC375870Ehi abstractC375870Ehi3 = this.r;
            if (abstractC375870Ehi3 != null) {
                conversationXl14 = abstractC375870Ehi3.xl1();
            }
            if (ConversationExtKt.LJJJJIZL(conversationXl14) < 200 || (member = iMMember.getMember()) == null || member.getRole() != GroupRole.OWNER.getValue() || ((abstractC375870Ehi = this.r) != null && abstractC375870Ehi.u)) {
                z = false;
            } else {
                z = true;
            }
            DmtTextView dmtTextView = this.s;
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            dmtTextView.setVisibility(i2);
            long j = 0;
            if (z) {
                this.u.setVisibility(8);
            } else {
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                String secUid = item.getSecUid();
                if (secUid != null) {
                    str = secUid;
                }
                Long lLJIIJ = UserActiveStatusManager.LJIIJ(str);
                if (lLJIIJ != null) {
                    jLongValue = lLJIIJ.longValue();
                } else {
                    jLongValue = 0;
                }
                boolean zBooleanValue = ((Boolean) UserActiveStatusManager.LJJII(jLongValue).getFirst()).booleanValue();
                AppCompatImageView appCompatImageView = this.u;
                if (zBooleanValue) {
                    AvatarImageView avatarImageView2 = this.e;
                    if ((avatarImageView2 instanceof ImAvatarImageView) && (imAvatarImageView2 = (ImAvatarImageView) avatarImageView2) != null) {
                        imAvatarImageView2.LJIIL(7.0f, 3.0f, true);
                    }
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                appCompatImageView.setVisibility(i3);
            }
            if (item instanceof AIIMMember) {
                if (SettingsManager.getInstance().getIntValue("im_ai_double_state_check_opt", 1) == 1) {
                    AbstractC375870Ehi abstractC375870Ehi4 = this.r;
                    if (abstractC375870Ehi4 != null && (conversationXl12 = abstractC375870Ehi4.xl1()) != null) {
                        IMUser imUser = ((IMMember) item).getImUser();
                        if (imUser != null && (uid = imUser.getUid()) != null) {
                            j = Long.parseLong(uid);
                        }
                        List<ChatBot> chatBots = conversationXl12.getChatBots();
                        if (chatBots != null) {
                            for (ChatBot chatBot : chatBots) {
                                Long uid2 = chatBot.getUid();
                                if (uid2 != null && uid2.longValue() == j && Intrinsics.areEqual(chatBot.getEnable(), Boolean.FALSE) && chatBot.isAiDouble()) {
                                    z2 = true;
                                    break;
                                }
                                Long uid3 = chatBot.getUid();
                                if (uid3 != null && uid3.longValue() == j && chatBot.getEnable() == null) {
                                    break;
                                }
                            }
                        }
                    }
                    z2 = false;
                } else {
                    AbstractC375870Ehi abstractC375870Ehi5 = this.r;
                    if (abstractC375870Ehi5 != null && (conversationXl1 = abstractC375870Ehi5.xl1()) != null && !ConversationExtKt.LJIILL(conversationXl1)) {
                        z2 = true;
                        break;
                    }
                    z2 = false;
                }
                if (C1748700vUv.LJIILIIL(((IMMember) item).getImUser()) && z2) {
                    this.f1561t.setVisibility(0);
                    this.v.setVisibility(8);
                } else {
                    AvatarImageView avatarImageView3 = this.e;
                    if ((avatarImageView3 instanceof ImAvatarImageView) && (imAvatarImageView4 = (ImAvatarImageView) avatarImageView3) != null) {
                        imAvatarImageView4.LJIIL(7.0f, 3.0f, true);
                    }
                    this.f1561t.setVisibility(8);
                    this.v.setVisibility(0);
                    C562980Lvp.LIZ(this.itemView.getContext(), this.v);
                }
            } else {
                this.f1561t.setVisibility(8);
                this.v.setVisibility(8);
            }
            l2();
            AbstractC375870Ehi abstractC375870Ehi6 = this.r;
            if (abstractC375870Ehi6 != null && (listPl1 = abstractC375870Ehi6.pl1()) != null) {
                ImageView imageView = this.k;
                if (imageView != null) {
                    imageView.setSelected(true);
                }
                boolean zContains = listPl1.contains(item);
                if (zContains) {
                    this.s.setVisibility(8);
                    this.f1561t.setVisibility(8);
                    this.e.setAlpha(0.5f);
                } else {
                    this.e.setAlpha(1.0f);
                }
                ImageView imageView2 = this.k;
                if (imageView2 == null) {
                    return;
                }
                if (zContains) {
                    AvatarImageView avatarImageView4 = this.e;
                    if ((avatarImageView4 instanceof ImAvatarImageView) && (imAvatarImageView3 = (ImAvatarImageView) avatarImageView4) != null) {
                        imAvatarImageView3.LJIIL(7.0f, 3.0f, true);
                    }
                    i4 = 0;
                }
                imageView2.setVisibility(i4);
                return;
            }
            ImageView imageView3 = this.k;
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(8);
        }
    }
}

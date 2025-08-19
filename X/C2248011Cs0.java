package X;

import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DirectInviteContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cs0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248011Cs0 extends BasicViewHolder<C576900MdB> {
    public TextView M4;
    public TextView N4;
    public TextView O4;
    public TextView P4;
    public TextView Q4;
    public RemoteImageView R4;
    public C20465414vp S4;
    public boolean T4;
    public final int U4;
    public final int V4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        FragmentActivity fragmentActivity;
        super.s3();
        this.M4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3oh_res_0x7f0ac0a4);
        this.N4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3oi_res_0x7f0ac0a5);
        this.O4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3oe_res_0x7f0ac0a1);
        this.P4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3of_res_0x7f0ac0a2);
        this.Q4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3no_res_0x7f0ac083);
        this.R4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.li_);
        Activity activity = ViewUtils.getActivity(this.M4);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            this.S4 = C20465514vq.LIZ(fragmentActivity);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2248011Cs0(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.U4 = 10;
        this.V4 = 20;
    }

    public static boolean p4(DirectInviteContent directInviteContent) {
        if (directInviteContent != null) {
            if (directInviteContent.getStatus() == 1 || directInviteContent.getStatus() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.v2 instanceof C576890MdA) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(this.u2).LJIIJ);
            }
            TextView textView = this.M4;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
            }
            TextView textView2 = this.N4;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView2.getContext(), R.color.TextPrimary));
            }
            TextView textView3 = this.O4;
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView3.getContext(), R.color.__res_0x7f060198));
            }
            TextView textView4 = this.P4;
            if (textView4 != null) {
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView4.getContext(), R.color.__res_0x7f060198));
                return;
            }
            return;
        }
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        ContentViewContainer contentViewContainer2 = this.x;
        if (contentViewContainer2 != null) {
            contentViewContainer2.LIZIZ(c0mysLIZ.LJIIJ);
        }
        TextView textView5 = this.M4;
        if (textView5 != null) {
            textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView5.getContext(), c0mysLIZ.LJIIJJI));
        }
        TextView textView6 = this.N4;
        if (textView6 != null) {
            textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView6.getContext(), c0mysLIZ.LJIIJJI));
        }
        TextView textView7 = this.O4;
        if (textView7 != null) {
            textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView7.getContext(), c0mysLIZ.LJIIL));
        }
        TextView textView8 = this.P4;
        if (textView8 == null) {
            return;
        }
        textView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView8.getContext(), c0mysLIZ.LJIIL));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0uIX
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final void o4(View view, DirectInviteContent directInviteContent) {
        String ldiSchema;
        DefaultFlavorService.LIZIZ().LJIILJJIL();
        if (directInviteContent != null) {
            ldiSchema = directInviteContent.getLdiSchema();
        } else {
            ldiSchema = null;
        }
        if (!TextUtils.isEmpty(ldiSchema) && directInviteContent != null) {
            if (directInviteContent.getStatus() == 1 || directInviteContent.getStatus() == 0) {
                if (directInviteContent.getType() != 7805) {
                    C1726060uuP.LIZJ(directInviteContent.getLdiSchema(), "direct_invite", "smart_router");
                }
                r4(this.V4, directInviteContent);
                q4(true, directInviteContent);
            }
        }
    }

    public final void q4(boolean z, DirectInviteContent content) {
        FragmentActivity fragmentActivity;
        long jLJ;
        long jLIZLLL;
        int i;
        Intrinsics.checkNotNullParameter(content, "content");
        Activity activity = ViewUtils.getActivity(this.M4);
        String uuid = null;
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            if (this.u2) {
                jLJ = C568800MCl.LIZLLL();
                jLIZLLL = C1754620veT.LJ(Z2().getConversationId());
            } else {
                jLJ = C1754620veT.LJ(Z2().getConversationId());
                jLIZLLL = C568800MCl.LIZLLL();
            }
            C20465414vp c20465414vpLIZ = C20465514vq.LIZ(fragmentActivity);
            String conversationId = Z2().getConversationId();
            Message messageZ2 = Z2();
            if (messageZ2 != null) {
                uuid = messageZ2.getUuid();
            }
            String itemId = content.getItemId();
            Integer numValueOf = Integer.valueOf(content.getStatus());
            Long lValueOf = Long.valueOf(jLJ);
            Long lValueOf2 = Long.valueOf(Z2().getCreatedAt());
            Long lValueOf3 = Long.valueOf(jLIZLLL);
            if (Z2().getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                i = 1;
            } else {
                i = 0;
            }
            c20465414vpLIZ.Yk1(numValueOf, Integer.valueOf(i), 11, lValueOf, lValueOf2, lValueOf3, conversationId, uuid, itemId, z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r4(int r9, com.ss.android.ugc.aweme.im.sdk.chat.model.DirectInviteContent r10) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2248011Cs0.r4(int, com.ss.android.ugc.aweme.im.sdk.chat.model.DirectInviteContent):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) throws Resources.NotFoundException {
        String ldiBtnText;
        String string;
        Long linkSeconds;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        DirectInviteContent directInviteContent = (DirectInviteContent) item.LIZIZ;
        if (directInviteContent != null) {
            TextView textView = this.M4;
            if (textView != null) {
                textView.setText(directInviteContent.getLdiTitlePart1());
            }
            TextView textView2 = this.N4;
            if (textView2 != null) {
                textView2.setText(directInviteContent.getLdiTitlePart2());
            }
            TextView textView3 = this.O4;
            if (textView3 != null) {
                textView3.setText(directInviteContent.getLdiSubTitlePart1());
            }
            TextView textView4 = this.P4;
            if (textView4 != null) {
                textView4.setText(directInviteContent.getLdiSubTitlePart2());
            }
            if (directInviteContent.getType() != 7805 && directInviteContent.getType() != 7802) {
                C555440Ljf c555440Ljf = new C555440Ljf(this.R4);
                String ldiImgUrl = directInviteContent.getLdiImgUrl();
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = ldiImgUrl;
                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                c555440Ljf.LIZ("cause_DirectInviteViewHolder2");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            } else {
                FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(this.R4);
                frescoLoadParams2.LJ = R.drawable.im_cover_familiar_ktv;
                frescoLoadParams2.setCallerId("cause_DirectInviteViewHolder1");
                ImFrescoHelper.loadFresco(frescoLoadParams2);
            }
            if (this.v2 instanceof C576890MdA) {
                FrescoLoadParams frescoLoadParams3 = new FrescoLoadParams(this.R4);
                frescoLoadParams3.LJ = R.drawable.im_cover_familiar_ktv;
                frescoLoadParams3.setCallerId("cause_DirectInviteViewHolder3");
                ImFrescoHelper.loadFresco(frescoLoadParams3);
            }
            q4(false, directInviteContent);
        }
        if (this.v2 instanceof C576890MdA) {
            TextView textView5 = this.M4;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
            TextView textView6 = this.N4;
            if (textView6 != null) {
                if (this.u2) {
                    string3 = ViewUtils.getActivity(this.M4).getString(R.string.__res_0x7f114378);
                } else {
                    string3 = ViewUtils.getActivity(this.M4).getString(R.string.__res_0x7f114354);
                }
                textView6.setText(string3);
            }
            TextView textView7 = this.O4;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            TextView textView8 = this.P4;
            if (textView8 != null) {
                textView8.setText(ViewUtils.getActivity(this.M4).getString(R.string.__res_0x7f114ade));
            }
            if (directInviteContent != null) {
                TextView textView9 = this.N4;
                if (textView9 != null) {
                    textView9.setSingleLine(false);
                }
                TextView textView10 = this.N4;
                if (textView10 != null) {
                    textView10.setMaxLines(2);
                }
                Long linkDays = directInviteContent.getLinkDays();
                long jLongValue = 0;
                if ((linkDays == null || linkDays.longValue() != 0) && ((linkSeconds = directInviteContent.getLinkSeconds()) == null || linkSeconds.longValue() != 0)) {
                    this.T4 = true;
                    TextView textView11 = this.N4;
                    if (textView11 != null) {
                        Long linkSeconds2 = directInviteContent.getLinkSeconds();
                        if (linkSeconds2 != null && linkSeconds2.longValue() >= 60) {
                            Activity activity = ViewUtils.getActivity(this.M4);
                            Object[] objArr = new Object[2];
                            objArr[0] = directInviteContent.getLinkDays();
                            Long linkSeconds3 = directInviteContent.getLinkSeconds();
                            if (linkSeconds3 != null) {
                                jLongValue = linkSeconds3.longValue();
                            }
                            objArr[1] = Long.valueOf(jLongValue / 60);
                            string2 = activity.getString(R.string.__res_0x7f114ae0, objArr);
                        } else {
                            string2 = ViewUtils.getActivity(this.M4).getString(R.string.__res_0x7f114ae1, directInviteContent.getLinkDays(), directInviteContent.getLinkSeconds());
                        }
                        textView11.setText(string2);
                    }
                }
            } else {
                return;
            }
        } else if (directInviteContent == null) {
            return;
        }
        TextView textView12 = this.Q4;
        if (textView12 != null) {
            textView12.setEnabled(p4(directInviteContent));
            if (textView12.isEnabled()) {
                textView12.setBackgroundResource(R.drawable.im_shape_red_corner_2dp);
                textView12.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView12.getContext().getResources(), R.color.white));
                textView12.setText(directInviteContent.getLdiBtnText());
            } else {
                textView12.setBackgroundResource(R.drawable.im_shape_gray_corner_2dp);
                textView12.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView12.getContext().getResources(), R.color.TextReverse3));
                if (!TextUtils.isEmpty(directInviteContent.getLdiBtnTextDisable())) {
                    ldiBtnText = directInviteContent.getLdiBtnTextDisable();
                } else {
                    ldiBtnText = directInviteContent.getLdiBtnText();
                }
                textView12.setText(ldiBtnText);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView12, new ACListenerS16S0200000_2(this, directInviteContent, 640));
            PlatformAbility.LIZIZ.getFeedLiveShare().LJIIIZ(this.Q4);
            if (textView12.isEnabled()) {
                TextView textView13 = this.O4;
                if (textView13 != null) {
                    textView13.setText(textView13.getResources().getString(R.string.__res_0x7f1149cf));
                    textView13.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView13.getResources(), R.color.__res_0x7f060180));
                }
                TextView textView14 = this.P4;
                if (textView14 != null) {
                    textView14.setText("");
                }
            } else {
                TextView textView15 = this.O4;
                if (textView15 != null) {
                    textView15.setText(textView15.getResources().getString(R.string.__res_0x7f114a52));
                    textView15.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView15.getResources(), R.color.__res_0x7f060198));
                }
                TextView textView16 = this.P4;
                if (textView16 != null) {
                    textView16.setText("");
                }
            }
            if (this.v2 instanceof C576890MdA) {
                if (textView12.isEnabled()) {
                    TextView textView17 = this.P4;
                    if (textView17 != null) {
                        if (this.u2) {
                            string = textView12.getResources().getString(R.string.__res_0x7f114377);
                        } else {
                            string = textView12.getResources().getString(R.string.__res_0x7f114353);
                        }
                        textView17.setText(string);
                    }
                } else {
                    TextView textView18 = this.P4;
                    if (textView18 != null) {
                        textView18.setText(textView12.getResources().getString(R.string.__res_0x7f114ade));
                    }
                }
            }
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS16S0200000_2(this, directInviteContent, 641));
        }
        r4(this.U4, directInviteContent);
        String queryParameter = Uri.parse(directInviteContent.getLdiSchema()).getQueryParameter("from_user_type");
        new C1854550yFe();
        C1854550yFe.LJIIIZ("chat", "live_cover", directInviteContent.getItemId(), directInviteContent.getOwnerId(), String.valueOf(Z2().getSender()), null, null, null, queryParameter);
        this.V1.LJIIL(this.x);
    }
}

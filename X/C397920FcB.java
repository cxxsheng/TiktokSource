package X;

import Y.ACListenerS21S0200000_8;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0FcB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397920FcB extends AbstractC396590Fa2<IMContact> {
    public final Lazy r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f1558t;

    public final C391030FEs o2() {
        return (C391030FEs) this.r.getValue();
    }

    public final DmtTextView p2() {
        return (DmtTextView) this.f1558t.getValue();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C397920FcB(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a0c, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
        Object context = parent.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(C391030FEs.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8((LifecycleOwner) context, orCreateKotlinClass, orCreateKotlinClass, 20));
        this.s = this.itemView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07067c);
        this.f1558t = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 299));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        if (((java.util.ArrayList) r1).contains(((com.ss.android.ugc.aweme.im.service.model.IMConversation) r5).getConversationId()) == true) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q2(com.bytedance.ies.dmt.ui.widget.DmtTextView r4, com.ss.android.ugc.aweme.im.service.model.IMContact r5) {
        /*
            r3 = this;
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.service.model.IMUser
            r2 = 1
            if (r0 == 0) goto L35
            X.0FEs r0 = r3.o2()
            if (r0 == 0) goto L35
            java.util.List<java.lang.String> r1 = r0.v
            if (r1 == 0) goto L35
            java.lang.String r0 = r5.getSecUid()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 != r2) goto L35
        L19:
            java.lang.String r0 = com.ss.android.ugc.aweme.im.service.experiment.IMReduceRecommendGlobalTextExp.LIZ()
            r4.setText(r0)
            android.content.Context r1 = r4.getContext()
            r0 = 2131099796(0x7f060094, float:1.7811955E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r4.setTextColor(r0)
            r0 = 2131246768(0x7f083eb0, float:1.811005E38)
            r4.setBackgroundResource(r0)
            return
        L35:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.im.service.model.IMConversation
            if (r0 == 0) goto L52
            X.0FEs r0 = r3.o2()
            if (r0 == 0) goto L52
            java.util.List<java.lang.String> r1 = r0.v
            if (r1 == 0) goto L52
            com.ss.android.ugc.aweme.im.service.model.IMConversation r5 = (com.ss.android.ugc.aweme.im.service.model.IMConversation) r5
            java.lang.String r0 = r5.getConversationId()
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto L52
            goto L19
        L52:
            android.view.View r0 = r3.itemView
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131839043(0x7f114843, float:1.9311326E38)
            java.lang.String r0 = r1.getString(r0)
            r4.setText(r0)
            android.content.Context r1 = r4.getContext()
            r0 = 2131103883(0x7f06108b, float:1.7820245E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r4.setTextColor(r0)
            r0 = 2131246767(0x7f083eaf, float:1.8110048E38)
            r4.setBackgroundResource(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C397920FcB.q2(com.bytedance.ies.dmt.ui.widget.DmtTextView, com.ss.android.ugc.aweme.im.service.model.IMContact):void");
    }

    @Override // X.AbstractC396590Fa2
    public final void h2(int i, Object obj, Object obj2) {
        List<String> urlList;
        int conversationMemberCount;
        String signature;
        UrlModel urlModelLIZIZ;
        IMContact item = (IMContact) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        AvatarImageView avatarImageView = this.e;
        Intrinsics.checkNotNullExpressionValue(avatarImageView, "<get-mAvatarIv>(...)");
        C1749930vWu.LJII(avatarImageView, item);
        CharSequence charSequenceLIZIZ = "";
        String signature2 = null;
        if (item instanceof IMUser) {
            IMUser iMUser = (IMUser) item;
            String strLJIILIIL = C1729700v0H.LJIILIIL(iMUser);
            TextView textView = this.h;
            if (strLJIILIIL.length() != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(C0MS0.LIZIZ(strLJIILIIL));
                TextPaint paint = this.h.getPaint();
                Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                charSequenceLIZIZ = C21594819Wl.LIZIZ(spannableStringBuilder, paint, this.s, this.h.getMaxLines(), 0, 0);
            }
            textView.setText(charSequenceLIZIZ);
            if (iMUser.getDisplayAvatar() == null) {
                this.e.setActualImageResource(R.drawable.im_ic_img_signin_defaultavatar);
                urlModelLIZIZ = null;
            } else {
                urlModelLIZIZ = C0FXC.LIZIZ(iMUser);
            }
            ImFrescoHelper.LIZ(this.e, urlModelLIZIZ, "ReduceRecommendSelectViewHolder");
        } else if (item instanceof IMConversation) {
            IMConversation iMConversation = (IMConversation) item;
            String displayName = iMConversation.getDisplayName();
            if (displayName != null && displayName.length() != 0) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
                if (conversationLJII != null) {
                    conversationMemberCount = conversationLJII.getMemberCount();
                } else {
                    conversationMemberCount = iMConversation.getConversationMemberCount();
                }
                String string = this.h.getContext().getString(R.string.__res_0x7f11414d, Integer.valueOf(conversationMemberCount));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(displayName);
                sb.append(string);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(StringBuilderCache.release(sb));
                spannableStringBuilder2.setSpan(new ClickableSpan() { // from class: X.0FcC
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                    }
                }, displayName.length(), spannableStringBuilder2.length(), 34);
                int iMeasureText = (int) (this.h.getPaint().measureText(string) + 0.5f);
                int i2 = this.s;
                if (this.h.getMaxLines() == 1) {
                    i2 = this.s - 3;
                }
                TextPaint paint2 = this.h.getPaint();
                Intrinsics.checkNotNullExpressionValue(paint2, "getPaint(...)");
                SpannableStringBuilder spannableStringBuilderLIZIZ = C21594819Wl.LIZIZ(spannableStringBuilder2, paint2, i2, this.h.getMaxLines(), string.length(), iMeasureText);
                this.h.setBreakStrategy(0);
                this.h.setText(spannableStringBuilderLIZIZ.toString());
            } else {
                this.h.setText("");
            }
            UrlModel displayAvatar = iMConversation.getDisplayAvatar();
            if (displayAvatar != null && (urlList = displayAvatar.getUrlList()) != null && !urlList.isEmpty()) {
                ImFrescoHelper.LIZ(this.e, displayAvatar, "ReduceRecommendSelectViewHolder1");
            } else {
                C555440Ljf c555440Ljf = new C555440Ljf(this.e);
                c555440Ljf.LIZ.LJ = R.drawable.im_ic_xplan_group_chat_default;
                c555440Ljf.LIZ("cause_ReduceRecommendSelectViewHolder");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            }
        }
        k2();
        IMUser iMUserLIZJ = C397360FbH.LIZJ(item, "ReduceRecommendSelectViewHolder-bind");
        if (iMUserLIZJ != null) {
            signature = iMUserLIZJ.getSignature();
        } else {
            signature = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(signature)) {
            DmtTextView dmtTextView = this.i;
            if (dmtTextView != null) {
                if (iMUserLIZJ != null) {
                    signature2 = iMUserLIZJ.getSignature();
                }
                dmtTextView.setText(signature2);
            }
            DmtTextView dmtTextView2 = this.i;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
        } else {
            DmtTextView dmtTextView3 = this.i;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(8);
            }
        }
        DmtTextView dmtTextViewP2 = p2();
        if (dmtTextViewP2 != null) {
            q2(dmtTextViewP2, item);
        }
        DmtTextView dmtTextViewP22 = p2();
        if (dmtTextViewP22 != null) {
            dmtTextViewP22.setEnabled(true);
        }
        DmtTextView dmtTextViewP23 = p2();
        if (dmtTextViewP23 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewP23, new ACListenerS21S0200000_8(this, item, 33));
        }
    }
}

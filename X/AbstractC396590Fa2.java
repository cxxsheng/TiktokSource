package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS62S0201000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fa2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC396590Fa2<ITEM> extends RecyclerView.ViewHolder {
    public final boolean a;
    public Function3<? super Integer, ? super Integer, ? super View, Unit> b;
    public final View c;
    public final FrameLayout d;
    public final AvatarImageView e;
    public final LinearLayout f;
    public final ImageView g;
    public final TextView h;
    public final DmtTextView i;
    public final DmtTextView j;
    public final ImageView k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f1552m;
    public InterfaceC1861020yQ5 n;
    public final int o;
    public final int p;
    public ITEM q;

    public abstract void h2(int i, Object obj, Object obj2);

    public final void k2() {
        ImageView imageView = this.k;
        if (imageView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(this.p);
        marginLayoutParams.leftMargin = this.p;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, marginLayoutParams);
    }

    public final void m2() {
        ImageView imageView = this.k;
        if (imageView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(this.o);
        marginLayoutParams.leftMargin = this.o;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, marginLayoutParams);
    }

    public final void l2() {
        String string;
        ImageView imageView = this.k;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (imageView.isEnabled() && marginLayoutParams.leftMargin == this.o) {
                String string2 = this.h.getText().toString();
                DmtTextView dmtTextView = this.i;
                if (dmtTextView != null && dmtTextView.getVisibility() == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(string2);
                    sb.append((Object) this.i.getText());
                    string2 = StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(string2);
                if (imageView.isSelected()) {
                    string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114930);
                } else {
                    string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11455e);
                }
                sb2.append(string);
                this.c.setContentDescription(StringBuilderCache.release(sb2));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC396590Fa2(View view, boolean z) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bd5);
        this.e = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar_iv);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0b__res_0x7f0aabbe);
        this.g = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3_8_res_0x7f0ac488);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.si5);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.f0w);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lqb);
        this.k = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dh3);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ntz);
        this.f1552m = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dfx);
        this.o = (int) UIUtils.dip2Px(this.itemView.getContext(), 16.0f);
        this.p = (int) UIUtils.dip2Px(this.itemView.getContext(), -24.0f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2895));
        }
    }

    public final void i2(IMContact iMContact, String location) {
        String conversationId;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(location, "location");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getHostEnv().LJIIZILJ().getClass();
        if (!C1858640yMF.LJIILL) {
            return;
        }
        DmtTextView dmtTextView = this.f1552m;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.n;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(8);
        }
        if (iMContact instanceof IMUser) {
            conversationId = C1754620veT.LIZJ(((IMUser) iMContact).getUid());
        } else if (!(iMContact instanceof IMConversation)) {
            return;
        } else {
            conversationId = ((IMConversation) iMContact).getConversationId();
        }
        if (conversationId != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.y_m)) != null) {
            if (this.n == null) {
                this.n = C20553215Nv.LIZIZ.LJIILLIIL();
            }
            StreakUIConfigParams.Companion.getClass();
            C1849310y7C c1849310y7C = new C1849310y7C();
            c1849310y7C.LIZ.setIconWidth(14);
            c1849310y7C.LIZ.setIconHeight(18);
            c1849310y7C.LIZ.setIcon2TextMargin(2);
            c1849310y7C.LIZ.setTextSizeSp(14);
            if (this.a) {
                c1849310y7C.LIZ.setRecoverTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.__res_0x7f060097));
                c1849310y7C.LIZ.setGrayTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.__res_0x7f060097));
            }
            C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, conversationId, location, false, c1849310y7C.LIZ, 32);
            DmtTextView dmtTextView2 = this.f1552m;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(8);
            }
            InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.n;
            if (interfaceC1861020yQ52 != null) {
                interfaceC1861020yQ52.setViewVisibility(0);
            }
            if (platformAbility.getAccount().LJI()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            InterfaceC1861020yQ5 interfaceC1861020yQ53 = this.n;
            if (interfaceC1861020yQ53 != null) {
                interfaceC1861020yQ53.LIZ(c15ny);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j2(int i, Object obj, Object obj2) {
        this.q = obj;
        if (obj instanceof IMMember) {
            IMMember iMMember = (IMMember) obj;
            if (iMMember.getImUser() == null && iMMember.getMember() != null) {
                h2(i, obj, obj2);
                GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
                Member member = iMMember.getMember();
                Intrinsics.checkNotNull(member);
                String conversationId = member.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                long uid = iMMember.getUid();
                iMMember.getSecUid();
                String name = getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                GroupMemberManager.LJIILL(uid, new ALambdaS62S0201000_8((AbstractC396590Fa2) this, (AbstractC396590Fa2<Object>) obj2, (Object) i, 3), conversationId, name);
                return;
            }
        }
        h2(i, obj, obj2);
    }
}

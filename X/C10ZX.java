package X;

import android.graphics.Paint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.follow.AddButtonType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.aweme.service.flavor.DefaultProfileFlavorService;
import com.ss.android.ugc.aweme.social.relation.utils.AddMateUtils;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10ZX, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ZX extends C10ZK implements InterfaceC19308610Zd {
    public MateButton i;
    public MateButton j;
    public ViewGroup k;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> f3938m;
    public ViewGroup n;
    public final String h = "PandaHeaderFunctionMeta";
    public final C10ZW l = new C10ZW(this);

    @Override // X.C10TV
    public final void LJJIIZI() {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.h;
    }

    @Override // X.InterfaceC19308610Zd
    public final User getUser() {
        return this.e;
    }

    @Override // X.InterfaceC19308610Zd
    public final ViewGroup LIZIZ() {
        throw new RuntimeException("重构实验组，暂不支持");
    }

    @Override // X.InterfaceC19308610Zd
    public final View LIZLLL() {
        throw new RuntimeException("重构实验组，暂不支持");
    }

    @Override // X.InterfaceC19308610Zd
    public final View LJI() {
        throw new RuntimeException("重构实验组，暂不支持");
    }

    @Override // X.InterfaceC19308610Zd
    public final View LJIIIIZZ() {
        throw new RuntimeException("重构实验组，暂不支持");
    }

    @Override // X.InterfaceC19308610Zd
    public final TextView LJIIJ() {
        throw new RuntimeException("重构实验组，暂不支持");
    }

    @Override // X.InterfaceC19308610Zd
    public final View LJIILJJIL() {
        throw new RuntimeException("重构实验组，暂不支持");
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.l.LIZIZ();
    }

    @Override // X.InterfaceC19308610Zd
    public final View getRootView() {
        ViewGroup viewGroup = this.n;
        Intrinsics.checkNotNull(viewGroup);
        return viewGroup;
    }

    @Override // X.InterfaceC19308610Zd
    public final Pair<MateButton, MateButton> LJIIZILJ() {
        MateButton mateButton = this.i;
        Intrinsics.checkNotNull(mateButton);
        MateButton mateButton2 = this.j;
        Intrinsics.checkNotNull(mateButton2);
        return new Pair<>(mateButton, mateButton2);
    }

    @Override // X.C10ZK
    public final List<TextView> LJJLJ() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.l.LIZIZ().getTextView());
    }

    @Override // X.InterfaceC19308610Zd
    public final String getEnterFrom() {
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        if (c19348710g6LJJJJLL != null) {
            return c19348710g6LJJJJLL.LJIJ;
        }
        return null;
    }

    @Override // X.InterfaceC19308610Zd
    public final boolean LJIJ() {
        C10ZY c10zy = (C10ZY) LJJIJ(C10ZY.class);
        if (c10zy != null) {
            return c10zy.LJIJ();
        }
        return false;
    }

    @Override // X.C10ZK
    public final void LJLIIIL() {
        InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> interfaceC19374710kI = this.f3938m;
        if (interfaceC19374710kI != null && !this.d) {
            Intrinsics.checkNotNull(interfaceC19374710kI);
            interfaceC19374710kI.LIZIZ(new C19360110hw(this.e));
        }
    }

    @Override // X.C10ZK
    public final boolean canShow() {
        User user = this.e;
        if (user == null) {
            return false;
        }
        return this.l.LJII(user.getFollowStatus(), user.getFollowerStatus());
    }

    @Override // X.C10ZK
    public final int LJL() {
        Paint paint;
        int i = AddMateUtils.LIZ;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        TextView textView = this.l.LIZIZ().getTextView();
        if (textView == null || (paint = textView.getPaint()) == null) {
            paint = new Paint();
        }
        return i + iRoundToInt + ((int) paint.measureText("通过申请"));
    }

    @Override // X.InterfaceC19308610Zd
    public final String LJJ() {
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL);
        Aweme aweme = c19348710g6LJJJJLL.LIZIZ;
        if (aweme != null) {
            User author = aweme.getAuthor();
            if (aweme.getAwemeType() != 4020) {
                if (author != null && author.getButtonType() == AddButtonType.ADD_FRIEND.getType()) {
                    return "big_card";
                }
                if (aweme == null || aweme.getAwemeType() != 4000) {
                    if (author != null && author.getButtonType() == AddButtonType.ADD_FOLLOW.getType()) {
                        return "follow_card";
                    }
                    return "";
                }
                return "follow_card";
            }
            return "big_card";
        }
        return "";
    }

    public final String LJLJI() {
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL);
        Aweme aweme = c19348710g6LJJJJLL.LIZIZ;
        if (C19311010a1.LIZ(aweme)) {
            return "publish_push";
        }
        if (aweme != null && aweme.getAwemeType() == 4020) {
            return "big_card";
        }
        C19362310iI c19362310iI = C19362310iI.LIZIZ;
        C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
        if (c19362310iI.LJIJJ(aweme, c19348710g6LJJJJLL2.LJFF, "tryToMobFriendFromCard")) {
            return "item";
        }
        C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL3);
        String str = c19348710g6LJJJJLL3.LJJJJLI;
        if (TextUtils.isEmpty(str) || !C10YH.LIZ(str)) {
            return "";
        }
        return str;
    }

    @Override // X.C10ZK, X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.LJJJZ(user);
        InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> interfaceC19374710kI = this.f3938m;
        if (interfaceC19374710kI != null) {
            interfaceC19374710kI.LIZIZ(new C19360110hw(this.e));
        }
    }

    @Override // X.C10ZK, X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.LJJLI(user);
        InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> interfaceC19374710kI = this.f3938m;
        if (interfaceC19374710kI != null) {
            interfaceC19374710kI.LIZJ(new ALambdaS922S0100000_38(this, 698));
        }
    }

    @Override // X.C10ZK
    public final void LJLI(float f) {
        if (Intrinsics.areEqual(this.l.LIZIZ(), this.i)) {
            MateButton mateButton = this.i;
            if (mateButton != null) {
                IMExtKt.LJIILLIIL(f, mateButton);
                return;
            }
            return;
        }
        MateButton mateButton2 = this.j;
        if (mateButton2 == null) {
            return;
        }
        IMExtKt.LJIILLIIL(f, mateButton2);
    }

    @Override // X.C10ZK
    public final void LJLIIL(boolean z) {
        ViewGroup viewGroup;
        if (z) {
            View viewLJJJJZ = LJJJJZ();
            if (viewLJJJJZ != null) {
                viewLJJJJZ.setVisibility(0);
            }
            if (Intrinsics.areEqual(this.l.LIZIZ(), this.i) && (viewGroup = this.k) != null) {
                viewGroup.setVisibility(0);
            }
        } else {
            View viewLJJJJZ2 = LJJJJZ();
            if (viewLJJJJZ2 != null) {
                viewLJJJJZ2.setVisibility(8);
            }
        }
        this.g = z;
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        MateButton mateButton;
        MateButton mateButton2;
        ViewGroup viewGroup2;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C19368510jI c19368510jI = null;
        if (viewGroup != null) {
            mateButton = (MateButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._5j_res_0x7f0a0542);
        } else {
            mateButton = null;
        }
        this.i = mateButton;
        if (viewGroup != null) {
            mateButton2 = (MateButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._5k_res_0x7f0a0543);
        } else {
            mateButton2 = null;
        }
        this.j = mateButton2;
        if (viewGroup != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jbs);
        } else {
            viewGroup2 = null;
        }
        this.k = viewGroup2;
        this.n = viewGroup;
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
            int i = AddMateUtils.LIZ;
            FragmentActivity fragmentActivityLJJIJIIJI2 = LJJIJIIJI();
            if (fragmentActivityLJJIJIIJI != null && (fragmentActivityLJJIJIIJI2 instanceof LifecycleOwner) && fragmentActivityLJJIJIIJI2 != null) {
                c19368510jI = new C19368510jI(fragmentActivityLJJIJIIJI, fragmentActivityLJJIJIIJI2);
            } else {
                String str2 = this.h;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("context is null: ");
                if (fragmentActivityLJJIJIIJI == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append("UserComponentContext is null: ");
                sb.append(true);
                RelationLog.i(str2, StringBuilderCache.release(sb));
            }
            AddMateExtraParams addMateExtraParams = new AddMateExtraParams();
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL);
            addMateExtraParams.LJIILLIIL = c19348710g6LJJJJLL.LIZIZ;
            if (LJJIL() == null) {
                str = "";
            } else {
                str = LJJIL().LJIJI;
            }
            addMateExtraParams.LJIJ = str;
            addMateExtraParams.LIZ = DefaultProfileFlavorService.LIZ().getFollowFrom();
            addMateExtraParams.LIZIZ = C19358210hd.LIZ(LJJJJLL());
            addMateExtraParams.LIZLLL = 19001;
            addMateExtraParams.LJIIIIZZ = "others_homepage";
            addMateExtraParams.LJIIIZ = "click_button";
            C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
            addMateExtraParams.LJIIJ = c19348710g6LJJJJLL2.LJFF;
            C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL3);
            addMateExtraParams.LJIIL = c19348710g6LJJJJLL3.LJJLIIIJLJLI;
            C19348710g6 c19348710g6LJJJJLL4 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL4);
            addMateExtraParams.LJIILIIL = c19348710g6LJJJJLL4.LJII;
            addMateExtraParams.LJIILJJIL = new ALambdaS869S0100000_38(this, 551);
            addMateExtraParams.LJII = LJJIL().LIZLLL(ProfileSchemaKey.CONVERSATION_ID);
            this.f3938m = AddMateUtils.LIZIZ(c19368510jI, this.l.LIZIZ(), addMateExtraParams, new ALambdaS869S0100000_38(this, 552), new ALambdaS869S0100000_38(this, 553));
        }
        return this.l.LIZIZ();
    }

    @Override // X.C10ZK
    public final void LJJZZIII(User user, FollowStatus followStatus, boolean z) {
        this.l.LJIIIZ(user.getFollowStatus(), user.getFollowerStatus());
    }
}

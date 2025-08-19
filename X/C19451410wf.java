package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10wf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19451410wf extends AbstractC19451510wg {
    public final SmartImageView d;
    public final TextView e;
    public final Group f;
    public InterfaceC1082820eAv g;

    /* JADX WARN: Illegal instructions before constructor call */
    public C19451410wf(ViewGroup parent) throws Throwable {
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d80, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.mky);
        this.d = smartImageView;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1pq_res_0x7f0ab43b);
        this.e = textView;
        this.f = (Group) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xpz);
        View view = this.itemView;
        if (view instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) view;
        } else {
            constraintLayout = null;
        }
        if (constraintLayout != null) {
            int iLIZJ = C19446310vq.LIZ.LIZJ(48, LargeFontRule.MAX_115);
            constraintLayout.setMinWidth(DimensUtilKt.LIZIZ(iLIZJ == null ? 48 : iLIZJ) + DimensUtilKt.LIZIZ(14));
        }
        C19446310vq c19446310vq = C19446310vq.LIZ;
        LargeFontRule largeFontRule = LargeFontRule.MAX_115;
        c19446310vq.LIZLLL(smartImageView, 48, 48, largeFontRule);
        c19446310vq.LIZIZ(textView, 12, largeFontRule);
        c19446310vq.LIZLLL(textView, 60, -1, largeFontRule);
    }

    @Override // X.AbstractC19451510wg
    public final void bind(final User user, final int i) {
        UserActiveFetchScene userActiveFetchScene;
        if (user == null) {
            this.itemView.setVisibility(4);
            return;
        }
        this.itemView.setVisibility(0);
        Group group = this.f;
        if (group != null) {
            group.setReferencedIds(new int[]{R.id.selected_mask, R.id.selected_bg, R.id.selected_icon});
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(UserNameUtils.LIZIZ(user, ""));
        }
        TextView textView2 = this.e;
        C2226908hE c2226908hE = null;
        if (textView2 != null) {
            textView2.setBackground(null);
        }
        UrlModel avatarThumb = user.getAvatarThumb();
        if (avatarThumb != null) {
            c2226908hE = new C2226908hE(avatarThumb.getUri(), avatarThumb.getUrlList());
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.roundAsCircle(true);
        lightenImageRequestBuilderLoad.circle(builder.build());
        lightenImageRequestBuilderLoad.into(this.d);
        lightenImageRequestBuilderLoad.display();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.10wi
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view) {
                Group group2;
                Function1<? super User, Boolean> function1 = this.d.b;
                if (function1 != null && function1.invoke(user).booleanValue()) {
                    C19451410wf c19451410wf = this.d;
                    User user2 = user;
                    if (user2 == null) {
                        c19451410wf.getClass();
                    } else {
                        InterfaceC19451810wj interfaceC19451810wj = c19451410wf.a;
                        if (interfaceC19451810wj != null) {
                            interfaceC19451810wj.LIZIZ(user2);
                        }
                    }
                    Group group3 = this.d.f;
                    if (group3 != null) {
                        group3.setVisibility(8);
                        return;
                    }
                    return;
                }
                C19451410wf c19451410wf2 = this.d;
                User user3 = user;
                int i2 = i;
                if (user3 == null) {
                    c19451410wf2.getClass();
                    return;
                }
                InterfaceC19451810wj interfaceC19451810wj2 = c19451410wf2.a;
                if ((interfaceC19451810wj2 != null && !interfaceC19451810wj2.LIZ(i2, user3)) || (group2 = this.d.f) == null) {
                    return;
                }
                group2.setVisibility(0);
            }
        });
        Function1<? super User, Boolean> function1 = this.b;
        if (function1 != null && function1.invoke(user).booleanValue()) {
            Group group2 = this.f;
            if (group2 != null) {
                group2.setVisibility(0);
            }
        } else {
            Group group3 = this.f;
            if (group3 != null) {
                group3.setVisibility(8);
            }
        }
        C2238541Ccj c2238541Ccj = this.c;
        if (c2238541Ccj != null && (userActiveFetchScene = c2238541Ccj.LIZLLL) != null) {
            if (this.g == null) {
                this.g = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService().LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4l4_res_0x7f0ac68f), userActiveFetchScene, ActivityStack.getTopActivity());
            }
            InterfaceC1082820eAv interfaceC1082820eAv = this.g;
            if (interfaceC1082820eAv != null) {
                interfaceC1082820eAv.LIZIZ(user.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.0Ufr
                    @Override // X.InterfaceC781030Ude
                    public final void LIZ(Pair<Boolean, String> pair) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.itemView, R.id._4l4_res_0x7f0ac68f);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            int i2 = 0;
                            if (!pair.getFirst().booleanValue()) {
                                i2 = 8;
                            }
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
                        }
                    }
                });
            }
        }
    }
}

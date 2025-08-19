package X;

import X.AnonymousClass1108;
import Y.AObjectS175S0100000_38;
import Y.AObjectS327S0100000_38;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.following.ui.moreOption.MoreOptionManager;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.userservice.api.IUserService;

/* renamed from: X.1108, reason: invalid class name */
/* loaded from: classes33.dex */
public class AnonymousClass1108 extends RecyclerView.ViewHolder {
    public AvatarImageWithVerify a;
    public TextView b;
    public TextView c;
    public FollowUserButton d;
    public View e;
    public ImageView f;
    public ImageView g;
    public ImageView h;
    public RelativeLayout i;
    public View j;
    public final C19442610vF k;
    public User l;

    /* renamed from: m, reason: collision with root package name */
    public IMUser f3969m;
    public String n;
    public InterfaceC1082820eAv o;
    public final Fragment p;
    public final MoreOptionManager q;
    public final SelfFollowingRelationViewModel r;
    public final C19454010x5 s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ AnonymousClass1107 f3970t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1108(AnonymousClass1107 anonymousClass1107, final View view, Fragment fragment) {
        super(view);
        this.f3970t = anonymousClass1107;
        new Unbinder(this, view) { // from class: com.ss.android.ugc.aweme.following.ui.adapter.FollowingSearchAdapter$ViewHolder_ViewBinding
            public AnonymousClass1108 LIZ;

            @Override // butterknife.Unbinder
            public final void unbind() {
                AnonymousClass1108 anonymousClass1108 = this.LIZ;
                if (anonymousClass1108 != null) {
                    this.LIZ = null;
                    anonymousClass1108.a = null;
                    anonymousClass1108.b = null;
                    anonymousClass1108.c = null;
                    anonymousClass1108.d = null;
                    anonymousClass1108.f = null;
                    anonymousClass1108.g = null;
                    anonymousClass1108.h = null;
                    anonymousClass1108.i = null;
                    return;
                }
                throw new IllegalStateException("Bindings already cleared.");
            }

            {
                this.LIZ = this;
                this.a = (AvatarImageWithVerify) Utils.findRequiredViewAsType(view, R.id.iv_avatar, "field 'ivAvatar'", AvatarImageWithVerify.class);
                this.b = (TextView) Utils.findRequiredViewAsType(view, R.id._3pz_res_0x7f0ac0e0, "field 'txtUserName'", TextView.class);
                this.c = (TextView) Utils.findRequiredViewAsType(view, R.id.txt_desc, "field 'txtDesc'", TextView.class);
                this.d = (FollowUserButton) Utils.findRequiredViewAsType(view, R.id._3o9_res_0x7f0ac0c0, "field 'txtFollow'", FollowUserButton.class);
                this.e = Utils.findRequiredView(view, R.id.mxc, "field 'editRemark'");
                this.f = (ImageView) Utils.findRequiredViewAsType(view, R.id._4l4_res_0x7f0ac68f, "field 'activeStatus'", ImageView.class);
                this.g = (ImageView) Utils.findRequiredViewAsType(view, R.id.lnb, "field 'imgVerify'", ImageView.class);
                this.h = (ImageView) Utils.findRequiredViewAsType(view, R.id.n3t, "field 'mMoreOptionImageView'", ImageView.class);
                this.i = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.wcl, "field 'mMoreOptionImageViewWrapper'", RelativeLayout.class);
                this.j = Utils.findRequiredView(view, R.id.root_layout, "field 'mContentView'");
            }
        };
        this.p = fragment;
        if (fragment != null) {
            this.r = (SelfFollowingRelationViewModel) ViewModelProviders.of(fragment).get(SelfFollowingRelationViewModel.class);
            this.s = (C19454010x5) ViewModelProviders.of(fragment.getActivity()).get(C19454010x5.class);
        }
        this.d.LIZ(R.drawable.__res_0x7f080ea7, R.drawable.__res_0x7f080eac, R.drawable.__res_0x7f080ea9);
        this.d.setUnFollowBgResId(R.drawable.__res_0x7f08528e);
        this.k = new C19442610vF((InterfaceC1382030lxW) this.d, (InterfaceC19442910vI) new C19321610bj() { // from class: X.10wv
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 34;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                return 31;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int getChannelId() {
                return 10;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return "following";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getPreviousPage() {
                return "personal_homepage";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) {
                String str;
                String str2;
                if (i == 0) {
                    str = "follow_cancel";
                } else {
                    str = "follow";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str);
                followUserEvent.LJJJJZI = "others_homepage";
                followUserEvent.LIZJ = "following";
                followUserEvent.LJJLI = "click_search_result";
                followUserEvent.LJJZ = C19453210wx.LIZJ(user, str);
                if (i == 1) {
                    str2 = "1007";
                } else {
                    str2 = "1036";
                }
                followUserEvent.LJJJJZ = str2;
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                followUserEvent.post();
            }
        }, false);
        Context context = view.getContext();
        if (context instanceof FragmentActivity) {
            this.q = MoreOptionManager.Companion.LIZ((FragmentActivity) context, fragment, "following", "click_search_result", "personal_homepage", MoreOptionManager.Companion.LIZLLL());
        }
        if (fragment != null) {
            C08CQ c08cqLIZ = C08CP.LIZ(new AObjectS327S0100000_38(this, 6));
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LJJIIJ(c08cqLIZ, new AObjectS175S0100000_38(this, 68));
            iUserService.LJJJI(c08cqLIZ, new AObjectS175S0100000_38(this, 69));
            iUserService.LJJJ(c08cqLIZ, new AObjectS175S0100000_38(this, 70));
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setTextSize(1, 13.0f);
        }
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.TextPrimary));
        }
    }
}

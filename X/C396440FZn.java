package X;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.sdk.relations.model.RelationMemberListViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0FZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396440FZn extends AbstractC396590Fa2<IMContact> {
    public final LifecycleOwner r;
    public final ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1550t;
    public final View u;
    public final RelationMemberListViewModel v;
    public final ActiveStatusViewHolderHolder w;

    /* JADX WARN: Illegal instructions before constructor call */
    public C396440FZn(ViewGroup parent, LifecycleOwner owner) throws Throwable {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18e2, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
        this.r = owner;
        this.s = parent;
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zub);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vz6);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lp__res_0x7f0a4f61);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(RelationMemberListViewModel.class);
        this.v = (RelationMemberListViewModel) LazyKt__LazyJVMKt.lazy(new ALambdaS282S0300000_8(owner, orCreateKotlinClass, orCreateKotlinClass, 28)).getValue();
        Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
        this.w = C396430FZm.LIZ().LJ(this.l, UserActiveFetchScene.SHARE_PULL, parent.getContext());
    }

    @Override // X.AbstractC396590Fa2
    public final void h2(int i, Object obj, Object obj2) throws Resources.NotFoundException {
        boolean zRl1;
        List<IMContact> listEmptyList;
        List<? extends IMContact> list;
        ArrayList<IMContact> arrayListXl1;
        boolean z;
        IMUser iMUserLIZJ;
        boolean zSl1;
        String strNl1;
        IMContact item = (IMContact) obj;
        IMContact iMContact = (IMContact) obj2;
        Intrinsics.checkNotNullParameter(item, "item");
        ImFrescoHelper.LIZ(this.e, item.getDisplayAvatar(), "CreateGroupAndShareViewHolder");
        this.h.setText(item.getDisplayName());
        C1435805cv.LIZIZ(this.e, this.h.getText().toString());
        RelationMemberListViewModel relationMemberListViewModel = this.v;
        if (relationMemberListViewModel != null) {
            zRl1 = relationMemberListViewModel.rl1();
        } else {
            zRl1 = false;
        }
        RelationMemberListViewModel relationMemberListViewModel2 = this.v;
        if (relationMemberListViewModel2 == null || (listEmptyList = relationMemberListViewModel2.pl1()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (zRl1) {
            m2();
            ImageView imageView = this.k;
            if (imageView != null) {
                imageView.setSelected(listEmptyList.contains(item));
            }
        } else {
            k2();
            ImageView imageView2 = this.k;
            if (imageView2 != null) {
                imageView2.setSelected(false);
            }
        }
        RelationMemberListViewModel relationMemberListViewModel3 = this.v;
        boolean z2 = relationMemberListViewModel3 instanceof RelationMemberListViewModel;
        IMContact iMContact2 = null;
        if (z2 && relationMemberListViewModel3 != null) {
            list = relationMemberListViewModel3.K;
        } else {
            list = null;
        }
        if (z2 && relationMemberListViewModel3 != null) {
            arrayListXl1 = relationMemberListViewModel3.xl1();
        } else {
            arrayListXl1 = null;
        }
        if (list != null && list.contains(item)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.c.setEnabled(false);
            ImageView imageView3 = this.k;
            if (imageView3 != null) {
                imageView3.setSelected(true);
            }
            ImageView imageView4 = this.k;
            if (imageView4 != null) {
                imageView4.setEnabled(false);
            }
            this.e.setEnabled(false);
            this.c.setAlpha(0.34f);
        } else if (arrayListXl1 != null && arrayListXl1.contains(item)) {
            this.c.setEnabled(true);
            ImageView imageView5 = this.k;
            if (imageView5 != null) {
                imageView5.setSelected(false);
            }
            ImageView imageView6 = this.k;
            if (imageView6 != null) {
                imageView6.setEnabled(false);
            }
            this.e.setEnabled(false);
            this.c.setAlpha(0.34f);
        } else {
            this.c.setEnabled(true);
            ImageView imageView7 = this.k;
            if (imageView7 != null) {
                imageView7.setEnabled(true);
            }
            this.e.setEnabled(true);
            this.c.setAlpha(1.0f);
        }
        l2();
        this.i.setVisibility(8);
        if (iMContact != null) {
            iMUserLIZJ = C397360FbH.LIZJ(iMContact, "ActivityMemberSelectViewHolder-bind");
        } else {
            iMUserLIZJ = null;
        }
        IMUser iMUserLIZJ2 = C397360FbH.LIZJ(item, "ActivityMemberSelectViewHolder-bind-fromIMContact");
        Intrinsics.checkNotNull(iMUserLIZJ2);
        RelationMemberListViewModel relationMemberListViewModel4 = this.v;
        if (relationMemberListViewModel4 != null) {
            zSl1 = relationMemberListViewModel4.sl1();
        } else {
            zSl1 = false;
        }
        RelationMemberListViewModel relationMemberListViewModel5 = this.v;
        if (relationMemberListViewModel5 != null) {
            strNl1 = relationMemberListViewModel5.nl1();
        } else {
            strNl1 = "";
        }
        TextView textView = this.h;
        Intrinsics.checkNotNullExpressionValue(textView, "<get-mNameTv>(...)");
        C398590FdG.LJII(textView, iMUserLIZJ2, strNl1, false, false, null, Boolean.FALSE, null);
        View view = this.c;
        if (view != null) {
            C1744080vNT.LIZJ(view, C1754620veT.LIZJ(iMUserLIZJ2.getUid()));
        }
        C1843530xxs.LIZ(this.g, iMUserLIZJ2);
        if (!zSl1) {
            this.u.setVisibility(8);
            if (this.f1550t) {
                if ((iMUserLIZJ2.getType() == 3 || iMUserLIZJ2.getType() == 0) && (iMUserLIZJ == null || !Intrinsics.areEqual(iMUserLIZJ.getInitialLetter(), iMUserLIZJ2.getInitialLetter()))) {
                    this.j.setVisibility(0);
                    this.j.setText(iMUserLIZJ2.getInitialLetter());
                } else {
                    this.j.setVisibility(8);
                }
            } else if ((iMUserLIZJ2.getType() == 5 || iMUserLIZJ2.getType() == 6) && (iMUserLIZJ == null || !Intrinsics.areEqual(iMUserLIZJ.getInitialLetter(), iMUserLIZJ2.getInitialLetter()))) {
                this.j.setVisibility(0);
                this.j.setText(iMUserLIZJ2.getInitialLetter());
            } else {
                this.j.setVisibility(8);
            }
        } else {
            DmtTextView dmtTextView = this.i;
            Intrinsics.checkNotNullExpressionValue(dmtTextView, "<get-mDetailTv>(...)");
            C398590FdG.LJI(dmtTextView, iMUserLIZJ2, strNl1, false, null, 120);
            this.u.setVisibility(8);
            this.j.setVisibility(8);
        }
        if (this.g.getVisibility() == 0) {
            this.l.setVisibility(8);
        } else {
            ActiveStatusViewHolderHolder activeStatusViewHolderHolder = this.w;
            if (activeStatusViewHolderHolder != null) {
                activeStatusViewHolderHolder.LIZ(item, null);
            }
        }
        if (item instanceof IMUser) {
            iMContact2 = item;
        }
        i2(iMContact2, "create_group");
    }
}

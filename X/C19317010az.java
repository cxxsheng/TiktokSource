package X;

import Y.AObjectS175S0100000_38;
import Y.AObjectS327S0100000_38;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.SectionIndexer;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.contact.adapter.ContactsFollowedHeader;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.10az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19317010az<T extends User> extends AbstractC1331840keZ<T> implements SectionIndexer, InterfaceC19317610b5 {
    public PopupWindow.OnDismissListener B;
    public InterfaceC19317710b6 C;
    public final String D;
    public boolean E;
    public final String F;
    public View G;
    public InterfaceC1512505pI H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final C104R f3941J = RelationService.INSTANCE.getRelationListPerformanceImproveManager();
    public final List<C19317810b7<T>> K = new ArrayList();
    public final HashMap<String, Boolean> L = new HashMap<>();
    public final Set<C19317810b7<T>> M = new HashSet();
    public final ViewModelStoreOwner N;

    @Override // android.widget.SectionIndexer
    public final int getPositionForSection(int i) {
        return -1;
    }

    @Override // android.widget.SectionIndexer
    public final int getSectionForPosition(int i) {
        return -1;
    }

    @Override // android.widget.SectionIndexer
    public final Object[] getSections() {
        return new String[]{" "};
    }

    @Override // X.AbstractC1334170kiK
    public final void resetLoadMoreState() {
        super.resetLoadMoreState();
        RelationService.INSTANCE.getRelationListPerformanceMonitor().LJI(this.D);
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLL(InterfaceC1512505pI interfaceC1512505pI) {
        this.o = interfaceC1512505pI;
        this.H = interfaceC1512505pI;
    }

    public final C19317810b7<T> LLLZI(ViewGroup viewGroup) {
        C19317810b7<T> c19317810b7 = new C19317810b7<>(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0a97, viewGroup, false), this.F, this.L, this);
        c19317810b7.a = this.N;
        ((HashSet) this.M).add(c19317810b7);
        return c19317810b7;
    }

    public final int LLLZIL(String str) {
        if (getBasicItemCount() == 0) {
            return -1;
        }
        int size = this.mItems.size();
        for (int i = 0; i < size; i++) {
            T t2 = this.mItems.get(i);
            if (t2 != null && TextUtils.equals(t2.getUid(), str)) {
                return i;
            }
        }
        return -1;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i == 0 && this.x != null) {
            return AbstractC1331840keZ.A;
        }
        if (i == getItemCount() - 1) {
            return Integer.MIN_VALUE;
        }
        if (this.x != null && i != 0) {
            i--;
        }
        if (this.mItems.get(i) instanceof ContactsFollowedHeader) {
            return 38;
        }
        return 0;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (viewHolder instanceof C19317810b7) {
            if (!this.E) {
                this.E = true;
                RelationService.INSTANCE.getRelationListPerformanceMonitor().LJIILJJIL(new C784810Ujk(this.D, true));
                return;
            }
            return;
        }
        if (!(viewHolder instanceof C1334180kiL)) {
            return;
        }
        RelationService.INSTANCE.getRelationListPerformanceMonitor().LJIILIIL(this.D);
    }

    public final void LLLZIIL(User user) {
        int iLLLZIL;
        if (user == null || this.mItems == null || (iLLLZIL = LLLZIL(user.getUid())) == -1) {
            return;
        }
        this.mItems.remove(iLLLZIL);
        if (LLLLZIL()) {
            iLLLZIL++;
        }
        this.G = this.x;
        notifyItemRemoved(iLLLZIL);
        if (iLLLZIL == 0) {
            iLLLZIL = 1;
        }
        notifyItemRangeChanged(iLLLZIL, this.mItems.size());
        if (this.mItems.size() > 0 && (this.mItems.get(0) instanceof ContactsFollowedHeader)) {
            LLLLZLLLI();
        }
        int size = this.mItems.size() - 1;
        if (size > 0 && (this.mItems.get(size) instanceof ContactsFollowedHeader)) {
            this.mItems.remove(size);
            if (LLLLZIL()) {
                size++;
            }
            notifyItemRemoved(size);
        }
        List<T> list = this.mItems;
        if (list == null || list.size() == 0 || (this.mItems.size() == 1 && (this.mItems.get(0) instanceof ContactsFollowedHeader))) {
            this.B.onDismiss();
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == 22) {
            if (this.x != null && i != 0) {
                i--;
            }
            LLLLZLL(i, viewHolder);
            return;
        }
        super.onBindBasicViewHolder(viewHolder, i);
    }

    @Override // X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup viewGroup) throws Throwable {
        if (i == 38) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0a99, viewGroup, false);
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.10b4
            };
        }
        if (((ArrayList) this.K).isEmpty()) {
            return LLLZI(viewGroup);
        }
        return (RecyclerView.ViewHolder) ((ArrayList) this.K).remove(0);
    }

    public final void LLLZL(String str, Function1<? super User, ? extends User> function1) {
        int iLLLZIL;
        T t2;
        if (this.mItems != null && (iLLLZIL = LLLZIL(str)) >= 0 && iLLLZIL < this.mItems.size() && (t2 = this.mItems.get(iLLLZIL)) != null) {
            function1.invoke(t2);
            if (LLLLZIL()) {
                iLLLZIL++;
            }
            notifyItemChanged(iLLLZIL);
        }
    }

    @Override // X.AbstractC1331840keZ
    public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
        int i2;
        if (viewHolder instanceof C19317510b4) {
            viewHolder.getClass();
            return;
        }
        C19317810b7 c19317810b7 = (C19317810b7) viewHolder;
        T t2 = this.mItems.get(i);
        if (t2 == null) {
            c19317810b7.getClass();
        } else {
            c19317810b7.h = this;
            c19317810b7.f.setVisibility(0);
            c19317810b7.c = t2;
            c19317810b7.d.setUserData(new UserVerify(t2.getAvatarThumb(), t2.getCustomVerify(), t2.getEnterpriseVerifyReason(), Integer.valueOf(t2.getVerificationType()), t2.getWeiboVerify(), t2.getAccountCertInfoStruct()));
            if (t2.getAvatarThumb() == null) {
                c19317810b7.d.getAvatarImageView().setController(null);
            }
            c19317810b7.h2(t2);
            C19317110b0.LIZ.getClass();
            if (C19317110b0.LIZ().LIZ()) {
                i2 = R.string.__res_0x7f111eae;
            } else {
                i2 = R.string.__res_0x7f111ead;
            }
            c19317810b7.f.setText(c19317810b7.b.getString(i2, t2.getNickname()));
            c19317810b7.k2();
            ViewGroup viewGroup = c19317810b7.g;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c19317810b7.e.getText().toString());
            sb.append(c19317810b7.f.getText().toString());
            viewGroup.setContentDescription(StringBuilderCache.release(sb));
            c19317810b7.d.setFocusable(false);
        }
        if (this.H == null || !this.I || !this.f3941J.LIZ(viewHolder.getAdapterPosition(), this.mItems.size(), -2)) {
            return;
        }
        this.H.loadMore();
    }

    public C19317010az(String str, LifecycleOwner lifecycleOwner, String str2, ViewModelStoreOwner viewModelStoreOwner) {
        this.D = "";
        this.F = str;
        this.D = str2;
        String strLIZ = C19343610fH.LIZIZ.LIZLLL().LIZLLL().LIZ();
        if (strLIZ != null) {
            LLLLLIL(strLIZ);
        }
        this.N = viewModelStoreOwner;
        C08CQ c08cqLIZ = C08CP.LIZ(new AObjectS327S0100000_38(lifecycleOwner, 0));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJJI(c08cqLIZ, new AObjectS175S0100000_38(this, 16));
        iUserService.LJIJI(c08cqLIZ, new AObjectS175S0100000_38(this, 17));
        if (C19317410b3.LIZ() != 0) {
            C1DCZ.LIZIZ.LIZIZ().LIZ().LIZ(new C103Q(lifecycleOwner, "ContactsAdapter"), new AObjectS327S0100000_38(this, 1));
            C08CQ c08cqLIZ2 = C08CP.LIZ(new AObjectS327S0100000_38(lifecycleOwner, 2));
            iUserService.LJIIZILJ(c08cqLIZ2, new AObjectS175S0100000_38(this, 18));
            iUserService.LJJJ(c08cqLIZ2, new AObjectS175S0100000_38(this, 19));
        }
    }
}

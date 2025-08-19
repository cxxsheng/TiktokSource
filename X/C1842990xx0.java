package X;

import Y.ACListenerS16S0200000_2;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragmentAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectShortViewHolder;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xx0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842990xx0 extends ContactSelectShortViewHolder {
    public final boolean G;
    public DuxAlertDialog H;

    public C1842990xx0() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectShortViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectBaseViewHolder
    public final void h2(IMContact item, IMContact iMContact, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.h2(item, iMContact, i);
        if (this.G) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.u, new ACListenerS16S0200000_2(this, item, 718));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1842990xx0(ContactSelectFragmentAdapter adapter, ContactSelectListViewModel viewModel, ViewGroup parent, ListParams listParams, Set panelEventListenerSet, Fragment fragment) {
        boolean z;
        super(adapter, viewModel, parent, listParams, panelEventListenerSet, false, fragment);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(listParams, "listParams");
        Intrinsics.checkNotNullParameter(panelEventListenerSet, "panelEventListenerSet");
        int i = C1839400xrD.LIZ;
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        this.G = z;
        boolean zLIZIZ = C1839400xrD.LIZIZ();
        if ((i & 2) != 0) {
            int i2 = C1843070xx8.LIZ;
            int i3 = C1843070xx8.LIZIZ;
            int i4 = C1843070xx8.LIZLLL;
            int i5 = C1843070xx8.LJ;
            int i6 = C1843070xx8.LJFF;
            View view = this.u;
            Intrinsics.checkNotNullExpressionValue(view, "<get-mContentView>(...)");
            C0MR5.LIZJ(view, null, Integer.valueOf(i2));
            AvatarImageView avatarImageView = this.k;
            Intrinsics.checkNotNullExpressionValue(avatarImageView, "<get-mAvatarIv>(...)");
            C0MR5.LIZJ(avatarImageView, Integer.valueOf(i3), Integer.valueOf(i3));
            ImageView imageView = this.h;
            Intrinsics.checkNotNullExpressionValue(imageView, "<get-mViewActiveIv>(...)");
            C0MR5.LIZJ(imageView, Integer.valueOf(i4), Integer.valueOf(i4));
            DmtTextView dmtTextView = this.D;
            Intrinsics.checkNotNullExpressionValue(dmtTextView, "<get-mShareBtn>(...)");
            C0MR5.LIZJ(dmtTextView, Integer.valueOf(i6), Integer.valueOf(i5));
            int i7 = C1843070xx8.LIZJ;
            int i8 = C1843070xx8.LJI;
            DmtTextView dmtTextView2 = this.l;
            dmtTextView2.setTextSize(1, i7);
            dmtTextView2.setTypeface(Typeface.create("medium", 1));
            this.D.setTextSize(1, i8);
        }
        if (zLIZIZ) {
            DmtTextView dmtTextView3 = this.l;
            Intrinsics.checkNotNullExpressionValue(dmtTextView3, "<get-mNameTv>(...)");
            C0MR5.LIZ(dmtTextView3);
            DmtTextView dmtTextView4 = this.D;
            Intrinsics.checkNotNullExpressionValue(dmtTextView4, "<get-mShareBtn>(...)");
            C0MR5.LIZ(dmtTextView4);
        }
    }
}

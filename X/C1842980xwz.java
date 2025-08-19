package X;

import Y.ACListenerS16S0200000_2;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xwz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842980xwz extends SearchShareMemberListViewHolder {
    public final boolean q;
    public DuxAlertDialog r;
    public EditText s;

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder, X.AbstractC1843000xx1
    public final /* bridge */ /* synthetic */ void h2(int i, Object obj, Object obj2) {
        h2((IMContact) obj, (IMContact) obj2, i);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.searchshare.viewholder.SearchShareMemberListViewHolder
    /* renamed from: i2 */
    public final void h2(IMContact item, IMContact iMContact, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.h2(item, iMContact, i);
        if (this.q) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS16S0200000_2(this, item, 721));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1842980xwz(LifecycleOwner owner, ViewGroup parent, boolean z) {
        boolean z2;
        super(owner, parent, z, 8, 0);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = C1839400xrD.LIZ;
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.q = z2;
        boolean zLIZIZ = C1839400xrD.LIZIZ();
        if ((i & 2) != 0) {
            int i2 = C1843070xx8.LIZ;
            int i3 = C1843070xx8.LIZIZ;
            int i4 = C1843070xx8.LIZLLL;
            int i5 = C1843070xx8.LJ;
            int i6 = C1843070xx8.LJFF;
            View view = this.b;
            Intrinsics.checkNotNullExpressionValue(view, "<get-mContentView>(...)");
            C0MR5.LIZJ(view, null, Integer.valueOf(i2));
            AvatarImageView avatarImageView = this.e;
            Intrinsics.checkNotNullExpressionValue(avatarImageView, "<get-mAvatarIv>(...)");
            C0MR5.LIZJ(avatarImageView, Integer.valueOf(i3), Integer.valueOf(i3));
            ImImageView imImageView = this.f;
            Intrinsics.checkNotNullExpressionValue(imImageView, "<get-mActiveIcon>(...)");
            C0MR5.LIZJ(imImageView, Integer.valueOf(i4), Integer.valueOf(i4));
            DmtTextView dmtTextView = this.h;
            Intrinsics.checkNotNullExpressionValue(dmtTextView, "<get-mShareBtn>(...)");
            C0MR5.LIZJ(dmtTextView, Integer.valueOf(i6), Integer.valueOf(i5));
            int i7 = C1843070xx8.LIZJ;
            int i8 = C1843070xx8.LJI;
            DmtTextView dmtTextView2 = this.g;
            dmtTextView2.setTextSize(1, i7);
            dmtTextView2.setTypeface(Typeface.create("medium", 1));
            this.h.setTextSize(1, i8);
        }
        if (zLIZIZ) {
            DmtTextView dmtTextView3 = this.g;
            Intrinsics.checkNotNullExpressionValue(dmtTextView3, "<get-mNameTv>(...)");
            C0MR5.LIZ(dmtTextView3);
            DmtTextView dmtTextView4 = this.h;
            Intrinsics.checkNotNullExpressionValue(dmtTextView4, "<get-mShareBtn>(...)");
            C0MR5.LIZ(dmtTextView4);
        }
    }
}

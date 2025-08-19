package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.IAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1435605ct extends RecyclerView.ViewHolder {
    public Object a;
    public int b;
    public IAction c;

    public void h2(int i, OtherPublicGroup otherPublicGroup) {
    }

    public void i2(SelfFansGroup selfFansGroup, int i) {
    }

    public void l2() {
    }

    public boolean m2() {
        return false;
    }

    public void onAttachedToWindow() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1435605ct(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public static void j2(RemoteImageView imageView, String str) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.getHierarchy().setPlaceholderImage(R.drawable.im_ic_img_signin_defaultavatar);
        if (str != null && str.length() > 0) {
            C555440Ljf c555440Ljf = new C555440Ljf(imageView);
            c555440Ljf.LIZ("cause_FansGroupBaseViewHolder1");
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = str;
            frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            return;
        }
        C555440Ljf c555440Ljf2 = new C555440Ljf(imageView);
        c555440Ljf2.LIZ("cause_FansGroupBaseViewHolder2");
        FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
        frescoLoadParams2.LJ = R.drawable.im_ic_img_signin_defaultavatar;
        ImFrescoHelper.loadFresco(frescoLoadParams2);
    }

    public final void k2(OtherPublicGroup group, DuxButton btn) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(btn, "btn");
        btn.setEnabled(true);
        Integer numLJIILIIL = group.LJIILIIL();
        if (numLJIILIIL != null) {
            if (numLJIILIIL.intValue() != 0 && numLJIILIIL.intValue() != 1) {
                if (numLJIILIIL.intValue() == 2) {
                    if (!TextUtils.isEmpty(group.LJIILJJIL())) {
                        btn.setText(group.LJIILJJIL());
                    } else {
                        btn.setText(this.itemView.getContext().getString(R.string.__res_0x7f11436a));
                    }
                    btn.LIZ(R.style.__res_0x7f120490);
                    btn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060005));
                    return;
                }
                if (numLJIILIIL == null) {
                    return;
                }
                if (numLJIILIIL.intValue() == 3) {
                    btn.setText(this.itemView.getContext().getString(R.string.__res_0x7f113df9));
                    btn.LIZ(R.style.__res_0x7f12048f);
                    btn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
                    return;
                }
                if (numLJIILIIL == null) {
                    return;
                }
                if (numLJIILIIL.intValue() == 4) {
                    btn.setText(this.itemView.getContext().getString(R.string.__res_0x7f113deb));
                    btn.LIZ(R.style.__res_0x7f12048f);
                    btn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060187));
                    return;
                }
                if (numLJIILIIL.intValue() == 5) {
                    btn.setEnabled(false);
                    btn.setText(this.itemView.getContext().getString(R.string.__res_0x7f113c05));
                    btn.LIZ(R.style.__res_0x7f12048f);
                    btn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060187));
                    l2();
                    return;
                }
                if (numLJIILIIL.intValue() != 6 && numLJIILIIL.intValue() != 7) {
                    if (numLJIILIIL.intValue() != 8) {
                        return;
                    }
                    if (!TextUtils.isEmpty(group.LJIILJJIL())) {
                        btn.setText(group.LJIILJJIL());
                    } else {
                        btn.setText(R.string.__res_0x7f113ded);
                    }
                    btn.LIZ(R.style.__res_0x7f120490);
                    btn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060005));
                    return;
                }
                btn.setText(this.itemView.getContext().getString(R.string.__res_0x7f113dee));
                btn.LIZ(R.style.__res_0x7f12048f);
                btn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060187));
                return;
            }
            if (!TextUtils.isEmpty(group.LJIILJJIL())) {
                btn.setText(group.LJIILJJIL());
            } else {
                btn.setText(this.itemView.getContext().getString(R.string.__res_0x7f11436a));
            }
            btn.LIZ(R.style.__res_0x7f120490);
            btn.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060005));
        }
    }
}

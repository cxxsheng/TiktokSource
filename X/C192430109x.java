package X;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.109x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192430109x extends AbstractC19245310Au {
    public final Function0<C10BG> j;
    public final boolean k;
    public ConstraintLayout l;

    /* renamed from: m, reason: collision with root package name */
    public DuxAvatar f3877m;
    public DuxTextView n;
    public volatile boolean o;
    public final int p;

    @Override // X.AbstractC19245310Au
    public final Function0<C10BG> h2() {
        return this.j;
    }

    @Override // X.AbstractC19245310Au
    public final int j2() {
        return this.p;
    }

    @Override // X.AbstractC19245310Au
    public final void l2(C192426109t holderData) {
        User user;
        Intrinsics.checkNotNullParameter(holderData, "holderData");
        if (!this.o) {
            View view = this.itemView;
            this.l = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sx3);
            this.f3877m = (DuxAvatar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
            this.n = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_z_res_0x7f0a7873);
            this.o = true;
        }
        super.l2(holderData);
        Object objLIZJ = holderData.LIZ.LIZJ();
        if ((objLIZJ instanceof User) && (user = (User) objLIZJ) != null) {
            DuxAvatar duxAvatar = this.f3877m;
            if (duxAvatar != null) {
                duxAvatar.setAvatarSize(DuxAvatar.AvatarSize.DP_48);
            }
            DuxAvatar duxAvatar2 = this.f3877m;
            if (duxAvatar2 != null) {
                duxAvatar2.setAvatarInset(0);
            }
            Lighten.load(C2227308hI.LIZ(user.getAvatarMedium())).loadBitmap(new DummyImageLoadListener() { // from class: X.10CV
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    DuxAvatar duxAvatar3;
                    if (bitmap != null && (duxAvatar3 = this.a.f3877m) != null) {
                        duxAvatar3.setAvatar(bitmap);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    DuxAvatar duxAvatar3 = this.a.f3877m;
                    if (duxAvatar3 != null) {
                        duxAvatar3.setAvatar(R.drawable.__res_0x7f081861);
                    }
                }
            });
            DuxTextView duxTextView = this.n;
            if (duxTextView != null) {
                duxTextView.setText(user.getNickname());
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), i2().LIZ));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C192430109x(ViewGroup parent, int i, boolean z) {
        super(R.layout.__res_0x7f0d206b, parent, null);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.j = null;
        this.k = z;
        this.p = i;
    }

    @Override // X.AbstractC19245310Au
    public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
        int iIntValue;
        int iIntValue2;
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactType, "interactType");
        if (!this.k) {
            return;
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
        float fLJFF = DuxWindowAdaptManager.LJFF(null);
        C192432109z c192432109z = C192432109z.LIZJ;
        int iLIZ = C192428109v.LIZ(breakPointClassLJIIIZ);
        if (C10AX.LIZ()) {
            iIntValue = C192432109z.LJFF.LIZIZ.get(iLIZ).getFirst().intValue();
        } else {
            iIntValue = C192432109z.LJI.LIZIZ.get(iLIZ).getFirst().intValue();
        }
        C109V c109vLIZLLL = data.LIZLLL();
        if (c109vLIZLLL != null) {
            float f = (iIntValue * fLJFF) + ((iIntValue - 1) * breakPointClassLJIIIZ.LIZIZ.LIZIZ);
            Integer numLIZ = c109vLIZLLL.LIZ();
            if (numLIZ != null) {
                iIntValue2 = numLIZ.intValue();
            } else {
                iIntValue2 = 2;
            }
            float fLIZIZ = (f - C085A.LIZIZ((iIntValue2 + 1) * 12)) / iIntValue2;
            if (fLIZIZ > 0.0f && (constraintLayout = this.l) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, new ConstraintLayout.LayoutParams((int) fLIZIZ, -2));
            }
        }
    }
}

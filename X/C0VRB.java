package X;

import Y.ACListenerS56S0100000_19;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VRB, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRB extends C0VRC {
    public final C0VR9 a;
    public final String b;
    public final AvatarImageView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final ImageView f;
    public final View g;
    public C0VRD h;
    public C801500VPl i;
    public boolean j;

    public final void i2() {
        boolean z;
        String strLJIIIZ = this.a.f.LJIIIZ();
        C0VRD c0vrd = this.h;
        if (c0vrd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userItem");
            c0vrd = null;
        }
        int i = 4;
        if (Intrinsics.areEqual(strLJIIIZ, c0vrd.LIZIZ.LJIIIZ())) {
            Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f080779);
            View view = this.g;
            if (numValueOf != null) {
                z = true;
            } else {
                z = false;
            }
            if (view != null) {
                if (z) {
                    i = 0;
                }
                view.setVisibility(i);
            }
            if (numValueOf != null) {
                this.f.setImageResource(numValueOf.intValue());
                return;
            }
            return;
        }
        View view2 = this.g;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(4);
    }

    @Override // X.C0VRC
    public final void h2(C0VRI c0vri) {
        C0VRD c0vrd;
        String strLJIIIZ;
        String strLIZJ;
        String strLJFF;
        C0VRD c0vrd2 = null;
        if ((c0vri instanceof C0VRD) && (c0vrd = (C0VRD) c0vri) != null) {
            this.h = c0vrd;
            C801500VPl c801500VPl = c0vrd.LIZIZ;
            this.i = c801500VPl;
            if (c801500VPl == null || (strLJIIIZ = c801500VPl.LJIIIZ()) == null) {
                strLJIIIZ = "0";
            }
            this.j = TextUtils.equals(strLJIIIZ, C800460VLl.LIZLLL());
            AvatarImageView avatarImageView = this.c;
            C801500VPl c801500VPl2 = this.i;
            if (c801500VPl2 != null) {
                strLIZJ = c801500VPl2.LIZJ();
            } else {
                strLIZJ = null;
            }
            FrescoHelper.bindImage((RemoteImageView) avatarImageView, strLIZJ);
            DmtTextView dmtTextView = this.d;
            if (dmtTextView != null) {
                C801500VPl c801500VPl3 = this.i;
                if (c801500VPl3 == null || (strLJFF = c801500VPl3.LJFF()) == null) {
                    strLJFF = "";
                }
                dmtTextView.setText(strLJFF);
            }
            C0VRD c0vrd3 = this.h;
            if (c0vrd3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userItem");
                c0vrd3 = null;
            }
            if (c0vrd3.LIZJ) {
                DmtTextView dmtTextView2 = this.e;
                if (dmtTextView2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    C0VRD c0vrd4 = this.h;
                    if (c0vrd4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("userItem");
                    } else {
                        c0vrd2 = c0vrd4;
                    }
                    sb.append(c0vrd2.LIZLLL);
                    sb.append("内关联并使用的抖音账号");
                    dmtTextView2.setText(StringBuilderCache.release(sb));
                }
            } else if (this.j) {
                DmtTextView dmtTextView3 = this.e;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText("抖音app当前使用的账号");
                }
            } else {
                DmtTextView dmtTextView4 = this.e;
                if (dmtTextView4 != null) {
                    dmtTextView4.setVisibility(8);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS56S0100000_19(this, 9));
            i2();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0VRB(View itemView, AmeSSActivity activity, C0VRF clickListener, C0VR9 adapter, String appName) {
        super(itemView, activity);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.a = adapter;
        this.b = appName;
        this.c = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.multi_accounts_item_profile_img);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.multi_accounts_item_profile_name);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.multi_accounts_item_app_name);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.multi_accounts_item_indicator_img);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.multi_accounts_item_indicator_container);
    }
}

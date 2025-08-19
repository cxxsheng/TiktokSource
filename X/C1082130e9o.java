package X;

import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareContactListRefactorExp;
import com.ss.android.ugc.aweme.im.share.sharelist.contacts.IMShareFakeRecentContact;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0e9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082130e9o extends AbstractC1081750e9C {
    public AvatarImageView g;
    public AvatarImageView h;
    public DmtTextView i;
    public DmtTextView j;
    public View k;

    @Override // X.AbstractC1081750e9C
    public final void i2(IMContact contact) {
        String strLIZ;
        boolean zLIZJ;
        String string;
        AvatarImageView avatarImageView;
        AvatarImageView avatarImageView2;
        UrlModel displayAvatar;
        Intrinsics.checkNotNullParameter(contact, "contact");
        super.i2(contact);
        if (!(contact instanceof IMShareFakeRecentContact)) {
            return;
        }
        IMShareFakeRecentContact iMShareFakeRecentContact = (IMShareFakeRecentContact) contact;
        List<IMContact> recentList = iMShareFakeRecentContact.getRecentList();
        UrlModel displayAvatar2 = null;
        if ((!recentList.isEmpty()) && (avatarImageView2 = this.h) != null) {
            IMContact iMContact = recentList.get(0);
            if (iMContact != null) {
                displayAvatar = iMContact.getDisplayAvatar();
            } else {
                displayAvatar = null;
            }
            ImFrescoHelper.LIZ(avatarImageView2, displayAvatar, "ShareRecentViewHolder");
            C1082670eAg c1082670eAg = C1082670eAg.LIZ;
            Boolean bool = Boolean.FALSE;
            c1082670eAg.getClass();
            C1082670eAg.LIZIZ(avatarImageView2, bool, bool);
            avatarImageView2.p = true;
        }
        if (recentList.size() > 1 && (avatarImageView = this.g) != null) {
            IMContact iMContact2 = recentList.get(1);
            if (iMContact2 != null) {
                displayAvatar2 = iMContact2.getDisplayAvatar();
            }
            ImFrescoHelper.LIZ(avatarImageView, displayAvatar2, "ShareRecentViewHolder");
            C1082670eAg c1082670eAg2 = C1082670eAg.LIZ;
            Boolean bool2 = Boolean.FALSE;
            c1082670eAg2.getClass();
            C1082670eAg.LIZIZ(avatarImageView, bool2, bool2);
            avatarImageView.p = true;
        }
        DmtTextView dmtTextView = this.i;
        if (dmtTextView != null) {
            C964740b6T c964740b6T = C963980b5F.LIZ;
            if (c964740b6T.LIZJ()) {
                string = c964740b6T.LIZIZ();
                if (string == null) {
                    string = this.itemView.getContext().getString(R.string.__res_0x7f114a71);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            } else if (iMShareFakeRecentContact.getRecentList().size() < 25) {
                string = this.itemView.getContext().getString(R.string.__res_0x7f114a70, Integer.valueOf(iMShareFakeRecentContact.getRecentList().size()));
                Intrinsics.checkNotNull(string);
            } else {
                string = this.itemView.getContext().getString(R.string.__res_0x7f114a71);
                Intrinsics.checkNotNull(string);
            }
            dmtTextView.setText(string);
        }
        C964740b6T c964740b6T2 = C963980b5F.LIZ;
        if (c964740b6T2.LIZJ() && (strLIZ = c964740b6T2.LIZ()) != null) {
            DmtTextView dmtTextView2 = this.j;
            if (dmtTextView2 != null) {
                Object[] objArr = new Object[1];
                List<IMContact> recentList2 = iMShareFakeRecentContact.getRecentList();
                ArrayList arrayList = new ArrayList();
                for (Object obj : recentList2) {
                    IMContact iMContact3 = (IMContact) obj;
                    ArrayList<String> arrayList2 = IMShareContactListRefactorExp.LIZ;
                    if (IMShareContactListRefactorExp.LIZIZ(this.a.LJIIL)) {
                        zLIZJ = C1856520yIp.LIZIZ(iMContact3);
                    } else {
                        ImSharePanelPopoverHelper.LIZ.getClass();
                        zLIZJ = ImSharePanelPopoverHelper.LIZJ(iMContact3);
                    }
                    if (!zLIZJ) {
                        arrayList.add(obj);
                    }
                }
                objArr[0] = String.valueOf(arrayList.size());
                String str = String.format(strLIZ, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                dmtTextView2.setText(str);
            }
            DmtTextView dmtTextView3 = this.j;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(0);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS37S0200000_24(this, contact, 54));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1082130e9o(View itemView, C970203k1 c970203k1, C1034450cuu c1034450cuu, C1082370eAC config, InterfaceC1034370cum interfaceC1034370cum) {
        boolean z;
        super(itemView, c970203k1, c1034450cuu, config, interfaceC1034370cum);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.g = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.afr);
        this.h = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.aft);
        this.i = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_name);
        this.j = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3b0_res_0x7f0abea8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.bgn);
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1082370eAC c1082370eAC = this.a;
        if (c1082370eAC.LJIILLIIL) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.im_share_active_status_circle_bg_const_light);
            }
            DmtTextView dmtTextView = this.i;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f0610c9));
            }
            DmtTextView dmtTextView2 = this.j;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f0610c9));
            }
        } else if (c1082370eAC.LJIIZILJ) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.im_share_active_status_circle_bg_const_nigth);
            }
            DmtTextView dmtTextView3 = this.i;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f0610cf));
            }
            DmtTextView dmtTextView4 = this.j;
            if (dmtTextView4 != null) {
                dmtTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f0610cf));
            }
        }
        C1082370eAC c1082370eAC2 = this.a;
        if (c1082370eAC2.LJI) {
            C1089980eMT c1089980eMT = IMAbSharePanelVerticalExp.LIZ;
            if (!IMAbSharePanelVerticalExp.LIZJ(c1082370eAC2.LJIIL, c1082370eAC2.LJJI)) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (!ZoomUtils.LJIIIZ(context)) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._36f_res_0x7f0ac379);
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (platformAbility.getShare().enableElderMode()) {
                        View itemView2 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                        C1856690yJ6.LIZJ(itemView2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 123, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
                        DmtTextView dmtTextView5 = this.i;
                        if (dmtTextView5 != null) {
                            C1856690yJ6.LIZIZ(dmtTextView5, Float.valueOf(18.0f));
                        }
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                            C1856690yJ6.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                        }
                        AvatarImageView avatarImageView = this.g;
                        if (avatarImageView != null) {
                            C1856690yJ6.LIZJ(avatarImageView, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                        }
                        AvatarImageView avatarImageView2 = this.h;
                        if (avatarImageView2 != null) {
                            C1856690yJ6.LIZJ(avatarImageView2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                        }
                        View view = this.k;
                        if (view != null) {
                            C1856690yJ6.LIZJ(view, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 57, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                        }
                        DmtTextView dmtTextView6 = this.j;
                        if (dmtTextView6 != null) {
                            C1856690yJ6.LIZIZ(dmtTextView6, Float.valueOf(13.0f));
                            return;
                        }
                        return;
                    }
                    float bigFontScale = platformAbility.getShare().getBigFontScale();
                    if (bigFontScale == platformAbility.getFont().LIZLLL()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (this.a.LJIJ) {
                            View itemView3 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
                            C1856690yJ6.LIZJ(itemView3, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 11);
                        } else {
                            View itemView4 = this.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
                            C1856690yJ6.LIZJ(itemView4, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 109, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                C1856690yJ6.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                            }
                            AvatarImageView avatarImageView3 = this.g;
                            if (avatarImageView3 != null) {
                                C1856690yJ6.LIZJ(avatarImageView3, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                            }
                            AvatarImageView avatarImageView4 = this.h;
                            if (avatarImageView4 != null) {
                                C1856690yJ6.LIZJ(avatarImageView4, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                            }
                            View view2 = this.k;
                            if (view2 != null) {
                                C1856690yJ6.LIZJ(view2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                            }
                        }
                        DmtTextView dmtTextView7 = this.i;
                        if (dmtTextView7 != null) {
                            C1856690yJ6.LIZIZ(dmtTextView7, Float.valueOf(14.0f));
                        }
                        DmtTextView dmtTextView8 = this.j;
                        if (dmtTextView8 == null) {
                            return;
                        }
                        C1856690yJ6.LIZIZ(dmtTextView8, Float.valueOf(12.0f));
                        return;
                    }
                    if (bigFontScale != platformAbility.getFont().LJ()) {
                        return;
                    }
                    if (this.a.LJIJ) {
                        View itemView5 = this.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView5, "itemView");
                        C1856690yJ6.LIZJ(itemView5, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 101, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 11);
                        DmtTextView dmtTextView9 = this.i;
                        if (dmtTextView9 != null) {
                            C1856690yJ6.LIZIZ(dmtTextView9, Float.valueOf(14.0f));
                        }
                        DmtTextView dmtTextView10 = this.j;
                        if (dmtTextView10 == null) {
                            return;
                        }
                        C1856690yJ6.LIZIZ(dmtTextView10, Float.valueOf(12.0f));
                        return;
                    }
                    View itemView6 = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView6, "itemView");
                    C1856690yJ6.LIZJ(itemView6, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 111, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        C1856690yJ6.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                    }
                    AvatarImageView avatarImageView5 = this.g;
                    if (avatarImageView5 != null) {
                        C1856690yJ6.LIZJ(avatarImageView5, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                    }
                    AvatarImageView avatarImageView6 = this.h;
                    if (avatarImageView6 != null) {
                        C1856690yJ6.LIZJ(avatarImageView6, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                    }
                    View view3 = this.k;
                    if (view3 != null) {
                        C1856690yJ6.LIZJ(view3, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, 14);
                    }
                    DmtTextView dmtTextView11 = this.i;
                    if (dmtTextView11 != null) {
                        C1856690yJ6.LIZIZ(dmtTextView11, Float.valueOf(15.0f));
                    }
                    DmtTextView dmtTextView12 = this.j;
                    if (dmtTextView12 == null) {
                        return;
                    }
                    C1856690yJ6.LIZIZ(dmtTextView12, Float.valueOf(13.0f));
                }
            }
        }
    }
}

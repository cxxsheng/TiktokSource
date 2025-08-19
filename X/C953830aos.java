package X;

import android.graphics.drawable.NinePatchDrawable;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.HonorWallElement;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileFansClub;
import com.bytedance.android.live.base.model.user.ProfileFansClubData;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.base.model.user.ProfileText;
import com.bytedance.android.live.base.model.user.SubscribeInfo;
import com.bytedance.android.live.core.utils.LiveCountDisplayUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.common.LiveViewStub;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0aos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953830aos implements InterfaceC953990ap8 {
    public InterfaceC954850aqW a;
    public View b;
    public TextView c;
    public TextView d;
    public TextView e;
    public View f;
    public TextView g;
    public TextView h;

    @Override // X.InterfaceC953990ap8
    public final void onViewDestroy() {
    }

    @Override // X.InterfaceC953990ap8
    public final void onViewShow() {
    }

    @Override // X.InterfaceC953990ap8
    public final void LIZIZ() {
        NewProfileUser newProfileUserI;
        ProfileSkin profileSkin;
        ProfileCustomSkin profileCustomSkin;
        ProfileCustomSkin.HonorWallUI honorWallUI;
        String str;
        InterfaceC954850aqW interfaceC954850aqW = this.a;
        if (interfaceC954850aqW != null && (newProfileUserI = interfaceC954850aqW.I()) != null && (profileSkin = newProfileUserI.mProfileSkin) != null && (profileCustomSkin = profileSkin.skin) != null && (honorWallUI = profileCustomSkin.honorWallSkin) != null && (str = honorWallUI.contentColor) != null) {
            C953670aoc.LJ(this.d, str);
            C953670aoc.LJ(this.e, str);
            C953670aoc.LJ(this.f, str);
        }
    }

    @Override // X.InterfaceC954140apN
    public final void setProfileContext(InterfaceC954850aqW interfaceC954850aqW) {
        this.a = interfaceC954850aqW;
    }

    @Override // X.InterfaceC953990ap8
    public final void LJI(LiveViewStub container) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        TextView textView = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d42af, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            return;
        }
        container.inflateWithView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u0__res_0x7f0a89cb);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u0__res_0x7f0a89ce);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u1a);
        View view = this.b;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u0_);
        }
        this.c = textView;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uxn);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uxm);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uxo);
    }

    @Override // X.InterfaceC953990ap8
    public final void LJFF(ProfileText profileText, HonorWallElement elementInfo, NewProfileUser profileUser, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        Intrinsics.checkNotNullParameter(profileUser, "profileUser");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        View view = this.f;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        TextView textView = this.d;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIJJ(textView);
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJIJJ(textView2);
        }
        View view2 = this.b;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIL(view2);
        }
        LJIIJJI(profileText, elementInfo, profileUser, profileContext);
        C953670aoc.LJI(C1621630sBy.LJ(R.color.__res_0x7f062117), CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.d, this.e, this.f}));
        LIZIZ();
    }

    @Override // X.InterfaceC953990ap8
    public final void LJIIJJI(ProfileText profileText, HonorWallElement elementInfo, NewProfileUser profileUser, InterfaceC954850aqW profileContext) {
        C953840aot c953840aot;
        boolean z;
        String str;
        boolean z2;
        ProfileFansClubData data;
        ProfileFansClubData.ProfileUserBadge profileUserBadge;
        ProfileFansClubData data2;
        TextView textView;
        Pair<String, String> pairLIZIZ;
        boolean z3;
        String str2;
        boolean z4;
        ProfileFansClubData data3;
        ProfileFansClubData.ProfileUserBadge profileUserBadge2;
        ProfileFansClubData data4;
        Intrinsics.checkNotNullParameter(elementInfo, "elementInfo");
        Intrinsics.checkNotNullParameter(profileUser, "profileUser");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        int id = elementInfo.getId();
        IImageModel toShowShopFansClubIcon = null;
        if (id == HonorWallElement.TYPE_FANS_CLUB) {
            int i = HonorWallElement.TYPE_FANS_CLUB;
            if ((ProfileContextKt.LJIIJ(profileContext) && ProfileContextKt.LJIIL(profileContext)) || (!ProfileContextKt.LJIIJ(profileContext) && ProfileContextKt.LJIIJJI(profileContext))) {
                z3 = true;
            } else {
                z3 = false;
            }
            ProfileFansClub profileFansClub = profileUser.fansClub;
            if (profileFansClub != null && (data4 = profileFansClub.getData()) != null) {
                str2 = data4.clubName;
            } else {
                str2 = null;
            }
            ProfileFansClub profileFansClub2 = profileUser.fansClub;
            if (profileFansClub2 != null && (data3 = profileFansClub2.getData()) != null && (profileUserBadge2 = data3.badge) != null) {
                toShowShopFansClubIcon = profileUserBadge2.getToShowIcon();
            }
            SubscribeInfo subscribeInfo = profileUser.subscribeInfo;
            if (subscribeInfo != null) {
                z4 = subscribeInfo.isMember;
            } else {
                z4 = false;
            }
            c953840aot = new C953840aot(i, z3, profileFansClub, str2, toShowShopFansClubIcon, z4);
        } else if (id == HonorWallElement.TYPE_SHOP_FANS_CLUB) {
            int i2 = HonorWallElement.TYPE_SHOP_FANS_CLUB;
            if ((ProfileContextKt.LJIIJ(profileContext) && ProfileContextKt.LJIIL(profileContext)) || (!ProfileContextKt.LJIIJ(profileContext) && ProfileContextKt.LJIIJJI(profileContext))) {
                z = true;
            } else {
                z = false;
            }
            ProfileFansClub profileFansClub3 = profileUser.shopFansClub;
            if (profileFansClub3 != null && (data2 = profileFansClub3.getData()) != null) {
                str = data2.clubName;
            } else {
                str = null;
            }
            ProfileFansClub profileFansClub4 = profileUser.shopFansClub;
            if (profileFansClub4 != null && (data = profileFansClub4.getData()) != null && (profileUserBadge = data.badge) != null) {
                toShowShopFansClubIcon = profileUserBadge.getToShowShopFansClubIcon();
            }
            SubscribeInfo subscribeInfo2 = profileUser.subscribeInfo;
            if (subscribeInfo2 != null) {
                z2 = subscribeInfo2.isMember;
            } else {
                z2 = false;
            }
            c953840aot = new C953840aot(i2, z, profileFansClub3, str, toShowShopFansClubIcon, z2);
        } else {
            return;
        }
        if (c953840aot.LIZIZ) {
            ProfileFansClub profileFansClub5 = c953840aot.LIZJ;
            View view = this.f;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
            }
            C953670aoc.LIZ(this.g);
            if (profileFansClub5 == null) {
                pairLIZIZ = LiveCountDisplayUtil.LIZIZ(0L);
                Intrinsics.checkNotNullExpressionValue(pairLIZIZ, "getNumberWithSuffix(...)");
            } else {
                String str3 = profileFansClub5.fansCountStr;
                if (str3 == null) {
                    if (profileFansClub5.fansCountSubStr == null) {
                        pairLIZIZ = LiveCountDisplayUtil.LIZIZ(profileFansClub5.totalFansCount);
                        Intrinsics.checkNotNullExpressionValue(pairLIZIZ, "getNumberWithSuffix(...)");
                    }
                } else {
                    TextView textView2 = this.g;
                    if (textView2 != null) {
                        textView2.setText(str3);
                    }
                }
                String str4 = profileFansClub5.fansCountSubStr;
                if (str4 == null || (textView = this.h) == null) {
                    return;
                }
                textView.setText(str4);
                return;
            }
            TextView textView3 = this.g;
            if (textView3 != null) {
                String str5 = (String) pairLIZIZ.first;
                str5.toString();
                textView3.setText(str5);
            }
            TextView textView4 = this.h;
            if (textView4 != null) {
                Object[] objArr = new Object[1];
                Object obj = pairLIZIZ.second;
                if (obj == null) {
                    obj = "";
                }
                objArr[0] = obj;
                textView4.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a796, objArr));
                return;
            }
            return;
        }
        final IImageModel iImageModel = c953840aot.LJ;
        final String str6 = c953840aot.LIZLLL;
        boolean z5 = c953840aot.LJFF;
        if (iImageModel == null) {
            if (z5) {
                TextView textView5 = this.e;
                if (textView5 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView5);
                }
            } else {
                TextView textView6 = this.d;
                if (textView6 != null) {
                    UtilityKotlinExtentionsKt.LJIL(textView6);
                }
            }
            View view2 = this.b;
            if (view2 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIJJ(view2);
            return;
        }
        View view3 = this.b;
        if (view3 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.0aov
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IImageModel iImageModel2 = iImageModel;
                if (iImageModel2 == null) {
                    return;
                }
                ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
                final C953830aos c953830aos = this;
                View view4 = c953830aos.b;
                final String str7 = str6;
                InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.0aou
                    @Override // X.InterfaceC1606730rnw
                    public final void onFail() {
                    }

                    @Override // X.InterfaceC1606730rnw
                    public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                        ViewGroup.LayoutParams layoutParams;
                        Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
                        View view5 = c953830aos.b;
                        if (view5 != null && (layoutParams = view5.getLayoutParams()) != null) {
                            layoutParams.height = C1621630sBy.LIZJ(16.0f);
                        }
                        TextView textView7 = c953830aos.c;
                        if (textView7 != null) {
                            String str8 = str7;
                            if (str8 == null) {
                                str8 = "";
                            }
                            textView7.setText(str8);
                        }
                    }
                };
                companion.getClass();
                ResizableImageLoader.Companion.LIZ(view4, iImageModel2, interfaceC1606730rnw, 0.0f);
            }
        });
    }
}
